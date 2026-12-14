@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.background

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVector_ActivityType: CValue<GUID> get() = guidOf(0xe3e660d6u, 0xd041u, 0x5ecdu, 0xb18bfa254e4a860fuL)

private fun abiIVector_1_6_1024(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_1025(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ActivityType: CValue<GUID> get() = guidOf(0xfc7a0488u, 0x2803u, 0x505cu, 0x9e629200afe416c6uL)

private fun abiIVectorView_1_6_1026(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_1027(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ActivityType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_1026(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1027(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc7a0488u, 0x2803u, 0x505cu, 0x9e629200afe416c6uL)
    }
}

private fun abiIVector_1_8_1028(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_1029(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_1030(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_1031(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_1032(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_1033(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_1034(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_ActivityType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_1024(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1025(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.background.IVectorView_ActivityType? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1028(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IVectorView_ActivityType(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_1029(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_1030(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1031(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_1032(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1033(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1034(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3e660d6u, 0xd041u, 0x5ecdu, 0xb18bfa254e4a860fuL)
    }
}

private fun abiIActivitySensorTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorTrigger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorTriggerFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ActivitySensorTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(reportIntervalInMilliseconds: UInt) : this(newActivitySensorTrigger0(reportIntervalInMilliseconds))
    val subscribedActivities: windows.applicationmodel.background.IVector_ActivityType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensorTrigger_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IVector_ActivityType(it) }
    }
    val reportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivitySensorTrigger_7(ptr, out.ptr))
        out.value
    }
    val supportedActivities: windows.applicationmodel.background.IVectorView_ActivityType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensorTrigger_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IVectorView_ActivityType(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivitySensorTrigger_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0dd4342u, 0xe37bu, 0x4823u, 0xa5fe6b31dfefdeb0uL)
    }
}

private fun newActivitySensorTrigger0(reportIntervalInMilliseconds: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIActivitySensorTriggerFactory_6(factory("Windows.ApplicationModel.Background.ActivitySensorTrigger", guidOf(0xa72691c3u, 0x3837u, 0x44f7u, 0x831b0132cc872bc3uL)), reportIntervalInMilliseconds, out.ptr))
    out.value!!
}

object AlarmAccessStatus {
    const val Unspecified: Int = 0
    const val AllowedWithWakeupCapability: Int = 1
    const val AllowedWithoutWakeupCapability: Int = 2
    const val Denied: Int = 3
}

val IID_IAsyncOperation_AlarmAccessStatus: CValue<GUID> get() = guidOf(0xa55a747du, 0x59f6u, 0x5cb6u, 0xb439c8aad670905cuL)

private fun abiIAlarmApplicationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlarmApplicationManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AlarmApplicationManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAlarmApplicationManagerStatics_6(factory("Windows.ApplicationModel.Background.AlarmApplicationManager", guidOf(0xca03fa3bu, 0xcce6u, 0x4de2u, 0xb09b9628bd33bbbeuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x84108017u, 0xa8e7u, 0x5449u, 0xb713df48503a953euL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun getAccessStatus(): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAlarmApplicationManagerStatics_7(factory("Windows.ApplicationModel.Background.AlarmApplicationManager", guidOf(0xca03fa3bu, 0xcce6u, 0x4de2u, 0xb09b9628bd33bbbeuL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIAppBroadcastTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppBroadcastTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(providerKey: String) : this(newAppBroadcastTrigger0(providerKey))
    var providerInfo: windows.applicationmodel.background.AppBroadcastTriggerProviderInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastTrigger_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.AppBroadcastTriggerProviderInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastTrigger_6(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74d4f496u, 0x8d37u, 0x44ecu, 0x94812a0b9854eb48uL)
    }
}

private fun newAppBroadcastTrigger0(providerKey: String): COpaquePointer = memScoped {
    val h0 = hstringOf(providerKey)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAppBroadcastTriggerFactory_6(factory("Windows.ApplicationModel.Background.AppBroadcastTrigger", guidOf(0x280b9f44u, 0x22f4u, 0x4618u, 0xa02ee7e411eb7238uL)), h0, out.ptr))
    out.value!!
}

private fun abiIAppBroadcastTriggerProviderInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastTriggerProviderInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastTriggerProviderInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastTriggerProviderInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastTriggerProviderInfo_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppBroadcastTriggerProviderInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayNameResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastTriggerProviderInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastTriggerProviderInfo_6(ptr, h0))
        }
    var logoResource: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastTriggerProviderInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastTriggerProviderInfo_8(ptr, h0))
        }
    var videoKeyFrameInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastTriggerProviderInfo_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAppBroadcastTriggerProviderInfo_10(ptr, byValue(s0, 8L)))
        }
    var maxVideoBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastTriggerProviderInfo_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastTriggerProviderInfo_12(ptr, value))
        }
    var maxVideoWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastTriggerProviderInfo_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastTriggerProviderInfo_14(ptr, value))
        }
    var maxVideoHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastTriggerProviderInfo_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastTriggerProviderInfo_16(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf219352du, 0x9de8u, 0x4420u, 0x9ce25eff8f17376buL)
    }
}

val IID_IAsyncOperation_ApplicationTriggerResult: CValue<GUID> get() = guidOf(0x47cbd985u, 0xf08u, 0x5a3du, 0x92cfb27960506ed6uL)

private fun abiIApplicationTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationTrigger_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ApplicationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.ApplicationTrigger"))
    suspend fun requestAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationTrigger_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0065ef6u, 0xee9du, 0x55f8u, 0xac2b53a91ff96d2euL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestAsync(arguments: windows.foundation.collections.ValueSet?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationTrigger_7(ptr, arguments?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0065ef6u, 0xee9du, 0x55f8u, 0xac2b53a91ff96d2euL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb468630u, 0x9574u, 0x492cu, 0x9e931a3ae6335fe9uL)
    }
}

private fun abiIApplicationTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIApplicationTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dc6ab2u, 0x2219u, 0x4a9eu, 0x9c5e41d047f76e82uL)
    }
}

object ApplicationTriggerResult {
    const val Allowed: Int = 0
    const val CurrentlyRunning: Int = 1
    const val DisabledByPolicy: Int = 2
    const val UnknownError: Int = 3
}

class AppointmentStoreNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.AppointmentStoreNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64d4040cu, 0xc201u, 0x42adu, 0xaa2ae21ba3425b6duL)
    }
}

object BackgroundAccessRequestKind {
    const val AlwaysAllowed: Int = 0
    const val AllowedSubjectToSystemPolicy: Int = 1
}

object BackgroundAccessStatus {
    const val Unspecified: Int = 0
    const val AllowedWithAlwaysOnRealTimeConnectivity: Int = 1
    const val AllowedMayUseActiveRealTimeConnectivity: Int = 2
    const val Denied: Int = 3
    const val AlwaysAllowed: Int = 4
    const val AllowedSubjectToSystemPolicy: Int = 5
    const val DeniedBySystemPolicy: Int = 6
    const val DeniedByUser: Int = 7
}

val IID_IAsyncOperation_BackgroundAccessStatus: CValue<GUID> get() = guidOf(0x7b44e581u, 0xcfa9u, 0x5763u, 0xbed76a65739f0dbfuL)

