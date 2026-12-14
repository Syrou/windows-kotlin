@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.io

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

fun CreateIoCompletionPort(FileHandle: CPointer<*>?, ExistingCompletionPort: CPointer<*>?, CompletionKey: ULong, NumberOfConcurrentThreads: UInt): COpaquePointer? = proc(procs, 0, "KERNEL32.dll", "CreateIoCompletionPort").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(FileHandle), address(ExistingCompletionPort), CompletionKey.toLong(), NumberOfConcurrentThreads.toInt()).toCPointer<COpaque>()

fun CreateIoCompletionPort(FileHandle: CValuesRef<*>?, ExistingCompletionPort: CValuesRef<*>?, CompletionKey: ULong, NumberOfConcurrentThreads: UInt): COpaquePointer? = memScoped { CreateIoCompletionPort(FileHandle?.getPointer(this), ExistingCompletionPort?.getPointer(this), CompletionKey, NumberOfConcurrentThreads) }

fun GetQueuedCompletionStatus(CompletionPort: CPointer<*>?, lpNumberOfBytesTransferred: CPointer<*>?, lpCompletionKey: CPointer<*>?, lpOverlapped: CPointer<*>?, dwMilliseconds: UInt): Int = proc(procs, 1, "KERNEL32.dll", "GetQueuedCompletionStatus").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(CompletionPort), address(lpNumberOfBytesTransferred), address(lpCompletionKey), address(lpOverlapped), dwMilliseconds.toInt())

fun GetQueuedCompletionStatus(CompletionPort: CValuesRef<*>?, lpNumberOfBytesTransferred: CValuesRef<*>?, lpCompletionKey: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, dwMilliseconds: UInt): Int = memScoped { GetQueuedCompletionStatus(CompletionPort?.getPointer(this), lpNumberOfBytesTransferred?.getPointer(this), lpCompletionKey?.getPointer(this), lpOverlapped?.getPointer(this), dwMilliseconds) }

fun GetQueuedCompletionStatusEx(CompletionPort: CPointer<*>?, lpCompletionPortEntries: CPointer<*>?, ulCount: UInt, ulNumEntriesRemoved: CPointer<*>?, dwMilliseconds: UInt, fAlertable: Int): Int = proc(procs, 2, "KERNEL32.dll", "GetQueuedCompletionStatusEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(CompletionPort), address(lpCompletionPortEntries), ulCount.toInt(), address(ulNumEntriesRemoved), dwMilliseconds.toInt(), fAlertable)

fun GetQueuedCompletionStatusEx(CompletionPort: CValuesRef<*>?, lpCompletionPortEntries: CValuesRef<*>?, ulCount: UInt, ulNumEntriesRemoved: CValuesRef<*>?, dwMilliseconds: UInt, fAlertable: Int): Int = memScoped { GetQueuedCompletionStatusEx(CompletionPort?.getPointer(this), lpCompletionPortEntries?.getPointer(this), ulCount, ulNumEntriesRemoved?.getPointer(this), dwMilliseconds, fAlertable) }

fun PostQueuedCompletionStatus(CompletionPort: CPointer<*>?, dwNumberOfBytesTransferred: UInt, dwCompletionKey: ULong, lpOverlapped: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "PostQueuedCompletionStatus").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CompletionPort), dwNumberOfBytesTransferred.toInt(), dwCompletionKey.toLong(), address(lpOverlapped))

fun PostQueuedCompletionStatus(CompletionPort: CValuesRef<*>?, dwNumberOfBytesTransferred: UInt, dwCompletionKey: ULong, lpOverlapped: CValuesRef<*>?): Int = memScoped { PostQueuedCompletionStatus(CompletionPort?.getPointer(this), dwNumberOfBytesTransferred, dwCompletionKey, lpOverlapped?.getPointer(this)) }

fun DeviceIoControl(hDevice: CPointer<*>?, dwIoControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "DeviceIoControl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hDevice), dwIoControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpOverlapped))

fun DeviceIoControl(hDevice: CValuesRef<*>?, dwIoControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { DeviceIoControl(hDevice?.getPointer(this), dwIoControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun GetOverlappedResult(hFile: CPointer<*>?, lpOverlapped: CPointer<*>?, lpNumberOfBytesTransferred: CPointer<*>?, bWait: Int): Int = proc(procs, 5, "KERNEL32.dll", "GetOverlappedResult").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hFile), address(lpOverlapped), address(lpNumberOfBytesTransferred), bWait)

fun GetOverlappedResult(hFile: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpNumberOfBytesTransferred: CValuesRef<*>?, bWait: Int): Int = memScoped { GetOverlappedResult(hFile?.getPointer(this), lpOverlapped?.getPointer(this), lpNumberOfBytesTransferred?.getPointer(this), bWait) }

fun CancelIoEx(hFile: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "CancelIoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpOverlapped))

fun CancelIoEx(hFile: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { CancelIoEx(hFile?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun CancelIo(hFile: CPointer<*>?): Int = proc(procs, 7, "KERNEL32.dll", "CancelIo").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile))

fun CancelIo(hFile: CValuesRef<*>?): Int = memScoped { CancelIo(hFile?.getPointer(this)) }

fun GetOverlappedResultEx(hFile: CPointer<*>?, lpOverlapped: CPointer<*>?, lpNumberOfBytesTransferred: CPointer<*>?, dwMilliseconds: UInt, bAlertable: Int): Int = proc(procs, 8, "KERNEL32.dll", "GetOverlappedResultEx").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hFile), address(lpOverlapped), address(lpNumberOfBytesTransferred), dwMilliseconds.toInt(), bAlertable)

fun GetOverlappedResultEx(hFile: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpNumberOfBytesTransferred: CValuesRef<*>?, dwMilliseconds: UInt, bAlertable: Int): Int = memScoped { GetOverlappedResultEx(hFile?.getPointer(this), lpOverlapped?.getPointer(this), lpNumberOfBytesTransferred?.getPointer(this), dwMilliseconds, bAlertable) }

fun CancelSynchronousIo(hThread: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "CancelSynchronousIo").toCPointer<CFunction<(Long) -> Int>>()!!(address(hThread))

fun CancelSynchronousIo(hThread: CValuesRef<*>?): Int = memScoped { CancelSynchronousIo(hThread?.getPointer(this)) }

fun BindIoCompletionCallback(FileHandle: CPointer<*>?, Function: CPointer<*>?, Flags: UInt): Int = proc(procs, 10, "KERNEL32.dll", "BindIoCompletionCallback").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FileHandle), address(Function), Flags.toInt())

fun BindIoCompletionCallback(FileHandle: CValuesRef<*>?, Function: CValuesRef<*>?, Flags: UInt): Int = memScoped { BindIoCompletionCallback(FileHandle?.getPointer(this), Function?.getPointer(this), Flags) }

class IO_STATUS_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Status: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var Pointer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Information: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class OVERLAPPED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Offset: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var OffsetHigh: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Pointer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Internal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var InternalHigh: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class OVERLAPPED_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lpCompletionKey: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpOverlapped: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Internal: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwNumberOfBytesTransferred: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

