@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.exchangeactivesyncprovisioning

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEasClientDeviceInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientDeviceInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasClientDeviceInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.ExchangeActiveSyncProvisioning.EasClientDeviceInformation"))
    val operatingSystem: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val friendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemManufacturer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemProductName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemSku: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val systemHardwareVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation2_6(query(this@EasClientDeviceInformation.ptr, guidOf(0xffb35923u, 0xbb26u, 0x4d6au, 0x81bc165aee0ad754uL)), out.ptr))
        takeHstring(out.value)
    }
    val systemFirmwareVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientDeviceInformation2_7(query(this@EasClientDeviceInformation.ptr, guidOf(0xffb35923u, 0xbb26u, 0x4d6au, 0x81bc165aee0ad754uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54dfd981u, 0x1968u, 0x4ca3u, 0xb958e595d16505ebuL)
    }
}

private fun abiIEasClientSecurityPolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEasClientSecurityPolicy_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEasClientSecurityPolicy_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasClientSecurityPolicy_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEasClientSecurityPolicy_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_EasComplianceResults: CValue<GUID> get() = guidOf(0xfc3a733au, 0x7dedu, 0x5e92u, 0xa569b43389ee8827uL)

private fun abiIEasClientSecurityPolicy_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasClientSecurityPolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.ExchangeActiveSyncProvisioning.EasClientSecurityPolicy"))
    var requireEncryption: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasClientSecurityPolicy_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var minPasswordLength: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasClientSecurityPolicy_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_9(ptr, value))
        }
    var disallowConvenienceLogon: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasClientSecurityPolicy_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var minPasswordComplexCharacters: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasClientSecurityPolicy_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_13(ptr, value))
        }
    var passwordExpiration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEasClientSecurityPolicy_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEasClientSecurityPolicy_15(ptr, byValue(s0, 8L)))
        }
    var passwordHistory: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEasClientSecurityPolicy_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_17(ptr, value))
        }
    var maxPasswordFailedAttempts: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasClientSecurityPolicy_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEasClientSecurityPolicy_19(ptr, value))
        }
    var maxInactivityTimeLock: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEasClientSecurityPolicy_20(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEasClientSecurityPolicy_21(ptr, byValue(s0, 8L)))
        }
    fun checkCompliance(): windows.security.exchangeactivesyncprovisioning.EasComplianceResults? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasClientSecurityPolicy_22(ptr, out.ptr))
        out.value?.let { windows.security.exchangeactivesyncprovisioning.EasComplianceResults(it) }
    }
    suspend fun applyAsync(): windows.security.exchangeactivesyncprovisioning.EasComplianceResults? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEasClientSecurityPolicy_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x24a4131au, 0xed31u, 0x5effu, 0x972e750b956404d0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.exchangeactivesyncprovisioning.EasComplianceResults(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45b72362u, 0xdfbau, 0x4a9bu, 0xaced6fe2adcb6420uL)
    }
}

private fun abiIEasComplianceResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasComplianceResults2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasComplianceResults(ptr: COpaquePointer) : Inspectable(ptr) {
    val compliant: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEasComplianceResults_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val requireEncryptionResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_7(ptr, out.ptr))
        out.value
    }
    val minPasswordLengthResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_8(ptr, out.ptr))
        out.value
    }
    val disallowConvenienceLogonResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_9(ptr, out.ptr))
        out.value
    }
    val minPasswordComplexCharactersResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_10(ptr, out.ptr))
        out.value
    }
    val passwordExpirationResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_11(ptr, out.ptr))
        out.value
    }
    val passwordHistoryResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_12(ptr, out.ptr))
        out.value
    }
    val maxPasswordFailedAttemptsResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_13(ptr, out.ptr))
        out.value
    }
    val maxInactivityTimeLockResult: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults_14(ptr, out.ptr))
        out.value
    }
    val encryptionProviderType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasComplianceResults2_6(query(this@EasComplianceResults.ptr, guidOf(0x2fbe60c9u, 0x1aa8u, 0x47f5u, 0x88bbcb3ef0bffb15uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x463c299cu, 0x7f19u, 0x4c66u, 0xb403cb45dd57a2b3uL)
    }
}

object EasDisallowConvenienceLogonResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
}

object EasEncryptionProviderType {
    const val NotEvaluated: Int = 0
    const val WindowsEncryption: Int = 1
    const val OtherEncryption: Int = 2
}

object EasMaxInactivityTimeLockResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val InvalidParameter: Int = 4
}

object EasMaxPasswordFailedAttemptsResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val InvalidParameter: Int = 4
}

object EasMinPasswordComplexCharactersResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val RequestedPolicyNotEnforceable: Int = 4
    const val InvalidParameter: Int = 5
    const val CurrentUserHasBlankPassword: Int = 6
    const val AdminsHaveBlankPassword: Int = 7
    const val UserCannotChangePassword: Int = 8
    const val AdminsCannotChangePassword: Int = 9
    const val LocalControlledUsersCannotChangePassword: Int = 10
    const val ConnectedAdminsProviderPolicyIsWeak: Int = 11
    const val ConnectedUserProviderPolicyIsWeak: Int = 12
    const val ChangeConnectedAdminsPassword: Int = 13
    const val ChangeConnectedUserPassword: Int = 14
}

object EasMinPasswordLengthResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val RequestedPolicyNotEnforceable: Int = 4
    const val InvalidParameter: Int = 5
    const val CurrentUserHasBlankPassword: Int = 6
    const val AdminsHaveBlankPassword: Int = 7
    const val UserCannotChangePassword: Int = 8
    const val AdminsCannotChangePassword: Int = 9
    const val LocalControlledUsersCannotChangePassword: Int = 10
    const val ConnectedAdminsProviderPolicyIsWeak: Int = 11
    const val ConnectedUserProviderPolicyIsWeak: Int = 12
    const val ChangeConnectedAdminsPassword: Int = 13
    const val ChangeConnectedUserPassword: Int = 14
}

object EasPasswordExpirationResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val RequestedExpirationIncompatible: Int = 4
    const val InvalidParameter: Int = 5
    const val UserCannotChangePassword: Int = 6
    const val AdminsCannotChangePassword: Int = 7
    const val LocalControlledUsersCannotChangePassword: Int = 8
}

object EasPasswordHistoryResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val RequestedPolicyIsStricter: Int = 3
    const val InvalidParameter: Int = 4
}

object EasRequireEncryptionResult {
    const val NotEvaluated: Int = 0
    const val Compliant: Int = 1
    const val CanBeCompliant: Int = 2
    const val NotProvisionedOnAllVolumes: Int = 3
    const val DeFixedDataNotSupported: Int = 4
    const val FixedDataNotSupported: Int = 4
    const val DeHardwareNotCompliant: Int = 5
    const val HardwareNotCompliant: Int = 5
    const val DeWinReNotConfigured: Int = 6
    const val LockNotConfigured: Int = 6
    const val DeProtectionSuspended: Int = 7
    const val ProtectionSuspended: Int = 7
    const val DeOsVolumeNotProtected: Int = 8
    const val OsVolumeNotProtected: Int = 8
    const val DeProtectionNotYetEnabled: Int = 9
    const val ProtectionNotYetEnabled: Int = 9
    const val NoFeatureLicense: Int = 10
    const val OsNotProtected: Int = 11
    const val UnexpectedFailure: Int = 12
}