private fun abiIBackgroundExecutionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundExecutionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundExecutionManagerStatics_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundExecutionManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundExecutionManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundExecutionManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIBackgroundExecutionManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIBackgroundExecutionManagerStatics3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIBackgroundExecutionManagerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundExecutionManagerStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BackgroundExecutionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundExecutionManagerStatics_6(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26dd26e3u, 0x3f47u, 0x5709u, 0xb2f2d6d0ad3288f0uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessAsync(applicationId: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(applicationId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundExecutionManagerStatics_7(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26dd26e3u, 0x3f47u, 0x5709u, 0xb2f2d6d0ad3288f0uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun removeAccess(): Unit = memScoped {
            checkHresult(abiIBackgroundExecutionManagerStatics_8(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL))))
            Unit
        }
    
        fun removeAccess(applicationId: String): Unit = memScoped {
            val h0 = hstringOf(applicationId)
            checkHresult(abiIBackgroundExecutionManagerStatics_9(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL)), h0))
            Unit
        }
    
        fun getAccessStatus(): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundExecutionManagerStatics_10(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL)), out.ptr))
            out.value
        }
    
        fun getAccessStatus(applicationId: String): Int = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundExecutionManagerStatics_11(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0xe826ea58u, 0x66a9u, 0x4d41u, 0x83d4b4c18c87b846uL)), h0, out.ptr))
            out.value
        }
    
        suspend fun requestAccessKindAsync(requestedAccess: Int, reason: String): Boolean {
            val operation = memScoped {
                val h1 = hstringOf(reason)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundExecutionManagerStatics2_6(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0x469b24efu, 0x9bbbu, 0x4e18u, 0x999afd6512931be9uL)), requestedAccess, h1, out.ptr))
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
    
        suspend fun requestAccessKindForModernStandbyAsync(requestedAccess: Int, reason: String): Boolean {
            val operation = memScoped {
                val h1 = hstringOf(reason)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundExecutionManagerStatics3_6(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0x98a5d3f6u, 0x5a25u, 0x5b6cu, 0x9192d77a43dfedc4uL)), requestedAccess, h1, out.ptr))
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
    
        fun getAccessStatusForModernStandby(): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundExecutionManagerStatics3_7(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0x98a5d3f6u, 0x5a25u, 0x5b6cu, 0x9192d77a43dfedc4uL)), out.ptr))
            out.value
        }
    
        fun getAccessStatusForModernStandby(applicationId: String): Int = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundExecutionManagerStatics3_8(factory("Windows.ApplicationModel.Background.BackgroundExecutionManager", guidOf(0x98a5d3f6u, 0x5a25u, 0x5b6cu, 0x9192d77a43dfedc4uL)), h0, out.ptr))
            out.value
        }
    
    }
}

