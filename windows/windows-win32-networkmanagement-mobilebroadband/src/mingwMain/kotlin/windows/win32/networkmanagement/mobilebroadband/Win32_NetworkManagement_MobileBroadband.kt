@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.mobilebroadband

import kotlinx.cinterop.*
import windows.runtime.*

open class IDummyMBNUCMExt(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0xffffu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IDummyMBNUCMExtImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0xffffu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0xffffu, 0x4bbbu, 0xaaee338e368af6fauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDummyMBNUCMExtImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDummyMBNUCMExtImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDummyMBNUCMExtImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDummyMBNUCMExtImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIMbnConnection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnection_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMbnConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ConnectionID(ConnectionID: CPointer<*>?): Int = checkHresult(abiIMbnConnection_3(ptr, ConnectionID))
    fun get_ConnectionID(ConnectionID: CValuesRef<*>?): Int = memScoped { get_ConnectionID(ConnectionID?.getPointer(this)) }
    fun get_InterfaceID(InterfaceID: CPointer<*>?): Int = checkHresult(abiIMbnConnection_4(ptr, InterfaceID))
    fun get_InterfaceID(InterfaceID: CValuesRef<*>?): Int = memScoped { get_InterfaceID(InterfaceID?.getPointer(this)) }
    fun Connect(connectionMode: Int, strProfile: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnConnection_5(ptr, connectionMode, strProfile, requestID))
    fun Connect(connectionMode: Int, strProfile: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Connect(connectionMode, strProfile?.getPointer(this), requestID?.getPointer(this)) }
    fun Disconnect(requestID: CPointer<*>?): Int = checkHresult(abiIMbnConnection_6(ptr, requestID))
    fun Disconnect(requestID: CValuesRef<*>?): Int = memScoped { Disconnect(requestID?.getPointer(this)) }
    fun GetConnectionState(ConnectionState: CPointer<*>?, ProfileName: CPointer<*>?): Int = checkHresult(abiIMbnConnection_7(ptr, ConnectionState, ProfileName))
    fun GetConnectionState(ConnectionState: CValuesRef<*>?, ProfileName: CValuesRef<*>?): Int = memScoped { GetConnectionState(ConnectionState?.getPointer(this), ProfileName?.getPointer(this)) }
    fun GetVoiceCallState(voiceCallState: CPointer<*>?): Int = checkHresult(abiIMbnConnection_8(ptr, voiceCallState))
    fun GetVoiceCallState(voiceCallState: CValuesRef<*>?): Int = memScoped { GetVoiceCallState(voiceCallState?.getPointer(this)) }
    fun GetActivationNetworkError(networkError: CPointer<*>?): Int = checkHresult(abiIMbnConnection_9(ptr, networkError))
    fun GetActivationNetworkError(networkError: CValuesRef<*>?): Int = memScoped { GetActivationNetworkError(networkError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200du, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionImpl {
    fun get_ConnectionID(ConnectionID: COpaquePointer?): Int
    fun get_InterfaceID(InterfaceID: COpaquePointer?): Int
    fun Connect(connectionMode: Int, strProfile: COpaquePointer?, requestID: COpaquePointer?): Int
    fun Disconnect(requestID: COpaquePointer?): Int
    fun GetConnectionState(ConnectionState: COpaquePointer?, ProfileName: COpaquePointer?): Int
    fun GetVoiceCallState(voiceCallState: COpaquePointer?): Int
    fun GetActivationNetworkError(networkError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200du, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200du, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).get_ConnectionID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).get_InterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).Connect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).Disconnect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).GetConnectionState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).GetVoiceCallState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionImpl).GetActivationNetworkError(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionContext_4(self: COpaquePointer?, a0: CValue<MBN_CONTEXT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<MBN_CONTEXT>()), address(a1), address(a2)) }

open class IMbnConnectionContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProvisionedContexts(provisionedContexts: CPointer<*>?): Int = checkHresult(abiIMbnConnectionContext_3(ptr, provisionedContexts))
    fun GetProvisionedContexts(provisionedContexts: CValuesRef<*>?): Int = memScoped { GetProvisionedContexts(provisionedContexts?.getPointer(this)) }
    fun SetProvisionedContext(provisionedContexts: CValue<MBN_CONTEXT>, providerID: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnConnectionContext_4(ptr, provisionedContexts, providerID, requestID))
    fun SetProvisionedContext(provisionedContexts: CValue<MBN_CONTEXT>, providerID: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetProvisionedContext(provisionedContexts, providerID?.getPointer(this), requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200bu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionContextImpl {
    fun GetProvisionedContexts(provisionedContexts: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200bu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200bu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionContextImpl).GetProvisionedContexts(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMbnConnectionContextEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionContextEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IMbnConnectionContextEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnProvisionedContextListChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnConnectionContextEvents_3(ptr, newInterface))
    fun OnProvisionedContextListChange(newInterface: CValuesRef<*>?): Int = memScoped { OnProvisionedContextListChange(newInterface?.getPointer(this)) }
    fun OnSetProvisionedContextComplete(newInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnConnectionContextEvents_4(ptr, newInterface, requestID, status))
    fun OnSetProvisionedContextComplete(newInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetProvisionedContextComplete(newInterface?.getPointer(this), requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200cu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionContextEventsImpl {
    fun OnProvisionedContextListChange(newInterface: COpaquePointer?): Int
    fun OnSetProvisionedContextComplete(newInterface: COpaquePointer?, requestID: UInt, status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200cu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200cu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionContextEventsImpl).OnProvisionedContextListChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnConnectionContextEventsImpl).OnSetProvisionedContextComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMbnConnectionEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnConnectionEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnConnectionEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectComplete(newConnection: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnConnectionEvents_3(ptr, newConnection, requestID, status))
    fun OnConnectComplete(newConnection: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnConnectComplete(newConnection?.getPointer(this), requestID, status) }
    fun OnDisconnectComplete(newConnection: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnConnectionEvents_4(ptr, newConnection, requestID, status))
    fun OnDisconnectComplete(newConnection: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnDisconnectComplete(newConnection?.getPointer(this), requestID, status) }
    fun OnConnectStateChange(newConnection: CPointer<*>?): Int = checkHresult(abiIMbnConnectionEvents_5(ptr, newConnection))
    fun OnConnectStateChange(newConnection: CValuesRef<*>?): Int = memScoped { OnConnectStateChange(newConnection?.getPointer(this)) }
    fun OnVoiceCallStateChange(newConnection: CPointer<*>?): Int = checkHresult(abiIMbnConnectionEvents_6(ptr, newConnection))
    fun OnVoiceCallStateChange(newConnection: CValuesRef<*>?): Int = memScoped { OnVoiceCallStateChange(newConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200eu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionEventsImpl {
    fun OnConnectComplete(newConnection: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnDisconnectComplete(newConnection: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnConnectStateChange(newConnection: COpaquePointer?): Int
    fun OnVoiceCallStateChange(newConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200eu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200eu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnConnectionEventsImpl).OnConnectComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnConnectionEventsImpl).OnDisconnectComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionEventsImpl).OnConnectStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionEventsImpl).OnVoiceCallStateChange(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnConnectionManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnection(connectionID: CPointer<*>?, mbnConnection: CPointer<*>?): Int = checkHresult(abiIMbnConnectionManager_3(ptr, connectionID, mbnConnection))
    fun GetConnection(connectionID: CValuesRef<*>?, mbnConnection: CValuesRef<*>?): Int = memScoped { GetConnection(connectionID?.getPointer(this), mbnConnection?.getPointer(this)) }
    fun GetConnections(mbnConnections: CPointer<*>?): Int = checkHresult(abiIMbnConnectionManager_4(ptr, mbnConnections))
    fun GetConnections(mbnConnections: CValuesRef<*>?): Int = memScoped { GetConnections(mbnConnections?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201du, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionManagerImpl {
    fun GetConnection(connectionID: COpaquePointer?, mbnConnection: COpaquePointer?): Int
    fun GetConnections(mbnConnections: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201du, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201du, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnConnectionManagerImpl).GetConnection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionManagerImpl).GetConnections(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectionArrival(newConnection: CPointer<*>?): Int = checkHresult(abiIMbnConnectionManagerEvents_3(ptr, newConnection))
    fun OnConnectionArrival(newConnection: CValuesRef<*>?): Int = memScoped { OnConnectionArrival(newConnection?.getPointer(this)) }
    fun OnConnectionRemoval(oldConnection: CPointer<*>?): Int = checkHresult(abiIMbnConnectionManagerEvents_4(ptr, oldConnection))
    fun OnConnectionRemoval(oldConnection: CValuesRef<*>?): Int = memScoped { OnConnectionRemoval(oldConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201eu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionManagerEventsImpl {
    fun OnConnectionArrival(newConnection: COpaquePointer?): Int
    fun OnConnectionRemoval(oldConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201eu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201eu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionManagerEventsImpl).OnConnectionArrival(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionManagerEventsImpl).OnConnectionRemoval(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionProfile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionProfile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionProfile_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMbnConnectionProfile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProfileXmlData(profileData: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfile_3(ptr, profileData))
    fun GetProfileXmlData(profileData: CValuesRef<*>?): Int = memScoped { GetProfileXmlData(profileData?.getPointer(this)) }
    fun UpdateProfile(strProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfile_4(ptr, strProfile))
    fun UpdateProfile(strProfile: CValuesRef<*>?): Int = memScoped { UpdateProfile(strProfile?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIMbnConnectionProfile_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2010u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionProfileImpl {
    fun GetProfileXmlData(profileData: COpaquePointer?): Int
    fun UpdateProfile(strProfile: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2010u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2010u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileImpl).GetProfileXmlData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileImpl).UpdateProfile(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileImpl).Delete() } },
            ))
        }
    }
}

private fun abiIMbnConnectionProfileEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionProfileEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnProfileUpdate(newProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileEvents_3(ptr, newProfile))
    fun OnProfileUpdate(newProfile: CValuesRef<*>?): Int = memScoped { OnProfileUpdate(newProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2011u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionProfileEventsImpl {
    fun OnProfileUpdate(newProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2011u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2011u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileEventsImpl).OnProfileUpdate(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionProfileManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnConnectionProfileManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMbnConnectionProfileManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionProfileManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnectionProfiles(mbnInterface: CPointer<*>?, connectionProfiles: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileManager_3(ptr, mbnInterface, connectionProfiles))
    fun GetConnectionProfiles(mbnInterface: CValuesRef<*>?, connectionProfiles: CValuesRef<*>?): Int = memScoped { GetConnectionProfiles(mbnInterface?.getPointer(this), connectionProfiles?.getPointer(this)) }
    fun GetConnectionProfile(mbnInterface: CPointer<*>?, profileName: CPointer<*>?, connectionProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileManager_4(ptr, mbnInterface, profileName, connectionProfile))
    fun GetConnectionProfile(mbnInterface: CValuesRef<*>?, profileName: CValuesRef<*>?, connectionProfile: CValuesRef<*>?): Int = memScoped { GetConnectionProfile(mbnInterface?.getPointer(this), profileName?.getPointer(this), connectionProfile?.getPointer(this)) }
    fun CreateConnectionProfile(xmlProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileManager_5(ptr, xmlProfile))
    fun CreateConnectionProfile(xmlProfile: CValuesRef<*>?): Int = memScoped { CreateConnectionProfile(xmlProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200fu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionProfileManagerImpl {
    fun GetConnectionProfiles(mbnInterface: COpaquePointer?, connectionProfiles: COpaquePointer?): Int
    fun GetConnectionProfile(mbnInterface: COpaquePointer?, profileName: COpaquePointer?, connectionProfile: COpaquePointer?): Int
    fun CreateConnectionProfile(xmlProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200fu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200fu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileManagerImpl).GetConnectionProfiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileManagerImpl).GetConnectionProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileManagerImpl).CreateConnectionProfile(a0) } },
            ))
        }
    }
}

private fun abiIMbnConnectionProfileManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnConnectionProfileManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnConnectionProfileManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectionProfileArrival(newConnectionProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileManagerEvents_3(ptr, newConnectionProfile))
    fun OnConnectionProfileArrival(newConnectionProfile: CValuesRef<*>?): Int = memScoped { OnConnectionProfileArrival(newConnectionProfile?.getPointer(this)) }
    fun OnConnectionProfileRemoval(oldConnectionProfile: CPointer<*>?): Int = checkHresult(abiIMbnConnectionProfileManagerEvents_4(ptr, oldConnectionProfile))
    fun OnConnectionProfileRemoval(oldConnectionProfile: CValuesRef<*>?): Int = memScoped { OnConnectionProfileRemoval(oldConnectionProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnConnectionProfileManagerEventsImpl {
    fun OnConnectionProfileArrival(newConnectionProfile: COpaquePointer?): Int
    fun OnConnectionProfileRemoval(oldConnectionProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileManagerEventsImpl).OnConnectionProfileArrival(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnConnectionProfileManagerEventsImpl).OnConnectionProfileRemoval(a0) } },
            ))
        }
    }
}

private fun abiIMbnDeviceService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMbnDeviceService_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMbnDeviceService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnDeviceService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceService_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnDeviceService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QuerySupportedCommands(requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_3(ptr, requestID))
    fun QuerySupportedCommands(requestID: CValuesRef<*>?): Int = memScoped { QuerySupportedCommands(requestID?.getPointer(this)) }
    fun OpenCommandSession(requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_4(ptr, requestID))
    fun OpenCommandSession(requestID: CValuesRef<*>?): Int = memScoped { OpenCommandSession(requestID?.getPointer(this)) }
    fun CloseCommandSession(requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_5(ptr, requestID))
    fun CloseCommandSession(requestID: CValuesRef<*>?): Int = memScoped { CloseCommandSession(requestID?.getPointer(this)) }
    fun SetCommand(commandID: UInt, deviceServiceData: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_6(ptr, commandID, deviceServiceData, requestID))
    fun SetCommand(commandID: UInt, deviceServiceData: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetCommand(commandID, deviceServiceData?.getPointer(this), requestID?.getPointer(this)) }
    fun QueryCommand(commandID: UInt, deviceServiceData: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_7(ptr, commandID, deviceServiceData, requestID))
    fun QueryCommand(commandID: UInt, deviceServiceData: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { QueryCommand(commandID, deviceServiceData?.getPointer(this), requestID?.getPointer(this)) }
    fun OpenDataSession(requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_8(ptr, requestID))
    fun OpenDataSession(requestID: CValuesRef<*>?): Int = memScoped { OpenDataSession(requestID?.getPointer(this)) }
    fun CloseDataSession(requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_9(ptr, requestID))
    fun CloseDataSession(requestID: CValuesRef<*>?): Int = memScoped { CloseDataSession(requestID?.getPointer(this)) }
    fun WriteData(deviceServiceData: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_10(ptr, deviceServiceData, requestID))
    fun WriteData(deviceServiceData: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { WriteData(deviceServiceData?.getPointer(this), requestID?.getPointer(this)) }
    fun get_InterfaceID(InterfaceID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_11(ptr, InterfaceID))
    fun get_InterfaceID(InterfaceID: CValuesRef<*>?): Int = memScoped { get_InterfaceID(InterfaceID?.getPointer(this)) }
    fun get_DeviceServiceID(DeviceServiceID: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_12(ptr, DeviceServiceID))
    fun get_DeviceServiceID(DeviceServiceID: CValuesRef<*>?): Int = memScoped { get_DeviceServiceID(DeviceServiceID?.getPointer(this)) }
    fun get_IsCommandSessionOpen(value0: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_13(ptr, value0))
    fun get_IsCommandSessionOpen(value0: CValuesRef<*>?): Int = memScoped { get_IsCommandSessionOpen(value0?.getPointer(this)) }
    fun get_IsDataSessionOpen(value0: CPointer<*>?): Int = checkHresult(abiIMbnDeviceService_14(ptr, value0))
    fun get_IsDataSessionOpen(value0: CValuesRef<*>?): Int = memScoped { get_IsDataSessionOpen(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3bb9a71u, 0xdc70u, 0x4be9u, 0xa4da7886ae8b191buL)
    }
}

interface IMbnDeviceServiceImpl {
    fun QuerySupportedCommands(requestID: COpaquePointer?): Int
    fun OpenCommandSession(requestID: COpaquePointer?): Int
    fun CloseCommandSession(requestID: COpaquePointer?): Int
    fun SetCommand(commandID: UInt, deviceServiceData: COpaquePointer?, requestID: COpaquePointer?): Int
    fun QueryCommand(commandID: UInt, deviceServiceData: COpaquePointer?, requestID: COpaquePointer?): Int
    fun OpenDataSession(requestID: COpaquePointer?): Int
    fun CloseDataSession(requestID: COpaquePointer?): Int
    fun WriteData(deviceServiceData: COpaquePointer?, requestID: COpaquePointer?): Int
    fun get_InterfaceID(InterfaceID: COpaquePointer?): Int
    fun get_DeviceServiceID(DeviceServiceID: COpaquePointer?): Int
    fun get_IsCommandSessionOpen(value0: COpaquePointer?): Int
    fun get_IsDataSessionOpen(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3bb9a71u, 0xdc70u, 0x4be9u, 0xa4da7886ae8b191buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb3bb9a71u, 0xdc70u, 0x4be9u, 0xa4da7886ae8b191buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).QuerySupportedCommands(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).OpenCommandSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).CloseCommandSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).SetCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).QueryCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).OpenDataSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).CloseDataSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).WriteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).get_InterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).get_DeviceServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).get_IsCommandSessionOpen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServiceImpl).get_IsDataSessionOpen(a0) } },
            ))
        }
    }
}

private fun abiIMbnDeviceServiceStateEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IMbnDeviceServiceStateEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSessionsStateChange(interfaceID: CPointer<*>?, stateChange: Int): Int = checkHresult(abiIMbnDeviceServiceStateEvents_3(ptr, interfaceID, stateChange))
    fun OnSessionsStateChange(interfaceID: CValuesRef<*>?, stateChange: Int): Int = memScoped { OnSessionsStateChange(interfaceID?.getPointer(this), stateChange) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d3ff196u, 0x89eeu, 0x49d8u, 0x8b6033ffddffc58duL)
    }
}

interface IMbnDeviceServiceStateEventsImpl {
    fun OnSessionsStateChange(interfaceID: COpaquePointer?, stateChange: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d3ff196u, 0x89eeu, 0x49d8u, 0x8b6033ffddffc58duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d3ff196u, 0x89eeu, 0x49d8u, 0x8b6033ffddffc58duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IMbnDeviceServiceStateEventsImpl).OnSessionsStateChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIMbnDeviceServicesContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceServicesContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnDeviceServicesContext_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnDeviceServicesContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnDeviceServicesContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumerateDeviceServices(deviceServices: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesContext_3(ptr, deviceServices))
    fun EnumerateDeviceServices(deviceServices: CValuesRef<*>?): Int = memScoped { EnumerateDeviceServices(deviceServices?.getPointer(this)) }
    fun GetDeviceService(deviceServiceID: CPointer<*>?, mbnDeviceService: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesContext_4(ptr, deviceServiceID, mbnDeviceService))
    fun GetDeviceService(deviceServiceID: CValuesRef<*>?, mbnDeviceService: CValuesRef<*>?): Int = memScoped { GetDeviceService(deviceServiceID?.getPointer(this), mbnDeviceService?.getPointer(this)) }
    fun get_MaxCommandSize(maxCommandSize: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesContext_5(ptr, maxCommandSize))
    fun get_MaxCommandSize(maxCommandSize: CValuesRef<*>?): Int = memScoped { get_MaxCommandSize(maxCommandSize?.getPointer(this)) }
    fun get_MaxDataSize(maxDataSize: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesContext_6(ptr, maxDataSize))
    fun get_MaxDataSize(maxDataSize: CValuesRef<*>?): Int = memScoped { get_MaxDataSize(maxDataSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc5ac347u, 0x1592u, 0x4068u, 0x80bb6a57580150d8uL)
    }
}

interface IMbnDeviceServicesContextImpl {
    fun EnumerateDeviceServices(deviceServices: COpaquePointer?): Int
    fun GetDeviceService(deviceServiceID: COpaquePointer?, mbnDeviceService: COpaquePointer?): Int
    fun get_MaxCommandSize(maxCommandSize: COpaquePointer?): Int
    fun get_MaxDataSize(maxDataSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc5ac347u, 0x1592u, 0x4068u, 0x80bb6a57580150d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc5ac347u, 0x1592u, 0x4068u, 0x80bb6a57580150d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesContextImpl).EnumerateDeviceServices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesContextImpl).GetDeviceService(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesContextImpl).get_MaxCommandSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesContextImpl).get_MaxDataSize(a0) } },
            ))
        }
    }
}

private fun abiIMbnDeviceServicesEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt())

private fun abiIMbnDeviceServicesEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIMbnDeviceServicesEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIMbnDeviceServicesEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4.toInt())

private fun abiIMbnDeviceServicesEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4.toInt())

private fun abiIMbnDeviceServicesEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMbnDeviceServicesEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIMbnDeviceServicesEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIMbnDeviceServicesEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIMbnDeviceServicesEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnDeviceServicesEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IMbnDeviceServicesEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnQuerySupportedCommandsComplete(deviceService: CPointer<*>?, commandIDList: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_3(ptr, deviceService, commandIDList, status, requestID))
    fun OnQuerySupportedCommandsComplete(deviceService: CValuesRef<*>?, commandIDList: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnQuerySupportedCommandsComplete(deviceService?.getPointer(this), commandIDList?.getPointer(this), status, requestID) }
    fun OnOpenCommandSessionComplete(deviceService: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_4(ptr, deviceService, status, requestID))
    fun OnOpenCommandSessionComplete(deviceService: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnOpenCommandSessionComplete(deviceService?.getPointer(this), status, requestID) }
    fun OnCloseCommandSessionComplete(deviceService: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_5(ptr, deviceService, status, requestID))
    fun OnCloseCommandSessionComplete(deviceService: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnCloseCommandSessionComplete(deviceService?.getPointer(this), status, requestID) }
    fun OnSetCommandComplete(deviceService: CPointer<*>?, responseID: UInt, deviceServiceData: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_6(ptr, deviceService, responseID, deviceServiceData, status, requestID))
    fun OnSetCommandComplete(deviceService: CValuesRef<*>?, responseID: UInt, deviceServiceData: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnSetCommandComplete(deviceService?.getPointer(this), responseID, deviceServiceData?.getPointer(this), status, requestID) }
    fun OnQueryCommandComplete(deviceService: CPointer<*>?, responseID: UInt, deviceServiceData: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_7(ptr, deviceService, responseID, deviceServiceData, status, requestID))
    fun OnQueryCommandComplete(deviceService: CValuesRef<*>?, responseID: UInt, deviceServiceData: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnQueryCommandComplete(deviceService?.getPointer(this), responseID, deviceServiceData?.getPointer(this), status, requestID) }
    fun OnEventNotification(deviceService: CPointer<*>?, eventID: UInt, deviceServiceData: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesEvents_8(ptr, deviceService, eventID, deviceServiceData))
    fun OnEventNotification(deviceService: CValuesRef<*>?, eventID: UInt, deviceServiceData: CValuesRef<*>?): Int = memScoped { OnEventNotification(deviceService?.getPointer(this), eventID, deviceServiceData?.getPointer(this)) }
    fun OnOpenDataSessionComplete(deviceService: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_9(ptr, deviceService, status, requestID))
    fun OnOpenDataSessionComplete(deviceService: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnOpenDataSessionComplete(deviceService?.getPointer(this), status, requestID) }
    fun OnCloseDataSessionComplete(deviceService: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_10(ptr, deviceService, status, requestID))
    fun OnCloseDataSessionComplete(deviceService: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnCloseDataSessionComplete(deviceService?.getPointer(this), status, requestID) }
    fun OnWriteDataComplete(deviceService: CPointer<*>?, status: Int, requestID: UInt): Int = checkHresult(abiIMbnDeviceServicesEvents_11(ptr, deviceService, status, requestID))
    fun OnWriteDataComplete(deviceService: CValuesRef<*>?, status: Int, requestID: UInt): Int = memScoped { OnWriteDataComplete(deviceService?.getPointer(this), status, requestID) }
    fun OnReadData(deviceService: CPointer<*>?, deviceServiceData: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesEvents_12(ptr, deviceService, deviceServiceData))
    fun OnReadData(deviceService: CValuesRef<*>?, deviceServiceData: CValuesRef<*>?): Int = memScoped { OnReadData(deviceService?.getPointer(this), deviceServiceData?.getPointer(this)) }
    fun OnInterfaceStateChange(interfaceID: CPointer<*>?, stateChange: Int): Int = checkHresult(abiIMbnDeviceServicesEvents_13(ptr, interfaceID, stateChange))
    fun OnInterfaceStateChange(interfaceID: CValuesRef<*>?, stateChange: Int): Int = memScoped { OnInterfaceStateChange(interfaceID?.getPointer(this), stateChange) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa900c19u, 0x6824u, 0x4e97u, 0xb76ecf239d0ca642uL)
    }
}

