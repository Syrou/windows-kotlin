@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.remoteassistance

import kotlinx.cinterop.*
import windows.runtime.*

const val DISPID_EVENT_ON_STATE_CHANGED: UInt = 0x5u

const val DISPID_EVENT_ON_TERMINATION: UInt = 0x6u

const val DISPID_EVENT_ON_CONTEXT_DATA: UInt = 0x7u

const val DISPID_EVENT_ON_SEND_ERROR: UInt = 0x8u

open class DRendezvousSessionEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fa19cf8u, 0x64c4u, 0x4f53u, 0xae60635b3806eca6uL)
    }
}

interface DRendezvousSessionEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fa19cf8u, 0x64c4u, 0x4f53u, 0xae60635b3806eca6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3fa19cf8u, 0x64c4u, 0x4f53u, 0xae60635b3806eca6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DRendezvousSessionEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DRendezvousSessionEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DRendezvousSessionEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DRendezvousSessionEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIRendezvousApplication_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRendezvousApplication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetRendezvousSession(pRendezvousSession: CPointer<*>?): Int = checkHresult(abiIRendezvousApplication_3(ptr, pRendezvousSession))
    fun SetRendezvousSession(pRendezvousSession: CValuesRef<*>?): Int = memScoped { SetRendezvousSession(pRendezvousSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f4d070bu, 0xa275u, 0x49fbu, 0xb10d8ec26387b50duL)
    }
}

interface IRendezvousApplicationImpl {
    fun SetRendezvousSession(pRendezvousSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f4d070bu, 0xa275u, 0x49fbu, 0xb10d8ec26387b50duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f4d070bu, 0xa275u, 0x49fbu, 0xb10d8ec26387b50duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRendezvousApplicationImpl).SetRendezvousSession(a0) } },
            ))
        }
    }
}

private fun abiIRendezvousSession_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRendezvousSession_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRendezvousSession_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRendezvousSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRendezvousSession_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRendezvousSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_State(pSessionState: CPointer<*>?): Int = checkHresult(abiIRendezvousSession_3(ptr, pSessionState))
    fun get_State(pSessionState: CValuesRef<*>?): Int = memScoped { get_State(pSessionState?.getPointer(this)) }
    fun get_RemoteUser(bstrUserName: CPointer<*>?): Int = checkHresult(abiIRendezvousSession_4(ptr, bstrUserName))
    fun get_RemoteUser(bstrUserName: CValuesRef<*>?): Int = memScoped { get_RemoteUser(bstrUserName?.getPointer(this)) }
    fun get_Flags(pFlags: CPointer<*>?): Int = checkHresult(abiIRendezvousSession_5(ptr, pFlags))
    fun get_Flags(pFlags: CValuesRef<*>?): Int = memScoped { get_Flags(pFlags?.getPointer(this)) }
    fun SendContextData(bstrData: CPointer<*>?): Int = checkHresult(abiIRendezvousSession_6(ptr, bstrData))
    fun SendContextData(bstrData: CValuesRef<*>?): Int = memScoped { SendContextData(bstrData?.getPointer(this)) }
    fun Terminate(hr: Int, bstrAppData: CPointer<*>?): Int = checkHresult(abiIRendezvousSession_7(ptr, hr, bstrAppData))
    fun Terminate(hr: Int, bstrAppData: CValuesRef<*>?): Int = memScoped { Terminate(hr, bstrAppData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ba4b1ddu, 0x8b0cu, 0x48b7u, 0x9e7c2f25857c8df5uL)
    }
}

interface IRendezvousSessionImpl {
    fun get_State(pSessionState: COpaquePointer?): Int
    fun get_RemoteUser(bstrUserName: COpaquePointer?): Int
    fun get_Flags(pFlags: COpaquePointer?): Int
    fun SendContextData(bstrData: COpaquePointer?): Int
    fun Terminate(hr: Int, bstrAppData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ba4b1ddu, 0x8b0cu, 0x48b7u, 0x9e7c2f25857c8df5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ba4b1ddu, 0x8b0cu, 0x48b7u, 0x9e7c2f25857c8df5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRendezvousSessionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRendezvousSessionImpl).get_RemoteUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRendezvousSessionImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRendezvousSessionImpl).SendContextData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRendezvousSessionImpl).Terminate(a0, a1) } },
            ))
        }
    }
}

typealias RENDEZVOUS_SESSION_FLAGS = Int

const val RSF_NONE: Int = 0

const val RSF_INVITER: Int = 1

const val RSF_INVITEE: Int = 2

const val RSF_ORIGINAL_INVITER: Int = 4

const val RSF_REMOTE_LEGACYSESSION: Int = 8

const val RSF_REMOTE_WIN7SESSION: Int = 16

typealias RENDEZVOUS_SESSION_STATE = Int

const val RSS_UNKNOWN: Int = 0

const val RSS_READY: Int = 1

const val RSS_INVITATION: Int = 2

const val RSS_ACCEPTED: Int = 3

const val RSS_CONNECTED: Int = 4

const val RSS_CANCELLED: Int = 5

const val RSS_DECLINED: Int = 6

const val RSS_TERMINATED: Int = 7

val RendezvousApplication: CValue<GUID> get() = guidOf(0xb7e019au, 0xb5deu, 0x47fau, 0x89669082f82fb192uL)