private fun abiIBackgroundTaskBuilder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskBuilder3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder3_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskBuilder4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder6_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskBuilder6_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskBuilder6_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundTaskBuilderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundTaskBuilder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.BackgroundTaskBuilder"))
    var taskEntryPoint: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskBuilder_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTaskBuilder_6(ptr, h0))
        }
    fun setTrigger(trigger: Inspectable?): Unit = memScoped {
        val q0 = trigger?.let { query(it.ptr, guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)) }
        checkHresult(abiIBackgroundTaskBuilder_8(ptr, q0))
        Unit
    }
    fun addCondition(condition: Inspectable?): Unit = memScoped {
        val q0 = condition?.let { query(it.ptr, guidOf(0xae48a1eeu, 0x8951u, 0x400au, 0x83029c9c9a2a3a3buL)) }
        checkHresult(abiIBackgroundTaskBuilder_9(ptr, q0))
        Unit
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskBuilder_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTaskBuilder_10(ptr, h0))
        }
    fun register(): windows.applicationmodel.background.BackgroundTaskRegistration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskBuilder_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
    }
    var cancelOnConditionLoss: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTaskBuilder2_7(query(this@BackgroundTaskBuilder.ptr, guidOf(0x6ae7cfb1u, 0x104fu, 0x406du, 0x8db6844a570f42bbuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskBuilder2_6(query(this@BackgroundTaskBuilder.ptr, guidOf(0x6ae7cfb1u, 0x104fu, 0x406du, 0x8db6844a570f42bbuL)), (if (value) 1 else 0).toUByte()))
        }
    var isNetworkRequested: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTaskBuilder3_7(query(this@BackgroundTaskBuilder.ptr, guidOf(0x28c74f4au, 0x8ba9u, 0x4c09u, 0xa24f19683e2c924cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskBuilder3_6(query(this@BackgroundTaskBuilder.ptr, guidOf(0x28c74f4au, 0x8ba9u, 0x4c09u, 0xa24f19683e2c924cuL)), (if (value) 1 else 0).toUByte()))
        }
    var taskGroup: windows.applicationmodel.background.BackgroundTaskRegistrationGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskBuilder4_6(query(this@BackgroundTaskBuilder.ptr, guidOf(0x4755e522u, 0xcba2u, 0x4e35u, 0xbd16a6da7f1c19aauL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskBuilder4_7(query(this@BackgroundTaskBuilder.ptr, guidOf(0x4755e522u, 0xcba2u, 0x4e35u, 0xbd16a6da7f1c19aauL)), value?.ptr))
        }
    var allowRunningTaskInStandby: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTaskBuilder6_6(query(this@BackgroundTaskBuilder.ptr, guidOf(0x80b47b17u, 0xec8bu, 0x5653u, 0x850b7508a01f52e7uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskBuilder6_7(query(this@BackgroundTaskBuilder.ptr, guidOf(0x80b47b17u, 0xec8bu, 0x5653u, 0x850b7508a01f52e7uL)), (if (value) 1 else 0).toUByte()))
        }
    fun validate(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTaskBuilder6_8(query(this@BackgroundTaskBuilder.ptr, guidOf(0x80b47b17u, 0xec8bu, 0x5653u, 0x850b7508a01f52e7uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun register(taskName: String): windows.applicationmodel.background.BackgroundTaskRegistration? = memScoped {
        val h0 = hstringOf(taskName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskBuilder6_9(query(this@BackgroundTaskBuilder.ptr, guidOf(0x80b47b17u, 0xec8bu, 0x5653u, 0x850b7508a01f52e7uL)), h0, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x351550eu, 0x3e64u, 0x4572u, 0xa93a84075a37c917uL)
        val isRunningTaskInStandbySupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBackgroundTaskBuilderStatics_6(factory("Windows.ApplicationModel.Background.BackgroundTaskBuilder", guidOf(0xd1eb5046u, 0x6f2u, 0x55b4u, 0x9bb7a6457ebf3300uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object BackgroundTaskCancellationReason {
    const val Abort: Int = 0
    const val Terminating: Int = 1
    const val LoggingOff: Int = 2
    const val ServicingUpdate: Int = 3
    const val IdleTask: Int = 4
    const val Uninstall: Int = 5
    const val ConditionLoss: Int = 6
    const val SystemPolicy: Int = 7
    const val QuietHoursEntered: Int = 8
    const val ExecutionTimeExceeded: Int = 9
    const val ResourceRevocation: Int = 10
    const val EnergySaver: Int = 11
}

private fun abiIBackgroundTaskCompletedEventArgs_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BackgroundTaskCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun checkResult(): Unit = memScoped {
        checkHresult(abiIBackgroundTaskCompletedEventArgs_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x565d25cfu, 0xf209u, 0x48f4u, 0x99672b184f7bfbf0uL)
    }
}

private fun abiIBackgroundTaskDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BackgroundTaskDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIBackgroundTaskDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93cc156du, 0xaf27u, 0x4dd3u, 0x846e24ee40cadd25uL)
    }
}

private fun abiIBackgroundTaskProgressEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundTaskProgressEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val progress: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskProgressEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb1468acu, 0x8332u, 0x4d0au, 0x953203eae684da31uL)
    }
}

private fun abiIBackgroundTaskRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistration_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskRegistration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistration3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistration4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistration4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_BackgroundTaskRegistrationGroup: CValue<GUID> get() = guidOf(0xf6a9dc12u, 0x1f7u, 0x54f0u, 0xa257c404815b9c1cuL)

private fun abiIMapView_2_6_1097(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_1098(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_1099(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_BackgroundTaskRegistrationGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.background.BackgroundTaskRegistrationGroup? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_1097(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1098(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_1099(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6a9dc12u, 0x1f7u, 0x54f0u, 0xa257c404815b9c1cuL)
    }
}

private fun abiIBackgroundTaskRegistrationStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistrationStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_Guid_IBackgroundTaskRegistration: CValue<GUID> get() = guidOf(0x78c880f6u, 0xa7dcu, 0x5172u, 0x89da7749fc82aa82uL)

class IMapView_Guid_IBackgroundTaskRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1098(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78c880f6u, 0xa7dcu, 0x5172u, 0x89da7749fc82aa82uL)
    }
}

private fun abiIBackgroundTaskRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundTaskRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onProgress(handler: (windows.applicationmodel.background.BackgroundTaskRegistration?, windows.applicationmodel.background.BackgroundTaskProgressEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x46e0683cu, 0x8a88u, 0x4c99u, 0x804c76897f6277a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
            val p1 = lent(a1) { windows.applicationmodel.background.BackgroundTaskProgressEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleted(handler: (windows.applicationmodel.background.BackgroundTaskRegistration?, windows.applicationmodel.background.BackgroundTaskCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x5b38e929u, 0xa086u, 0x46a7u, 0xa678439135822bcfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
            val p1 = lent(a1) { windows.applicationmodel.background.BackgroundTaskCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun unregister(cancelTask: Boolean): Unit = memScoped {
        checkHresult(abiIBackgroundTaskRegistration_12(ptr, (if (cancelTask) 1 else 0).toUByte()))
        Unit
    }
    val trigger: windows.applicationmodel.background.IBackgroundTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration2_6(query(this@BackgroundTaskRegistration.ptr, guidOf(0x6138c703u, 0xbb86u, 0x4112u, 0xafc37f939b166e3buL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTrigger(it) }
    }
    val taskGroup: windows.applicationmodel.background.BackgroundTaskRegistrationGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration3_6(query(this@BackgroundTaskRegistration.ptr, guidOf(0xfe338195u, 0x9423u, 0x4d8bu, 0x830db1dd2c7badd5uL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
    }
    val taskLastThrottledInStandbyTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBackgroundTaskRegistration4_6(query(this@BackgroundTaskRegistration.ptr, guidOf(0x169c09c9u, 0xb0deu, 0x5576u, 0xa05ba02067989879uL)), out))
        windows.foundation.DateTime.read(out)
    }
    val appEnergyUsePredictionContribution: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBackgroundTaskRegistration4_7(query(this@BackgroundTaskRegistration.ptr, guidOf(0x169c09c9u, 0xb0deu, 0x5576u, 0xa05ba02067989879uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10654cc2u, 0xa26eu, 0x43bfu, 0x8c121fb40dbfbfa0uL)
        val allTaskGroups: windows.applicationmodel.background.IMapView_String_BackgroundTaskRegistrationGroup? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundTaskRegistrationStatics2_6(factory("Windows.ApplicationModel.Background.BackgroundTaskRegistration", guidOf(0x174b671eu, 0xb20du, 0x4fa9u, 0xad9ae93ad6c71e01uL)), out.ptr))
            out.value?.let { windows.applicationmodel.background.IMapView_String_BackgroundTaskRegistrationGroup(it) }
        }
    
        fun getTaskGroup(groupId: String): windows.applicationmodel.background.BackgroundTaskRegistrationGroup? = memScoped {
            val h0 = hstringOf(groupId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundTaskRegistrationStatics2_7(factory("Windows.ApplicationModel.Background.BackgroundTaskRegistration", guidOf(0x174b671eu, 0xb20du, 0x4fa9u, 0xad9ae93ad6c71e01uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
        }
    
        val allTasks: windows.applicationmodel.background.IMapView_Guid_IBackgroundTaskRegistration? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundTaskRegistrationStatics_6(factory("Windows.ApplicationModel.Background.BackgroundTaskRegistration", guidOf(0x4c542f69u, 0xb000u, 0x42bau, 0xa0936a563c65e3f8uL)), out.ptr))
            out.value?.let { windows.applicationmodel.background.IMapView_Guid_IBackgroundTaskRegistration(it) }
        }
    
    }
}

private fun abiIBackgroundTaskRegistrationGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistrationGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_BackgroundTaskRegistration: CValue<GUID> get() = guidOf(0x2c08602fu, 0x40b1u, 0x5e97u, 0xae215c04d7fb829cuL)

class IMapView_Guid_BackgroundTaskRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1098(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c08602fu, 0x40b1u, 0x5e97u, 0xae215c04d7fb829cuL)
    }
}

private fun abiIBackgroundTaskRegistrationGroup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskRegistrationGroupFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundTaskRegistrationGroupFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class BackgroundTaskRegistrationGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String) : this(newBackgroundTaskRegistrationGroup0(id))
    constructor(id: String, name: String) : this(newBackgroundTaskRegistrationGroup1(id, name))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistrationGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistrationGroup_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onBackgroundActivated(handler: (windows.applicationmodel.background.BackgroundTaskRegistrationGroup?, windows.applicationmodel.activation.BackgroundActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd4f89768u, 0x688fu, 0x59ecu, 0xbf24c2af6a310fa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
            val p1 = lent(a1) { windows.applicationmodel.activation.BackgroundActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val allTasks: windows.applicationmodel.background.IMapView_Guid_BackgroundTaskRegistration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistrationGroup_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IMapView_Guid_BackgroundTaskRegistration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ab1919au, 0x871bu, 0x4167u, 0x8a76055cd67b5b23uL)
    }
}

private fun newBackgroundTaskRegistrationGroup0(id: String): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundTaskRegistrationGroupFactory_6(factory("Windows.ApplicationModel.Background.BackgroundTaskRegistrationGroup", guidOf(0x83d92b69u, 0x44cfu, 0x4631u, 0x974003c7d8741bc5uL)), h0, out.ptr))
    out.value!!
}

private fun newBackgroundTaskRegistrationGroup1(id: String, name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundTaskRegistrationGroupFactory_7(factory("Windows.ApplicationModel.Background.BackgroundTaskRegistrationGroup", guidOf(0x83d92b69u, 0x44cfu, 0x4631u, 0x974003c7d8741bc5uL)), h0, h1, out.ptr))
    out.value!!
}

object BackgroundTaskThrottleCounter {
    const val All: Int = 0
    const val Cpu: Int = 1
    const val Network: Int = 2
}

private fun abiIBackgroundWorkCostStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundWorkCostStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundWorkCostStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundWorkCostStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundWorkCost(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val appEnergyUseLevel: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundWorkCostStatics2_6(factory("Windows.ApplicationModel.Background.BackgroundWorkCost", guidOf(0xd868c976u, 0x81f6u, 0x57c8u, 0xab2b400b749e21d6uL)), out.ptr))
            out.value
        }
    
        val appEnergyUsePrediction: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundWorkCostStatics2_7(factory("Windows.ApplicationModel.Background.BackgroundWorkCost", guidOf(0xd868c976u, 0x81f6u, 0x57c8u, 0xab2b400b749e21d6uL)), out.ptr))
            out.value
        }
    
        val appLastThrottledInStandbyTimestamp: windows.foundation.DateTime get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIBackgroundWorkCostStatics2_8(factory("Windows.ApplicationModel.Background.BackgroundWorkCost", guidOf(0xd868c976u, 0x81f6u, 0x57c8u, 0xab2b400b749e21d6uL)), out))
            windows.foundation.DateTime.read(out)
        }
    
        val currentBackgroundWorkCost: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundWorkCostStatics_6(factory("Windows.ApplicationModel.Background.BackgroundWorkCost", guidOf(0xc740a662u, 0xc310u, 0x4b82u, 0xb3e33bcfb9e4c77duL)), out.ptr))
            out.value
        }
    
    }
}