interface IMbnDeviceServicesEventsImpl {
    fun OnQuerySupportedCommandsComplete(deviceService: COpaquePointer?, commandIDList: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnOpenCommandSessionComplete(deviceService: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnCloseCommandSessionComplete(deviceService: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnSetCommandComplete(deviceService: COpaquePointer?, responseID: UInt, deviceServiceData: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnQueryCommandComplete(deviceService: COpaquePointer?, responseID: UInt, deviceServiceData: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnEventNotification(deviceService: COpaquePointer?, eventID: UInt, deviceServiceData: COpaquePointer?): Int
    fun OnOpenDataSessionComplete(deviceService: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnCloseDataSessionComplete(deviceService: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnWriteDataComplete(deviceService: COpaquePointer?, status: Int, requestID: UInt): Int
    fun OnReadData(deviceService: COpaquePointer?, deviceServiceData: COpaquePointer?): Int
    fun OnInterfaceStateChange(interfaceID: COpaquePointer?, stateChange: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa900c19u, 0x6824u, 0x4e97u, 0xb76ecf239d0ca642uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa900c19u, 0x6824u, 0x4e97u, 0xb76ecf239d0ca642uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnQuerySupportedCommandsComplete(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnOpenCommandSessionComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnCloseCommandSessionComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnSetCommandComplete(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnQueryCommandComplete(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnEventNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnOpenDataSessionComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnCloseDataSessionComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnWriteDataComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnReadData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IMbnDeviceServicesEventsImpl).OnInterfaceStateChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIMbnDeviceServicesManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMbnDeviceServicesManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceServicesContext(networkInterfaceID: CPointer<*>?, mbnDevicesContext: CPointer<*>?): Int = checkHresult(abiIMbnDeviceServicesManager_3(ptr, networkInterfaceID, mbnDevicesContext))
    fun GetDeviceServicesContext(networkInterfaceID: CValuesRef<*>?, mbnDevicesContext: CValuesRef<*>?): Int = memScoped { GetDeviceServicesContext(networkInterfaceID?.getPointer(this), mbnDevicesContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a26258u, 0x6811u, 0x4478u, 0xac1d13324e45e41cuL)
    }
}

interface IMbnDeviceServicesManagerImpl {
    fun GetDeviceServicesContext(networkInterfaceID: COpaquePointer?, mbnDevicesContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a26258u, 0x6811u, 0x4478u, 0xac1d13324e45e41cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20a26258u, 0x6811u, 0x4478u, 0xac1d13324e45e41cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnDeviceServicesManagerImpl).GetDeviceServicesContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIMbnInterface_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnInterface_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnInterface_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterface_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_InterfaceID(InterfaceID: CPointer<*>?): Int = checkHresult(abiIMbnInterface_3(ptr, InterfaceID))
    fun get_InterfaceID(InterfaceID: CValuesRef<*>?): Int = memScoped { get_InterfaceID(InterfaceID?.getPointer(this)) }
    fun GetInterfaceCapability(interfaceCaps: CPointer<*>?): Int = checkHresult(abiIMbnInterface_4(ptr, interfaceCaps))
    fun GetInterfaceCapability(interfaceCaps: CValuesRef<*>?): Int = memScoped { GetInterfaceCapability(interfaceCaps?.getPointer(this)) }
    fun GetSubscriberInformation(subscriberInformation: CPointer<*>?): Int = checkHresult(abiIMbnInterface_5(ptr, subscriberInformation))
    fun GetSubscriberInformation(subscriberInformation: CValuesRef<*>?): Int = memScoped { GetSubscriberInformation(subscriberInformation?.getPointer(this)) }
    fun GetReadyState(readyState: CPointer<*>?): Int = checkHresult(abiIMbnInterface_6(ptr, readyState))
    fun GetReadyState(readyState: CValuesRef<*>?): Int = memScoped { GetReadyState(readyState?.getPointer(this)) }
    fun InEmergencyMode(emergencyMode: CPointer<*>?): Int = checkHresult(abiIMbnInterface_7(ptr, emergencyMode))
    fun InEmergencyMode(emergencyMode: CValuesRef<*>?): Int = memScoped { InEmergencyMode(emergencyMode?.getPointer(this)) }
    fun GetHomeProvider(homeProvider: CPointer<*>?): Int = checkHresult(abiIMbnInterface_8(ptr, homeProvider))
    fun GetHomeProvider(homeProvider: CValuesRef<*>?): Int = memScoped { GetHomeProvider(homeProvider?.getPointer(this)) }
    fun GetPreferredProviders(preferredProviders: CPointer<*>?): Int = checkHresult(abiIMbnInterface_9(ptr, preferredProviders))
    fun GetPreferredProviders(preferredProviders: CValuesRef<*>?): Int = memScoped { GetPreferredProviders(preferredProviders?.getPointer(this)) }
    fun SetPreferredProviders(preferredProviders: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnInterface_10(ptr, preferredProviders, requestID))
    fun SetPreferredProviders(preferredProviders: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetPreferredProviders(preferredProviders?.getPointer(this), requestID?.getPointer(this)) }
    fun GetVisibleProviders(age: CPointer<*>?, visibleProviders: CPointer<*>?): Int = checkHresult(abiIMbnInterface_11(ptr, age, visibleProviders))
    fun GetVisibleProviders(age: CValuesRef<*>?, visibleProviders: CValuesRef<*>?): Int = memScoped { GetVisibleProviders(age?.getPointer(this), visibleProviders?.getPointer(this)) }
    fun ScanNetwork(requestID: CPointer<*>?): Int = checkHresult(abiIMbnInterface_12(ptr, requestID))
    fun ScanNetwork(requestID: CValuesRef<*>?): Int = memScoped { ScanNetwork(requestID?.getPointer(this)) }
    fun GetConnection(mbnConnection: CPointer<*>?): Int = checkHresult(abiIMbnInterface_13(ptr, mbnConnection))
    fun GetConnection(mbnConnection: CValuesRef<*>?): Int = memScoped { GetConnection(mbnConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2001u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnInterfaceImpl {
    fun get_InterfaceID(InterfaceID: COpaquePointer?): Int
    fun GetInterfaceCapability(interfaceCaps: COpaquePointer?): Int
    fun GetSubscriberInformation(subscriberInformation: COpaquePointer?): Int
    fun GetReadyState(readyState: COpaquePointer?): Int
    fun InEmergencyMode(emergencyMode: COpaquePointer?): Int
    fun GetHomeProvider(homeProvider: COpaquePointer?): Int
    fun GetPreferredProviders(preferredProviders: COpaquePointer?): Int
    fun SetPreferredProviders(preferredProviders: COpaquePointer?, requestID: COpaquePointer?): Int
    fun GetVisibleProviders(age: COpaquePointer?, visibleProviders: COpaquePointer?): Int
    fun ScanNetwork(requestID: COpaquePointer?): Int
    fun GetConnection(mbnConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2001u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2001u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).get_InterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetInterfaceCapability(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetSubscriberInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetReadyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).InEmergencyMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetHomeProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetPreferredProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).SetPreferredProviders(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetVisibleProviders(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).ScanNetwork(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceImpl).GetConnection(a0) } },
            ))
        }
    }
}

private fun abiIMbnInterfaceEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnInterfaceEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IMbnInterfaceEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnInterfaceCapabilityAvailable(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_3(ptr, newInterface))
    fun OnInterfaceCapabilityAvailable(newInterface: CValuesRef<*>?): Int = memScoped { OnInterfaceCapabilityAvailable(newInterface?.getPointer(this)) }
    fun OnSubscriberInformationChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_4(ptr, newInterface))
    fun OnSubscriberInformationChange(newInterface: CValuesRef<*>?): Int = memScoped { OnSubscriberInformationChange(newInterface?.getPointer(this)) }
    fun OnReadyStateChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_5(ptr, newInterface))
    fun OnReadyStateChange(newInterface: CValuesRef<*>?): Int = memScoped { OnReadyStateChange(newInterface?.getPointer(this)) }
    fun OnEmergencyModeChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_6(ptr, newInterface))
    fun OnEmergencyModeChange(newInterface: CValuesRef<*>?): Int = memScoped { OnEmergencyModeChange(newInterface?.getPointer(this)) }
    fun OnHomeProviderAvailable(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_7(ptr, newInterface))
    fun OnHomeProviderAvailable(newInterface: CValuesRef<*>?): Int = memScoped { OnHomeProviderAvailable(newInterface?.getPointer(this)) }
    fun OnPreferredProvidersChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceEvents_8(ptr, newInterface))
    fun OnPreferredProvidersChange(newInterface: CValuesRef<*>?): Int = memScoped { OnPreferredProvidersChange(newInterface?.getPointer(this)) }
    fun OnSetPreferredProvidersComplete(newInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnInterfaceEvents_9(ptr, newInterface, requestID, status))
    fun OnSetPreferredProvidersComplete(newInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetPreferredProvidersComplete(newInterface?.getPointer(this), requestID, status) }
    fun OnScanNetworkComplete(newInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnInterfaceEvents_10(ptr, newInterface, requestID, status))
    fun OnScanNetworkComplete(newInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnScanNetworkComplete(newInterface?.getPointer(this), requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2002u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnInterfaceEventsImpl {
    fun OnInterfaceCapabilityAvailable(newInterface: COpaquePointer?): Int
    fun OnSubscriberInformationChange(newInterface: COpaquePointer?): Int
    fun OnReadyStateChange(newInterface: COpaquePointer?): Int
    fun OnEmergencyModeChange(newInterface: COpaquePointer?): Int
    fun OnHomeProviderAvailable(newInterface: COpaquePointer?): Int
    fun OnPreferredProvidersChange(newInterface: COpaquePointer?): Int
    fun OnSetPreferredProvidersComplete(newInterface: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnScanNetworkComplete(newInterface: COpaquePointer?, requestID: UInt, status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2002u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2002u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnInterfaceCapabilityAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnSubscriberInformationChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnReadyStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnEmergencyModeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnHomeProviderAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnPreferredProvidersChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnSetPreferredProvidersComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnInterfaceEventsImpl).OnScanNetworkComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMbnInterfaceManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnInterfaceManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnInterfaceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInterface(interfaceID: CPointer<*>?, mbnInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceManager_3(ptr, interfaceID, mbnInterface))
    fun GetInterface(interfaceID: CValuesRef<*>?, mbnInterface: CValuesRef<*>?): Int = memScoped { GetInterface(interfaceID?.getPointer(this), mbnInterface?.getPointer(this)) }
    fun GetInterfaces(mbnInterfaces: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceManager_4(ptr, mbnInterfaces))
    fun GetInterfaces(mbnInterfaces: CValuesRef<*>?): Int = memScoped { GetInterfaces(mbnInterfaces?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201bu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnInterfaceManagerImpl {
    fun GetInterface(interfaceID: COpaquePointer?, mbnInterface: COpaquePointer?): Int
    fun GetInterfaces(mbnInterfaces: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201bu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201bu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceManagerImpl).GetInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceManagerImpl).GetInterfaces(a0) } },
            ))
        }
    }
}

private fun abiIMbnInterfaceManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnInterfaceManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnInterfaceManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnInterfaceArrival(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceManagerEvents_3(ptr, newInterface))
    fun OnInterfaceArrival(newInterface: CValuesRef<*>?): Int = memScoped { OnInterfaceArrival(newInterface?.getPointer(this)) }
    fun OnInterfaceRemoval(oldInterface: CPointer<*>?): Int = checkHresult(abiIMbnInterfaceManagerEvents_4(ptr, oldInterface))
    fun OnInterfaceRemoval(oldInterface: CValuesRef<*>?): Int = memScoped { OnInterfaceRemoval(oldInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201cu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnInterfaceManagerEventsImpl {
    fun OnInterfaceArrival(newInterface: COpaquePointer?): Int
    fun OnInterfaceRemoval(oldInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201cu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201cu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceManagerEventsImpl).OnInterfaceArrival(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnInterfaceManagerEventsImpl).OnInterfaceRemoval(a0) } },
            ))
        }
    }
}

