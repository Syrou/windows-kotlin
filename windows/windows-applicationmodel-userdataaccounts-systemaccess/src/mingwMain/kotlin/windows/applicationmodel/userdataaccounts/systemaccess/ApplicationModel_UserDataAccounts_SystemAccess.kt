@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.userdataaccounts.systemaccess

import kotlinx.cinterop.*
import windows.runtime.*

object DeviceAccountAuthenticationType {
    const val Basic: Int = 0
    const val OAuth: Int = 1
    const val SingleSignOn: Int = 2
}

private fun abiIDeviceAccountConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_35(self: COpaquePointer?, a0: UByte): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_31(self: COpaquePointer?, a0: UByte): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDeviceAccountConfiguration2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_41(self: COpaquePointer?, a0: UByte): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_45(self: COpaquePointer?, a0: UByte): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_47(self: COpaquePointer?, a0: UByte): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_49(self: COpaquePointer?, a0: UByte): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_53(self: COpaquePointer?, a0: UByte): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_55(self: COpaquePointer?, a0: UByte): Int = method(self, 55).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_57(self: COpaquePointer?, a0: UByte): Int = method(self, 57).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDeviceAccountConfiguration2_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccountConfiguration2_61(self: COpaquePointer?, a0: UByte): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class DeviceAccountConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserDataAccounts.SystemAccess.DeviceAccountConfiguration"))
    var accountName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_7(ptr, h0))
        }
    var deviceAccountTypeId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_9(ptr, h0))
        }
    var serverType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_11(ptr, value))
        }
    var emailAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_13(ptr, h0))
        }
    var domain: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_15(ptr, h0))
        }
    var emailSyncEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var contactsSyncEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var calendarSyncEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var incomingServerAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_22(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_23(ptr, h0))
        }
    var incomingServerPort: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_25(ptr, value))
        }
    var incomingServerRequiresSsl: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var incomingServerUsername: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_28(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_29(ptr, h0))
        }
    var outgoingServerAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_30(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_31(ptr, h0))
        }
    var outgoingServerPort: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration_32(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_33(ptr, value))
        }
    var outgoingServerRequiresSsl: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration_34(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration_35(ptr, (if (value) 1 else 0).toUByte()))
        }
    var outgoingServerUsername: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration_36(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration_37(ptr, h0))
        }
    var incomingServerCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_6(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_7(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value?.ptr))
        }
    var outgoingServerCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_8(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_9(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value?.ptr))
        }
    var oAuthRefreshToken: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_10(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration2_11(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), h0))
        }
    var isExternallyManaged: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_12(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_13(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var accountIconId: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_14(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_15(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    var authenticationType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_16(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_17(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    val isSsoAuthenticationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_18(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
    var ssoAccountId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_19(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration2_20(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), h0))
        }
    var alwaysDownloadFullMessage: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_21(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_22(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    val doesPolicyAllowMailSync: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_23(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
    var syncScheduleKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_24(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_25(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    var mailAgeFilter: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_26(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_27(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    var isClientAuthenticationCertificateRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_28(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_29(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var autoSelectAuthenticationCertificate: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_30(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_31(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var authenticationCertificateId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_32(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration2_33(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), h0))
        }
    var cardDavSyncScheduleKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_34(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_35(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    var calDavSyncScheduleKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccountConfiguration2_36(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_37(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value))
        }
    var cardDavServerUrl: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_38(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_39(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value?.ptr))
        }
    var cardDavRequiresSsl: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_40(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_41(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var calDavServerUrl: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_42(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_43(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), value?.ptr))
        }
    var calDavRequiresSsl: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_44(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_45(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var wasModifiedByUser: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_46(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_47(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var wasIncomingServerCertificateHashConfirmed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_48(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_49(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var incomingServerCertificateHash: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_50(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration2_51(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), h0))
        }
    var isOutgoingServerAuthenticationRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_52(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_53(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var isOutgoingServerAuthenticationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_54(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_55(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var wasOutgoingServerCertificateHashConfirmed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_56(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_57(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }
    var outgoingServerCertificateHash: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccountConfiguration2_58(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDeviceAccountConfiguration2_59(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), h0))
        }
    var isSyncScheduleManagedBySystem: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccountConfiguration2_60(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceAccountConfiguration2_61(query(this@DeviceAccountConfiguration.ptr, guidOf(0xf2b2e5a6u, 0x728du, 0x4a4au, 0x89452bf8580136deuL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad0123a3u, 0xfbdcu, 0x4d1bu, 0xbe435a27ea4a1b63uL)
    }
}

object DeviceAccountIconId {
    const val Exchange: Int = 0
    const val Msa: Int = 1
    const val Outlook: Int = 2
    const val Generic: Int = 3
}

object DeviceAccountMailAgeFilter {
    const val All: Int = 0
    const val Last1Day: Int = 1
    const val Last3Days: Int = 2
    const val Last7Days: Int = 3
    const val Last14Days: Int = 4
    const val Last30Days: Int = 5
    const val Last90Days: Int = 6
}

object DeviceAccountServerType {
    const val Exchange: Int = 0
    const val Pop: Int = 1
    const val Imap: Int = 2
}

object DeviceAccountSyncScheduleKind {
    const val Manual: Int = 0
    const val Every15Minutes: Int = 1
    const val Every30Minutes: Int = 2
    const val Every60Minutes: Int = 3
    const val Every2Hours: Int = 4
    const val Daily: Int = 5
    const val AsItemsArrive: Int = 6
}

val IID_IIterable_DeviceAccountConfiguration: CValue<GUID> get() = guidOf(0xa9c3ea6eu, 0x9dd9u, 0x52feu, 0x9d27f9e4dedd4d3fuL)

val IID_IIterator_DeviceAccountConfiguration: CValue<GUID> get() = guidOf(0x51705a87u, 0x8dcbu, 0x5971u, 0x8d6bca8ae6a955aduL)

private fun abiIIterator_1_6_4239(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_4240(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_4241(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_DeviceAccountConfiguration(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration?>(ptr) {
    override val current: windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4239(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4240(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4241(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51705a87u, 0x8dcbu, 0x5971u, 0x8d6bca8ae6a955aduL)
    }
}

private fun abiIIterable_1_6_4242(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_DeviceAccountConfiguration(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration?>(ptr) {
    override fun first(): windows.applicationmodel.userdataaccounts.systemaccess.IIterator_DeviceAccountConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4242(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.systemaccess.IIterator_DeviceAccountConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9c3ea6eu, 0x9dd9u, 0x52feu, 0x9d27f9e4dedd4d3fuL)
    }
}

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiIUserDataAccountSystemAccessManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_4244(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4245(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4244(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4245(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIUserDataAccountSystemAccessManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIUserDataAccountSystemAccessManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDataAccountSystemAccessManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DeviceAccountConfiguration: CValue<GUID> get() = guidOf(0x469859f3u, 0x6b7bu, 0x5399u, 0x8a8cfe615b95ae07uL)

private fun abiIUserDataAccountSystemAccessManagerStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDataAccountSystemAccessManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun addAndShowDeviceAccountsAsync(accounts: Inspectable?): windows.applicationmodel.userdataaccounts.systemaccess.IVectorView_String? {
            val operation = memScoped {
                val q0 = accounts?.let { query(it.ptr, guidOf(0xa9c3ea6eu, 0x9dd9u, 0x52feu, 0x9d27f9e4dedd4d3fuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountSystemAccessManagerStatics_6(factory("Windows.ApplicationModel.UserDataAccounts.SystemAccess.UserDataAccountSystemAccessManager", guidOf(0x9d6b11b9u, 0xcbe5u, 0x45f5u, 0x822bc267b81dbdb6uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.userdataaccounts.systemaccess.IVectorView_String(it) }
                }
            }
        }
    
        suspend fun suppressLocalAccountWithAccountAsync(userDataAccountId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(userDataAccountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountSystemAccessManagerStatics2_6(factory("Windows.ApplicationModel.UserDataAccounts.SystemAccess.UserDataAccountSystemAccessManager", guidOf(0x943f854du, 0x4b4eu, 0x439fu, 0x83d3979b27c05ac7uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun createDeviceAccountAsync(account: windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration?): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountSystemAccessManagerStatics2_7(factory("Windows.ApplicationModel.UserDataAccounts.SystemAccess.UserDataAccountSystemAccessManager", guidOf(0x943f854du, 0x4b4eu, 0x439fu, 0x83d3979b27c05ac7uL)), account?.ptr, out.ptr))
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
    
        suspend fun deleteDeviceAccountAsync(accountId: String): Unit {
            val operation = memScoped {
                val h0 = hstringOf(accountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountSystemAccessManagerStatics2_8(factory("Windows.ApplicationModel.UserDataAccounts.SystemAccess.UserDataAccountSystemAccessManager", guidOf(0x943f854du, 0x4b4eu, 0x439fu, 0x83d3979b27c05ac7uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun getDeviceAccountConfigurationAsync(accountId: String): windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration? {
            val operation = memScoped {
                val h0 = hstringOf(accountId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserDataAccountSystemAccessManagerStatics2_9(factory("Windows.ApplicationModel.UserDataAccounts.SystemAccess.UserDataAccountSystemAccessManager", guidOf(0x943f854du, 0x4b4eu, 0x439fu, 0x83d3979b27c05ac7uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcbee2c48u, 0xe3edu, 0x5ebdu, 0xa4ae56583388a49auL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.userdataaccounts.systemaccess.DeviceAccountConfiguration(it) }
                }
            }
        }
    
    }
}

