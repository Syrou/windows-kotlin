@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.activation

import kotlinx.cinterop.*
import windows.runtime.*

object ActivationKind {
    const val Launch: Int = 0
    const val Search: Int = 1
    const val ShareTarget: Int = 2
    const val File: Int = 3
    const val Protocol: Int = 4
    const val FileOpenPicker: Int = 5
    const val FileSavePicker: Int = 6
    const val CachedFileUpdater: Int = 7
    const val ContactPicker: Int = 8
    const val Device: Int = 9
    const val PrintTaskSettings: Int = 10
    const val CameraSettings: Int = 11
    const val RestrictedLaunch: Int = 12
    const val AppointmentsProvider: Int = 13
    const val Contact: Int = 14
    const val LockScreenCall: Int = 15
    const val VoiceCommand: Int = 16
    const val LockScreen: Int = 17
    const val PickerReturned: Int = 1000
    const val WalletAction: Int = 1001
    const val PickFileContinuation: Int = 1002
    const val PickSaveFileContinuation: Int = 1003
    const val PickFolderContinuation: Int = 1004
    const val WebAuthenticationBrokerContinuation: Int = 1005
    const val WebAccountProvider: Int = 1006
    const val ComponentUI: Int = 1007
    const val ProtocolForResults: Int = 1009
    const val ToastNotification: Int = 1010
    const val Print3DWorkflow: Int = 1011
    const val DialReceiver: Int = 1012
    const val DevicePairing: Int = 1013
    const val UserDataAccountsProvider: Int = 1014
    const val FilePickerExperience: Int = 1015
    const val LockScreenComponent: Int = 1016
    const val ContactPanel: Int = 1017
    const val PrintWorkflowForegroundTask: Int = 1018
    const val GameUIProvider: Int = 1019
    const val StartupTask: Int = 1020
    const val CommandLineLaunch: Int = 1021
    const val BarcodeScannerProvider: Int = 1022
    const val PrintSupportJobUI: Int = 1023
    const val PrintSupportSettingsUI: Int = 1024
    const val PhoneCallActivation: Int = 1025
    const val VpnForeground: Int = 1026
    const val PrintSupportEnterpriseManagementUI: Int = 1027
}

object ApplicationExecutionState {
    const val NotRunning: Int = 0
    const val Running: Int = 1
    const val Suspended: Int = 2
    const val Terminated: Int = 3
    const val ClosedByUser: Int = 4
}

private fun abiIAppointmentsProviderAddAppointmentActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgsWithUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderAddAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val addAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderAddAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(query(this@AppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@AppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@AppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@AppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@AppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2861367u, 0xcee5u, 0x4e4du, 0x9ed741c34ec18b02uL)
    }
}

private fun abiIAppointmentsProviderRemoveAppointmentActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderRemoveAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val removeAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderRemoveAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(query(this@AppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@AppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@AppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@AppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@AppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x751f3ab8u, 0xb8eu, 0x451cu, 0x9f15966e699bac25uL)
    }
}

private fun abiIAppointmentsProviderReplaceAppointmentActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderReplaceAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val replaceAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderReplaceAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(query(this@AppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@AppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@AppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@AppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@AppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1551b7d4u, 0xa981u, 0x4067u, 0x8a620524e4ade121uL)
    }
}

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_542(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_542(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderShowAppointmentDetailsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val instanceStartDate: windows.applicationmodel.activation.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IReference_DateTime(it) }
    }
    val localId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roamingId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(query(this@AppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@AppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@AppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@AppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@AppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3958f065u, 0x9841u, 0x4ca5u, 0x999b885198b9ef2auL)
    }
}

private fun abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppointmentsProviderShowTimeFrameActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timeToShow: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(query(this@AppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@AppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@AppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@AppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@AppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9baeaba6u, 0xe0bu, 0x49aau, 0xbabc12b1dc774986uL)
    }
}

private fun abiIBackgroundActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskInstance: windows.applicationmodel.background.IBackgroundTaskInstance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTaskInstance(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab14bee0u, 0xe760u, 0x440eu, 0xa91c44796de3a92duL)
    }
}

private fun abiIBarcodeScannerPreviewActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerPreviewActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerPreviewActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@BarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@BarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@BarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@BarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6772797cu, 0x99bfu, 0x4349u, 0xaf22e4123560371cuL)
    }
}

private fun abiICachedFileUpdaterActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CachedFileUpdaterActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cachedFileUpdaterUI: windows.storage.provider.CachedFileUpdaterUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.CachedFileUpdaterUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@CachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@CachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@CachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@CachedFileUpdaterActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd06eb1c7u, 0x3805u, 0x4ecbu, 0xb7576cf15e26fef3uL)
    }
}

private fun abiICameraSettingsActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraSettingsActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CameraSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoDeviceController: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val videoDeviceExtension: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@CameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@CameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@CameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb67a508u, 0x2dadu, 0x490au, 0x9170dca036eb114buL)
    }
}

private fun abiICommandLineActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommandLineActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.activation.CommandLineActivationOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.CommandLineActivationOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@CommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@CommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@CommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@CommandLineActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4506472cu, 0x6au, 0x48ebu, 0x8afbd07ab25e3366uL)
    }
}

private fun abiICommandLineActivationOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandLineActivationOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandLineActivationOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommandLineActivationOperation_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICommandLineActivationOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommandLineActivationOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivationOperation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currentDirectoryPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivationOperation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var exitCode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommandLineActivationOperation_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommandLineActivationOperation_8(ptr, value))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivationOperation_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x994b2841u, 0xc59eu, 0x4f69u, 0xbcfdb61ed4e622ebuL)
    }
}

private fun abiIContactCallActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCallActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCallActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(query(this@ContactCallActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2df14c7u, 0x30ebu, 0x41c6u, 0xb3bc5b1694f9dab3uL)
    }
}

private fun abiIContactMapActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMapActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactMapActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val address: windows.applicationmodel.contacts.ContactAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAddress(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(query(this@ContactMapActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32bf870u, 0xeee7u, 0x4ad2u, 0xaaf1a87effcf00a4uL)
    }
}

private fun abiIContactMessageActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMessageActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMessageActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactMessageActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(query(this@ContactMessageActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde598db2u, 0xe03u, 0x43b0u, 0xbf56bcc40b3162dfuL)
    }
}

private fun abiIContactPanelActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPanelActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPanelActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPanel: windows.applicationmodel.contacts.ContactPanel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPanel(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@ContactPanelActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52bb63e4u, 0xd3d4u, 0x4b63u, 0x80514af2082cab80uL)
    }
}

private fun abiIContactPickerActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPickerUI: windows.applicationmodel.contacts.provider.ContactPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.ContactPickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce57aae7u, 0x6449u, 0x45a7u, 0x971fd113be7a8936uL)
    }
}

private fun abiIContactPostActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPostActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPostActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPostActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(query(this@ContactPostActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb35a3c67u, 0xf1e7u, 0x4655u, 0xad6e4857588f552fuL)
    }
}

private fun abiIContactVideoCallActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactVideoCallActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactVideoCallActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactVideoCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(query(this@ContactVideoCallActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61079db8u, 0xe3e7u, 0x4b4fu, 0x858d5c63a96ef684uL)
    }
}

private fun abiIDeviceActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewSwitcherProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@DeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@DeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@DeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@DeviceActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@DeviceActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@DeviceActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd50b9a9u, 0xce10u, 0x44d2u, 0x8234c355a073ef33uL)
    }
}

private fun abiIDevicePairingActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePairingActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@DevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@DevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@DevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@DevicePairingActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba0d1e4u, 0xecc6u, 0x4148u, 0x94edf4b37ec05b3euL)
    }
}

private fun abiIDialReceiverActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DialReceiverActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialReceiverActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@DialReceiverActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb777ed7u, 0x85eeu, 0x456eu, 0xa44d85d730e70aeduL)
    }
}

val IID_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)

