@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.authentication.identity.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISecondaryAuthenticationFactorAuthentication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthentication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthentication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthentication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SecondaryAuthenticationFactorFinishAuthenticationStatus: CValue<GUID> get() = guidOf(0x9159437au, 0x4397u, 0x546eu, 0xbe612ef161717e06uL)

private fun abiISecondaryAuthenticationFactorAuthentication_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISecondaryAuthenticationFactorAuthentication_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryAuthenticationFactorAuthenticationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_SecondaryAuthenticationFactorAuthenticationResult: CValue<GUID> get() = guidOf(0x18b0a73cu, 0xdb59u, 0x5279u, 0xa76d02416b2d90b6uL)

private fun abiISecondaryAuthenticationFactorAuthenticationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_SecondaryAuthenticationFactorAuthenticationStageInfo: CValue<GUID> get() = guidOf(0x864a2317u, 0xb440u, 0x5e9eu, 0xae554550bb6307dfuL)

private fun abiISecondaryAuthenticationFactorAuthenticationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorAuthentication(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceAuthenticationHmac: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthentication_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val sessionNonce: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthentication_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val deviceNonce: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthentication_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val deviceConfigurationData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthentication_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    suspend fun finishAuthenticationAsync(deviceHmac: Inspectable?, sessionHmac: Inspectable?): Int {
        val operation = memScoped {
            val q0 = deviceHmac?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = sessionHmac?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryAuthenticationFactorAuthentication_10(ptr, q0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xae1d7146u, 0x3d91u, 0x50e3u, 0x8f13613cf2801207uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun abortAuthenticationAsync(errorLogMessage: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(errorLogMessage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryAuthenticationFactorAuthentication_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a16e5u, 0x6a25u, 0x40a3u, 0x8c0050a023f619d1uL)
        suspend fun showNotificationMessageAsync(deviceName: String, message: Int): Unit {
            val operation = memScoped {
                val h0 = hstringOf(deviceName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorAuthenticationStatics_6(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorAuthentication", guidOf(0x3f582656u, 0x28f8u, 0x4e0fu, 0xae8c5898b9ae2469uL)), h0, message, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun startAuthenticationAsync(deviceId: String, serviceAuthenticationNonce: Inspectable?): windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationResult? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val q1 = serviceAuthenticationNonce?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorAuthenticationStatics_7(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorAuthentication", guidOf(0x3f582656u, 0x28f8u, 0x4e0fu, 0xae8c5898b9ae2469uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2547373du, 0x9684u, 0x5e5bu, 0xa9b8a6f90ce632aduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationResult(it) }
                }
            }
        }
    
        fun onAuthenticationStageChanged(handler: (Inspectable?, windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorAuthentication", guidOf(0x3f582656u, 0x28f8u, 0x4e0fu, 0xae8c5898b9ae2469uL)), 8, 9, delegate2(guidOf(0x10409b3cu, 0x42e4u, 0x586fu, 0x84c1803da23765afuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun getAuthenticationStageInfoAsync(): windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorAuthenticationStatics_10(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorAuthentication", guidOf(0x3f582656u, 0x28f8u, 0x4e0fu, 0xae8c5898b9ae2469uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7811d384u, 0x2eb8u, 0x58f1u, 0xafed4b4b888f4357uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageInfo(it) }
                }
            }
        }
    
    }
}

object SecondaryAuthenticationFactorAuthenticationMessage {
    const val Invalid: Int = 0
    const val SwipeUpWelcome: Int = 1
    const val TapWelcome: Int = 2
    const val DeviceNeedsAttention: Int = 3
    const val LookingForDevice: Int = 4
    const val LookingForDevicePluggedin: Int = 5
    const val BluetoothIsDisabled: Int = 6
    const val NfcIsDisabled: Int = 7
    const val WiFiIsDisabled: Int = 8
    const val ExtraTapIsRequired: Int = 9
    const val DisabledByPolicy: Int = 10
    const val TapOnDeviceRequired: Int = 11
    const val HoldFinger: Int = 12
    const val ScanFinger: Int = 13
    const val UnauthorizedUser: Int = 14
    const val ReregisterRequired: Int = 15
    const val TryAgain: Int = 16
    const val SayPassphrase: Int = 17
    const val ReadyToSignIn: Int = 18
    const val UseAnotherSignInOption: Int = 19
    const val ConnectionRequired: Int = 20
    const val TimeLimitExceeded: Int = 21
    const val CanceledByUser: Int = 22
    const val CenterHand: Int = 23
    const val MoveHandCloser: Int = 24
    const val MoveHandFarther: Int = 25
    const val PlaceHandAbove: Int = 26
    const val RecognitionFailed: Int = 27
    const val DeviceUnavailable: Int = 28
}

private fun abiISecondaryAuthenticationFactorAuthenticationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthenticationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorAuthenticationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationResult_6(ptr, out.ptr))
        out.value
    }
    val authentication: windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthentication? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationResult_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthentication(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cbb5987u, 0xef6du, 0x4bc2u, 0xbf494617515a0f9auL)
    }
}