private fun abiIMbnMultiCarrier_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnMultiCarrier_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnMultiCarrier_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnMultiCarrier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnMultiCarrier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnMultiCarrier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnMultiCarrier(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHomeProvider(homeProvider: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_3(ptr, homeProvider, requestID))
    fun SetHomeProvider(homeProvider: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetHomeProvider(homeProvider?.getPointer(this), requestID?.getPointer(this)) }
    fun GetPreferredProviders(preferredMulticarrierProviders: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_4(ptr, preferredMulticarrierProviders))
    fun GetPreferredProviders(preferredMulticarrierProviders: CValuesRef<*>?): Int = memScoped { GetPreferredProviders(preferredMulticarrierProviders?.getPointer(this)) }
    fun GetVisibleProviders(age: CPointer<*>?, visibleProviders: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_5(ptr, age, visibleProviders))
    fun GetVisibleProviders(age: CValuesRef<*>?, visibleProviders: CValuesRef<*>?): Int = memScoped { GetVisibleProviders(age?.getPointer(this), visibleProviders?.getPointer(this)) }
    fun GetSupportedCellularClasses(cellularClasses: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_6(ptr, cellularClasses))
    fun GetSupportedCellularClasses(cellularClasses: CValuesRef<*>?): Int = memScoped { GetSupportedCellularClasses(cellularClasses?.getPointer(this)) }
    fun GetCurrentCellularClass(currentCellularClass: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_7(ptr, currentCellularClass))
    fun GetCurrentCellularClass(currentCellularClass: CValuesRef<*>?): Int = memScoped { GetCurrentCellularClass(currentCellularClass?.getPointer(this)) }
    fun ScanNetwork(requestID: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrier_8(ptr, requestID))
    fun ScanNetwork(requestID: CValuesRef<*>?): Int = memScoped { ScanNetwork(requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2020u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnMultiCarrierImpl {
    fun SetHomeProvider(homeProvider: COpaquePointer?, requestID: COpaquePointer?): Int
    fun GetPreferredProviders(preferredMulticarrierProviders: COpaquePointer?): Int
    fun GetVisibleProviders(age: COpaquePointer?, visibleProviders: COpaquePointer?): Int
    fun GetSupportedCellularClasses(cellularClasses: COpaquePointer?): Int
    fun GetCurrentCellularClass(currentCellularClass: COpaquePointer?): Int
    fun ScanNetwork(requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2020u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2020u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).SetHomeProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).GetPreferredProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).GetVisibleProviders(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).GetSupportedCellularClasses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).GetCurrentCellularClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierImpl).ScanNetwork(a0) } },
            ))
        }
    }
}

private fun abiIMbnMultiCarrierEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnMultiCarrierEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnMultiCarrierEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnMultiCarrierEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnMultiCarrierEvents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnMultiCarrierEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSetHomeProviderComplete(mbnInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnMultiCarrierEvents_3(ptr, mbnInterface, requestID, status))
    fun OnSetHomeProviderComplete(mbnInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetHomeProviderComplete(mbnInterface?.getPointer(this), requestID, status) }
    fun OnCurrentCellularClassChange(mbnInterface: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrierEvents_4(ptr, mbnInterface))
    fun OnCurrentCellularClassChange(mbnInterface: CValuesRef<*>?): Int = memScoped { OnCurrentCellularClassChange(mbnInterface?.getPointer(this)) }
    fun OnPreferredProvidersChange(mbnInterface: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrierEvents_5(ptr, mbnInterface))
    fun OnPreferredProvidersChange(mbnInterface: CValuesRef<*>?): Int = memScoped { OnPreferredProvidersChange(mbnInterface?.getPointer(this)) }
    fun OnScanNetworkComplete(mbnInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnMultiCarrierEvents_6(ptr, mbnInterface, requestID, status))
    fun OnScanNetworkComplete(mbnInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnScanNetworkComplete(mbnInterface?.getPointer(this), requestID, status) }
    fun OnInterfaceCapabilityChange(mbnInterface: CPointer<*>?): Int = checkHresult(abiIMbnMultiCarrierEvents_7(ptr, mbnInterface))
    fun OnInterfaceCapabilityChange(mbnInterface: CValuesRef<*>?): Int = memScoped { OnInterfaceCapabilityChange(mbnInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdddab6u, 0x2021u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnMultiCarrierEventsImpl {
    fun OnSetHomeProviderComplete(mbnInterface: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnCurrentCellularClassChange(mbnInterface: COpaquePointer?): Int
    fun OnPreferredProvidersChange(mbnInterface: COpaquePointer?): Int
    fun OnScanNetworkComplete(mbnInterface: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnInterfaceCapabilityChange(mbnInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdddab6u, 0x2021u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcdddab6u, 0x2021u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnMultiCarrierEventsImpl).OnSetHomeProviderComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierEventsImpl).OnCurrentCellularClassChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierEventsImpl).OnPreferredProvidersChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnMultiCarrierEventsImpl).OnScanNetworkComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnMultiCarrierEventsImpl).OnInterfaceCapabilityChange(a0) } },
            ))
        }
    }
}

private fun abiIMbnPin_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPin_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPin_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPin_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnPin_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnPin_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnPin_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMbnPin_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMbnPin_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnPin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_PinType(PinType: CPointer<*>?): Int = checkHresult(abiIMbnPin_3(ptr, PinType))
    fun get_PinType(PinType: CValuesRef<*>?): Int = memScoped { get_PinType(PinType?.getPointer(this)) }
    fun get_PinFormat(PinFormat: CPointer<*>?): Int = checkHresult(abiIMbnPin_4(ptr, PinFormat))
    fun get_PinFormat(PinFormat: CValuesRef<*>?): Int = memScoped { get_PinFormat(PinFormat?.getPointer(this)) }
    fun get_PinLengthMin(PinLengthMin: CPointer<*>?): Int = checkHresult(abiIMbnPin_5(ptr, PinLengthMin))
    fun get_PinLengthMin(PinLengthMin: CValuesRef<*>?): Int = memScoped { get_PinLengthMin(PinLengthMin?.getPointer(this)) }
    fun get_PinLengthMax(PinLengthMax: CPointer<*>?): Int = checkHresult(abiIMbnPin_6(ptr, PinLengthMax))
    fun get_PinLengthMax(PinLengthMax: CValuesRef<*>?): Int = memScoped { get_PinLengthMax(PinLengthMax?.getPointer(this)) }
    fun get_PinMode(PinMode: CPointer<*>?): Int = checkHresult(abiIMbnPin_7(ptr, PinMode))
    fun get_PinMode(PinMode: CValuesRef<*>?): Int = memScoped { get_PinMode(PinMode?.getPointer(this)) }
    fun Enable(pin: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnPin_8(ptr, pin, requestID))
    fun Enable(pin: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Enable(pin?.getPointer(this), requestID?.getPointer(this)) }
    fun Disable(pin: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnPin_9(ptr, pin, requestID))
    fun Disable(pin: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Disable(pin?.getPointer(this), requestID?.getPointer(this)) }
    fun Enter(pin: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnPin_10(ptr, pin, requestID))
    fun Enter(pin: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Enter(pin?.getPointer(this), requestID?.getPointer(this)) }
    fun Change(pin: CPointer<*>?, newPin: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnPin_11(ptr, pin, newPin, requestID))
    fun Change(pin: CValuesRef<*>?, newPin: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Change(pin?.getPointer(this), newPin?.getPointer(this), requestID?.getPointer(this)) }
    fun Unblock(puk: CPointer<*>?, newPin: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnPin_12(ptr, puk, newPin, requestID))
    fun Unblock(puk: CValuesRef<*>?, newPin: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Unblock(puk?.getPointer(this), newPin?.getPointer(this), requestID?.getPointer(this)) }
    fun GetPinManager(pinManager: CPointer<*>?): Int = checkHresult(abiIMbnPin_13(ptr, pinManager))
    fun GetPinManager(pinManager: CValuesRef<*>?): Int = memScoped { GetPinManager(pinManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2007u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnPinImpl {
    fun get_PinType(PinType: COpaquePointer?): Int
    fun get_PinFormat(PinFormat: COpaquePointer?): Int
    fun get_PinLengthMin(PinLengthMin: COpaquePointer?): Int
    fun get_PinLengthMax(PinLengthMax: COpaquePointer?): Int
    fun get_PinMode(PinMode: COpaquePointer?): Int
    fun Enable(pin: COpaquePointer?, requestID: COpaquePointer?): Int
    fun Disable(pin: COpaquePointer?, requestID: COpaquePointer?): Int
    fun Enter(pin: COpaquePointer?, requestID: COpaquePointer?): Int
    fun Change(pin: COpaquePointer?, newPin: COpaquePointer?, requestID: COpaquePointer?): Int
    fun Unblock(puk: COpaquePointer?, newPin: COpaquePointer?, requestID: COpaquePointer?): Int
    fun GetPinManager(pinManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2007u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2007u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).get_PinType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).get_PinFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).get_PinLengthMin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).get_PinLengthMax(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).get_PinMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).Enable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).Disable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).Enter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).Change(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).Unblock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinImpl).GetPinManager(a0) } },
            ))
        }
    }
}

private fun abiIMbnPinEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

private fun abiIMbnPinEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

private fun abiIMbnPinEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

private fun abiIMbnPinEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

private fun abiIMbnPinEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

open class IMbnPinEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEnableComplete(pin: CPointer<*>?, pinInfo: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinEvents_3(ptr, pin, pinInfo, requestID, status))
    fun OnEnableComplete(pin: CValuesRef<*>?, pinInfo: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnEnableComplete(pin?.getPointer(this), pinInfo?.getPointer(this), requestID, status) }
    fun OnDisableComplete(pin: CPointer<*>?, pinInfo: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinEvents_4(ptr, pin, pinInfo, requestID, status))
    fun OnDisableComplete(pin: CValuesRef<*>?, pinInfo: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnDisableComplete(pin?.getPointer(this), pinInfo?.getPointer(this), requestID, status) }
    fun OnEnterComplete(Pin: CPointer<*>?, pinInfo: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinEvents_5(ptr, Pin, pinInfo, requestID, status))
    fun OnEnterComplete(Pin: CValuesRef<*>?, pinInfo: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnEnterComplete(Pin?.getPointer(this), pinInfo?.getPointer(this), requestID, status) }
    fun OnChangeComplete(Pin: CPointer<*>?, pinInfo: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinEvents_6(ptr, Pin, pinInfo, requestID, status))
    fun OnChangeComplete(Pin: CValuesRef<*>?, pinInfo: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnChangeComplete(Pin?.getPointer(this), pinInfo?.getPointer(this), requestID, status) }
    fun OnUnblockComplete(Pin: CPointer<*>?, pinInfo: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinEvents_7(ptr, Pin, pinInfo, requestID, status))
    fun OnUnblockComplete(Pin: CValuesRef<*>?, pinInfo: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnUnblockComplete(Pin?.getPointer(this), pinInfo?.getPointer(this), requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2008u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnPinEventsImpl {
    fun OnEnableComplete(pin: COpaquePointer?, pinInfo: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnDisableComplete(pin: COpaquePointer?, pinInfo: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnEnterComplete(Pin: COpaquePointer?, pinInfo: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnChangeComplete(Pin: COpaquePointer?, pinInfo: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnUnblockComplete(Pin: COpaquePointer?, pinInfo: COpaquePointer?, requestID: UInt, status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2008u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2008u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IMbnPinEventsImpl).OnEnableComplete(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IMbnPinEventsImpl).OnDisableComplete(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IMbnPinEventsImpl).OnEnterComplete(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IMbnPinEventsImpl).OnChangeComplete(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IMbnPinEventsImpl).OnUnblockComplete(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMbnPinManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPinManager_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMbnPinManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnPinManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPinList(pinList: CPointer<*>?): Int = checkHresult(abiIMbnPinManager_3(ptr, pinList))
    fun GetPinList(pinList: CValuesRef<*>?): Int = memScoped { GetPinList(pinList?.getPointer(this)) }
    fun GetPin(pinType: Int, pin: CPointer<*>?): Int = checkHresult(abiIMbnPinManager_4(ptr, pinType, pin))
    fun GetPin(pinType: Int, pin: CValuesRef<*>?): Int = memScoped { GetPin(pinType, pin?.getPointer(this)) }
    fun GetPinState(requestID: CPointer<*>?): Int = checkHresult(abiIMbnPinManager_5(ptr, requestID))
    fun GetPinState(requestID: CValuesRef<*>?): Int = memScoped { GetPinState(requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2005u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnPinManagerImpl {
    fun GetPinList(pinList: COpaquePointer?): Int
    fun GetPin(pinType: Int, pin: COpaquePointer?): Int
    fun GetPinState(requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2005u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2005u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinManagerImpl).GetPinList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMbnPinManagerImpl).GetPin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinManagerImpl).GetPinState(a0) } },
            ))
        }
    }
}

private fun abiIMbnPinManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnPinManagerEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<MBN_PIN_INFO>, a2: UInt, a3: Int): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<MBN_PIN_INFO>()), a2.toInt(), a3) }