private fun abiIVectorView_1_6_585(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_586(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_585(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_586(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

private fun abiIFileActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileActivatedEventArgsWithNeighboringFiles_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileActivatedEventArgsWithCallerPackageFamilyName_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.applicationmodel.activation.IVectorView_IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IVectorView_IStorageItem(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val neighboringFilesQuery: windows.storage.search.StorageFileQueryResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgsWithNeighboringFiles_6(query(this@FileActivatedEventArgs.ptr, guidOf(0x433ba1a4u, 0xe1e2u, 0x48fdu, 0xb7fcb5d6eee65033uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgsWithCallerPackageFamilyName_6(query(this@FileActivatedEventArgs.ptr, guidOf(0x2d60f06bu, 0xd25fu, 0x4d25u, 0x8653e1c5e1108309uL)), out.ptr))
        takeHstring(out.value)
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@FileActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@FileActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FileActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb2afc33u, 0x93b1u, 0x42edu, 0x8b26236dd9c78496uL)
    }
}

private fun abiIFileOpenPickerActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerActivatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileOpenPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileOpenPickerUI: windows.storage.pickers.provider.FileOpenPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileOpenPickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs2_6(query(this@FileOpenPickerActivatedEventArgs.ptr, guidOf(0x5e731f66u, 0x8d1fu, 0x45fbu, 0xaf1d73205c8fc7a1uL)), out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FileOpenPickerActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72827082u, 0x5525u, 0x4bf2u, 0xbc091f5095d4964duL)
    }
}

val IID_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_585(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_586(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIFileOpenPickerContinuationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuationActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileOpenPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.applicationmodel.activation.IVectorView_StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IVectorView_StorageFile(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6(query(this@FileOpenPickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FileOpenPickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0fa3f3au, 0xd4e8u, 0x4ad3u, 0x9c342308f32fcec9uL)
    }
}

private fun abiIFileSavePickerActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerActivatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerActivatedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileSavePickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileSavePickerUI: windows.storage.pickers.provider.FileSavePickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileSavePickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_6(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0x6b73fe13u, 0x2cf2u, 0x4d48u, 0x8cbcaf67d23f1ce7uL)), out.ptr))
        takeHstring(out.value)
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_7(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0x6b73fe13u, 0x2cf2u, 0x4d48u, 0x8cbcaf67d23f1ce7uL)), out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FileSavePickerActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c19cf1u, 0x74e6u, 0x4387u, 0x82ebbb8fd64b4346uL)
    }
}

private fun abiIFileSavePickerContinuationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileSavePickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6(query(this@FileSavePickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FileSavePickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c846fe1u, 0x3badu, 0x4f33u, 0x8c8be46fae824b4buL)
    }
}

private fun abiIFolderPickerContinuationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FolderPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6(query(this@FolderPickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@FolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@FolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@FolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@FolderPickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51882366u, 0x9f4bu, 0x498fu, 0xbeb042684f6e1c29uL)
    }
}

class IActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)
    }
}

class IActivatedEventArgsWithUser(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)
    }
}

class IApplicationViewActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)
    }
}

class IAppointmentsProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)
    }
}

class IAppointmentsProviderAddAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val addAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderAddAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2861367u, 0xcee5u, 0x4e4du, 0x9ed741c34ec18b02uL)
    }
}

class IAppointmentsProviderRemoveAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val removeAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderRemoveAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x751f3ab8u, 0xb8eu, 0x451cu, 0x9f15966e699bac25uL)
    }
}

class IAppointmentsProviderReplaceAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val replaceAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderReplaceAppointmentActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1551b7d4u, 0xa981u, 0x4067u, 0x8a620524e4ade121uL)
    }
}

class IAppointmentsProviderShowAppointmentDetailsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val instanceStartDate: windows.applicationmodel.activation.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IReference_DateTime(it) }
    }
    val localId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roamingId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3958f065u, 0x9841u, 0x4ca5u, 0x999b885198b9ef2auL)
    }
}

class IAppointmentsProviderShowTimeFrameActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timeToShow: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9baeaba6u, 0xe0bu, 0x49aau, 0xbabc12b1dc774986uL)
    }
}

class IBackgroundActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskInstance: windows.applicationmodel.background.IBackgroundTaskInstance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTaskInstance(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab14bee0u, 0xe760u, 0x440eu, 0xa91c44796de3a92duL)
    }
}

class IBarcodeScannerPreviewActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerPreviewActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6772797cu, 0x99bfu, 0x4349u, 0xaf22e4123560371cuL)
    }
}

class ICachedFileUpdaterActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cachedFileUpdaterUI: windows.storage.provider.CachedFileUpdaterUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.provider.CachedFileUpdaterUI(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd06eb1c7u, 0x3805u, 0x4ecbu, 0xb7576cf15e26fef3uL)
    }
}

class ICameraSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoDeviceController: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val videoDeviceExtension: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb67a508u, 0x2dadu, 0x490au, 0x9170dca036eb114buL)
    }
}

class ICommandLineActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.activation.CommandLineActivationOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.CommandLineActivationOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4506472cu, 0x6au, 0x48ebu, 0x8afbd07ab25e3366uL)
    }
}

class IContactActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)
    }
}

class IContactCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2df14c7u, 0x30ebu, 0x41c6u, 0xb3bc5b1694f9dab3uL)
    }
}

class IContactMapActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val address: windows.applicationmodel.contacts.ContactAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAddress(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32bf870u, 0xeee7u, 0x4ad2u, 0xaaf1a87effcf00a4uL)
    }
}

class IContactMessageActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde598db2u, 0xe03u, 0x43b0u, 0xbf56bcc40b3162dfuL)
    }
}

class IContactPanelActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPanel: windows.applicationmodel.contacts.ContactPanel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPanel(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52bb63e4u, 0xd3d4u, 0x4b63u, 0x80514af2082cab80uL)
    }
}

class IContactPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPickerUI: windows.applicationmodel.contacts.provider.ContactPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.ContactPickerUI(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce57aae7u, 0x6449u, 0x45a7u, 0x971fd113be7a8936uL)
    }
}

class IContactPostActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb35a3c67u, 0xf1e7u, 0x4655u, 0xad6e4857588f552fuL)
    }
}

class IContactVideoCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61079db8u, 0xe3e7u, 0x4b4fu, 0x858d5c63a96ef684uL)
    }
}

private fun abiIContactsProviderActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IContactsProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactsProviderActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4580dca8u, 0x5750u, 0x4916u, 0xaa52c0829521eb94uL)
    }
}

class IContinuationActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)
    }
}

class IDeviceActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd50b9a9u, 0xce10u, 0x44d2u, 0x8234c355a073ef33uL)
    }
}

class IDevicePairingActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba0d1e4u, 0xecc6u, 0x4148u, 0x94edf4b37ec05b3euL)
    }
}

class IDialReceiverActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialReceiverActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb777ed7u, 0x85eeu, 0x456eu, 0xa44d85d730e70aeduL)
    }
}

class IFileActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.applicationmodel.activation.IVectorView_IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IVectorView_IStorageItem(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb2afc33u, 0x93b1u, 0x42edu, 0x8b26236dd9c78496uL)
    }
}

class IFileActivatedEventArgsWithCallerPackageFamilyName(ptr: COpaquePointer) : Inspectable(ptr) {
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgsWithCallerPackageFamilyName_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d60f06bu, 0xd25fu, 0x4d25u, 0x8653e1c5e1108309uL)
    }
}

class IFileActivatedEventArgsWithNeighboringFiles(ptr: COpaquePointer) : Inspectable(ptr) {
    val neighboringFilesQuery: windows.storage.search.StorageFileQueryResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgsWithNeighboringFiles_6(ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x433ba1a4u, 0xe1e2u, 0x48fdu, 0xb7fcb5d6eee65033uL)
    }
}

class IFileOpenPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileOpenPickerUI: windows.storage.pickers.provider.FileOpenPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileOpenPickerUI(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72827082u, 0x5525u, 0x4bf2u, 0xbc091f5095d4964duL)
    }
}

class IFileOpenPickerActivatedEventArgs2(ptr: COpaquePointer) : Inspectable(ptr) {
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs2_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e731f66u, 0x8d1fu, 0x45fbu, 0xaf1d73205c8fc7a1uL)
    }
}

class IFileOpenPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.applicationmodel.activation.IVectorView_StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IVectorView_StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0fa3f3au, 0xd4e8u, 0x4ad3u, 0x9c342308f32fcec9uL)
    }
}

class IFileSavePickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileSavePickerUI: windows.storage.pickers.provider.FileSavePickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileSavePickerUI(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c19cf1u, 0x74e6u, 0x4387u, 0x82ebbb8fd64b4346uL)
    }
}

class IFileSavePickerActivatedEventArgs2(ptr: COpaquePointer) : Inspectable(ptr) {
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b73fe13u, 0x2cf2u, 0x4d48u, 0x8cbcaf67d23f1ce7uL)
    }
}

class IFileSavePickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c846fe1u, 0x3badu, 0x4f33u, 0x8c8be46fae824b4buL)
    }
}

class IFolderPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPickerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51882366u, 0x9f4bu, 0x498fu, 0xbeb042684f6e1c29uL)
    }
}

class ILaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)
    }
}

private fun abiILaunchActivatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILaunchActivatedEventArgs2(ptr: COpaquePointer) : Inspectable(ptr) {
    val tileActivatedInfo: windows.applicationmodel.activation.TileActivatedInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs2_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.TileActivatedInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd37ebcu, 0x9dc9u, 0x46b5u, 0x9acebd95d4565345uL)
    }
}

private fun abiILockScreenActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILockScreenActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val info: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ca77966u, 0x6108u, 0x4a41u, 0x8220ee7d133c8532uL)
    }
}

private fun abiILockScreenCallActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILockScreenCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val callUI: windows.applicationmodel.calls.LockScreenCallUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenCallActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.LockScreenCallUI(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f37fbeu, 0xb5f2u, 0x448bu, 0xb13ee328ac1c516auL)
    }
}

class IPhoneCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54615221u, 0xa3c1u, 0x4cedu, 0xb62f8c60523619aduL)
    }
}

private fun abiIPickerReturnedActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPickerReturnedActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pickerOperationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPickerReturnedActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x360defb9u, 0xa9d3u, 0x4984u, 0xa4ed9ec734604921uL)
    }
}

private fun abiIPrelaunchActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrelaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val prelaunchActivated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrelaunchActivatedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc44717bu, 0x19f7u, 0x48d6u, 0xb046cf22826eaa74uL)
    }
}

private fun abiIPrint3DWorkflowActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrint3DWorkflowActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val workflow: windows.devices.printers.extensions.Print3DWorkflow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflowActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.Print3DWorkflow(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f57e78bu, 0xf2acu, 0x4619u, 0x8302ef855e1c9b90uL)
    }
}

private fun abiIPrintTaskSettingsActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintTaskSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.devices.printers.extensions.PrintTaskConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskSettingsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.PrintTaskConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee30a0c9u, 0xce56u, 0x4865u, 0xba8e8954ac271107uL)
    }
}

private fun abiIProtocolActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IProtocolActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6095f4ddu, 0xb7c0u, 0x46abu, 0x81fed90f36d00d24uL)
    }
}

private fun abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData(ptr: COpaquePointer) : Inspectable(ptr) {
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)
    }
}

private fun abiIProtocolForResultsActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IProtocolForResultsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val protocolForResultsOperation: windows.system.ProtocolForResultsOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolForResultsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.ProtocolForResultsOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe75132c2u, 0x7ae7u, 0x4517u, 0x80acdbe8d7cc5b9cuL)
    }
}

private fun abiIRestrictedLaunchActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IRestrictedLaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sharedContext: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRestrictedLaunchActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0b7ac81u, 0xbfc3u, 0x4344u, 0xa5da19fd5a27baaeuL)
    }
}

private fun abiISearchActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISearchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cb36951u, 0x58c8u, 0x43e3u, 0x94bc41d33f8b630euL)
    }
}

private fun abiISearchActivatedEventArgsWithLinguisticDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISearchActivatedEventArgsWithLinguisticDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgsWithLinguisticDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc09f33dau, 0x8abu, 0x4931u, 0x9b7c451025f21f81uL)
    }
}

private fun abiIShareTargetActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IShareTargetActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val shareOperation: windows.applicationmodel.datatransfer.sharetarget.ShareOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareTargetActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.ShareOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bdaf9c8u, 0xcdb2u, 0x4acbu, 0xbfc36648563378ecuL)
    }
}

private fun abiIStartupTaskActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStartupTaskActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupTaskActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b11a58u, 0x5276u, 0x4d91u, 0x862154611864d5fauL)
    }
}