object SecondaryAuthenticationFactorAuthenticationScenario {
    const val SignIn: Int = 0
    const val CredentialPrompt: Int = 1
}

object SecondaryAuthenticationFactorAuthenticationStage {
    const val NotStarted: Int = 0
    const val WaitingForUserConfirmation: Int = 1
    const val CollectingCredential: Int = 2
    const val SuspendingAuthentication: Int = 3
    const val CredentialCollected: Int = 4
    const val CredentialAuthenticated: Int = 5
    const val StoppingAuthentication: Int = 6
    const val ReadyForLock: Int = 7
    const val CheckingDevicePresence: Int = 8
}

private fun abiISecondaryAuthenticationFactorAuthenticationStageChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorAuthenticationStageChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val stageInfo: windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationStageChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorAuthenticationStageInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4a5ee56u, 0x7291u, 0x4073u, 0xbc1fccb8f5afdf96uL)
    }
}

private fun abiISecondaryAuthenticationFactorAuthenticationStageInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthenticationStageInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorAuthenticationStageInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorAuthenticationStageInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val stage: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationStageInfo_6(ptr, out.ptr))
        out.value
    }
    val scenario: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationStageInfo_7(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorAuthenticationStageInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56fec28bu, 0xe8aau, 0x4c0fu, 0x8e4ca559e73add88uL)
    }
}

object SecondaryAuthenticationFactorAuthenticationStatus {
    const val Failed: Int = 0
    const val Started: Int = 1
    const val UnknownDevice: Int = 2
    const val DisabledByPolicy: Int = 3
    const val InvalidAuthenticationStage: Int = 4
}

object SecondaryAuthenticationFactorDeviceCapabilities {
    const val None: Int = 0
    const val SecureStorage: Int = 1
    const val StoreKeys: Int = 2
    const val ConfirmUserIntentToAuthenticate: Int = 4
    const val SupportSecureUserPresenceCheck: Int = 8
    const val TransmittedDataIsEncrypted: Int = 16
    const val HMacSha256: Int = 32
    const val CloseRangeDataTransmission: Int = 64
}

object SecondaryAuthenticationFactorDeviceFindScope {
    const val User: Int = 0
    const val AllUsers: Int = 1
}

object SecondaryAuthenticationFactorDevicePresence {
    const val Absent: Int = 0
    const val Present: Int = 1
}

object SecondaryAuthenticationFactorDevicePresenceMonitoringMode {
    const val Unsupported: Int = 0
    const val AppManaged: Int = 1
    const val SystemManaged: Int = 2
}

object SecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatus {
    const val Unsupported: Int = 0
    const val Succeeded: Int = 1
    const val DisabledByPolicy: Int = 2
}

object SecondaryAuthenticationFactorFinishAuthenticationStatus {
    const val Failed: Int = 0
    const val Completed: Int = 1
    const val NonceExpired: Int = 2
}

private fun abiISecondaryAuthenticationFactorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorInfo2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecondaryAuthenticationFactorInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceFriendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceModelNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceConfigurationData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val presenceMonitoringMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo2_6(query(this@SecondaryAuthenticationFactorInfo.ptr, guidOf(0x14d981a3u, 0xfc26u, 0x4ff7u, 0xabc348e82a512a0auL)), out.ptr))
        out.value
    }
    suspend fun updateDevicePresenceAsync(presenceState: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryAuthenticationFactorInfo2_7(query(this@SecondaryAuthenticationFactorInfo.ptr, guidOf(0x14d981a3u, 0xfc26u, 0x4ff7u, 0xabc348e82a512a0auL)), presenceState, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val isAuthenticationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryAuthenticationFactorInfo2_8(query(this@SecondaryAuthenticationFactorInfo.ptr, guidOf(0x14d981a3u, 0xfc26u, 0x4ff7u, 0xabc348e82a512a0auL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e2ba861u, 0x8533u, 0x4fceu, 0x839becb72410ac14uL)
    }
}

private fun abiISecondaryAuthenticationFactorRegistration_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryAuthenticationFactorRegistration_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SecondaryAuthenticationFactorRegistrationResult: CValue<GUID> get() = guidOf(0x5da520cu, 0xaba4u, 0x584cu, 0xbc0819c5389a70e2uL)

private fun abiISecondaryAuthenticationFactorRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

val IID_IAsyncOperation_IVectorView_SecondaryAuthenticationFactorInfo: CValue<GUID> get() = guidOf(0x47eb155bu, 0xabe0u, 0x55a5u, 0x9310feb1dd57dca5uL)

private fun abiISecondaryAuthenticationFactorRegistrationStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVectorView_1_6_17041(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17042(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SecondaryAuthenticationFactorInfo(ptr: COpaquePointer) : ComVector<windows.security.authentication.identity.provider.SecondaryAuthenticationFactorInfo?>(ptr) {
    override operator fun get(index: UInt): windows.security.authentication.identity.provider.SecondaryAuthenticationFactorInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17041(ptr, index, out.ptr))
        out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17042(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63c2e57eu, 0x3b00u, 0x5752u, 0x8fa7cb9cbe8fe088uL)
    }
}

private fun abiISecondaryAuthenticationFactorRegistrationStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryAuthenticationFactorRegistrationStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_SecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatus: CValue<GUID> get() = guidOf(0x7f37eceau, 0xe3e8u, 0x53fcu, 0xb0e57aa471970edduL)

private fun abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5), address(a6))