open class IMbnPinManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPinListAvailable(pinManager: CPointer<*>?): Int = checkHresult(abiIMbnPinManagerEvents_3(ptr, pinManager))
    fun OnPinListAvailable(pinManager: CValuesRef<*>?): Int = memScoped { OnPinListAvailable(pinManager?.getPointer(this)) }
    fun OnGetPinStateComplete(pinManager: CPointer<*>?, pinInfo: CValue<MBN_PIN_INFO>, requestID: UInt, status: Int): Int = checkHresult(abiIMbnPinManagerEvents_4(ptr, pinManager, pinInfo, requestID, status))
    fun OnGetPinStateComplete(pinManager: CValuesRef<*>?, pinInfo: CValue<MBN_PIN_INFO>, requestID: UInt, status: Int): Int = memScoped { OnGetPinStateComplete(pinManager?.getPointer(this), pinInfo, requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2006u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnPinManagerEventsImpl {
    fun OnPinListAvailable(pinManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2006u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2006u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnPinManagerEventsImpl).OnPinListAvailable(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMbnRadio_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRadio_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRadio_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IMbnRadio(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SoftwareRadioState(SoftwareRadioState: CPointer<*>?): Int = checkHresult(abiIMbnRadio_3(ptr, SoftwareRadioState))
    fun get_SoftwareRadioState(SoftwareRadioState: CValuesRef<*>?): Int = memScoped { get_SoftwareRadioState(SoftwareRadioState?.getPointer(this)) }
    fun get_HardwareRadioState(HardwareRadioState: CPointer<*>?): Int = checkHresult(abiIMbnRadio_4(ptr, HardwareRadioState))
    fun get_HardwareRadioState(HardwareRadioState: CValuesRef<*>?): Int = memScoped { get_HardwareRadioState(HardwareRadioState?.getPointer(this)) }
    fun SetSoftwareRadioState(radioState: Int, requestID: CPointer<*>?): Int = checkHresult(abiIMbnRadio_5(ptr, radioState, requestID))
    fun SetSoftwareRadioState(radioState: Int, requestID: CValuesRef<*>?): Int = memScoped { SetSoftwareRadioState(radioState, requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccccab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnRadioImpl {
    fun get_SoftwareRadioState(SoftwareRadioState: COpaquePointer?): Int
    fun get_HardwareRadioState(HardwareRadioState: COpaquePointer?): Int
    fun SetSoftwareRadioState(radioState: Int, requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccccab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdccccab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRadioImpl).get_SoftwareRadioState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRadioImpl).get_HardwareRadioState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMbnRadioImpl).SetSoftwareRadioState(a0, a1) } },
            ))
        }
    }
}

private fun abiIMbnRadioEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRadioEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IMbnRadioEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnRadioStateChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnRadioEvents_3(ptr, newInterface))
    fun OnRadioStateChange(newInterface: CValuesRef<*>?): Int = memScoped { OnRadioStateChange(newInterface?.getPointer(this)) }
    fun OnSetSoftwareRadioStateComplete(newInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnRadioEvents_4(ptr, newInterface, requestID, status))
    fun OnSetSoftwareRadioStateComplete(newInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetSoftwareRadioStateComplete(newInterface?.getPointer(this), requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdddab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnRadioEventsImpl {
    fun OnRadioStateChange(newInterface: COpaquePointer?): Int
    fun OnSetSoftwareRadioStateComplete(newInterface: COpaquePointer?, requestID: UInt, status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdddab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcdddab6u, 0x201fu, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRadioEventsImpl).OnRadioStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnRadioEventsImpl).OnSetSoftwareRadioStateComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMbnRegistration_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistration_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

open class IMbnRegistration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRegisterState(registerState: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_3(ptr, registerState))
    fun GetRegisterState(registerState: CValuesRef<*>?): Int = memScoped { GetRegisterState(registerState?.getPointer(this)) }
    fun GetRegisterMode(registerMode: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_4(ptr, registerMode))
    fun GetRegisterMode(registerMode: CValuesRef<*>?): Int = memScoped { GetRegisterMode(registerMode?.getPointer(this)) }
    fun GetProviderID(providerID: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_5(ptr, providerID))
    fun GetProviderID(providerID: CValuesRef<*>?): Int = memScoped { GetProviderID(providerID?.getPointer(this)) }
    fun GetProviderName(providerName: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_6(ptr, providerName))
    fun GetProviderName(providerName: CValuesRef<*>?): Int = memScoped { GetProviderName(providerName?.getPointer(this)) }
    fun GetRoamingText(roamingText: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_7(ptr, roamingText))
    fun GetRoamingText(roamingText: CValuesRef<*>?): Int = memScoped { GetRoamingText(roamingText?.getPointer(this)) }
    fun GetAvailableDataClasses(availableDataClasses: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_8(ptr, availableDataClasses))
    fun GetAvailableDataClasses(availableDataClasses: CValuesRef<*>?): Int = memScoped { GetAvailableDataClasses(availableDataClasses?.getPointer(this)) }
    fun GetCurrentDataClass(currentDataClass: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_9(ptr, currentDataClass))
    fun GetCurrentDataClass(currentDataClass: CValuesRef<*>?): Int = memScoped { GetCurrentDataClass(currentDataClass?.getPointer(this)) }
    fun GetRegistrationNetworkError(registrationNetworkError: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_10(ptr, registrationNetworkError))
    fun GetRegistrationNetworkError(registrationNetworkError: CValuesRef<*>?): Int = memScoped { GetRegistrationNetworkError(registrationNetworkError?.getPointer(this)) }
    fun GetPacketAttachNetworkError(packetAttachNetworkError: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_11(ptr, packetAttachNetworkError))
    fun GetPacketAttachNetworkError(packetAttachNetworkError: CValuesRef<*>?): Int = memScoped { GetPacketAttachNetworkError(packetAttachNetworkError?.getPointer(this)) }
    fun SetRegisterMode(registerMode: Int, providerID: CPointer<*>?, dataClass: UInt, requestID: CPointer<*>?): Int = checkHresult(abiIMbnRegistration_12(ptr, registerMode, providerID, dataClass, requestID))
    fun SetRegisterMode(registerMode: Int, providerID: CValuesRef<*>?, dataClass: UInt, requestID: CValuesRef<*>?): Int = memScoped { SetRegisterMode(registerMode, providerID?.getPointer(this), dataClass, requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2009u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnRegistrationImpl {
    fun GetRegisterState(registerState: COpaquePointer?): Int
    fun GetRegisterMode(registerMode: COpaquePointer?): Int
    fun GetProviderID(providerID: COpaquePointer?): Int
    fun GetProviderName(providerName: COpaquePointer?): Int
    fun GetRoamingText(roamingText: COpaquePointer?): Int
    fun GetAvailableDataClasses(availableDataClasses: COpaquePointer?): Int
    fun GetCurrentDataClass(currentDataClass: COpaquePointer?): Int
    fun GetRegistrationNetworkError(registrationNetworkError: COpaquePointer?): Int
    fun GetPacketAttachNetworkError(packetAttachNetworkError: COpaquePointer?): Int
    fun SetRegisterMode(registerMode: Int, providerID: COpaquePointer?, dataClass: UInt, requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2009u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2009u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetRegisterState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetRegisterMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetProviderID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetRoamingText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetAvailableDataClasses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetCurrentDataClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetRegistrationNetworkError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).GetPacketAttachNetworkError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationImpl).SetRegisterMode(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMbnRegistrationEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistrationEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistrationEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnRegistrationEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IMbnRegistrationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnRegisterModeAvailable(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnRegistrationEvents_3(ptr, newInterface))
    fun OnRegisterModeAvailable(newInterface: CValuesRef<*>?): Int = memScoped { OnRegisterModeAvailable(newInterface?.getPointer(this)) }
    fun OnRegisterStateChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnRegistrationEvents_4(ptr, newInterface))
    fun OnRegisterStateChange(newInterface: CValuesRef<*>?): Int = memScoped { OnRegisterStateChange(newInterface?.getPointer(this)) }
    fun OnPacketServiceStateChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnRegistrationEvents_5(ptr, newInterface))
    fun OnPacketServiceStateChange(newInterface: CValuesRef<*>?): Int = memScoped { OnPacketServiceStateChange(newInterface?.getPointer(this)) }
    fun OnSetRegisterModeComplete(newInterface: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnRegistrationEvents_6(ptr, newInterface, requestID, status))
    fun OnSetRegisterModeComplete(newInterface: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetRegisterModeComplete(newInterface?.getPointer(this), requestID, status) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200au, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnRegistrationEventsImpl {
    fun OnRegisterModeAvailable(newInterface: COpaquePointer?): Int
    fun OnRegisterStateChange(newInterface: COpaquePointer?): Int
    fun OnPacketServiceStateChange(newInterface: COpaquePointer?): Int
    fun OnSetRegisterModeComplete(newInterface: COpaquePointer?, requestID: UInt, status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x200au, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x200au, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationEventsImpl).OnRegisterModeAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationEventsImpl).OnRegisterStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnRegistrationEventsImpl).OnPacketServiceStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnRegistrationEventsImpl).OnSetRegisterModeComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMbnServiceActivation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMbnServiceActivation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(vendorSpecificData: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnServiceActivation_3(ptr, vendorSpecificData, requestID))
    fun Activate(vendorSpecificData: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { Activate(vendorSpecificData?.getPointer(this), requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2017u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnServiceActivationImpl {
    fun Activate(vendorSpecificData: COpaquePointer?, requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2017u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2017u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnServiceActivationImpl).Activate(a0, a1) } },
            ))
        }
    }
}

private fun abiIMbnServiceActivationEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4.toInt())

open class IMbnServiceActivationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnActivationComplete(serviceActivation: CPointer<*>?, vendorSpecificData: CPointer<*>?, requestID: UInt, status: Int, networkError: UInt): Int = checkHresult(abiIMbnServiceActivationEvents_3(ptr, serviceActivation, vendorSpecificData, requestID, status, networkError))
    fun OnActivationComplete(serviceActivation: CValuesRef<*>?, vendorSpecificData: CValuesRef<*>?, requestID: UInt, status: Int, networkError: UInt): Int = memScoped { OnActivationComplete(serviceActivation?.getPointer(this), vendorSpecificData?.getPointer(this), requestID, status, networkError) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2018u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnServiceActivationEventsImpl {
    fun OnActivationComplete(serviceActivation: COpaquePointer?, vendorSpecificData: COpaquePointer?, requestID: UInt, status: Int, networkError: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2018u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2018u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IMbnServiceActivationEventsImpl).OnActivationComplete(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMbnSignal_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSignal_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSignal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSignalStrength(signalStrength: CPointer<*>?): Int = checkHresult(abiIMbnSignal_3(ptr, signalStrength))
    fun GetSignalStrength(signalStrength: CValuesRef<*>?): Int = memScoped { GetSignalStrength(signalStrength?.getPointer(this)) }
    fun GetSignalError(signalError: CPointer<*>?): Int = checkHresult(abiIMbnSignal_4(ptr, signalError))
    fun GetSignalError(signalError: CValuesRef<*>?): Int = memScoped { GetSignalError(signalError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2003u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSignalImpl {
    fun GetSignalStrength(signalStrength: COpaquePointer?): Int
    fun GetSignalError(signalError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2003u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2003u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSignalImpl).GetSignalStrength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSignalImpl).GetSignalError(a0) } },
            ))
        }
    }
}