object BackgroundWorkCostValue {
    const val Low: Int = 0
    const val Medium: Int = 1
    const val High: Int = 2
}

private fun abiIBluetoothLEAdvertisementPublisherTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int16: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)

private fun abiIReference_1_6_1113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int16(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIReference_1_6_1113(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)
    }
}

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisherTrigger3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBluetoothLEAdvertisementPublisherTrigger3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTrigger3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class BluetoothLEAdvertisementPublisherTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.BluetoothLEAdvertisementPublisherTrigger"))
    val advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement(it) }
    }
    var preferredTransmitPowerLevelInDBm: windows.applicationmodel.background.IReference_Int16?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_6(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.IReference_Int16(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)) }
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_7(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), q0))
        }
    var useExtendedFormat: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_8(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_9(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), (if (value) 1 else 0).toUByte()))
        }
    var isAnonymous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_10(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_11(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), (if (value) 1 else 0).toUByte()))
        }
    var includeTransmitPowerLevel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_12(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger2_13(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0xaa28d064u, 0x38f4u, 0x597du, 0xb5974e55588c6503uL)), (if (value) 1 else 0).toUByte()))
        }
    var primaryPhy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger3_6(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0x64419d03u, 0xd604u, 0x5bdcu, 0xb7d2a7fe25c55460uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger3_7(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0x64419d03u, 0xd604u, 0x5bdcu, 0xb7d2a7fe25c55460uL)), value))
        }
    var secondaryPhy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger3_8(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0x64419d03u, 0xd604u, 0x5bdcu, 0xb7d2a7fe25c55460uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisherTrigger3_9(query(this@BluetoothLEAdvertisementPublisherTrigger.ptr, guidOf(0x64419d03u, 0xd604u, 0x5bdcu, 0xb7d2a7fe25c55460uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab3e2612u, 0x25d3u, 0x48aeu, 0x8724d81877ae6129uL)
    }
}

private fun abiIBluetoothLEAdvertisementWatcherTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTrigger3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementWatcherTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.BluetoothLEAdvertisementWatcherTrigger"))
    val minSamplingInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maxSamplingInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val minOutOfRangeTimeout: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maxOutOfRangeTimeout: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    var signalStrengthFilter: windows.devices.bluetooth.BluetoothSignalStrengthFilter?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_10(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothSignalStrengthFilter(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_11(ptr, value?.ptr))
        }
    var advertisementFilter: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_12(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger_13(ptr, value?.ptr))
        }
    var allowExtendedAdvertisements: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger2_6(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0x39b56799u, 0xeb39u, 0x5ab6u, 0x9932aa9e4549604duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger2_7(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0x39b56799u, 0xeb39u, 0x5ab6u, 0x9932aa9e4549604duL)), (if (value) 1 else 0).toUByte()))
        }
    var useUncoded1MPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_6(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_7(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), (if (value) 1 else 0).toUByte()))
        }
    var useCodedPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_8(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_9(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), (if (value) 1 else 0).toUByte()))
        }
    var scanParameters: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_10(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcherTrigger3_11(query(this@BluetoothLEAdvertisementWatcherTrigger.ptr, guidOf(0xda50011au, 0x8261u, 0x56a0u, 0xac7ba8de1624088buL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1aab1819u, 0xbce1u, 0x48ebu, 0xa82759fb7cee52a6uL)
    }
}

class CachedFileUpdaterTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.CachedFileUpdaterTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe21caeebu, 0x32f2u, 0x4d31u, 0xb553b9e01bde37e0uL)
    }
}

private fun abiICachedFileUpdaterTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICachedFileUpdaterTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CachedFileUpdaterTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val updateTarget: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICachedFileUpdaterTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val updateRequest: windows.storage.provider.FileUpdateRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.storage.provider.FileUpdateRequest(it) }
    }
    val canRequestUserInput: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICachedFileUpdaterTriggerDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71838c13u, 0x1314u, 0x47b4u, 0x9597dc7e248c17ccuL)
    }
}

class ChatMessageNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.ChatMessageNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513b43bfu, 0x1d40u, 0x5c5du, 0x78f5c923fee3739euL)
    }
}

class ChatMessageReceivedNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.ChatMessageReceivedNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ea3760eu, 0xbaf5u, 0x4077u, 0x88e9060cf6f0c6d5uL)
    }
}

class CommunicationBlockingAppSetAsActiveTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.CommunicationBlockingAppSetAsActiveTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb91f28au, 0x16a5u, 0x486du, 0x974c7835a8477be2uL)
    }
}

class ContactStoreNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.ContactStoreNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc833419bu, 0x4705u, 0x4571u, 0x9a1606b997bf9c96uL)
    }
}

private fun abiIContentPrefetchTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentPrefetchTriggerFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class ContentPrefetchTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(waitInterval: windows.foundation.TimeSpan) : this(newContentPrefetchTrigger0(waitInterval))
    constructor() : this(activate("Windows.ApplicationModel.Background.ContentPrefetchTrigger"))
    val waitInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIContentPrefetchTrigger_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x710627eeu, 0x4fau, 0x440bu, 0x80c0173202199e5duL)
    }
}

private fun newContentPrefetchTrigger0(waitInterval: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    waitInterval.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIContentPrefetchTriggerFactory_6(factory("Windows.ApplicationModel.Background.ContentPrefetchTrigger", guidOf(0xc2643edau, 0x8a03u, 0x409eu, 0xb8c488814c28ccb6uL)), byValue(s0, 8L), out.ptr))
    out.value!!
}

class ConversationalAgentTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.ConversationalAgentTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun abiICustomSystemEventTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSystemEventTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSystemEventTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class CustomSystemEventTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(triggerId: String, recurrence: Int) : this(newCustomSystemEventTrigger0(triggerId, recurrence))
    val triggerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSystemEventTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val recurrence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICustomSystemEventTrigger_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3596798u, 0xcf6bu, 0x4ef4u, 0xa0ca29cf4a278c87uL)
    }
}

