@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.pipes

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(22)

const val PIPE_UNLIMITED_INSTANCES: UInt = 0xffu

const val NMPWAIT_WAIT_FOREVER: UInt = 0xffffffffu

const val NMPWAIT_NOWAIT: UInt = 0x1u

const val NMPWAIT_USE_DEFAULT_WAIT: UInt = 0x0u

fun CreatePipe(hReadPipe: CPointer<*>?, hWritePipe: CPointer<*>?, lpPipeAttributes: CPointer<*>?, nSize: UInt): Int = proc(procs, 0, "KERNEL32.dll", "CreatePipe").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hReadPipe), address(hWritePipe), address(lpPipeAttributes), nSize.toInt())

fun CreatePipe(hReadPipe: CValuesRef<*>?, hWritePipe: CValuesRef<*>?, lpPipeAttributes: CValuesRef<*>?, nSize: UInt): Int = memScoped { CreatePipe(hReadPipe?.getPointer(this), hWritePipe?.getPointer(this), lpPipeAttributes?.getPointer(this), nSize) }

fun ConnectNamedPipe(hNamedPipe: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "ConnectNamedPipe").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hNamedPipe), address(lpOverlapped))

fun ConnectNamedPipe(hNamedPipe: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { ConnectNamedPipe(hNamedPipe?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun DisconnectNamedPipe(hNamedPipe: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "DisconnectNamedPipe").toCPointer<CFunction<(Long) -> Int>>()!!(address(hNamedPipe))

fun DisconnectNamedPipe(hNamedPipe: CValuesRef<*>?): Int = memScoped { DisconnectNamedPipe(hNamedPipe?.getPointer(this)) }

fun SetNamedPipeHandleState(hNamedPipe: CPointer<*>?, lpMode: CPointer<*>?, lpMaxCollectionCount: CPointer<*>?, lpCollectDataTimeout: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "SetNamedPipeHandleState").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hNamedPipe), address(lpMode), address(lpMaxCollectionCount), address(lpCollectDataTimeout))

fun SetNamedPipeHandleState(hNamedPipe: CValuesRef<*>?, lpMode: CValuesRef<*>?, lpMaxCollectionCount: CValuesRef<*>?, lpCollectDataTimeout: CValuesRef<*>?): Int = memScoped { SetNamedPipeHandleState(hNamedPipe?.getPointer(this), lpMode?.getPointer(this), lpMaxCollectionCount?.getPointer(this), lpCollectDataTimeout?.getPointer(this)) }

fun PeekNamedPipe(hNamedPipe: CPointer<*>?, lpBuffer: CPointer<*>?, nBufferSize: UInt, lpBytesRead: CPointer<*>?, lpTotalBytesAvail: CPointer<*>?, lpBytesLeftThisMessage: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "PeekNamedPipe").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hNamedPipe), address(lpBuffer), nBufferSize.toInt(), address(lpBytesRead), address(lpTotalBytesAvail), address(lpBytesLeftThisMessage))

fun PeekNamedPipe(hNamedPipe: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nBufferSize: UInt, lpBytesRead: CValuesRef<*>?, lpTotalBytesAvail: CValuesRef<*>?, lpBytesLeftThisMessage: CValuesRef<*>?): Int = memScoped { PeekNamedPipe(hNamedPipe?.getPointer(this), lpBuffer?.getPointer(this), nBufferSize, lpBytesRead?.getPointer(this), lpTotalBytesAvail?.getPointer(this), lpBytesLeftThisMessage?.getPointer(this)) }

fun TransactNamedPipe(hNamedPipe: CPointer<*>?, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesRead: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "TransactNamedPipe").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hNamedPipe), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesRead), address(lpOverlapped))

