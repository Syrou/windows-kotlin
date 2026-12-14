@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.mapi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val MAPI_OLE: UInt = 0x1u

const val MAPI_OLE_STATIC: UInt = 0x2u

const val MAPI_ORIG: UInt = 0x0u

const val MAPI_TO: UInt = 0x1u

const val MAPI_CC: UInt = 0x2u

const val MAPI_BCC: UInt = 0x3u

const val MAPI_UNREAD: UInt = 0x1u

const val MAPI_RECEIPT_REQUESTED: UInt = 0x2u

const val MAPI_SENT: UInt = 0x4u

const val MAPI_LOGON_UI: UInt = 0x1u

const val MAPI_PASSWORD_UI: UInt = 0x20000u

const val MAPI_NEW_SESSION: UInt = 0x2u

const val MAPI_FORCE_DOWNLOAD: UInt = 0x1000u

const val MAPI_EXTENDED: UInt = 0x20u

const val MAPI_DIALOG: UInt = 0x8u

const val MAPI_FORCE_UNICODE: UInt = 0x40000u

const val MAPI_UNREAD_ONLY: UInt = 0x20u

const val MAPI_GUARANTEE_FIFO: UInt = 0x100u

const val MAPI_LONG_MSGID: UInt = 0x4000u

const val MAPI_PEEK: UInt = 0x80u

const val MAPI_SUPPRESS_ATTACH: UInt = 0x800u

const val MAPI_ENVELOPE_ONLY: UInt = 0x40u

const val MAPI_BODY_AS_FILE: UInt = 0x200u

const val MAPI_AB_NOMODIFY: UInt = 0x400u

const val SUCCESS_SUCCESS: UInt = 0x0u

const val MAPI_USER_ABORT: UInt = 0x1u

const val MAPI_E_USER_ABORT: UInt = 0x1u

const val MAPI_E_FAILURE: UInt = 0x2u

const val MAPI_E_LOGON_FAILURE: UInt = 0x3u

const val MAPI_E_LOGIN_FAILURE: UInt = 0x3u

const val MAPI_E_DISK_FULL: UInt = 0x4u

const val MAPI_E_INSUFFICIENT_MEMORY: UInt = 0x5u

const val MAPI_E_ACCESS_DENIED: UInt = 0x6u

const val MAPI_E_TOO_MANY_SESSIONS: UInt = 0x8u

const val MAPI_E_TOO_MANY_FILES: UInt = 0x9u

const val MAPI_E_TOO_MANY_RECIPIENTS: UInt = 0xau

const val MAPI_E_ATTACHMENT_NOT_FOUND: UInt = 0xbu

const val MAPI_E_ATTACHMENT_OPEN_FAILURE: UInt = 0xcu

const val MAPI_E_ATTACHMENT_WRITE_FAILURE: UInt = 0xdu

const val MAPI_E_UNKNOWN_RECIPIENT: UInt = 0xeu

const val MAPI_E_BAD_RECIPTYPE: UInt = 0xfu

const val MAPI_E_NO_MESSAGES: UInt = 0x10u

const val MAPI_E_INVALID_MESSAGE: UInt = 0x11u

const val MAPI_E_TEXT_TOO_LARGE: UInt = 0x12u

const val MAPI_E_INVALID_SESSION: UInt = 0x13u

const val MAPI_E_TYPE_NOT_SUPPORTED: UInt = 0x14u

const val MAPI_E_AMBIGUOUS_RECIPIENT: UInt = 0x15u

const val MAPI_E_AMBIG_RECIP: UInt = 0x15u

const val MAPI_E_MESSAGE_IN_USE: UInt = 0x16u

const val MAPI_E_NETWORK_FAILURE: UInt = 0x17u

const val MAPI_E_INVALID_EDITFIELDS: UInt = 0x18u

const val MAPI_E_INVALID_RECIPS: UInt = 0x19u

const val MAPI_E_NOT_SUPPORTED: UInt = 0x1au

const val MAPI_E_UNICODE_NOT_SUPPORTED: UInt = 0x1bu

const val MAPI_E_ATTACHMENT_TOO_LARGE: UInt = 0x1cu

fun MAPIFreeBuffer(pv: CPointer<*>?): UInt = proc(procs, 0, "MAPI32.dll", "MAPIFreeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pv)).toUInt()

fun MAPIFreeBuffer(pv: CValuesRef<*>?): UInt = memScoped { MAPIFreeBuffer(pv?.getPointer(this)) }

class MapiFileDesc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nPosition: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpszPathName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpFileType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MapiFileDescW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nPosition: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpszPathName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpFileType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MapiFileTagExt(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbEncoding: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpEncoding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MapiMessage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszNoteText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszMessageType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszDateReceived: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpszConversationID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var flFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpOriginator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var nRecipCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpRecips: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var nFileCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class MapiMessageW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszNoteText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszMessageType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszDateReceived: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpszConversationID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var flFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpOriginator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var nRecipCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpRecips: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var nFileCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class MapiRecipDesc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulRecipClass: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulEIDSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MapiRecipDescW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulRecipClass: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulEIDSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