private fun newCustomSystemEventTrigger0(triggerId: String, recurrence: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(triggerId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICustomSystemEventTriggerFactory_6(factory("Windows.ApplicationModel.Background.CustomSystemEventTrigger", guidOf(0x6bcb16c5u, 0xf2dcu, 0x41b2u, 0x9efdb96bdcd13ceduL)), h0, recurrence, out.ptr))
    out.value!!
}

object CustomSystemEventTriggerRecurrence {
    const val Once: Int = 0
    const val Always: Int = 1
}

private fun abiIDeviceConnectionChangeTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceConnectionChangeTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceConnectionChangeTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceConnectionChangeTrigger_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_DeviceConnectionChangeTrigger: CValue<GUID> get() = guidOf(0x9d01424du, 0x5653u, 0x59f8u, 0xba6bd0c077346d2duL)

private fun abiIDeviceConnectionChangeTriggerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DeviceConnectionChangeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceConnectionChangeTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val canMaintainConnection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceConnectionChangeTrigger_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var maintainConnection: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceConnectionChangeTrigger_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDeviceConnectionChangeTrigger_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90875e64u, 0x3cddu, 0x4efbu, 0xab1c5b3b6a60ce34uL)
        suspend fun fromIdAsync(deviceId: String): windows.applicationmodel.background.DeviceConnectionChangeTrigger? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceConnectionChangeTriggerStatics_6(factory("Windows.ApplicationModel.Background.DeviceConnectionChangeTrigger", guidOf(0xc3ea246au, 0x4efdu, 0x4498u, 0xaa60a4e4e3b17ab9uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3fd5a57eu, 0x47e4u, 0x5921u, 0xb1485cb586166ca8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.background.DeviceConnectionChangeTrigger(it) }
                }
            }
        }
    
    }
}

private fun abiIDeviceManufacturerNotificationTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceManufacturerNotificationTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceManufacturerNotificationTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class DeviceManufacturerNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(triggerQualifier: String, oneShot: Boolean) : this(newDeviceManufacturerNotificationTrigger0(triggerQualifier, oneShot))
    val triggerQualifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceManufacturerNotificationTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val oneShot: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceManufacturerNotificationTrigger_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81278ab5u, 0x41abu, 0x16dau, 0x86c27f7bf0912f5buL)
    }
}

private fun newDeviceManufacturerNotificationTrigger0(triggerQualifier: String, oneShot: Boolean): COpaquePointer = memScoped {
    val h0 = hstringOf(triggerQualifier)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIDeviceManufacturerNotificationTriggerFactory_6(factory("Windows.ApplicationModel.Background.DeviceManufacturerNotificationTrigger", guidOf(0x7955de75u, 0x25bbu, 0x4153u, 0xa1a23029fcabb652uL)), h0, (if (oneShot) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

val IID_IAsyncOperation_DeviceTriggerResult: CValue<GUID> get() = guidOf(0xb5136c46u, 0x2f2eu, 0x511du, 0x9e8e5ef4decb1da7uL)

private fun abiIDeviceServicingTrigger_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDeviceServicingTrigger_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

class DeviceServicingTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.DeviceServicingTrigger"))
    suspend fun requestAsync(deviceId: String, expectedDuration: windows.foundation.TimeSpan): Int {
        val operation = memScoped {
            val h0 = hstringOf(deviceId)
            val s1 = allocArray<LongVar>(1)
            expectedDuration.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceServicingTrigger_6(ptr, h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd5aa9506u, 0x1464u, 0x57d4u, 0x859d7ee9b26cb1f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestAsync(deviceId: String, expectedDuration: windows.foundation.TimeSpan, arguments: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(deviceId)
            val s1 = allocArray<LongVar>(1)
            expectedDuration.write(s1)
            val h2 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceServicingTrigger_7(ptr, h0, byValue(s1, 8L), h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd5aa9506u, 0x1464u, 0x57d4u, 0x859d7ee9b26cb1f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ab217adu, 0x6e34u, 0x49d3u, 0x9e6f17f1b6dfa881uL)
    }
}

object DeviceTriggerResult {
    const val Allowed: Int = 0
    const val DeniedByUser: Int = 1
    const val DeniedBySystem: Int = 2
    const val LowBattery: Int = 3
}

private fun abiIDeviceUseTrigger_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceUseTrigger_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class DeviceUseTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.DeviceUseTrigger"))
    suspend fun requestAsync(deviceId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceUseTrigger_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd5aa9506u, 0x1464u, 0x57d4u, 0x859d7ee9b26cb1f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestAsync(deviceId: String, arguments: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(deviceId)
            val h1 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceUseTrigger_7(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd5aa9506u, 0x1464u, 0x57d4u, 0x859d7ee9b26cb1f9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda68011u, 0x334fu, 0x4d57u, 0xb6ec6dca64b412e4uL)
    }
}

class DeviceWatcherTrigger(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4617fddu, 0x8573u, 0x4260u, 0xbefc5bec89cb693duL)
    }
}

class EmailStoreNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.EmailStoreNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x986d06dau, 0x47ebu, 0x4268u, 0xa4f2f3f77188388auL)
    }
}

object EnergyUseLevel {
    const val Unknown: Int = 0
    const val UnderHalfOfBudget: Int = 1
    const val OverHalfOfBudget: Int = 2
    const val OverBudget: Int = 3
}

private fun abiIGattCharacteristicNotificationTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristicNotificationTrigger2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristicNotificationTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattCharacteristicNotificationTriggerFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class GattCharacteristicNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?) : this(newGattCharacteristicNotificationTrigger0(characteristic))
    constructor(characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?, eventTriggeringMode: Int) : this(newGattCharacteristicNotificationTrigger0(characteristic, eventTriggeringMode))
    val characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicNotificationTrigger_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattCharacteristic(it) }
    }
    val eventTriggeringMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattCharacteristicNotificationTrigger2_6(query(this@GattCharacteristicNotificationTrigger.ptr, guidOf(0x9322a2c4u, 0xae0eu, 0x42f2u, 0xb28cf51372e69245uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe25f8fc8u, 0x696u, 0x474fu, 0xa732f292b0cebc5duL)
    }
}

private fun newGattCharacteristicNotificationTrigger0(characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGattCharacteristicNotificationTriggerFactory_6(factory("Windows.ApplicationModel.Background.GattCharacteristicNotificationTrigger", guidOf(0x57ba1995u, 0xb143u, 0x4575u, 0x9f6bfd59d93ace1auL)), characteristic?.ptr, out.ptr))
    out.value!!
}

private fun newGattCharacteristicNotificationTrigger0(characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?, eventTriggeringMode: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGattCharacteristicNotificationTriggerFactory2_6(factory("Windows.ApplicationModel.Background.GattCharacteristicNotificationTrigger", guidOf(0x5998e91fu, 0x8a53u, 0x4e9fu, 0xa32c23cd33664ceeuL)), characteristic?.ptr, eventTriggeringMode, out.ptr))
    out.value!!
}

private fun abiIGattServiceProviderTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderTrigger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    val triggerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val service: windows.devices.bluetooth.genericattributeprofile.GattLocalService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderTrigger_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalService(it) }
    }
    var advertisingParameters: windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisingParameters?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderTrigger_9(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisingParameters(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGattServiceProviderTrigger_8(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddc6a3e9u, 0x1557u, 0x4bd8u, 0x8542468aa0c696f6uL)
    }
}

private fun abiIGattServiceProviderTriggerResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderTriggerResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderTriggerResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val trigger: windows.applicationmodel.background.GattServiceProviderTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderTriggerResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.GattServiceProviderTrigger(it) }
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattServiceProviderTriggerResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c4691b1u, 0xb198u, 0x4e84u, 0xbad4cf4ad299ed3auL)
    }
}

private fun abiIGeovisitTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeovisitTrigger_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class GeovisitTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.GeovisitTrigger"))
    var monitoringScope: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeovisitTrigger_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGeovisitTrigger_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4818edaau, 0x4e1u, 0x4127u, 0x9a4c19351b8a80a4uL)
    }
}

class IBackgroundCondition(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae48a1eeu, 0x8951u, 0x400au, 0x83029c9c9a2a3a3buL)
    }
}

private fun abiIBackgroundTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBackgroundTask(ptr: COpaquePointer) : Inspectable(ptr) {
    fun run(taskInstance: Inspectable?): Unit = memScoped {
        val q0 = taskInstance?.let { query(it.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)) }
        checkHresult(abiIBackgroundTask_6(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d13d534u, 0xfd12u, 0x43ceu, 0x8c22ea1ff13c06dfuL)
    }
}

private fun abiIBackgroundTaskInstance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskInstance_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBackgroundTaskInstance(ptr: COpaquePointer) : Inspectable(ptr) {
    val task: windows.applicationmodel.background.BackgroundTaskRegistration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
    }
    var progress: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskInstance_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskInstance_9(ptr, value))
        }
    val triggerDetails: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_10(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun onCanceled(handler: (windows.applicationmodel.background.IBackgroundTaskInstance?, Int) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xa6c4bac0u, 0x51f8u, 0x4c57u, 0xac3f156dd1680c4fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.IBackgroundTaskInstance(it) }
            handler(p0, a1.toInt())
            p0?.release()
        })
    }
    val suspendedCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskInstance_13(ptr, out.ptr))
        out.value
    }
    fun getDeferral(): windows.applicationmodel.background.BackgroundTaskDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)
    }
}

private fun abiIBackgroundTaskInstance2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IBackgroundTaskInstance2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getThrottleCount(counter: Int): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskInstance2_6(ptr, counter, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f7d0176u, 0xc76u, 0x4fb4u, 0x896d5de1864122f6uL)
    }
}

private fun abiIBackgroundTaskInstance4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IBackgroundTaskInstance4(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance4_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f29f23cu, 0xaa04u, 0x4b08u, 0x97b006d874cdabf5uL)
    }
}

class IBackgroundTaskRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onProgress(handler: (windows.applicationmodel.background.BackgroundTaskRegistration?, windows.applicationmodel.background.BackgroundTaskProgressEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x46e0683cu, 0x8a88u, 0x4c99u, 0x804c76897f6277a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
            val p1 = lent(a1) { windows.applicationmodel.background.BackgroundTaskProgressEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleted(handler: (windows.applicationmodel.background.BackgroundTaskRegistration?, windows.applicationmodel.background.BackgroundTaskCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x5b38e929u, 0xa086u, 0x46a7u, 0xa678439135822bcfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
            val p1 = lent(a1) { windows.applicationmodel.background.BackgroundTaskCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun unregister(cancelTask: Boolean): Unit = memScoped {
        checkHresult(abiIBackgroundTaskRegistration_12(ptr, (if (cancelTask) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10654cc2u, 0xa26eu, 0x43bfu, 0x8c121fb40dbfbfa0uL)
    }
}

class IBackgroundTaskRegistration2(ptr: COpaquePointer) : Inspectable(ptr) {
    val trigger: windows.applicationmodel.background.IBackgroundTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration2_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTrigger(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6138c703u, 0xbb86u, 0x4112u, 0xafc37f939b166e3buL)
    }
}

class IBackgroundTaskRegistration3(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskGroup: windows.applicationmodel.background.BackgroundTaskRegistrationGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskRegistration3_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistrationGroup(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe338195u, 0x9423u, 0x4d8bu, 0x830db1dd2c7badd5uL)
    }
}

class IBackgroundTrigger(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun abiILocationTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationTriggerFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class LocationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(triggerType: Int) : this(newLocationTrigger0(triggerType))
    val triggerType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILocationTrigger_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47666a1cu, 0x6877u, 0x481eu, 0x8026ff7e14a811a0uL)
    }
}

private fun newLocationTrigger0(triggerType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILocationTriggerFactory_6(factory("Windows.ApplicationModel.Background.LocationTrigger", guidOf(0x1106bb07u, 0xff69u, 0x4e09u, 0xaa8b1384ea475e98uL)), triggerType, out.ptr))
    out.value!!
}

object LocationTriggerType {
    const val Geofence: Int = 0
}

private fun abiIMaintenanceTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceTriggerFactory_6(self: COpaquePointer?, a0: UInt, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class MaintenanceTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(freshnessTime: UInt, oneShot: Boolean) : this(newMaintenanceTrigger0(freshnessTime, oneShot))
    val freshnessTime: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMaintenanceTrigger_6(ptr, out.ptr))
        out.value
    }
    val oneShot: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMaintenanceTrigger_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68184c83u, 0xfc22u, 0x4ce5u, 0x841a7239a9810047uL)
    }
}

private fun newMaintenanceTrigger0(freshnessTime: UInt, oneShot: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMaintenanceTriggerFactory_6(factory("Windows.ApplicationModel.Background.MaintenanceTrigger", guidOf(0x4b3ddb2eu, 0x97ddu, 0x4629u, 0x88b0b06cf9482ae5uL)), freshnessTime, (if (oneShot) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

val IID_IAsyncOperation_MediaProcessingTriggerResult: CValue<GUID> get() = guidOf(0x2595482cu, 0x1cbfu, 0x5691u, 0xa30d2164909c6712uL)

private fun abiIMediaProcessingTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaProcessingTrigger_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MediaProcessingTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MediaProcessingTrigger"))
    suspend fun requestAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaProcessingTrigger_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3814c6a5u, 0x2ad1u, 0x5875u, 0xbed55031cd1f50a2uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestAsync(arguments: windows.foundation.collections.ValueSet?): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaProcessingTrigger_7(ptr, arguments?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3814c6a5u, 0x2ad1u, 0x5875u, 0xbed55031cd1f50a2uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a95be65u, 0x8a52u, 0x4b30u, 0x9011cf38040ea8b0uL)
    }
}

object MediaProcessingTriggerResult {
    const val Allowed: Int = 0
    const val CurrentlyRunning: Int = 1
    const val DisabledByPolicy: Int = 2
    const val UnknownError: Int = 3
}

class MobileBroadbandDeviceServiceNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MobileBroadbandDeviceServiceNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class MobileBroadbandPcoDataChangeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MobileBroadbandPcoDataChangeTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class MobileBroadbandPinLockStateChangeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MobileBroadbandPinLockStateChangeTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class MobileBroadbandRadioStateChangeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MobileBroadbandRadioStateChangeTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class MobileBroadbandRegistrationStateChangeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.MobileBroadbandRegistrationStateChangeTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class NetworkOperatorDataUsageTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.NetworkOperatorDataUsageTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class NetworkOperatorHotspotAuthenticationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.NetworkOperatorHotspotAuthenticationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe756c791u, 0x3001u, 0x4de5u, 0x83c7de61d88831d0uL)
    }
}

private fun abiINetworkOperatorNotificationTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NetworkOperatorNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(networkAccountId: String) : this(newNetworkOperatorNotificationTrigger0(networkAccountId))
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorNotificationTrigger_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90089cc6u, 0x63cdu, 0x480cu, 0x95d16e6aef801e4auL)
    }
}

private fun newNetworkOperatorNotificationTrigger0(networkAccountId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(networkAccountId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINetworkOperatorNotificationTriggerFactory_6(factory("Windows.ApplicationModel.Background.NetworkOperatorNotificationTrigger", guidOf(0xa223e00u, 0x27d7u, 0x4353u, 0xadb99265aaea579duL)), h0, out.ptr))
    out.value!!
}

class PaymentAppCanMakePaymentTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.PaymentAppCanMakePaymentTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun abiIPhoneTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneTriggerFactory_6(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

class PhoneTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(type: Int, oneShot: Boolean) : this(newPhoneTrigger0(type, oneShot))
    val oneShot: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneTrigger_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val triggerType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneTrigger_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dcfe99bu, 0xd4c5u, 0x49f1u, 0xb7d382e87a0e9ddeuL)
    }
}

private fun newPhoneTrigger0(type: Int, oneShot: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPhoneTriggerFactory_6(factory("Windows.ApplicationModel.Background.PhoneTrigger", guidOf(0xa0d93cdau, 0x5fc1u, 0x48fbu, 0xa54632262040157buL)), type, (if (oneShot) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIPushNotificationTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PushNotificationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(applicationId: String) : this(newPushNotificationTrigger0(applicationId))
    constructor() : this(activate("Windows.ApplicationModel.Background.PushNotificationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newPushNotificationTrigger0(applicationId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(applicationId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPushNotificationTriggerFactory_6(factory("Windows.ApplicationModel.Background.PushNotificationTrigger", guidOf(0x6dd8ed1bu, 0x458eu, 0x4fc2u, 0xbc2ed5664f77ed19uL)), h0, out.ptr))
    out.value!!
}

class RcsEndUserMessageAvailableTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.RcsEndUserMessageAvailableTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x986d0d6au, 0xb2f6u, 0x467fu, 0xa978a44091c11a66uL)
    }
}

private fun abiIRfcommConnectionTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTrigger_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRfcommConnectionTrigger_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTrigger_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRfcommConnectionTrigger_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTrigger_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RfcommConnectionTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.RfcommConnectionTrigger"))
    val inboundConnection: windows.devices.bluetooth.background.RfcommInboundConnectionInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommConnectionTrigger_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.background.RfcommInboundConnectionInformation(it) }
    }
    val outboundConnection: windows.devices.bluetooth.background.RfcommOutboundConnectionInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommConnectionTrigger_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.background.RfcommOutboundConnectionInformation(it) }
    }
    var allowMultipleConnections: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRfcommConnectionTrigger_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommConnectionTrigger_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var protectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRfcommConnectionTrigger_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommConnectionTrigger_11(ptr, value))
        }
    var remoteHostName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommConnectionTrigger_12(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommConnectionTrigger_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8c4cae2u, 0xb53u, 0x4464u, 0x9394fd875654de64uL)
    }
}

class SecondaryAuthenticationFactorAuthenticationTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.SecondaryAuthenticationFactorAuthenticationTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf237f327u, 0x5181u, 0x4f24u, 0x96a7700a4e5fac62uL)
    }
}

private fun abiISensorDataThresholdTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SensorDataThresholdTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(threshold: Inspectable?) : this(newSensorDataThresholdTrigger0(threshold))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bc0f372u, 0xd48bu, 0x4b7fu, 0xabec15f9bacc12e2uL)
    }
}

private fun newSensorDataThresholdTrigger0(threshold: Inspectable?): COpaquePointer = memScoped {
    val q0 = threshold?.let { query(it.ptr, guidOf(0x54daec61u, 0xfe4bu, 0x4e07u, 0xb2603a4cdfbe396euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISensorDataThresholdTriggerFactory_6(factory("Windows.ApplicationModel.Background.SensorDataThresholdTrigger", guidOf(0x921fe675u, 0x7df0u, 0x4da3u, 0x97b3e544ee857fe6uL)), q0, out.ptr))
    out.value!!
}

private fun abiISmartCardTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardTriggerFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SmartCardTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(triggerType: Int) : this(newSmartCardTrigger0(triggerType))
    val triggerType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardTrigger_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf53bc5acu, 0x84cau, 0x4972u, 0x8ce9e58f97b37a50uL)
    }
}

private fun newSmartCardTrigger0(triggerType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmartCardTriggerFactory_6(factory("Windows.ApplicationModel.Background.SmartCardTrigger", guidOf(0x63bf54c3u, 0x89c1u, 0x4e00u, 0xa9d397c629269daduL)), triggerType, out.ptr))
    out.value!!
}

private fun abiISmsMessageReceivedTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmsMessageReceivedTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(filterRules: windows.devices.sms.SmsFilterRules?) : this(newSmsMessageReceivedTrigger0(filterRules))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newSmsMessageReceivedTrigger0(filterRules: windows.devices.sms.SmsFilterRules?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmsMessageReceivedTriggerFactory_6(factory("Windows.ApplicationModel.Background.SmsMessageReceivedTrigger", guidOf(0xea3ad8c8u, 0x6ba4u, 0x4ab2u, 0x8d21bc6b09c77564uL)), filterRules?.ptr, out.ptr))
    out.value!!
}