private fun abiIMbnSignalEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSignalEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSignalStateChange(newInterface: CPointer<*>?): Int = checkHresult(abiIMbnSignalEvents_3(ptr, newInterface))
    fun OnSignalStateChange(newInterface: CValuesRef<*>?): Int = memScoped { OnSignalStateChange(newInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2004u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSignalEventsImpl {
    fun OnSignalStateChange(newInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2004u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2004u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSignalEventsImpl).OnSignalStateChange(a0) } },
            ))
        }
    }
}

private fun abiIMbnSms_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSms_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnSms_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMbnSms_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3.toInt(), address(a4), address(a5))

private fun abiIMbnSms_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnSms_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMbnSms_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnSms_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSms(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSmsConfiguration(smsConfiguration: CPointer<*>?): Int = checkHresult(abiIMbnSms_3(ptr, smsConfiguration))
    fun GetSmsConfiguration(smsConfiguration: CValuesRef<*>?): Int = memScoped { GetSmsConfiguration(smsConfiguration?.getPointer(this)) }
    fun SetSmsConfiguration(smsConfiguration: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_4(ptr, smsConfiguration, requestID))
    fun SetSmsConfiguration(smsConfiguration: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetSmsConfiguration(smsConfiguration?.getPointer(this), requestID?.getPointer(this)) }
    fun SmsSendPdu(pduData: CPointer<*>?, size: UByte, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_5(ptr, pduData, size, requestID))
    fun SmsSendPdu(pduData: CValuesRef<*>?, size: UByte, requestID: CValuesRef<*>?): Int = memScoped { SmsSendPdu(pduData?.getPointer(this), size, requestID?.getPointer(this)) }
    fun SmsSendCdma(address0: CPointer<*>?, encoding: Int, language: Int, sizeInCharacters: UInt, message: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_6(ptr, address0, encoding, language, sizeInCharacters, message, requestID))
    fun SmsSendCdma(address0: CValuesRef<*>?, encoding: Int, language: Int, sizeInCharacters: UInt, message: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SmsSendCdma(address0?.getPointer(this), encoding, language, sizeInCharacters, message?.getPointer(this), requestID?.getPointer(this)) }
    fun SmsSendCdmaPdu(message: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_7(ptr, message, requestID))
    fun SmsSendCdmaPdu(message: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SmsSendCdmaPdu(message?.getPointer(this), requestID?.getPointer(this)) }
    fun SmsRead(smsFilter: CPointer<*>?, smsFormat: Int, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_8(ptr, smsFilter, smsFormat, requestID))
    fun SmsRead(smsFilter: CValuesRef<*>?, smsFormat: Int, requestID: CValuesRef<*>?): Int = memScoped { SmsRead(smsFilter?.getPointer(this), smsFormat, requestID?.getPointer(this)) }
    fun SmsDelete(smsFilter: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnSms_9(ptr, smsFilter, requestID))
    fun SmsDelete(smsFilter: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SmsDelete(smsFilter?.getPointer(this), requestID?.getPointer(this)) }
    fun GetSmsStatus(smsStatusInfo: CPointer<*>?): Int = checkHresult(abiIMbnSms_10(ptr, smsStatusInfo))
    fun GetSmsStatus(smsStatusInfo: CValuesRef<*>?): Int = memScoped { GetSmsStatus(smsStatusInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2015u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSmsImpl {
    fun GetSmsConfiguration(smsConfiguration: COpaquePointer?): Int
    fun SetSmsConfiguration(smsConfiguration: COpaquePointer?, requestID: COpaquePointer?): Int
    fun SmsSendPdu(pduData: COpaquePointer?, size: UByte, requestID: COpaquePointer?): Int
    fun SmsSendCdma(address0: COpaquePointer?, encoding: Int, language: Int, sizeInCharacters: UInt, message: COpaquePointer?, requestID: COpaquePointer?): Int
    fun SmsSendCdmaPdu(message: COpaquePointer?, requestID: COpaquePointer?): Int
    fun SmsRead(smsFilter: COpaquePointer?, smsFormat: Int, requestID: COpaquePointer?): Int
    fun SmsDelete(smsFilter: COpaquePointer?, requestID: COpaquePointer?): Int
    fun GetSmsStatus(smsStatusInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2015u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2015u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).GetSmsConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SetSmsConfiguration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SmsSendPdu(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SmsSendCdma(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SmsSendCdmaPdu(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SmsRead(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).SmsDelete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsImpl).GetSmsStatus(a0) } },
            ))
        }
    }
}

private fun abiIMbnSmsConfiguration_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsConfiguration_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsConfiguration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsConfiguration_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IMbnSmsConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ServiceCenterAddress(scAddress: CPointer<*>?): Int = checkHresult(abiIMbnSmsConfiguration_3(ptr, scAddress))
    fun get_ServiceCenterAddress(scAddress: CValuesRef<*>?): Int = memScoped { get_ServiceCenterAddress(scAddress?.getPointer(this)) }
    fun put_ServiceCenterAddress(scAddress: CPointer<*>?): Int = checkHresult(abiIMbnSmsConfiguration_4(ptr, scAddress))
    fun put_ServiceCenterAddress(scAddress: CValuesRef<*>?): Int = memScoped { put_ServiceCenterAddress(scAddress?.getPointer(this)) }
    fun get_MaxMessageIndex(index: CPointer<*>?): Int = checkHresult(abiIMbnSmsConfiguration_5(ptr, index))
    fun get_MaxMessageIndex(index: CValuesRef<*>?): Int = memScoped { get_MaxMessageIndex(index?.getPointer(this)) }
    fun get_CdmaShortMsgSize(shortMsgSize: CPointer<*>?): Int = checkHresult(abiIMbnSmsConfiguration_6(ptr, shortMsgSize))
    fun get_CdmaShortMsgSize(shortMsgSize: CValuesRef<*>?): Int = memScoped { get_CdmaShortMsgSize(shortMsgSize?.getPointer(this)) }
    fun get_SmsFormat(smsFormat: CPointer<*>?): Int = checkHresult(abiIMbnSmsConfiguration_7(ptr, smsFormat))
    fun get_SmsFormat(smsFormat: CValuesRef<*>?): Int = memScoped { get_SmsFormat(smsFormat?.getPointer(this)) }
    fun put_SmsFormat(smsFormat: Int): Int = checkHresult(abiIMbnSmsConfiguration_8(ptr, smsFormat))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2012u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSmsConfigurationImpl {
    fun get_ServiceCenterAddress(scAddress: COpaquePointer?): Int
    fun put_ServiceCenterAddress(scAddress: COpaquePointer?): Int
    fun get_MaxMessageIndex(index: COpaquePointer?): Int
    fun get_CdmaShortMsgSize(shortMsgSize: COpaquePointer?): Int
    fun get_SmsFormat(smsFormat: COpaquePointer?): Int
    fun put_SmsFormat(smsFormat: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2012u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2012u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsConfigurationImpl).get_ServiceCenterAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsConfigurationImpl).put_ServiceCenterAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsConfigurationImpl).get_MaxMessageIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsConfigurationImpl).get_CdmaShortMsgSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsConfigurationImpl).get_SmsFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMbnSmsConfigurationImpl).put_SmsFormat(a0) } },
            ))
        }
    }
}

private fun abiIMbnSmsEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnSmsEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnSmsEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Short, a4: UInt, a5: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), a4.toInt(), a5)

private fun abiIMbnSmsEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMbnSmsEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIMbnSmsEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSmsEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSmsConfigurationChange(sms: CPointer<*>?): Int = checkHresult(abiIMbnSmsEvents_3(ptr, sms))
    fun OnSmsConfigurationChange(sms: CValuesRef<*>?): Int = memScoped { OnSmsConfigurationChange(sms?.getPointer(this)) }
    fun OnSetSmsConfigurationComplete(sms: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnSmsEvents_4(ptr, sms, requestID, status))
    fun OnSetSmsConfigurationComplete(sms: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSetSmsConfigurationComplete(sms?.getPointer(this), requestID, status) }
    fun OnSmsSendComplete(sms: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnSmsEvents_5(ptr, sms, requestID, status))
    fun OnSmsSendComplete(sms: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSmsSendComplete(sms?.getPointer(this), requestID, status) }
    fun OnSmsReadComplete(sms: CPointer<*>?, smsFormat: Int, readMsgs: CPointer<*>?, moreMsgs: Short, requestID: UInt, status: Int): Int = checkHresult(abiIMbnSmsEvents_6(ptr, sms, smsFormat, readMsgs, moreMsgs, requestID, status))
    fun OnSmsReadComplete(sms: CValuesRef<*>?, smsFormat: Int, readMsgs: CValuesRef<*>?, moreMsgs: Short, requestID: UInt, status: Int): Int = memScoped { OnSmsReadComplete(sms?.getPointer(this), smsFormat, readMsgs?.getPointer(this), moreMsgs, requestID, status) }
    fun OnSmsNewClass0Message(sms: CPointer<*>?, smsFormat: Int, readMsgs: CPointer<*>?): Int = checkHresult(abiIMbnSmsEvents_7(ptr, sms, smsFormat, readMsgs))
    fun OnSmsNewClass0Message(sms: CValuesRef<*>?, smsFormat: Int, readMsgs: CValuesRef<*>?): Int = memScoped { OnSmsNewClass0Message(sms?.getPointer(this), smsFormat, readMsgs?.getPointer(this)) }
    fun OnSmsDeleteComplete(sms: CPointer<*>?, requestID: UInt, status: Int): Int = checkHresult(abiIMbnSmsEvents_8(ptr, sms, requestID, status))
    fun OnSmsDeleteComplete(sms: CValuesRef<*>?, requestID: UInt, status: Int): Int = memScoped { OnSmsDeleteComplete(sms?.getPointer(this), requestID, status) }
    fun OnSmsStatusChange(sms: CPointer<*>?): Int = checkHresult(abiIMbnSmsEvents_9(ptr, sms))
    fun OnSmsStatusChange(sms: CValuesRef<*>?): Int = memScoped { OnSmsStatusChange(sms?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2016u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSmsEventsImpl {
    fun OnSmsConfigurationChange(sms: COpaquePointer?): Int
    fun OnSetSmsConfigurationComplete(sms: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnSmsSendComplete(sms: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnSmsReadComplete(sms: COpaquePointer?, smsFormat: Int, readMsgs: COpaquePointer?, moreMsgs: Short, requestID: UInt, status: Int): Int
    fun OnSmsNewClass0Message(sms: COpaquePointer?, smsFormat: Int, readMsgs: COpaquePointer?): Int
    fun OnSmsDeleteComplete(sms: COpaquePointer?, requestID: UInt, status: Int): Int
    fun OnSmsStatusChange(sms: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2016u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2016u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsConfigurationChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnSmsEventsImpl).OnSetSmsConfigurationComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsSendComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Short, a4: UInt, a5: Int -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsReadComplete(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsNewClass0Message(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsDeleteComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsEventsImpl).OnSmsStatusChange(a0) } },
            ))
        }
    }
}

private fun abiIMbnSmsReadMsgPdu_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgPdu_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgPdu_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgPdu_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSmsReadMsgPdu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Index(Index: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgPdu_3(ptr, Index))
    fun get_Index(Index: CValuesRef<*>?): Int = memScoped { get_Index(Index?.getPointer(this)) }
    fun get_Status(Status: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgPdu_4(ptr, Status))
    fun get_Status(Status: CValuesRef<*>?): Int = memScoped { get_Status(Status?.getPointer(this)) }
    fun get_PduData(PduData: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgPdu_5(ptr, PduData))
    fun get_PduData(PduData: CValuesRef<*>?): Int = memScoped { get_PduData(PduData?.getPointer(this)) }
    fun get_Message(Message: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgPdu_6(ptr, Message))
    fun get_Message(Message: CValuesRef<*>?): Int = memScoped { get_Message(Message?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2013u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSmsReadMsgPduImpl {
    fun get_Index(Index: COpaquePointer?): Int
    fun get_Status(Status: COpaquePointer?): Int
    fun get_PduData(PduData: COpaquePointer?): Int
    fun get_Message(Message: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2013u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2013u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgPduImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgPduImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgPduImpl).get_PduData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgPduImpl).get_Message(a0) } },
            ))
        }
    }
}