private fun abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun finishRegisteringDeviceAsync(deviceConfigurationData: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = deviceConfigurationData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryAuthenticationFactorRegistration_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun abortRegisteringDeviceAsync(errorLogMessage: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(errorLogMessage)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryAuthenticationFactorRegistration_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f4cbbb4u, 0x8cbau, 0x48b0u, 0x840ddbb22a54c678uL)
        suspend fun requestStartRegisteringDeviceAsync(deviceId: String, capabilities: UInt, deviceFriendlyName: String, deviceModelNumber: String, deviceKey: Inspectable?, mutualAuthenticationKey: Inspectable?): windows.security.authentication.identity.provider.SecondaryAuthenticationFactorRegistrationResult? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val h2 = hstringOf(deviceFriendlyName)
                val h3 = hstringOf(deviceModelNumber)
                val q4 = deviceKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q5 = mutualAuthenticationKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorRegistrationStatics_6(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x1adf0f65u, 0xe3b7u, 0x4155u, 0x997fb756ef65bebauL)), h0, capabilities, h2, h3, q4, q5, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa04902e8u, 0xf830u, 0x50eau, 0x89ea96e2a6fb9453uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorRegistrationResult(it) }
                }
            }
        }
    
        suspend fun findAllRegisteredDeviceInfoAsync(queryType: Int): windows.security.authentication.identity.provider.IVectorView_SecondaryAuthenticationFactorInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorRegistrationStatics_7(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x1adf0f65u, 0xe3b7u, 0x4155u, 0x997fb756ef65bebauL)), queryType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6752d25u, 0xd43eu, 0x5d2eu, 0xa3054e1576846feeuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.identity.provider.IVectorView_SecondaryAuthenticationFactorInfo(it) }
                }
            }
        }
    
        suspend fun unregisterDeviceAsync(deviceId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorRegistrationStatics_8(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x1adf0f65u, 0xe3b7u, 0x4155u, 0x997fb756ef65bebauL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun updateDeviceConfigurationDataAsync(deviceId: String, deviceConfigurationData: Inspectable?): Unit {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val q1 = deviceConfigurationData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorRegistrationStatics_9(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x1adf0f65u, 0xe3b7u, 0x4155u, 0x997fb756ef65bebauL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun registerDevicePresenceMonitoringAsync(deviceId: String, deviceInstancePath: String, monitoringMode: Int): Int {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val h1 = hstringOf(deviceInstancePath)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_6(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x90499a19u, 0x7ef2u, 0x4523u, 0x951ca417a24acf93uL)), h0, h1, monitoringMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2294a212u, 0x9061u, 0x5e99u, 0xa226a44ac8f8f4dduL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun registerDevicePresenceMonitoringAsync(deviceId: String, deviceInstancePath: String, monitoringMode: Int, deviceFriendlyName: String, deviceModelNumber: String, deviceConfigurationData: Inspectable?): Int {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val h1 = hstringOf(deviceInstancePath)
                val h3 = hstringOf(deviceFriendlyName)
                val h4 = hstringOf(deviceModelNumber)
                val q5 = deviceConfigurationData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_7(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x90499a19u, 0x7ef2u, 0x4523u, 0x951ca417a24acf93uL)), h0, h1, monitoringMode, h3, h4, q5, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2294a212u, 0x9061u, 0x5e99u, 0xa226a44ac8f8f4dduL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun unregisterDevicePresenceMonitoringAsync(deviceId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_8(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x90499a19u, 0x7ef2u, 0x4523u, 0x951ca417a24acf93uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun isDevicePresenceMonitoringSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISecondaryAuthenticationFactorDevicePresenceMonitoringRegistrationStatics_9(factory("Windows.Security.Authentication.Identity.Provider.SecondaryAuthenticationFactorRegistration", guidOf(0x90499a19u, 0x7ef2u, 0x4523u, 0x951ca417a24acf93uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiISecondaryAuthenticationFactorRegistrationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryAuthenticationFactorRegistrationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryAuthenticationFactorRegistrationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryAuthenticationFactorRegistrationResult_6(ptr, out.ptr))
        out.value
    }
    val registration: windows.security.authentication.identity.provider.SecondaryAuthenticationFactorRegistration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryAuthenticationFactorRegistrationResult_7(ptr, out.ptr))
        out.value?.let { windows.security.authentication.identity.provider.SecondaryAuthenticationFactorRegistration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4fe35f0u, 0xade3u, 0x4981u, 0xaf6bec195921682auL)
    }
}

object SecondaryAuthenticationFactorRegistrationStatus {
    const val Failed: Int = 0
    const val Started: Int = 1
    const val CanceledByUser: Int = 2
    const val PinSetupRequired: Int = 3
    const val DisabledByPolicy: Int = 4
}

