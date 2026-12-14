@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.eventnotificationservice

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

const val NETWORK_ALIVE_LAN: UInt = 0x1u

const val NETWORK_ALIVE_WAN: UInt = 0x2u

const val NETWORK_ALIVE_AOL: UInt = 0x4u

const val NETWORK_ALIVE_INTERNET: UInt = 0x8u

const val CONNECTION_AOL: UInt = 0x4u

val SENSGUID_PUBLISHER: CValue<GUID> get() = guidOf(0x5fee1bd6u, 0x5b9bu, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_SUBSCRIBER_LCE: CValue<GUID> get() = guidOf(0xd3938ab0u, 0x5b9du, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_SUBSCRIBER_WININET: CValue<GUID> get() = guidOf(0xd3938ab5u, 0x5b9du, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_EVENTCLASS_NETWORK: CValue<GUID> get() = guidOf(0xd5978620u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_EVENTCLASS_LOGON: CValue<GUID> get() = guidOf(0xd5978630u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_EVENTCLASS_ONNOW: CValue<GUID> get() = guidOf(0xd5978640u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

val SENSGUID_EVENTCLASS_LOGON2: CValue<GUID> get() = guidOf(0xd5978650u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

fun IsDestinationReachableA(lpszDestination: CPointer<*>?, lpQOCInfo: CPointer<*>?): Int = proc(procs, 0, "SensApi.dll", "IsDestinationReachableA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszDestination), address(lpQOCInfo))

fun IsDestinationReachableA(lpszDestination: CValuesRef<*>?, lpQOCInfo: CValuesRef<*>?): Int = memScoped { IsDestinationReachableA(lpszDestination?.getPointer(this), lpQOCInfo?.getPointer(this)) }

fun IsDestinationReachableW(lpszDestination: CPointer<*>?, lpQOCInfo: CPointer<*>?): Int = proc(procs, 1, "SensApi.dll", "IsDestinationReachableW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszDestination), address(lpQOCInfo))

fun IsDestinationReachableW(lpszDestination: CValuesRef<*>?, lpQOCInfo: CValuesRef<*>?): Int = memScoped { IsDestinationReachableW(lpszDestination?.getPointer(this), lpQOCInfo?.getPointer(this)) }

fun IsNetworkAlive(lpdwFlags: CPointer<*>?): Int = proc(procs, 2, "SensApi.dll", "IsNetworkAlive").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpdwFlags))

fun IsNetworkAlive(lpdwFlags: CValuesRef<*>?): Int = memScoped { IsNetworkAlive(lpdwFlags?.getPointer(this)) }

private fun abiISensLogon_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensLogon_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISensLogon(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Logon(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_7(ptr, bstrUserName))
    fun Logon(bstrUserName: CValuesRef<*>?): Int = memScoped { Logon(bstrUserName?.getPointer(this)) }
    fun Logoff(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_8(ptr, bstrUserName))
    fun Logoff(bstrUserName: CValuesRef<*>?): Int = memScoped { Logoff(bstrUserName?.getPointer(this)) }
    fun StartShell(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_9(ptr, bstrUserName))
    fun StartShell(bstrUserName: CValuesRef<*>?): Int = memScoped { StartShell(bstrUserName?.getPointer(this)) }
    fun DisplayLock(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_10(ptr, bstrUserName))
    fun DisplayLock(bstrUserName: CValuesRef<*>?): Int = memScoped { DisplayLock(bstrUserName?.getPointer(this)) }
    fun DisplayUnlock(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_11(ptr, bstrUserName))
    fun DisplayUnlock(bstrUserName: CValuesRef<*>?): Int = memScoped { DisplayUnlock(bstrUserName?.getPointer(this)) }
    fun StartScreenSaver(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_12(ptr, bstrUserName))
    fun StartScreenSaver(bstrUserName: CValuesRef<*>?): Int = memScoped { StartScreenSaver(bstrUserName?.getPointer(this)) }
    fun StopScreenSaver(bstrUserName: CPointer<*>?): Int = checkHresult(abiISensLogon_13(ptr, bstrUserName))
    fun StopScreenSaver(bstrUserName: CValuesRef<*>?): Int = memScoped { StopScreenSaver(bstrUserName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab3u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)
    }
}

interface ISensLogonImpl : windows.win32.system.com.IDispatchImpl {
    fun Logon(bstrUserName: COpaquePointer?): Int
    fun Logoff(bstrUserName: COpaquePointer?): Int
    fun StartShell(bstrUserName: COpaquePointer?): Int
    fun DisplayLock(bstrUserName: COpaquePointer?): Int
    fun DisplayUnlock(bstrUserName: COpaquePointer?): Int
    fun StartScreenSaver(bstrUserName: COpaquePointer?): Int
    fun StopScreenSaver(bstrUserName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab3u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd597bab3u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).Logon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).Logoff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).StartShell(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).DisplayLock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).DisplayUnlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).StartScreenSaver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogonImpl).StopScreenSaver(a0) } },
            ))
        }
    }
}