private fun abiIMbnSmsReadMsgTextCdma_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSmsReadMsgTextCdma_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSmsReadMsgTextCdma(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Index(Index: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_3(ptr, Index))
    fun get_Index(Index: CValuesRef<*>?): Int = memScoped { get_Index(Index?.getPointer(this)) }
    fun get_Status(Status: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_4(ptr, Status))
    fun get_Status(Status: CValuesRef<*>?): Int = memScoped { get_Status(Status?.getPointer(this)) }
    fun get_Address(Address: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_5(ptr, Address))
    fun get_Address(Address: CValuesRef<*>?): Int = memScoped { get_Address(Address?.getPointer(this)) }
    fun get_Timestamp(Timestamp: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_6(ptr, Timestamp))
    fun get_Timestamp(Timestamp: CValuesRef<*>?): Int = memScoped { get_Timestamp(Timestamp?.getPointer(this)) }
    fun get_EncodingID(EncodingID: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_7(ptr, EncodingID))
    fun get_EncodingID(EncodingID: CValuesRef<*>?): Int = memScoped { get_EncodingID(EncodingID?.getPointer(this)) }
    fun get_LanguageID(LanguageID: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_8(ptr, LanguageID))
    fun get_LanguageID(LanguageID: CValuesRef<*>?): Int = memScoped { get_LanguageID(LanguageID?.getPointer(this)) }
    fun get_SizeInCharacters(SizeInCharacters: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_9(ptr, SizeInCharacters))
    fun get_SizeInCharacters(SizeInCharacters: CValuesRef<*>?): Int = memScoped { get_SizeInCharacters(SizeInCharacters?.getPointer(this)) }
    fun get_Message(Message: CPointer<*>?): Int = checkHresult(abiIMbnSmsReadMsgTextCdma_10(ptr, Message))
    fun get_Message(Message: CValuesRef<*>?): Int = memScoped { get_Message(Message?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2014u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnSmsReadMsgTextCdmaImpl {
    fun get_Index(Index: COpaquePointer?): Int
    fun get_Status(Status: COpaquePointer?): Int
    fun get_Address(Address: COpaquePointer?): Int
    fun get_Timestamp(Timestamp: COpaquePointer?): Int
    fun get_EncodingID(EncodingID: COpaquePointer?): Int
    fun get_LanguageID(LanguageID: COpaquePointer?): Int
    fun get_SizeInCharacters(SizeInCharacters: COpaquePointer?): Int
    fun get_Message(Message: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2014u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2014u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_Address(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_Timestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_EncodingID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_LanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_SizeInCharacters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSmsReadMsgTextCdmaImpl).get_Message(a0) } },
            ))
        }
    }
}

private fun abiIMbnSubscriberInformation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSubscriberInformation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMbnSubscriberInformation_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMbnSubscriberInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SubscriberID(SubscriberID: CPointer<*>?): Int = checkHresult(abiIMbnSubscriberInformation_3(ptr, SubscriberID))
    fun get_SubscriberID(SubscriberID: CValuesRef<*>?): Int = memScoped { get_SubscriberID(SubscriberID?.getPointer(this)) }
    fun get_SimIccID(SimIccID: CPointer<*>?): Int = checkHresult(abiIMbnSubscriberInformation_4(ptr, SimIccID))
    fun get_SimIccID(SimIccID: CValuesRef<*>?): Int = memScoped { get_SimIccID(SimIccID?.getPointer(this)) }
    fun get_TelephoneNumbers(TelephoneNumbers: CPointer<*>?): Int = checkHresult(abiIMbnSubscriberInformation_5(ptr, TelephoneNumbers))
    fun get_TelephoneNumbers(TelephoneNumbers: CValuesRef<*>?): Int = memScoped { get_TelephoneNumbers(TelephoneNumbers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x459ecc43u, 0xbcf5u, 0x11dcu, 0xa8a8001321f1405fuL)
    }
}

interface IMbnSubscriberInformationImpl {
    fun get_SubscriberID(SubscriberID: COpaquePointer?): Int
    fun get_SimIccID(SimIccID: COpaquePointer?): Int
    fun get_TelephoneNumbers(TelephoneNumbers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x459ecc43u, 0xbcf5u, 0x11dcu, 0xa8a8001321f1405fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x459ecc43u, 0xbcf5u, 0x11dcu, 0xa8a8001321f1405fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSubscriberInformationImpl).get_SubscriberID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSubscriberInformationImpl).get_SimIccID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMbnSubscriberInformationImpl).get_TelephoneNumbers(a0) } },
            ))
        }
    }
}

private fun abiIMbnVendorSpecificEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMbnVendorSpecificEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IMbnVendorSpecificEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEventNotification(vendorOperation: CPointer<*>?, vendorSpecificData: CPointer<*>?): Int = checkHresult(abiIMbnVendorSpecificEvents_3(ptr, vendorOperation, vendorSpecificData))
    fun OnEventNotification(vendorOperation: CValuesRef<*>?, vendorSpecificData: CValuesRef<*>?): Int = memScoped { OnEventNotification(vendorOperation?.getPointer(this), vendorSpecificData?.getPointer(this)) }
    fun OnSetVendorSpecificComplete(vendorOperation: CPointer<*>?, vendorSpecificData: CPointer<*>?, requestID: UInt): Int = checkHresult(abiIMbnVendorSpecificEvents_4(ptr, vendorOperation, vendorSpecificData, requestID))
    fun OnSetVendorSpecificComplete(vendorOperation: CValuesRef<*>?, vendorSpecificData: CValuesRef<*>?, requestID: UInt): Int = memScoped { OnSetVendorSpecificComplete(vendorOperation?.getPointer(this), vendorSpecificData?.getPointer(this), requestID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201au, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnVendorSpecificEventsImpl {
    fun OnEventNotification(vendorOperation: COpaquePointer?, vendorSpecificData: COpaquePointer?): Int
    fun OnSetVendorSpecificComplete(vendorOperation: COpaquePointer?, vendorSpecificData: COpaquePointer?, requestID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x201au, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x201au, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnVendorSpecificEventsImpl).OnEventNotification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMbnVendorSpecificEventsImpl).OnSetVendorSpecificComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMbnVendorSpecificOperation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMbnVendorSpecificOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetVendorSpecific(vendorSpecificData: CPointer<*>?, requestID: CPointer<*>?): Int = checkHresult(abiIMbnVendorSpecificOperation_3(ptr, vendorSpecificData, requestID))
    fun SetVendorSpecific(vendorSpecificData: CValuesRef<*>?, requestID: CValuesRef<*>?): Int = memScoped { SetVendorSpecific(vendorSpecificData?.getPointer(this), requestID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2019u, 0x4bbbu, 0xaaee338e368af6fauL)
    }
}

interface IMbnVendorSpecificOperationImpl {
    fun SetVendorSpecific(vendorSpecificData: COpaquePointer?, requestID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcbbbab6u, 0x2019u, 0x4bbbu, 0xaaee338e368af6fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcbbbab6u, 0x2019u, 0x4bbbu, 0xaaee338e368af6fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMbnVendorSpecificOperationImpl).SetVendorSpecific(a0, a1) } },
            ))
        }
    }
}

typealias MBN_ACTIVATION_STATE = Int

const val MBN_ACTIVATION_STATE_NONE: Int = 0

const val MBN_ACTIVATION_STATE_ACTIVATED: Int = 1

const val MBN_ACTIVATION_STATE_ACTIVATING: Int = 2

const val MBN_ACTIVATION_STATE_DEACTIVATED: Int = 3

const val MBN_ACTIVATION_STATE_DEACTIVATING: Int = 4

typealias MBN_AUTH_PROTOCOL = Int

const val MBN_AUTH_PROTOCOL_NONE: Int = 0

const val MBN_AUTH_PROTOCOL_PAP: Int = 1

const val MBN_AUTH_PROTOCOL_CHAP: Int = 2

const val MBN_AUTH_PROTOCOL_MSCHAPV2: Int = 3

typealias MBN_BAND_CLASS = Int

const val MBN_BAND_CLASS_NONE: Int = 0

const val MBN_BAND_CLASS_0: Int = 1

const val MBN_BAND_CLASS_I: Int = 2

const val MBN_BAND_CLASS_II: Int = 4

const val MBN_BAND_CLASS_III: Int = 8

const val MBN_BAND_CLASS_IV: Int = 16

const val MBN_BAND_CLASS_V: Int = 32

const val MBN_BAND_CLASS_VI: Int = 64

const val MBN_BAND_CLASS_VII: Int = 128

const val MBN_BAND_CLASS_VIII: Int = 256

const val MBN_BAND_CLASS_IX: Int = 512

const val MBN_BAND_CLASS_X: Int = 1024

const val MBN_BAND_CLASS_XI: Int = 2048

const val MBN_BAND_CLASS_XII: Int = 4096

const val MBN_BAND_CLASS_XIII: Int = 8192

const val MBN_BAND_CLASS_XIV: Int = 16384

const val MBN_BAND_CLASS_XV: Int = 32768

const val MBN_BAND_CLASS_XVI: Int = 65536

const val MBN_BAND_CLASS_XVII: Int = 131072

const val MBN_BAND_CLASS_CUSTOM: Int = -2147483648

typealias MBN_CELLULAR_CLASS = Int

const val MBN_CELLULAR_CLASS_NONE: Int = 0

const val MBN_CELLULAR_CLASS_GSM: Int = 1

const val MBN_CELLULAR_CLASS_CDMA: Int = 2

typealias MBN_COMPRESSION = Int

const val MBN_COMPRESSION_NONE: Int = 0

const val MBN_COMPRESSION_ENABLE: Int = 1

typealias MBN_CONNECTION_MODE = Int

const val MBN_CONNECTION_MODE_PROFILE: Int = 0

const val MBN_CONNECTION_MODE_TMP_PROFILE: Int = 1

class MBN_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var contextID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var contextType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var accessString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var userName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var compression: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var authType: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

typealias MBN_CONTEXT_CONSTANTS = Int

const val MBN_ACCESSSTRING_LEN: Int = 100

const val MBN_USERNAME_LEN: Int = 255

const val MBN_PASSWORD_LEN: Int = 255

const val MBN_CONTEXT_ID_APPEND: Int = -1

typealias MBN_CONTEXT_TYPE = Int

const val MBN_CONTEXT_TYPE_NONE: Int = 0

const val MBN_CONTEXT_TYPE_INTERNET: Int = 1

const val MBN_CONTEXT_TYPE_VPN: Int = 2

const val MBN_CONTEXT_TYPE_VOICE: Int = 3

const val MBN_CONTEXT_TYPE_VIDEO_SHARE: Int = 4

const val MBN_CONTEXT_TYPE_CUSTOM: Int = 5

const val MBN_CONTEXT_TYPE_PURCHASE: Int = 6

typealias MBN_CTRL_CAPS = Int

const val MBN_CTRL_CAPS_NONE: Int = 0

const val MBN_CTRL_CAPS_REG_MANUAL: Int = 1

const val MBN_CTRL_CAPS_HW_RADIO_SWITCH: Int = 2

const val MBN_CTRL_CAPS_CDMA_MOBILE_IP: Int = 4

const val MBN_CTRL_CAPS_CDMA_SIMPLE_IP: Int = 8

const val MBN_CTRL_CAPS_PROTECT_UNIQUEID: Int = 16

const val MBN_CTRL_CAPS_MODEL_MULTI_CARRIER: Int = 32

const val MBN_CTRL_CAPS_USSD: Int = 64

const val MBN_CTRL_CAPS_MULTI_MODE: Int = 128

typealias MBN_DATA_CLASS = Int

const val MBN_DATA_CLASS_NONE: Int = 0

const val MBN_DATA_CLASS_GPRS: Int = 1

const val MBN_DATA_CLASS_EDGE: Int = 2

const val MBN_DATA_CLASS_UMTS: Int = 4

const val MBN_DATA_CLASS_HSDPA: Int = 8