fun TransactNamedPipe(hNamedPipe: CValuesRef<*>?, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesRead: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { TransactNamedPipe(hNamedPipe?.getPointer(this), lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesRead?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun CreateNamedPipeW(lpName: CPointer<*>?, dwOpenMode: UInt, dwPipeMode: UInt, nMaxInstances: UInt, nOutBufferSize: UInt, nInBufferSize: UInt, nDefaultTimeOut: UInt, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 6, "KERNEL32.dll", "CreateNamedPipeW").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Long) -> Long>>()!!(address(lpName), dwOpenMode.toInt(), dwPipeMode.toInt(), nMaxInstances.toInt(), nOutBufferSize.toInt(), nInBufferSize.toInt(), nDefaultTimeOut.toInt(), address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateNamedPipeW(lpName: CValuesRef<*>?, dwOpenMode: UInt, dwPipeMode: UInt, nMaxInstances: UInt, nOutBufferSize: UInt, nInBufferSize: UInt, nDefaultTimeOut: UInt, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateNamedPipeW(lpName?.getPointer(this), dwOpenMode, dwPipeMode, nMaxInstances, nOutBufferSize, nInBufferSize, nDefaultTimeOut, lpSecurityAttributes?.getPointer(this)) }

fun WaitNamedPipeW(lpNamedPipeName: CPointer<*>?, nTimeOut: UInt): Int = proc(procs, 7, "KERNEL32.dll", "WaitNamedPipeW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpNamedPipeName), nTimeOut.toInt())

fun WaitNamedPipeW(lpNamedPipeName: CValuesRef<*>?, nTimeOut: UInt): Int = memScoped { WaitNamedPipeW(lpNamedPipeName?.getPointer(this), nTimeOut) }

fun GetNamedPipeClientComputerNameW(Pipe: CPointer<*>?, ClientComputerName: CPointer<*>?, ClientComputerNameLength: UInt): Int = proc(procs, 8, "KERNEL32.dll", "GetNamedPipeClientComputerNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Pipe), address(ClientComputerName), ClientComputerNameLength.toInt())

fun GetNamedPipeClientComputerNameW(Pipe: CValuesRef<*>?, ClientComputerName: CValuesRef<*>?, ClientComputerNameLength: UInt): Int = memScoped { GetNamedPipeClientComputerNameW(Pipe?.getPointer(this), ClientComputerName?.getPointer(this), ClientComputerNameLength) }

fun ImpersonateNamedPipeClient(hNamedPipe: CPointer<*>?): Int = proc(procs, 9, "ADVAPI32.dll", "ImpersonateNamedPipeClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(hNamedPipe))

fun ImpersonateNamedPipeClient(hNamedPipe: CValuesRef<*>?): Int = memScoped { ImpersonateNamedPipeClient(hNamedPipe?.getPointer(this)) }

fun GetNamedPipeInfo(hNamedPipe: CPointer<*>?, lpFlags: CPointer<*>?, lpOutBufferSize: CPointer<*>?, lpInBufferSize: CPointer<*>?, lpMaxInstances: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "GetNamedPipeInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hNamedPipe), address(lpFlags), address(lpOutBufferSize), address(lpInBufferSize), address(lpMaxInstances))

fun GetNamedPipeInfo(hNamedPipe: CValuesRef<*>?, lpFlags: CValuesRef<*>?, lpOutBufferSize: CValuesRef<*>?, lpInBufferSize: CValuesRef<*>?, lpMaxInstances: CValuesRef<*>?): Int = memScoped { GetNamedPipeInfo(hNamedPipe?.getPointer(this), lpFlags?.getPointer(this), lpOutBufferSize?.getPointer(this), lpInBufferSize?.getPointer(this), lpMaxInstances?.getPointer(this)) }

fun GetNamedPipeHandleStateW(hNamedPipe: CPointer<*>?, lpState: CPointer<*>?, lpCurInstances: CPointer<*>?, lpMaxCollectionCount: CPointer<*>?, lpCollectDataTimeout: CPointer<*>?, lpUserName: CPointer<*>?, nMaxUserNameSize: UInt): Int = proc(procs, 11, "KERNEL32.dll", "GetNamedPipeHandleStateW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hNamedPipe), address(lpState), address(lpCurInstances), address(lpMaxCollectionCount), address(lpCollectDataTimeout), address(lpUserName), nMaxUserNameSize.toInt())

fun GetNamedPipeHandleStateW(hNamedPipe: CValuesRef<*>?, lpState: CValuesRef<*>?, lpCurInstances: CValuesRef<*>?, lpMaxCollectionCount: CValuesRef<*>?, lpCollectDataTimeout: CValuesRef<*>?, lpUserName: CValuesRef<*>?, nMaxUserNameSize: UInt): Int = memScoped { GetNamedPipeHandleStateW(hNamedPipe?.getPointer(this), lpState?.getPointer(this), lpCurInstances?.getPointer(this), lpMaxCollectionCount?.getPointer(this), lpCollectDataTimeout?.getPointer(this), lpUserName?.getPointer(this), nMaxUserNameSize) }

fun CallNamedPipeW(lpNamedPipeName: CPointer<*>?, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesRead: CPointer<*>?, nTimeOut: UInt): Int = proc(procs, 12, "KERNEL32.dll", "CallNamedPipeW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(lpNamedPipeName), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesRead), nTimeOut.toInt())

fun CallNamedPipeW(lpNamedPipeName: CValuesRef<*>?, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesRead: CValuesRef<*>?, nTimeOut: UInt): Int = memScoped { CallNamedPipeW(lpNamedPipeName?.getPointer(this), lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesRead?.getPointer(this), nTimeOut) }

fun CreateNamedPipeA(lpName: CPointer<*>?, dwOpenMode: UInt, dwPipeMode: UInt, nMaxInstances: UInt, nOutBufferSize: UInt, nInBufferSize: UInt, nDefaultTimeOut: UInt, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 13, "KERNEL32.dll", "CreateNamedPipeA").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Long) -> Long>>()!!(address(lpName), dwOpenMode.toInt(), dwPipeMode.toInt(), nMaxInstances.toInt(), nOutBufferSize.toInt(), nInBufferSize.toInt(), nDefaultTimeOut.toInt(), address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateNamedPipeA(lpName: CValuesRef<*>?, dwOpenMode: UInt, dwPipeMode: UInt, nMaxInstances: UInt, nOutBufferSize: UInt, nInBufferSize: UInt, nDefaultTimeOut: UInt, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateNamedPipeA(lpName?.getPointer(this), dwOpenMode, dwPipeMode, nMaxInstances, nOutBufferSize, nInBufferSize, nDefaultTimeOut, lpSecurityAttributes?.getPointer(this)) }

fun GetNamedPipeHandleStateA(hNamedPipe: CPointer<*>?, lpState: CPointer<*>?, lpCurInstances: CPointer<*>?, lpMaxCollectionCount: CPointer<*>?, lpCollectDataTimeout: CPointer<*>?, lpUserName: CPointer<*>?, nMaxUserNameSize: UInt): Int = proc(procs, 14, "KERNEL32.dll", "GetNamedPipeHandleStateA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hNamedPipe), address(lpState), address(lpCurInstances), address(lpMaxCollectionCount), address(lpCollectDataTimeout), address(lpUserName), nMaxUserNameSize.toInt())

fun GetNamedPipeHandleStateA(hNamedPipe: CValuesRef<*>?, lpState: CValuesRef<*>?, lpCurInstances: CValuesRef<*>?, lpMaxCollectionCount: CValuesRef<*>?, lpCollectDataTimeout: CValuesRef<*>?, lpUserName: CValuesRef<*>?, nMaxUserNameSize: UInt): Int = memScoped { GetNamedPipeHandleStateA(hNamedPipe?.getPointer(this), lpState?.getPointer(this), lpCurInstances?.getPointer(this), lpMaxCollectionCount?.getPointer(this), lpCollectDataTimeout?.getPointer(this), lpUserName?.getPointer(this), nMaxUserNameSize) }

fun CallNamedPipeA(lpNamedPipeName: CPointer<*>?, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesRead: CPointer<*>?, nTimeOut: UInt): Int = proc(procs, 15, "KERNEL32.dll", "CallNamedPipeA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(lpNamedPipeName), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesRead), nTimeOut.toInt())

fun CallNamedPipeA(lpNamedPipeName: CValuesRef<*>?, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesRead: CValuesRef<*>?, nTimeOut: UInt): Int = memScoped { CallNamedPipeA(lpNamedPipeName?.getPointer(this), lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesRead?.getPointer(this), nTimeOut) }

fun WaitNamedPipeA(lpNamedPipeName: CPointer<*>?, nTimeOut: UInt): Int = proc(procs, 16, "KERNEL32.dll", "WaitNamedPipeA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpNamedPipeName), nTimeOut.toInt())

fun WaitNamedPipeA(lpNamedPipeName: CValuesRef<*>?, nTimeOut: UInt): Int = memScoped { WaitNamedPipeA(lpNamedPipeName?.getPointer(this), nTimeOut) }

fun GetNamedPipeClientComputerNameA(Pipe: CPointer<*>?, ClientComputerName: CPointer<*>?, ClientComputerNameLength: UInt): Int = proc(procs, 17, "KERNEL32.dll", "GetNamedPipeClientComputerNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Pipe), address(ClientComputerName), ClientComputerNameLength.toInt())

fun GetNamedPipeClientComputerNameA(Pipe: CValuesRef<*>?, ClientComputerName: CValuesRef<*>?, ClientComputerNameLength: UInt): Int = memScoped { GetNamedPipeClientComputerNameA(Pipe?.getPointer(this), ClientComputerName?.getPointer(this), ClientComputerNameLength) }

fun GetNamedPipeClientProcessId(Pipe: CPointer<*>?, ClientProcessId: CPointer<*>?): Int = proc(procs, 18, "KERNEL32.dll", "GetNamedPipeClientProcessId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Pipe), address(ClientProcessId))

fun GetNamedPipeClientProcessId(Pipe: CValuesRef<*>?, ClientProcessId: CValuesRef<*>?): Int = memScoped { GetNamedPipeClientProcessId(Pipe?.getPointer(this), ClientProcessId?.getPointer(this)) }

fun GetNamedPipeClientSessionId(Pipe: CPointer<*>?, ClientSessionId: CPointer<*>?): Int = proc(procs, 19, "KERNEL32.dll", "GetNamedPipeClientSessionId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Pipe), address(ClientSessionId))

fun GetNamedPipeClientSessionId(Pipe: CValuesRef<*>?, ClientSessionId: CValuesRef<*>?): Int = memScoped { GetNamedPipeClientSessionId(Pipe?.getPointer(this), ClientSessionId?.getPointer(this)) }

fun GetNamedPipeServerProcessId(Pipe: CPointer<*>?, ServerProcessId: CPointer<*>?): Int = proc(procs, 20, "KERNEL32.dll", "GetNamedPipeServerProcessId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Pipe), address(ServerProcessId))

fun GetNamedPipeServerProcessId(Pipe: CValuesRef<*>?, ServerProcessId: CValuesRef<*>?): Int = memScoped { GetNamedPipeServerProcessId(Pipe?.getPointer(this), ServerProcessId?.getPointer(this)) }

fun GetNamedPipeServerSessionId(Pipe: CPointer<*>?, ServerSessionId: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "GetNamedPipeServerSessionId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Pipe), address(ServerSessionId))

fun GetNamedPipeServerSessionId(Pipe: CValuesRef<*>?, ServerSessionId: CValuesRef<*>?): Int = memScoped { GetNamedPipeServerSessionId(Pipe?.getPointer(this), ServerSessionId?.getPointer(this)) }

typealias NAMED_PIPE_MODE = UInt

const val PIPE_WAIT: UInt = 0x0u

const val PIPE_NOWAIT: UInt = 0x1u

const val PIPE_READMODE_BYTE: UInt = 0x0u

const val PIPE_READMODE_MESSAGE: UInt = 0x2u

const val PIPE_CLIENT_END: UInt = 0x0u

const val PIPE_SERVER_END: UInt = 0x1u

const val PIPE_TYPE_BYTE: UInt = 0x0u

const val PIPE_TYPE_MESSAGE: UInt = 0x4u

const val PIPE_ACCEPT_REMOTE_CLIENTS: UInt = 0x0u

const val PIPE_REJECT_REMOTE_CLIENTS: UInt = 0x8u