private fun abiISensLogon2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensLogon2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensLogon2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensLogon2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensLogon2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISensLogon2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Logon(bstrUserName: CPointer<*>?, dwSessionId: UInt): Int = checkHresult(abiISensLogon2_7(ptr, bstrUserName, dwSessionId))
    fun Logon(bstrUserName: CValuesRef<*>?, dwSessionId: UInt): Int = memScoped { Logon(bstrUserName?.getPointer(this), dwSessionId) }
    fun Logoff(bstrUserName: CPointer<*>?, dwSessionId: UInt): Int = checkHresult(abiISensLogon2_8(ptr, bstrUserName, dwSessionId))
    fun Logoff(bstrUserName: CValuesRef<*>?, dwSessionId: UInt): Int = memScoped { Logoff(bstrUserName?.getPointer(this), dwSessionId) }
    fun SessionDisconnect(bstrUserName: CPointer<*>?, dwSessionId: UInt): Int = checkHresult(abiISensLogon2_9(ptr, bstrUserName, dwSessionId))
    fun SessionDisconnect(bstrUserName: CValuesRef<*>?, dwSessionId: UInt): Int = memScoped { SessionDisconnect(bstrUserName?.getPointer(this), dwSessionId) }
    fun SessionReconnect(bstrUserName: CPointer<*>?, dwSessionId: UInt): Int = checkHresult(abiISensLogon2_10(ptr, bstrUserName, dwSessionId))
    fun SessionReconnect(bstrUserName: CValuesRef<*>?, dwSessionId: UInt): Int = memScoped { SessionReconnect(bstrUserName?.getPointer(this), dwSessionId) }
    fun PostShell(bstrUserName: CPointer<*>?, dwSessionId: UInt): Int = checkHresult(abiISensLogon2_11(ptr, bstrUserName, dwSessionId))
    fun PostShell(bstrUserName: CValuesRef<*>?, dwSessionId: UInt): Int = memScoped { PostShell(bstrUserName?.getPointer(this), dwSessionId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab4u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)
    }
}

interface ISensLogon2Impl : windows.win32.system.com.IDispatchImpl {
    fun Logon(bstrUserName: COpaquePointer?, dwSessionId: UInt): Int
    fun Logoff(bstrUserName: COpaquePointer?, dwSessionId: UInt): Int
    fun SessionDisconnect(bstrUserName: COpaquePointer?, dwSessionId: UInt): Int
    fun SessionReconnect(bstrUserName: COpaquePointer?, dwSessionId: UInt): Int
    fun PostShell(bstrUserName: COpaquePointer?, dwSessionId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab4u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd597bab4u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensLogon2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISensLogon2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISensLogon2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISensLogon2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensLogon2Impl).Logon(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensLogon2Impl).Logoff(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensLogon2Impl).SessionDisconnect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensLogon2Impl).SessionReconnect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensLogon2Impl).PostShell(a0, a1) } },
            ))
        }
    }
}