private fun abiIToastNotificationActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IToastNotificationActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val argument: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userInput: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a86f82u, 0x5290u, 0x431du, 0xbe85c4aaeeb8685fuL)
    }
}

private fun abiIUserDataAccountProviderActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IUserDataAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc9f723u, 0x8ef1u, 0x4a51u, 0xa63afe711eeab607uL)
    }
}

class IViewSwitcherProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)
    }
}

private fun abiIVoiceCommandActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVoiceCommandActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.media.speechrecognition.SpeechRecognitionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab92dcfdu, 0x8d43u, 0x4de6u, 0x977520704b581b00uL)
    }
}

private fun abiIWalletActionActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletActionActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletActionActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWalletActionActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val itemId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val actionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcfc027bu, 0x1a1au, 0x4d22u, 0x923fae6f45fa52d9uL)
    }
}

private fun abiIWebAccountProviderActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.security.authentication.web.provider.IWebAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IWebAccountProviderOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b71774u, 0x98eau, 0x4ccfu, 0x975246d9051004f1uL)
    }
}

private fun abiIWebAuthenticationBrokerContinuationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebAuthenticationBrokerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAuthenticationResult: windows.security.authentication.web.WebAuthenticationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationBrokerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75dda3d4u, 0x7714u, 0x453du, 0xb7ffb95e3a1709dauL)
    }
}

class LaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@LaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@LaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val prelaunchActivated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrelaunchActivatedEventArgs_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0xc44717bu, 0x19f7u, 0x48d6u, 0xb046cf22826eaa74uL)), out.ptr))
        out.value.toInt() != 0
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val tileActivatedInfo: windows.applicationmodel.activation.TileActivatedInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs2_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0xfd37ebcu, 0x9dc9u, 0x46b5u, 0x9acebd95d4565345uL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.TileActivatedInfo(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@LaunchActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)
    }
}

class LockScreenActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val info: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@LockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@LockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@LockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@LockScreenActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ca77966u, 0x6108u, 0x4a41u, 0x8220ee7d133c8532uL)
    }
}

class LockScreenCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val callUI: windows.applicationmodel.calls.LockScreenCallUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenCallActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.LockScreenCallUI(it) }
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@LockScreenCallActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f37fbeu, 0xb5f2u, 0x448bu, 0xb13ee328ac1c516auL)
    }
}

class LockScreenComponentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)
    }
}

class PhoneCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@PhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@PhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@PhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@PhoneCallActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54615221u, 0xa3c1u, 0x4cedu, 0xb62f8c60523619aduL)
    }
}

class PickerReturnedActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pickerOperationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPickerReturnedActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@PickerReturnedActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@PickerReturnedActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@PickerReturnedActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x360defb9u, 0xa9d3u, 0x4984u, 0xa4ed9ec734604921uL)
    }
}

class Print3DWorkflowActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val workflow: windows.devices.printers.extensions.Print3DWorkflow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflowActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.Print3DWorkflow(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@Print3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@Print3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@Print3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f57e78bu, 0xf2acu, 0x4619u, 0x8302ef855e1c9b90uL)
    }
}

class PrintTaskSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.devices.printers.extensions.PrintTaskConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskSettingsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.PrintTaskConfiguration(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@PrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@PrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@PrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee30a0c9u, 0xce56u, 0x4865u, 0xba8e8954ac271107uL)
    }
}

class ProtocolActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        takeHstring(out.value)
    }
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@ProtocolActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6095f4ddu, 0xb7c0u, 0x46abu, 0x81fed90f36d00d24uL)
    }
}

class ProtocolForResultsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val protocolForResultsOperation: windows.system.ProtocolForResultsOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolForResultsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.ProtocolForResultsOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgs_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0x6095f4ddu, 0xb7c0u, 0x46abu, 0x81fed90f36d00d24uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        takeHstring(out.value)
    }
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@ProtocolForResultsActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe75132c2u, 0x7ae7u, 0x4517u, 0x80acdbe8d7cc5b9cuL)
    }
}

class RestrictedLaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sharedContext: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRestrictedLaunchActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@RestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@RestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@RestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@RestrictedLaunchActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0b7ac81u, 0xbfc3u, 0x4344u, 0xa5da19fd5a27baaeuL)
    }
}

class SearchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@SearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@SearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@SearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@SearchActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgsWithLinguisticDetails_6(query(this@SearchActivatedEventArgs.ptr, guidOf(0xc09f33dau, 0x8abu, 0x4931u, 0x9b7c451025f21f81uL)), out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }
    val viewSwitcher: windows.ui.viewmanagement.ActivationViewSwitcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIViewSwitcherProvider_6(query(this@SearchActivatedEventArgs.ptr, guidOf(0x33f288a6u, 0x5c2cu, 0x4d27u, 0xbac77536088f1219uL)), out.ptr))
        out.value?.let { windows.ui.viewmanagement.ActivationViewSwitcher(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@SearchActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cb36951u, 0x58c8u, 0x43e3u, 0x94bc41d33f8b630euL)
    }
}

class ShareTargetActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val shareOperation: windows.applicationmodel.datatransfer.sharetarget.ShareOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareTargetActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.ShareOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@ShareTargetActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bdaf9c8u, 0xcdb2u, 0x4acbu, 0xbfc36648563378ecuL)
    }
}

private fun abiISplashScreen_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplashScreen(ptr: COpaquePointer) : Inspectable(ptr) {
    val imageLocation: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISplashScreen_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun onDismissed(handler: (windows.applicationmodel.activation.SplashScreen?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x7725b2a5u, 0x287du, 0x5ed2u, 0xa7892a6a2673c7feuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.activation.SplashScreen(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca4d975cu, 0xd4d6u, 0x43f0u, 0x97c00833c6391c24uL)
    }
}

class StartupTaskActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupTaskActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@StartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@StartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@StartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@StartupTaskActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b11a58u, 0x5276u, 0x4d91u, 0x862154611864d5fauL)
    }
}

val IID_IVectorView_ShownTileNotification: CValue<GUID> get() = guidOf(0x2b23baa9u, 0x1d54u, 0x5440u, 0xbd3286ed70f15c9euL)

class IVectorView_ShownTileNotification(ptr: COpaquePointer) : ComVector<windows.ui.notifications.ShownTileNotification?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.ShownTileNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_585(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.ShownTileNotification(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_586(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b23baa9u, 0x1d54u, 0x5440u, 0xbd3286ed70f15c9euL)
    }
}

private fun abiITileActivatedInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TileActivatedInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val recentlyShownNotifications: windows.applicationmodel.activation.IVectorView_ShownTileNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileActivatedInfo_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IVectorView_ShownTileNotification(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80e4a3b1u, 0x3980u, 0x4f17u, 0xb73889194e0b8f65uL)
    }
}

class ToastNotificationActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val argument: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userInput: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@ToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@ToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@ToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@ToastNotificationActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6(query(this@ToastNotificationActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a86f82u, 0x5290u, 0x431du, 0xbe85c4aaeeb8685fuL)
    }
}

class UserDataAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@UserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@UserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@UserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc9f723u, 0x8ef1u, 0x4a51u, 0xa63afe711eeab607uL)
    }
}

class VoiceCommandActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.media.speechrecognition.SpeechRecognitionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@VoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@VoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@VoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@VoiceCommandActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab92dcfdu, 0x8d43u, 0x4de6u, 0x977520704b581b00uL)
    }
}

class WalletActionActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val itemId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val actionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@WalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@WalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@WalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcfc027bu, 0x1a1au, 0x4d22u, 0x923fae6f45fa52d9uL)
    }
}

class WebAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.security.authentication.web.provider.IWebAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IWebAccountProviderOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@WebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@WebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@WebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6(query(this@WebAccountProviderActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b71774u, 0x98eau, 0x4ccfu, 0x975246d9051004f1uL)
    }
}

class WebAuthenticationBrokerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAuthenticationResult: windows.security.authentication.web.WebAuthenticationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationBrokerContinuationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6(query(this@WebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6(query(this@WebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7(query(this@WebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8(query(this@WebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75dda3d4u, 0x7714u, 0x453du, 0xb7ffb95e3a1709dauL)
    }
}