const val MBN_DATA_CLASS_HSUPA: Int = 16

const val MBN_DATA_CLASS_LTE: Int = 32

const val MBN_DATA_CLASS_5G_NSA: Int = 64

const val MBN_DATA_CLASS_5G_SA: Int = 128

const val MBN_DATA_CLASS_1XRTT: Int = 65536

const val MBN_DATA_CLASS_1XEVDO: Int = 131072

const val MBN_DATA_CLASS_1XEVDO_REVA: Int = 262144

const val MBN_DATA_CLASS_1XEVDV: Int = 524288

const val MBN_DATA_CLASS_3XRTT: Int = 1048576

const val MBN_DATA_CLASS_1XEVDO_REVB: Int = 2097152

const val MBN_DATA_CLASS_UMB: Int = 4194304

const val MBN_DATA_CLASS_CUSTOM: Int = -2147483648

class MBN_DEVICE_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var deviceServiceID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dataWriteSupported: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var dataReadSupported: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
}

typealias MBN_DEVICE_SERVICES_INTERFACE_STATE = Int

const val MBN_DEVICE_SERVICES_CAPABLE_INTERFACE_ARRIVAL: Int = 0

const val MBN_DEVICE_SERVICES_CAPABLE_INTERFACE_REMOVAL: Int = 1

typealias MBN_DEVICE_SERVICE_SESSIONS_STATE = Int

const val MBN_DEVICE_SERVICE_SESSIONS_RESTORED: Int = 0

class MBN_INTERFACE_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cellularClass: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var voiceClass: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dataClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var customDataClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var gsmBandClass: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cdmaBandClass: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var customBandClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var smsCaps: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var controlCaps: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var deviceID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var manufacturer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var model: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var firmwareInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias MBN_INTERFACE_CAPS_CONSTANTS = Int

const val MBN_DEVICEID_LEN: Int = 18

const val MBN_MANUFACTURER_LEN: Int = 32

const val MBN_MODEL_LEN: Int = 32

const val MBN_FIRMWARE_LEN: Int = 32

typealias MBN_MSG_STATUS = Int

const val MBN_MSG_STATUS_NEW: Int = 0

const val MBN_MSG_STATUS_OLD: Int = 1

const val MBN_MSG_STATUS_DRAFT: Int = 2

const val MBN_MSG_STATUS_SENT: Int = 3

typealias MBN_PIN_CONSTANTS = Int

const val MBN_ATTEMPTS_REMAINING_UNKNOWN: Int = -1

const val MBN_PIN_LENGTH_UNKNOWN: Int = -1

typealias MBN_PIN_FORMAT = Int

const val MBN_PIN_FORMAT_NONE: Int = 0

const val MBN_PIN_FORMAT_NUMERIC: Int = 1

const val MBN_PIN_FORMAT_ALPHANUMERIC: Int = 2

class MBN_PIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var pinState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pinType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var attemptsRemaining: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias MBN_PIN_MODE = Int

const val MBN_PIN_MODE_ENABLED: Int = 1

const val MBN_PIN_MODE_DISABLED: Int = 2

typealias MBN_PIN_STATE = Int

const val MBN_PIN_STATE_NONE: Int = 0

const val MBN_PIN_STATE_ENTER: Int = 1

const val MBN_PIN_STATE_UNBLOCK: Int = 2

typealias MBN_PIN_TYPE = Int

const val MBN_PIN_TYPE_NONE: Int = 0

const val MBN_PIN_TYPE_CUSTOM: Int = 1

const val MBN_PIN_TYPE_PIN1: Int = 2

const val MBN_PIN_TYPE_PIN2: Int = 3

const val MBN_PIN_TYPE_DEVICE_SIM_PIN: Int = 4

const val MBN_PIN_TYPE_DEVICE_FIRST_SIM_PIN: Int = 5

const val MBN_PIN_TYPE_NETWORK_PIN: Int = 6

const val MBN_PIN_TYPE_NETWORK_SUBSET_PIN: Int = 7

const val MBN_PIN_TYPE_SVC_PROVIDER_PIN: Int = 8

const val MBN_PIN_TYPE_CORPORATE_PIN: Int = 9

const val MBN_PIN_TYPE_SUBSIDY_LOCK: Int = 10

class MBN_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var providerID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var providerState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var providerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dataClass: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MBN_PROVIDER2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val provider: MBN_PROVIDER get() = memberAt(0L)
    var cellularClass: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var signalStrength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var signalError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias MBN_PROVIDER_CONSTANTS = Int

const val MBN_PROVIDERNAME_LEN: Int = 20

const val MBN_PROVIDERID_LEN: Int = 6

typealias MBN_PROVIDER_STATE = Int

const val MBN_PROVIDER_STATE_NONE: Int = 0

const val MBN_PROVIDER_STATE_HOME: Int = 1

const val MBN_PROVIDER_STATE_FORBIDDEN: Int = 2

const val MBN_PROVIDER_STATE_PREFERRED: Int = 4

const val MBN_PROVIDER_STATE_VISIBLE: Int = 8

const val MBN_PROVIDER_STATE_REGISTERED: Int = 16

const val MBN_PROVIDER_STATE_PREFERRED_MULTICARRIER: Int = 32

typealias MBN_RADIO = Int

const val MBN_RADIO_OFF: Int = 0

const val MBN_RADIO_ON: Int = 1

typealias MBN_READY_STATE = Int

const val MBN_READY_STATE_OFF: Int = 0

const val MBN_READY_STATE_INITIALIZED: Int = 1

const val MBN_READY_STATE_SIM_NOT_INSERTED: Int = 2

const val MBN_READY_STATE_BAD_SIM: Int = 3

const val MBN_READY_STATE_FAILURE: Int = 4

const val MBN_READY_STATE_NOT_ACTIVATED: Int = 5

const val MBN_READY_STATE_DEVICE_LOCKED: Int = 6

const val MBN_READY_STATE_DEVICE_BLOCKED: Int = 7

const val MBN_READY_STATE_NO_ESIM_PROFILE: Int = 8

typealias MBN_REGISTER_MODE = Int

const val MBN_REGISTER_MODE_NONE: Int = 0

const val MBN_REGISTER_MODE_AUTOMATIC: Int = 1

const val MBN_REGISTER_MODE_MANUAL: Int = 2

typealias MBN_REGISTER_STATE = Int

const val MBN_REGISTER_STATE_NONE: Int = 0

const val MBN_REGISTER_STATE_DEREGISTERED: Int = 1

const val MBN_REGISTER_STATE_SEARCHING: Int = 2

const val MBN_REGISTER_STATE_HOME: Int = 3

const val MBN_REGISTER_STATE_ROAMING: Int = 4

const val MBN_REGISTER_STATE_PARTNER: Int = 5

const val MBN_REGISTER_STATE_DENIED: Int = 6

typealias MBN_REGISTRATION_CONSTANTS = Int

const val MBN_ROAMTEXT_LEN: Int = 64

const val MBN_CDMA_DEFAULT_PROVIDER_ID: Int = 0

typealias MBN_SIGNAL_CONSTANTS = Int

const val MBN_RSSI_DEFAULT: Int = -1

const val MBN_RSSI_DISABLE: Int = 0

const val MBN_RSSI_UNKNOWN: Int = 99

const val MBN_ERROR_RATE_UNKNOWN: Int = 99

typealias MBN_SMS_CAPS = Int

const val MBN_SMS_CAPS_NONE: Int = 0

const val MBN_SMS_CAPS_PDU_RECEIVE: Int = 1

const val MBN_SMS_CAPS_PDU_SEND: Int = 2

const val MBN_SMS_CAPS_TEXT_RECEIVE: Int = 4

const val MBN_SMS_CAPS_TEXT_SEND: Int = 8

typealias MBN_SMS_CDMA_ENCODING = Int

const val MBN_SMS_CDMA_ENCODING_OCTET: Int = 0

const val MBN_SMS_CDMA_ENCODING_EPM: Int = 1

const val MBN_SMS_CDMA_ENCODING_7BIT_ASCII: Int = 2

const val MBN_SMS_CDMA_ENCODING_IA5: Int = 3

const val MBN_SMS_CDMA_ENCODING_UNICODE: Int = 4

const val MBN_SMS_CDMA_ENCODING_SHIFT_JIS: Int = 5

const val MBN_SMS_CDMA_ENCODING_KOREAN: Int = 6

const val MBN_SMS_CDMA_ENCODING_LATIN_HEBREW: Int = 7

const val MBN_SMS_CDMA_ENCODING_LATIN: Int = 8

const val MBN_SMS_CDMA_ENCODING_GSM_7BIT: Int = 9

typealias MBN_SMS_CDMA_LANG = Int

const val MBN_SMS_CDMA_LANG_NONE: Int = 0

const val MBN_SMS_CDMA_LANG_ENGLISH: Int = 1

const val MBN_SMS_CDMA_LANG_FRENCH: Int = 2

const val MBN_SMS_CDMA_LANG_SPANISH: Int = 3

const val MBN_SMS_CDMA_LANG_JAPANESE: Int = 4

const val MBN_SMS_CDMA_LANG_KOREAN: Int = 5

const val MBN_SMS_CDMA_LANG_CHINESE: Int = 6

const val MBN_SMS_CDMA_LANG_HEBREW: Int = 7

class MBN_SMS_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var flag: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var messageIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias MBN_SMS_FLAG = Int

const val MBN_SMS_FLAG_ALL: Int = 0

const val MBN_SMS_FLAG_INDEX: Int = 1

const val MBN_SMS_FLAG_NEW: Int = 2

const val MBN_SMS_FLAG_OLD: Int = 3

const val MBN_SMS_FLAG_SENT: Int = 4

const val MBN_SMS_FLAG_DRAFT: Int = 5

typealias MBN_SMS_FORMAT = Int

const val MBN_SMS_FORMAT_NONE: Int = 0

const val MBN_SMS_FORMAT_PDU: Int = 1

const val MBN_SMS_FORMAT_TEXT: Int = 2

typealias MBN_SMS_STATUS_FLAG = Int

const val MBN_SMS_FLAG_NONE: Int = 0

const val MBN_SMS_FLAG_MESSAGE_STORE_FULL: Int = 1

const val MBN_SMS_FLAG_NEW_MESSAGE: Int = 2

class MBN_SMS_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var flag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var messageIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias MBN_VOICE_CALL_STATE = Int

const val MBN_VOICE_CALL_STATE_NONE: Int = 0

const val MBN_VOICE_CALL_STATE_IN_PROGRESS: Int = 1

const val MBN_VOICE_CALL_STATE_HANGUP: Int = 2

typealias MBN_VOICE_CLASS = Int

const val MBN_VOICE_CLASS_NONE: Int = 0

const val MBN_VOICE_CLASS_NO_VOICE: Int = 1

const val MBN_VOICE_CLASS_SEPARATE_VOICE_DATA: Int = 2

const val MBN_VOICE_CLASS_SIMULTANEOUS_VOICE_DATA: Int = 3

val MbnConnectionManager: CValue<GUID> get() = guidOf(0xbdfee05cu, 0x4418u, 0x11ddu, 0x90ed001c257ccff1uL)

val MbnConnectionProfileManager: CValue<GUID> get() = guidOf(0xbdfee05au, 0x4418u, 0x11ddu, 0x90ed001c257ccff1uL)

val MbnDeviceServicesManager: CValue<GUID> get() = guidOf(0x2269daa3u, 0x2a9fu, 0x4165u, 0xa501ce00a6f7a75buL)

val MbnInterfaceManager: CValue<GUID> get() = guidOf(0xbdfee05bu, 0x4418u, 0x11ddu, 0x90ed001c257ccff1uL)

typealias WWAEXT_SMS_CONSTANTS = Int

const val MBN_MESSAGE_INDEX_NONE: Int = 0

const val MBN_CDMA_SHORT_MSG_SIZE_UNKNOWN: Int = 0

const val MBN_CDMA_SHORT_MSG_SIZE_MAX: Int = 160

class __DummyPinType__(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var pinType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class __mbnapi_ReferenceRemainingTypes__(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var bandClass: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var contextConstants: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ctrlCaps: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dataClass: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var interfaceCapsConstants: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pinConstants: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var providerConstants: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var providerState: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var registrationConstants: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var signalConstants: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var smsCaps: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var smsConstants: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var wwaextSmsConstants: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var smsStatusFlag: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