private fun abiISensNetwork_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISensNetwork_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensNetwork_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensNetwork_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISensNetwork_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class ISensNetwork(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ConnectionMade(bstrConnection: CPointer<*>?, ulType: UInt, lpQOCInfo: CPointer<*>?): Int = checkHresult(abiISensNetwork_7(ptr, bstrConnection, ulType, lpQOCInfo))
    fun ConnectionMade(bstrConnection: CValuesRef<*>?, ulType: UInt, lpQOCInfo: CValuesRef<*>?): Int = memScoped { ConnectionMade(bstrConnection?.getPointer(this), ulType, lpQOCInfo?.getPointer(this)) }
    fun ConnectionMadeNoQOCInfo(bstrConnection: CPointer<*>?, ulType: UInt): Int = checkHresult(abiISensNetwork_8(ptr, bstrConnection, ulType))
    fun ConnectionMadeNoQOCInfo(bstrConnection: CValuesRef<*>?, ulType: UInt): Int = memScoped { ConnectionMadeNoQOCInfo(bstrConnection?.getPointer(this), ulType) }
    fun ConnectionLost(bstrConnection: CPointer<*>?, ulType: UInt): Int = checkHresult(abiISensNetwork_9(ptr, bstrConnection, ulType))
    fun ConnectionLost(bstrConnection: CValuesRef<*>?, ulType: UInt): Int = memScoped { ConnectionLost(bstrConnection?.getPointer(this), ulType) }
    fun DestinationReachable(bstrDestination: CPointer<*>?, bstrConnection: CPointer<*>?, ulType: UInt, lpQOCInfo: CPointer<*>?): Int = checkHresult(abiISensNetwork_10(ptr, bstrDestination, bstrConnection, ulType, lpQOCInfo))
    fun DestinationReachable(bstrDestination: CValuesRef<*>?, bstrConnection: CValuesRef<*>?, ulType: UInt, lpQOCInfo: CValuesRef<*>?): Int = memScoped { DestinationReachable(bstrDestination?.getPointer(this), bstrConnection?.getPointer(this), ulType, lpQOCInfo?.getPointer(this)) }
    fun DestinationReachableNoQOCInfo(bstrDestination: CPointer<*>?, bstrConnection: CPointer<*>?, ulType: UInt): Int = checkHresult(abiISensNetwork_11(ptr, bstrDestination, bstrConnection, ulType))
    fun DestinationReachableNoQOCInfo(bstrDestination: CValuesRef<*>?, bstrConnection: CValuesRef<*>?, ulType: UInt): Int = memScoped { DestinationReachableNoQOCInfo(bstrDestination?.getPointer(this), bstrConnection?.getPointer(this), ulType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab1u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)
    }
}

interface ISensNetworkImpl : windows.win32.system.com.IDispatchImpl {
    fun ConnectionMade(bstrConnection: COpaquePointer?, ulType: UInt, lpQOCInfo: COpaquePointer?): Int
    fun ConnectionMadeNoQOCInfo(bstrConnection: COpaquePointer?, ulType: UInt): Int
    fun ConnectionLost(bstrConnection: COpaquePointer?, ulType: UInt): Int
    fun DestinationReachable(bstrDestination: COpaquePointer?, bstrConnection: COpaquePointer?, ulType: UInt, lpQOCInfo: COpaquePointer?): Int
    fun DestinationReachableNoQOCInfo(bstrDestination: COpaquePointer?, bstrConnection: COpaquePointer?, ulType: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab1u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd597bab1u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).ConnectionMade(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensNetworkImpl).ConnectionMadeNoQOCInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensNetworkImpl).ConnectionLost(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISensNetworkImpl).DestinationReachable(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISensNetworkImpl).DestinationReachableNoQOCInfo(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISensOnNow_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISensOnNow_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISensOnNow_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISensOnNow(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnACPower(): Int = checkHresult(abiISensOnNow_7(ptr))
    fun OnBatteryPower(dwBatteryLifePercent: UInt): Int = checkHresult(abiISensOnNow_8(ptr, dwBatteryLifePercent))
    fun BatteryLow(dwBatteryLifePercent: UInt): Int = checkHresult(abiISensOnNow_9(ptr, dwBatteryLifePercent))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab2u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)
    }
}

interface ISensOnNowImpl : windows.win32.system.com.IDispatchImpl {
    fun OnACPower(): Int
    fun OnBatteryPower(dwBatteryLifePercent: UInt): Int
    fun BatteryLow(dwBatteryLifePercent: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd597bab2u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd597bab2u, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensOnNowImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISensOnNowImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISensOnNowImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISensOnNowImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISensOnNowImpl).OnACPower() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISensOnNowImpl).OnBatteryPower(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISensOnNowImpl).BatteryLow(a0) } },
            ))
        }
    }
}

class QOCINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInSpeed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwOutSpeed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

val SENS: CValue<GUID> get() = guidOf(0xd597cafeu, 0x5b9fu, 0x11d1u, 0x8dd200aa004abd5euL)

typealias SENS_CONNECTION_TYPE = UInt

const val CONNECTION_LAN: UInt = 0x0u

const val CONNECTION_WAN: UInt = 0x1u

class SENS_QOCINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOutSpeed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInSpeed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