private fun abiISocketActivityTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocketActivityTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.SocketActivityTrigger"))
    val isWakeFromLowPowerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISocketActivityTrigger_6(query(this@SocketActivityTrigger.ptr, guidOf(0xa9bbf810u, 0x9ddeu, 0x4f8au, 0x83e3b0e0e7a50d70uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun abiIStorageLibraryChangeTrackerTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StorageLibraryChangeTrackerTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(tracker: windows.storage.StorageLibraryChangeTracker?) : this(newStorageLibraryChangeTrackerTrigger0(tracker))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newStorageLibraryChangeTrackerTrigger0(tracker: windows.storage.StorageLibraryChangeTracker?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStorageLibraryChangeTrackerTriggerFactory_6(factory("Windows.ApplicationModel.Background.StorageLibraryChangeTrackerTrigger", guidOf(0x1eb0ffd0u, 0x5a85u, 0x499eu, 0xa888824607124f50uL)), tracker?.ptr, out.ptr))
    out.value!!
}

private fun abiIStorageLibraryContentChangedTriggerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_StorageLibrary: CValue<GUID> get() = guidOf(0x851e3cfdu, 0x306bu, 0x5c8eu, 0xae3ca8d83c623604uL)

val IID_IIterator_StorageLibrary: CValue<GUID> get() = guidOf(0xa1c6409u, 0xfbd3u, 0x58c8u, 0x9af36262cc56e5b3uL)

private fun abiIIterator_1_6_1211(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_1212(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_1213(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_StorageLibrary(ptr: COpaquePointer) : ComIterator<windows.storage.StorageLibrary?>(ptr) {
    override val current: windows.storage.StorageLibrary? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_1211(ptr, out.ptr))
        out.value?.let { windows.storage.StorageLibrary(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_1212(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_1213(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1c6409u, 0xfbd3u, 0x58c8u, 0x9af36262cc56e5b3uL)
    }
}

private fun abiIIterable_1_6_1214(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_StorageLibrary(ptr: COpaquePointer) : ComIterable<windows.storage.StorageLibrary?>(ptr) {
    override fun first(): windows.applicationmodel.background.IIterator_StorageLibrary? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_1214(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IIterator_StorageLibrary(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x851e3cfdu, 0x306bu, 0x5c8eu, 0xae3ca8d83c623604uL)
    }
}

private fun abiIStorageLibraryContentChangedTriggerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StorageLibraryContentChangedTrigger(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1637e0a7u, 0x829cu, 0x45bcu, 0x929ba1e7ea78d89buL)
        fun create(storageLibrary: windows.storage.StorageLibrary?): windows.applicationmodel.background.StorageLibraryContentChangedTrigger? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibraryContentChangedTriggerStatics_6(factory("Windows.ApplicationModel.Background.StorageLibraryContentChangedTrigger", guidOf(0x7f9f1b39u, 0x5f90u, 0x4e12u, 0x914ea7d8e0bbfb18uL)), storageLibrary?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.background.StorageLibraryContentChangedTrigger(it) }
        }
    
        fun createFromLibraries(storageLibraries: Inspectable?): windows.applicationmodel.background.StorageLibraryContentChangedTrigger? = memScoped {
            val q0 = storageLibraries?.let { query(it.ptr, guidOf(0x851e3cfdu, 0x306bu, 0x5c8eu, 0xae3ca8d83c623604uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageLibraryContentChangedTriggerStatics_7(factory("Windows.ApplicationModel.Background.StorageLibraryContentChangedTrigger", guidOf(0x7f9f1b39u, 0x5f90u, 0x4e12u, 0x914ea7d8e0bbfb18uL)), q0, out.ptr))
            out.value?.let { windows.applicationmodel.background.StorageLibraryContentChangedTrigger(it) }
        }
    
    }
}

private fun abiISystemCondition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemConditionFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SystemCondition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(conditionType: Int) : this(newSystemCondition0(conditionType))
    val conditionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemCondition_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc15fb476u, 0x89c5u, 0x420bu, 0xabd3fb3030472128uL)
    }
}

private fun newSystemCondition0(conditionType: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISystemConditionFactory_6(factory("Windows.ApplicationModel.Background.SystemCondition", guidOf(0xd269d1f1u, 0x5a7u, 0x49aeu, 0x87d716b2b8b9a553uL)), conditionType, out.ptr))
    out.value!!
}

object SystemConditionType {
    const val Invalid: Int = 0
    const val UserPresent: Int = 1
    const val UserNotPresent: Int = 2
    const val InternetAvailable: Int = 3
    const val InternetNotAvailable: Int = 4
    const val SessionConnected: Int = 5
    const val SessionDisconnected: Int = 6
    const val FreeNetworkAvailable: Int = 7
    const val BackgroundWorkCostNotHigh: Int = 8
}

private fun abiISystemTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemTriggerFactory_6(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

class SystemTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(triggerType: Int, oneShot: Boolean) : this(newSystemTrigger0(triggerType, oneShot))
    val oneShot: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemTrigger_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val triggerType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemTrigger_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d80c776u, 0x3748u, 0x4463u, 0x8d7e276dc139ac1cuL)
    }
}

private fun newSystemTrigger0(triggerType: Int, oneShot: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISystemTriggerFactory_6(factory("Windows.ApplicationModel.Background.SystemTrigger", guidOf(0xe80423d4u, 0x8791u, 0x4579u, 0x812687ec8aaa407auL)), triggerType, (if (oneShot) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

object SystemTriggerType {
    const val Invalid: Int = 0
    const val SmsReceived: Int = 1
    const val UserPresent: Int = 2
    const val UserAway: Int = 3
    const val NetworkStateChange: Int = 4
    const val ControlChannelReset: Int = 5
    const val InternetAvailable: Int = 6
    const val SessionConnected: Int = 7
    const val ServicingComplete: Int = 8
    const val LockScreenApplicationAdded: Int = 9
    const val LockScreenApplicationRemoved: Int = 10
    const val TimeZoneChange: Int = 11
    const val OnlineIdConnectedStateChange: Int = 12
    const val BackgroundWorkCostChange: Int = 13
    const val PowerStateChange: Int = 14
    const val DefaultSignInAccountChange: Int = 15
}

class TetheringEntitlementCheckTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.TetheringEntitlementCheckTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun abiITimeTrigger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeTrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeTriggerFactory_6(self: COpaquePointer?, a0: UInt, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class TimeTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(freshnessTime: UInt, oneShot: Boolean) : this(newTimeTrigger0(freshnessTime, oneShot))
    val freshnessTime: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITimeTrigger_6(ptr, out.ptr))
        out.value
    }
    val oneShot: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimeTrigger_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x656e5556u, 0xb2au, 0x4377u, 0xba703b45a935547fuL)
    }
}

private fun newTimeTrigger0(freshnessTime: UInt, oneShot: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITimeTriggerFactory_6(factory("Windows.ApplicationModel.Background.TimeTrigger", guidOf(0x38c682feu, 0x9b54u, 0x45e6u, 0xb2f3269b87a6f734uL)), freshnessTime, (if (oneShot) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun abiIToastNotificationActionTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ToastNotificationActionTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(applicationId: String) : this(newToastNotificationActionTrigger0(applicationId))
    constructor() : this(activate("Windows.ApplicationModel.Background.ToastNotificationActionTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newToastNotificationActionTrigger0(applicationId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(applicationId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIToastNotificationActionTriggerFactory_6(factory("Windows.ApplicationModel.Background.ToastNotificationActionTrigger", guidOf(0xb09dfc27u, 0x6480u, 0x4349u, 0x812597b3efaa0a3auL)), h0, out.ptr))
    out.value!!
}

private fun abiIToastNotificationHistoryChangedTriggerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ToastNotificationHistoryChangedTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(applicationId: String) : this(newToastNotificationHistoryChangedTrigger0(applicationId))
    constructor() : this(activate("Windows.ApplicationModel.Background.ToastNotificationHistoryChangedTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newToastNotificationHistoryChangedTrigger0(applicationId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(applicationId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIToastNotificationHistoryChangedTriggerFactory_6(factory("Windows.ApplicationModel.Background.ToastNotificationHistoryChangedTrigger", guidOf(0x81c6faadu, 0x8797u, 0x4785u, 0x81b4b0cccb73d1d9uL)), h0, out.ptr))
    out.value!!
}

private fun abiIUserNotificationChangedTriggerFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class UserNotificationChangedTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(notificationKinds: UInt) : this(newUserNotificationChangedTrigger0(notificationKinds))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

private fun newUserNotificationChangedTrigger0(notificationKinds: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUserNotificationChangedTriggerFactory_6(factory("Windows.ApplicationModel.Background.UserNotificationChangedTrigger", guidOf(0xcad4436cu, 0x69abu, 0x4e18u, 0xa48a5ed2ac435957uL)), notificationKinds, out.ptr))
    out.value!!
}

class WiFiOnDemandHotspotConnectTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.WiFiOnDemandHotspotConnectTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

class WiFiOnDemandHotspotUpdateMetadataTrigger(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Background.WiFiOnDemandHotspotUpdateMetadataTrigger"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84b3a058u, 0x6027u, 0x4b87u, 0x9790bdf3f757dbd7uL)
    }
}

