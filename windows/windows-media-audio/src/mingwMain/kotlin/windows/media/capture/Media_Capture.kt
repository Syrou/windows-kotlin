@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.capture

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdvancedCapturedPhoto_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedCapturedPhoto_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedCapturedPhoto_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

private fun abiIReference_1_6_12330(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_12330(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiIAdvancedCapturedPhoto2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdvancedCapturedPhoto(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedCapturedPhoto_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdvancedCapturedPhoto_7(ptr, out.ptr))
        out.value
    }
    val context: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedCapturedPhoto_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val frameBoundsRelativeToReferencePhoto: windows.media.capture.IReference_Rect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvancedCapturedPhoto2_6(query(this@AdvancedCapturedPhoto.ptr, guidOf(0x18cf6cd8u, 0xcffeu, 0x42d8u, 0x8104017bb318f4a1uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_Rect(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf072728bu, 0xb292u, 0x4491u, 0x9d4199807a550bbfuL)
    }
}

val IID_IAsyncOperation_AdvancedCapturedPhoto: CValue<GUID> get() = guidOf(0x8f71b217u, 0x61ecu, 0x58abu, 0xa646eede0142d568uL)

private fun abiIAdvancedPhotoCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvancedPhotoCapture_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAdvancedPhotoCapture_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdvancedPhotoCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun captureAsync(): windows.media.capture.AdvancedCapturedPhoto? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdvancedPhotoCapture_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xedf3452cu, 0xd918u, 0x5c95u, 0x8e3a245044dd70dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.AdvancedCapturedPhoto(it) }
            }
        }
    }
    suspend fun captureAsync(context: Inspectable?): windows.media.capture.AdvancedCapturedPhoto? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdvancedPhotoCapture_7(ptr, context?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xedf3452cu, 0xd918u, 0x5c95u, 0x8e3a245044dd70dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.AdvancedCapturedPhoto(it) }
            }
        }
    }
    fun onOptionalReferencePhotoCaptured(handler: (windows.media.capture.AdvancedPhotoCapture?, windows.media.capture.OptionalReferencePhotoCapturedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x843e69bau, 0x5702u, 0x5d97u, 0xab81ef078de3f9b1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AdvancedPhotoCapture(it) }
            val p1 = lent(a1) { windows.media.capture.OptionalReferencePhotoCapturedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAllPhotosCaptured(handler: (windows.media.capture.AdvancedPhotoCapture?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x5cb4a98fu, 0xabf1u, 0x5518u, 0x909426db326a5f4euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AdvancedPhotoCapture(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun finishAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdvancedPhotoCapture_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83ffaafau, 0x6667u, 0x44dcu, 0x973ca6bce596aa0fuL)
    }
}

private fun abiIAppBroadcastBackgroundService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastBackgroundService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastBackgroundService_16(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIAppBroadcastBackgroundService_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundService2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastBackgroundService(ptr: COpaquePointer) : Inspectable(ptr) {
    var plugInState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastBackgroundService_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundService_6(ptr, value))
        }
    var signInInfo: windows.media.capture.AppBroadcastBackgroundServiceSignInInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastBackgroundServiceSignInInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundService_8(ptr, value?.ptr))
        }
    var streamInfo: windows.media.capture.AppBroadcastBackgroundServiceStreamInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastBackgroundServiceStreamInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundService_10(ptr, value?.ptr))
        }
    val appId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val broadcastTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    var viewerCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastBackgroundService_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundService_14(ptr, value))
        }
    fun terminateBroadcast(reason: Int, providerSpecificReason: UInt): Unit = memScoped {
        checkHresult(abiIAppBroadcastBackgroundService_16(ptr, reason, providerSpecificReason))
        Unit
    }
    fun onHeartbeatRequested(handler: (windows.media.capture.AppBroadcastBackgroundService?, windows.media.capture.AppBroadcastHeartbeatRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x633c91cau, 0x4fdeu, 0x5160u, 0x92093fd3a403a917uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundService(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastHeartbeatRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val titleId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    var broadcastLanguage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService2_7(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastBackgroundService2_8(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), h0))
        }
    var broadcastChannel: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundService2_9(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastBackgroundService2_10(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), h0))
        }
    fun onBroadcastTitleChanged(handler: (windows.media.capture.AppBroadcastBackgroundService?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), 11, 12, delegate2(guidOf(0x6e820f00u, 0xe1e0u, 0x5c73u, 0xafd8a47b9b1c1beduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundService(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBroadcastLanguageChanged(handler: (windows.media.capture.AppBroadcastBackgroundService?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), 13, 14, delegate2(guidOf(0x6e820f00u, 0xe1e0u, 0x5c73u, 0xafd8a47b9b1c1beduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundService(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBroadcastChannelChanged(handler: (windows.media.capture.AppBroadcastBackgroundService?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AppBroadcastBackgroundService.ptr, guidOf(0xfc8ccbbfu, 0x5549u, 0x4b87u, 0x959f23ca401fd473uL)), 15, 16, delegate2(guidOf(0x6e820f00u, 0xe1e0u, 0x5c73u, 0xafd8a47b9b1c1beduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundService(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad1e72au, 0xfa94u, 0x46f9u, 0x95fcd71511cda70buL)
    }
}

private fun abiIAppBroadcastBackgroundServiceSignInInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceSignInInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastBackgroundServiceSignInInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val signInState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_6(ptr, out.ptr))
        out.value
    }
    var oAuthRequestUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_7(ptr, value?.ptr))
        }
    var oAuthCallbackUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_9(ptr, value?.ptr))
        }
    val authenticationResult: windows.security.authentication.web.WebAuthenticationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_11(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
    }
    var userName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastBackgroundServiceSignInInfo_12(ptr, h0))
        }
    fun onSignInStateChanged(handler: (windows.media.capture.AppBroadcastBackgroundServiceSignInInfo?, windows.media.capture.AppBroadcastSignInStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xe2672c1au, 0xa3d9u, 0x56f3u, 0x8a7720d30873ce87uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundServiceSignInInfo(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastSignInStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserNameChanged(handler: (windows.media.capture.AppBroadcastBackgroundServiceSignInInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@AppBroadcastBackgroundServiceSignInInfo.ptr, guidOf(0x9104285cu, 0x62cfu, 0x4a3cu, 0xa7eeaeb507404645uL)), 6, 7, delegate2(guidOf(0xf8715188u, 0xefc7u, 0x575cu, 0xad9d695eb2044524uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundServiceSignInInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e735275u, 0x88c8u, 0x4ecau, 0x89ba4825985db880uL)
    }
}

private fun abiIAppBroadcastBackgroundServiceStreamInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIAppBroadcastBackgroundServiceStreamInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIAppBroadcastBackgroundServiceStreamInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastBackgroundServiceStreamInfo2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppBroadcastBackgroundServiceStreamInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val streamState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_6(ptr, out.ptr))
        out.value
    }
    var desiredVideoEncodingBitrate: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_7(ptr, value))
        }
    var bandwidthTestBitrate: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_9(ptr, value))
        }
    var audioCodec: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_11(ptr, h0))
        }
    val broadcastStreamReader: windows.media.capture.AppBroadcastStreamReader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo_13(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastStreamReader(it) }
    }
    fun onStreamStateChanged(handler: (windows.media.capture.AppBroadcastBackgroundServiceStreamInfo?, windows.media.capture.AppBroadcastStreamStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xc110cb8u, 0xb08au, 0x5c07u, 0xb295229049a46c22uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundServiceStreamInfo(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastStreamStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoEncodingResolutionChanged(handler: (windows.media.capture.AppBroadcastBackgroundServiceStreamInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x73c8ec4bu, 0xf104u, 0x5536u, 0xb8b44d9aad61c9b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundServiceStreamInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoEncodingBitrateChanged(handler: (windows.media.capture.AppBroadcastBackgroundServiceStreamInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x73c8ec4bu, 0xf104u, 0x5536u, 0xb8b44d9aad61c9b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastBackgroundServiceStreamInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun reportProblemWithStream(): Unit = memScoped {
        checkHresult(abiIAppBroadcastBackgroundServiceStreamInfo2_6(query(this@AppBroadcastBackgroundServiceStreamInfo.ptr, guidOf(0xbd1e9f6du, 0x94dcu, 0x4fceu, 0x9541a9f129596334uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31dc02bcu, 0x990au, 0x4904u, 0xaa96fe364381f136uL)
    }
}

object AppBroadcastCameraCaptureState {
    const val Stopped: Int = 0
    const val Started: Int = 1
    const val Failed: Int = 2
}

private fun abiIAppBroadcastCameraCaptureStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastCameraCaptureStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastCameraCaptureStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastCameraCaptureStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastCameraCaptureStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e334cd0u, 0xb882u, 0x4b88u, 0x869205999aceb70fuL)
    }
}

object AppBroadcastCameraOverlayLocation {
    const val TopLeft: Int = 0
    const val TopCenter: Int = 1
    const val TopRight: Int = 2
    const val MiddleLeft: Int = 3
    const val MiddleCenter: Int = 4
    const val MiddleRight: Int = 5
    const val BottomLeft: Int = 6
    const val BottomCenter: Int = 7
    const val BottomRight: Int = 8
}

object AppBroadcastCameraOverlaySize {
    const val Small: Int = 0
    const val Medium: Int = 1
    const val Large: Int = 2
}

object AppBroadcastCaptureTargetType {
    const val AppView: Int = 0
    const val EntireDisplay: Int = 1
}

object AppBroadcastExitBroadcastModeReason {
    const val NormalExit: Int = 0
    const val UserCanceled: Int = 1
    const val AuthorizationFail: Int = 2
    const val ForegroundAppActivated: Int = 3
}

private fun abiIAppBroadcastGlobalSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastGlobalSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastGlobalSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastGlobalSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_16(self: COpaquePointer?, a0: Double): Int = method(self, 16).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastGlobalSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_18(self: COpaquePointer?, a0: Double): Int = method(self, 18).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastGlobalSettings_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastGlobalSettings_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastGlobalSettings_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastGlobalSettings_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastGlobalSettings_28(self: COpaquePointer?, a0: UByte): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppBroadcastGlobalSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val isBroadcastEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledByPolicy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGpuConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasHardwareEncoder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isAudioCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isMicrophoneCaptureEnabledByDefault: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isEchoCancellationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var systemAudioGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_16(ptr, value))
        }
    var microphoneGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_18(ptr, value))
        }
    var isCameraCaptureEnabledByDefault: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var selectedCameraId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_23(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastGlobalSettings_22(ptr, h0))
        }
    var cameraOverlayLocation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_24(ptr, value))
        }
    var cameraOverlaySize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_26(ptr, value))
        }
    var isCursorImageCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastGlobalSettings_29(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastGlobalSettings_28(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2cb27a5u, 0x70fcu, 0x4e17u, 0x80bd6ba0fd3ff3a0uL)
    }
}

private fun abiIAppBroadcastHeartbeatRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastHeartbeatRequestedEventArgs_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppBroadcastHeartbeatRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastHeartbeatRequestedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastHeartbeatRequestedEventArgs_6(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcea54283u, 0xee51u, 0x4dbfu, 0x947279a9ed4e2165uL)
    }
}

private fun abiIAppBroadcastManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getGlobalSettings(): windows.media.capture.AppBroadcastGlobalSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastManagerStatics_6(factory("Windows.Media.Capture.AppBroadcastManager", guidOf(0x364e018bu, 0x1e4eu, 0x411fu, 0xab3e92959844c156uL)), out.ptr))
            out.value?.let { windows.media.capture.AppBroadcastGlobalSettings(it) }
        }
    
        fun applyGlobalSettings(value0: windows.media.capture.AppBroadcastGlobalSettings?): Unit = memScoped {
            checkHresult(abiIAppBroadcastManagerStatics_7(factory("Windows.Media.Capture.AppBroadcastManager", guidOf(0x364e018bu, 0x1e4eu, 0x411fu, 0xab3e92959844c156uL)), value0?.ptr))
            Unit
        }
    
        fun getProviderSettings(): windows.media.capture.AppBroadcastProviderSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastManagerStatics_8(factory("Windows.Media.Capture.AppBroadcastManager", guidOf(0x364e018bu, 0x1e4eu, 0x411fu, 0xab3e92959844c156uL)), out.ptr))
            out.value?.let { windows.media.capture.AppBroadcastProviderSettings(it) }
        }
    
        fun applyProviderSettings(value0: windows.media.capture.AppBroadcastProviderSettings?): Unit = memScoped {
            checkHresult(abiIAppBroadcastManagerStatics_9(factory("Windows.Media.Capture.AppBroadcastManager", guidOf(0x364e018bu, 0x1e4eu, 0x411fu, 0xab3e92959844c156uL)), value0?.ptr))
            Unit
        }
    
    }
}

object AppBroadcastMicrophoneCaptureState {
    const val Stopped: Int = 0
    const val Started: Int = 1
    const val Failed: Int = 2
}

private fun abiIAppBroadcastMicrophoneCaptureStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastMicrophoneCaptureStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastMicrophoneCaptureStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastMicrophoneCaptureStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastMicrophoneCaptureStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa86ad5e9u, 0x9440u, 0x4908u, 0x9d0965b7e315d795uL)
    }
}

private fun abiIAppBroadcastPlugIn_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugIn_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugIn_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugIn_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPlugIn(ptr: COpaquePointer) : Inspectable(ptr) {
    val appId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugIn_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerSettings: windows.media.capture.AppBroadcastProviderSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugIn_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastProviderSettings(it) }
    }
    val logo: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugIn_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugIn_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520c1e66u, 0x6513u, 0x4574u, 0xac5423b79729615buL)
    }
}

private fun abiIAppBroadcastPlugInManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppBroadcastPlugIn: CValue<GUID> get() = guidOf(0x5afee04u, 0x1168u, 0x5677u, 0xa05e9854b46b319buL)

private fun abiIVectorView_1_6_12407(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_12408(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppBroadcastPlugIn(ptr: COpaquePointer) : ComVector<windows.media.capture.AppBroadcastPlugIn?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.AppBroadcastPlugIn? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12407(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPlugIn(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12408(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5afee04u, 0x1168u, 0x5677u, 0xa05e9854b46b319buL)
    }
}

private fun abiIAppBroadcastPlugInManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugInManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugInManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugInManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPlugInManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppBroadcastPlugInManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val isBroadcastProviderAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastPlugInManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val plugInList: windows.media.capture.IVectorView_AppBroadcastPlugIn? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugInManager_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.IVectorView_AppBroadcastPlugIn(it) }
    }
    var defaultPlugIn: windows.media.capture.AppBroadcastPlugIn?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPlugInManager_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPlugIn(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastPlugInManager_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe550d979u, 0x27a1u, 0x49a7u, 0xbbf4d7a9e9d07668uL)
        fun getDefault(): windows.media.capture.AppBroadcastPlugInManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastPlugInManagerStatics_6(factory("Windows.Media.Capture.AppBroadcastPlugInManager", guidOf(0xf2645c20u, 0x5c76u, 0x4cdcu, 0x936482fe9eb6534duL)), out.ptr))
            out.value?.let { windows.media.capture.AppBroadcastPlugInManager(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.media.capture.AppBroadcastPlugInManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastPlugInManagerStatics_7(factory("Windows.Media.Capture.AppBroadcastPlugInManager", guidOf(0xf2645c20u, 0x5c76u, 0x4cdcu, 0x936482fe9eb6534duL)), user?.ptr, out.ptr))
            out.value?.let { windows.media.capture.AppBroadcastPlugInManager(it) }
        }
    
    }
}

object AppBroadcastPlugInState {
    const val Unknown: Int = 0
    const val Initialized: Int = 1
    const val MicrosoftSignInRequired: Int = 2
    const val OAuthSignInRequired: Int = 3
    const val ProviderSignInRequired: Int = 4
    const val InBandwidthTest: Int = 5
    const val ReadyToBroadcast: Int = 6
}

private fun abiIAppBroadcastPlugInStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPlugInStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val plugInState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastPlugInStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4881d0f2u, 0xabc5u, 0x4fc6u, 0x84b089370bb47212uL)
    }
}

private fun abiIAppBroadcastPreview_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastPreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIAppBroadcastPreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreview_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun stopPreview(): Unit = memScoped {
        checkHresult(abiIAppBroadcastPreview_6(ptr))
        Unit
    }
    val previewState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastPreview_7(ptr, out.ptr))
        out.value
    }
    val errorCode: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPreview_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    fun onPreviewStateChanged(handler: (windows.media.capture.AppBroadcastPreview?, windows.media.capture.AppBroadcastPreviewStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x41d8b8e1u, 0xdce7u, 0x5ebcu, 0x940fde7dd2a62ab5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastPreview(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastPreviewStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val previewStreamReader: windows.media.capture.AppBroadcastPreviewStreamReader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPreview_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPreviewStreamReader(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14b60f5au, 0x6e4au, 0x4b80u, 0xa14f67ee77d153e7uL)
    }
}

object AppBroadcastPreviewState {
    const val Started: Int = 0
    const val Stopped: Int = 1
    const val Failed: Int = 2
}

private fun abiIAppBroadcastPreviewStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPreviewStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val previewState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastPreviewStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastPreviewStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a57f2deu, 0x8deau, 0x4e86u, 0x90ad03fc26b9653cuL)
    }
}

private fun abiIAppBroadcastPreviewStreamReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPreviewStreamReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_6(ptr, out.ptr))
        out.value
    }
    val videoHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_7(ptr, out.ptr))
        out.value
    }
    val videoStride: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_8(ptr, out.ptr))
        out.value
    }
    val videoBitmapPixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_9(ptr, out.ptr))
        out.value
    }
    val videoBitmapAlphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_10(ptr, out.ptr))
        out.value
    }
    fun tryGetNextVideoFrame(): windows.media.capture.AppBroadcastPreviewStreamVideoFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPreviewStreamReader_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPreviewStreamVideoFrame(it) }
    }
    fun onVideoFrameArrived(handler: (windows.media.capture.AppBroadcastPreviewStreamReader?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x7918f32cu, 0x187fu, 0x5f0fu, 0xb80e6fcaaa5e14b9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastPreviewStreamReader(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92228d50u, 0xdb3fu, 0x40a8u, 0x8cd4f4e371ddab37uL)
    }
}

private fun abiIAppBroadcastPreviewStreamVideoFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamVideoFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPreviewStreamVideoFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoHeader: windows.media.capture.AppBroadcastPreviewStreamVideoHeader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPreviewStreamVideoFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPreviewStreamVideoHeader(it) }
    }
    val videoBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastPreviewStreamVideoFrame_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10fbea1u, 0x94feu, 0x4499u, 0xb8c08d244279fb12uL)
    }
}

private fun abiIAppBroadcastPreviewStreamVideoHeader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamVideoHeader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamVideoHeader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastPreviewStreamVideoHeader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastPreviewStreamVideoHeader(ptr: COpaquePointer) : Inspectable(ptr) {
    val absoluteTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastPreviewStreamVideoHeader_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val relativeTimestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastPreviewStreamVideoHeader_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastPreviewStreamVideoHeader_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val frameId: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppBroadcastPreviewStreamVideoHeader_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bef6113u, 0xda84u, 0x4499u, 0xa7ab87118cb4a157uL)
    }
}

private fun abiIAppBroadcastProviderSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastProviderSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastProviderSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastProviderSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastProviderSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastProviderSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastProviderSettings_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class AppBroadcastProviderSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var defaultBroadcastTitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastProviderSettings_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastProviderSettings_6(ptr, h0))
        }
    var audioEncodingBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_8(ptr, value))
        }
    var customVideoEncodingBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_10(ptr, value))
        }
    var customVideoEncodingHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_12(ptr, value))
        }
    var customVideoEncodingWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_14(ptr, value))
        }
    var videoEncodingBitrateMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_16(ptr, value))
        }
    var videoEncodingResolutionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastProviderSettings_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastProviderSettings_18(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc30bdf62u, 0x9948u, 0x458fu, 0xad50aa06ec03da08uL)
    }
}

private fun abiIAppBroadcastServices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastServices_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIAppBroadcastServices_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppBroadcastServices_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastServices_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastServices_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastServices_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastServices_19(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppBroadcastServices_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastServices(ptr: COpaquePointer) : Inspectable(ptr) {
    var captureTargetType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastServices_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastServices_7(ptr, value))
        }
    var broadcastTitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastServices_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastServices_9(ptr, h0))
        }
    var broadcastLanguage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastServices_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppBroadcastServices_11(ptr, h0))
        }
    val userName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastServices_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val canCapture: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastServices_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun enterBroadcastModeAsync(plugIn: windows.media.capture.AppBroadcastPlugIn?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastServices_14(ptr, plugIn?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun exitBroadcastMode(reason: Int): Unit = memScoped {
        checkHresult(abiIAppBroadcastServices_15(ptr, reason))
        Unit
    }
    fun startBroadcast(): Unit = memScoped {
        checkHresult(abiIAppBroadcastServices_16(ptr))
        Unit
    }
    fun pauseBroadcast(): Unit = memScoped {
        checkHresult(abiIAppBroadcastServices_17(ptr))
        Unit
    }
    fun resumeBroadcast(): Unit = memScoped {
        checkHresult(abiIAppBroadcastServices_18(ptr))
        Unit
    }
    fun startPreview(desiredSize: windows.foundation.Size): windows.media.capture.AppBroadcastPreview? = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredSize.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastServices_19(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastPreview(it) }
    }
    val state: windows.media.capture.AppBroadcastState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastServices_20(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8660b4d6u, 0x969bu, 0x4e3cu, 0xac3a8b042ee4ee63uL)
    }
}

object AppBroadcastSignInResult {
    const val Success: Int = 0
    const val AuthenticationFailed: Int = 1
    const val Unauthorized: Int = 2
    const val ServiceUnavailable: Int = 3
    const val Unknown: Int = 4
}

object AppBroadcastSignInState {
    const val NotSignedIn: Int = 0
    const val MicrosoftSignInInProgress: Int = 1
    const val MicrosoftSignInComplete: Int = 2
    const val OAuthSignInInProgress: Int = 3
    const val OAuthSignInComplete: Int = 4
}

private fun abiIAppBroadcastSignInStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastSignInStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastSignInStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val signInState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastSignInStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val result: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastSignInStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b692a4u, 0x5919u, 0x4a9eu, 0x8d5ec9bb0dd3377auL)
    }
}

private fun abiIAppBroadcastState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastState_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastState_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppBroadcastState_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastState_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppBroadcastState_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastState_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastState(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCaptureTargetRunning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastState_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val viewerCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastState_7(ptr, out.ptr))
        out.value
    }
    var shouldCaptureMicrophone: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastState_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastState_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun restartMicrophoneCapture(): Unit = memScoped {
        checkHresult(abiIAppBroadcastState_10(ptr))
        Unit
    }
    var shouldCaptureCamera: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastState_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastState_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun restartCameraCapture(): Unit = memScoped {
        checkHresult(abiIAppBroadcastState_13(ptr))
        Unit
    }
    val encodedVideoSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastState_14(ptr, out))
        windows.foundation.Size.read(out)
    }
    val microphoneCaptureState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_15(ptr, out.ptr))
        out.value
    }
    val microphoneCaptureError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastState_16(ptr, out.ptr))
        out.value
    }
    val cameraCaptureState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_17(ptr, out.ptr))
        out.value
    }
    val cameraCaptureError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastState_18(ptr, out.ptr))
        out.value
    }
    val streamState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_19(ptr, out.ptr))
        out.value
    }
    val plugInState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_20(ptr, out.ptr))
        out.value
    }
    val oAuthRequestUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastState_21(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val oAuthCallbackUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastState_22(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    var authenticationResult: windows.security.authentication.web.WebAuthenticationResult?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastState_23(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastState_24(ptr, value?.ptr))
        }
    var signInState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppBroadcastState_25(ptr, value))
        }
    val terminationReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastState_27(ptr, out.ptr))
        out.value
    }
    val terminationReasonPlugInSpecific: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastState_28(ptr, out.ptr))
        out.value
    }
    fun onViewerCountChanged(handler: (windows.media.capture.AppBroadcastState?, windows.media.capture.AppBroadcastViewerCountChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x16a22a27u, 0x61c2u, 0x56c2u, 0x93e518d6681ceeb4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastViewerCountChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMicrophoneCaptureStateChanged(handler: (windows.media.capture.AppBroadcastState?, windows.media.capture.AppBroadcastMicrophoneCaptureStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0xf64d996au, 0x3859u, 0x5174u, 0x97b1e33d56dfca3auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastMicrophoneCaptureStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCameraCaptureStateChanged(handler: (windows.media.capture.AppBroadcastState?, windows.media.capture.AppBroadcastCameraCaptureStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0xb59aa695u, 0xb324u, 0x5b43u, 0x815b8ffda6013816uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastCameraCaptureStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPlugInStateChanged(handler: (windows.media.capture.AppBroadcastState?, windows.media.capture.AppBroadcastPlugInStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0x373d850eu, 0x45bu, 0x52a5u, 0x92dac22f924b79fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastPlugInStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStreamStateChanged(handler: (windows.media.capture.AppBroadcastState?, windows.media.capture.AppBroadcastStreamStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0x2545fbd2u, 0x3fb6u, 0x5004u, 0xa47556c059f3d75auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { windows.media.capture.AppBroadcastStreamStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCaptureTargetClosed(handler: (windows.media.capture.AppBroadcastState?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 39, 40, delegate2(guidOf(0xa9b0513cu, 0xd638u, 0x5c5fu, 0x8051791d7aa2d566uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastState(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee08056du, 0x8099u, 0x4dddu, 0x922ec56dac58abfbuL)
    }
}

private fun abiIAppBroadcastStreamAudioFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamAudioFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamAudioFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioHeader: windows.media.capture.AppBroadcastStreamAudioHeader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamAudioFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastStreamAudioHeader(it) }
    }
    val audioBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamAudioFrame_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefab4ac8u, 0x21bau, 0x453fu, 0x8bb75e938a2e9a74uL)
    }
}

private fun abiIAppBroadcastStreamAudioHeader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamAudioHeader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamAudioHeader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamAudioHeader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamAudioHeader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamAudioHeader(ptr: COpaquePointer) : Inspectable(ptr) {
    val absoluteTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamAudioHeader_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val relativeTimestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamAudioHeader_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamAudioHeader_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val hasDiscontinuity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastStreamAudioHeader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val frameId: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppBroadcastStreamAudioHeader_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf21a570u, 0x6b78u, 0x4216u, 0x9f075aff5256f1b7uL)
    }
}

private fun abiIAppBroadcastStreamReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamReader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioChannels: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_6(ptr, out.ptr))
        out.value
    }
    val audioSampleRate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_7(ptr, out.ptr))
        out.value
    }
    val audioAacSequence: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamReader_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val audioBitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_9(ptr, out.ptr))
        out.value
    }
    fun tryGetNextAudioFrame(): windows.media.capture.AppBroadcastStreamAudioFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamReader_10(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastStreamAudioFrame(it) }
    }
    val videoWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_11(ptr, out.ptr))
        out.value
    }
    val videoHeight: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_12(ptr, out.ptr))
        out.value
    }
    val videoBitrate: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastStreamReader_13(ptr, out.ptr))
        out.value
    }
    fun tryGetNextVideoFrame(): windows.media.capture.AppBroadcastStreamVideoFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamReader_14(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastStreamVideoFrame(it) }
    }
    fun onAudioFrameArrived(handler: (windows.media.capture.AppBroadcastStreamReader?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x66d1378bu, 0xe04u, 0x5801u, 0x8bddfeb1081bbecbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastStreamReader(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVideoFrameArrived(handler: (windows.media.capture.AppBroadcastStreamReader?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x66d1378bu, 0xe04u, 0x5801u, 0x8bddfeb1081bbecbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppBroadcastStreamReader(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb338bcf9u, 0x3364u, 0x4460u, 0xb5f13cc2796a8aa2uL)
    }
}

object AppBroadcastStreamState {
    const val Initializing: Int = 0
    const val StreamReady: Int = 1
    const val Started: Int = 2
    const val Paused: Int = 3
    const val Terminated: Int = 4
}

private fun abiIAppBroadcastStreamStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val streamState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppBroadcastStreamStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5108a733u, 0xd008u, 0x4a89u, 0x93be58aed961374euL)
    }
}

private fun abiIAppBroadcastStreamVideoFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamVideoFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoHeader: windows.media.capture.AppBroadcastStreamVideoHeader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamVideoFrame_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastStreamVideoHeader(it) }
    }
    val videoBuffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastStreamVideoFrame_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf97cf2bu, 0xc9e4u, 0x4e88u, 0x8194d814cbd585d8uL)
    }
}

private fun abiIAppBroadcastStreamVideoHeader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoHeader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoHeader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoHeader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoHeader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastStreamVideoHeader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastStreamVideoHeader(ptr: COpaquePointer) : Inspectable(ptr) {
    val absoluteTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamVideoHeader_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val relativeTimestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamVideoHeader_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppBroadcastStreamVideoHeader_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val isKeyFrame: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastStreamVideoHeader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasDiscontinuity: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastStreamVideoHeader_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val frameId: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppBroadcastStreamVideoHeader_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9ebeceu, 0x7e32u, 0x432du, 0x8ca236bf10b9f462uL)
    }
}

object AppBroadcastTerminationReason {
    const val NormalTermination: Int = 0
    const val LostConnectionToService: Int = 1
    const val NoNetworkConnectivity: Int = 2
    const val ServiceAbort: Int = 3
    const val ServiceError: Int = 4
    const val ServiceUnavailable: Int = 5
    const val InternalError: Int = 6
    const val UnsupportedFormat: Int = 7
    const val BackgroundTaskTerminated: Int = 8
    const val BackgroundTaskUnresponsive: Int = 9
}

private fun abiIAppBroadcastTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val backgroundService: windows.media.capture.AppBroadcastBackgroundService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastBackgroundService(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdeebab35u, 0xec5eu, 0x4d8fu, 0xb1c05da6e8c75638uL)
    }
}

object AppBroadcastVideoEncodingBitrateMode {
    const val Custom: Int = 0
    const val Auto: Int = 1
}

object AppBroadcastVideoEncodingResolutionMode {
    const val Custom: Int = 0
    const val Auto: Int = 1
}

private fun abiIAppBroadcastViewerCountChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastViewerCountChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val viewerCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppBroadcastViewerCountChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6e11825u, 0x5401u, 0x4adeu, 0x8bd2c14ecee6807duL)
    }
}

private fun abiIAppCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCapture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureStatics2_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class AppCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCapturingAudio: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCapture_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCapturingVideo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCapture_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onCapturingChanged(handler: (windows.media.capture.AppCapture?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xf5cb24b5u, 0xff00u, 0x58dfu, 0xb46017bbf2cd64d3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCapture(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9749d453u, 0xa29au, 0x45edu, 0x8f2922d09942cff7uL)
        fun getForCurrentView(): windows.media.capture.AppCapture? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppCaptureStatics_6(factory("Windows.Media.Capture.AppCapture", guidOf(0xf922dd6cu, 0xa7eu, 0x4e74u, 0x8b209c1f902d08a1uL)), out.ptr))
            out.value?.let { windows.media.capture.AppCapture(it) }
        }
    
        suspend fun setAllowedAsync(allowed: Boolean): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppCaptureStatics2_6(factory("Windows.Media.Capture.AppCapture", guidOf(0xb2d881d4u, 0x836cu, 0x4da4u, 0xafd7facc041e1cf3uL)), (if (allowed) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIAppCaptureAlternateShortcutKeys_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys2_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys3_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys3_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureAlternateShortcutKeys3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys3_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureAlternateShortcutKeys3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureAlternateShortcutKeys3_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppCaptureAlternateShortcutKeys(ptr: COpaquePointer) : Inspectable(ptr) {
    var toggleGameBarKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_6(ptr, value))
        }
    var toggleGameBarKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_8(ptr, value))
        }
    var saveHistoricalVideoKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_10(ptr, value))
        }
    var saveHistoricalVideoKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_12(ptr, value))
        }
    var toggleRecordingKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_14(ptr, value))
        }
    var toggleRecordingKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_16(ptr, value))
        }
    var takeScreenshotKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_18(ptr, value))
        }
    var takeScreenshotKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_20(ptr, value))
        }
    var toggleRecordingIndicatorKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_22(ptr, value))
        }
    var toggleRecordingIndicatorKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys_24(ptr, value))
        }
    var toggleMicrophoneCaptureKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys2_7(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0xc3669090u, 0xdd17u, 0x47f0u, 0x95e5ce42286cf338uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys2_6(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0xc3669090u, 0xdd17u, 0x47f0u, 0x95e5ce42286cf338uL)), value))
        }
    var toggleMicrophoneCaptureKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys2_9(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0xc3669090u, 0xdd17u, 0x47f0u, 0x95e5ce42286cf338uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys2_8(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0xc3669090u, 0xdd17u, 0x47f0u, 0x95e5ce42286cf338uL)), value))
        }
    var toggleCameraCaptureKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys3_7(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys3_6(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), value))
        }
    var toggleCameraCaptureKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys3_9(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys3_8(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), value))
        }
    var toggleBroadcastKey: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys3_11(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys3_10(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), value))
        }
    var toggleBroadcastKeyModifiers: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureAlternateShortcutKeys3_13(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureAlternateShortcutKeys3_12(query(this@AppCaptureAlternateShortcutKeys.ptr, guidOf(0x7b81448cu, 0x418eu, 0x469cu, 0xa49a45b597c826b6uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19e8e0efu, 0x236cu, 0x40f9u, 0xb38f9b7dd65d1cccuL)
    }
}

private fun abiIAppCaptureDurationGeneratedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureDurationGeneratedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppCaptureDurationGeneratedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1f5563bu, 0xffa1u, 0x44c9u, 0x975f27fbeb553b35uL)
    }
}

private fun abiIAppCaptureFileGeneratedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureFileGeneratedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureFileGeneratedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4189fbf4u, 0x465eu, 0x45bfu, 0x907f165b3fb23758uL)
    }
}

object AppCaptureHistoricalBufferLengthUnit {
    const val Megabytes: Int = 0
    const val Seconds: Int = 1
}

private fun abiIAppCaptureManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getCurrentSettings(): windows.media.capture.AppCaptureSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppCaptureManagerStatics_6(factory("Windows.Media.Capture.AppCaptureManager", guidOf(0x7d9e3ea7u, 0x6282u, 0x4735u, 0x8d4eaa45f90f6723uL)), out.ptr))
            out.value?.let { windows.media.capture.AppCaptureSettings(it) }
        }
    
        fun applySettings(appCaptureSettings: windows.media.capture.AppCaptureSettings?): Unit = memScoped {
            checkHresult(abiIAppCaptureManagerStatics_7(factory("Windows.Media.Capture.AppCaptureManager", guidOf(0x7d9e3ea7u, 0x6282u, 0x4735u, 0x8d4eaa45f90f6723uL)), appCaptureSettings?.ptr))
            Unit
        }
    
    }
}

object AppCaptureMetadataPriority {
    const val Informational: Int = 0
    const val Important: Int = 1
}

private fun abiIAppCaptureMetadataWriter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppCaptureMetadataWriter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIAppCaptureMetadataWriter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Double, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIAppCaptureMetadataWriter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppCaptureMetadataWriter_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIAppCaptureMetadataWriter_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Double, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIAppCaptureMetadataWriter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureMetadataWriter_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppCaptureMetadataWriter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_12563(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppCaptureMetadataWriter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Capture.AppCaptureMetadataWriter"))
    fun addStringEvent(name: String, value0: String, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiIAppCaptureMetadataWriter_6(ptr, h0, h1, priority))
        Unit
    }
    fun addInt32Event(name: String, value0: Int, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIAppCaptureMetadataWriter_7(ptr, h0, value0, priority))
        Unit
    }
    fun addDoubleEvent(name: String, value0: Double, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIAppCaptureMetadataWriter_8(ptr, h0, value0, priority))
        Unit
    }
    fun startStringState(name: String, value0: String, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiIAppCaptureMetadataWriter_9(ptr, h0, h1, priority))
        Unit
    }
    fun startInt32State(name: String, value0: Int, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIAppCaptureMetadataWriter_10(ptr, h0, value0, priority))
        Unit
    }
    fun startDoubleState(name: String, value0: Double, priority: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIAppCaptureMetadataWriter_11(ptr, h0, value0, priority))
        Unit
    }
    fun stopState(name: String): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiIAppCaptureMetadataWriter_12(ptr, h0))
        Unit
    }
    fun stopAllStates(): Unit = memScoped {
        checkHresult(abiIAppCaptureMetadataWriter_13(ptr))
        Unit
    }
    val remainingStorageBytesAvailable: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppCaptureMetadataWriter_14(ptr, out.ptr))
        out.value
    }
    fun onMetadataPurged(handler: (windows.media.capture.AppCaptureMetadataWriter?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x1aaed84cu, 0xed87u, 0x5f38u, 0xa9d13553128d4a62uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureMetadataWriter(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@AppCaptureMetadataWriter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0ce4877u, 0x9aafu, 0x46b4u, 0xad316a60b441c780uL)
    }
}

object AppCaptureMicrophoneCaptureState {
    const val Stopped: Int = 0
    const val Started: Int = 1
    const val Failed: Int = 2
}

private fun abiIAppCaptureMicrophoneCaptureStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureMicrophoneCaptureStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureMicrophoneCaptureStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureMicrophoneCaptureStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureMicrophoneCaptureStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324d249eu, 0x45bcu, 0x4c35u, 0xbc35e469fc7a69e0uL)
    }
}

private fun abiIAppCaptureRecordOperation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppCaptureRecordOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureRecordOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_12330(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIAppCaptureRecordOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureRecordOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIAppCaptureRecordOperation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureRecordOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun stopRecording(): Unit = memScoped {
        checkHresult(abiIAppCaptureRecordOperation_6(ptr))
        Unit
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureRecordOperation_7(ptr, out.ptr))
        out.value
    }
    val errorCode: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureRecordOperation_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val duration: windows.media.capture.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureRecordOperation_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_TimeSpan(it) }
    }
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureRecordOperation_10(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    val isFileTruncated: windows.media.capture.IReference_Boolean? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureRecordOperation_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_Boolean(it) }
    }
    fun onStateChanged(handler: (windows.media.capture.AppCaptureRecordOperation?, windows.media.capture.AppCaptureRecordingStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x227cbf02u, 0x2dfbu, 0x5425u, 0x85b10d62ce5d1243uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureRecordOperation(it) }
            val p1 = lent(a1) { windows.media.capture.AppCaptureRecordingStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDurationGenerated(handler: (windows.media.capture.AppCaptureRecordOperation?, windows.media.capture.AppCaptureDurationGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xab6419b5u, 0x9917u, 0x5275u, 0x98769e46b9abada7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureRecordOperation(it) }
            val p1 = lent(a1) { windows.media.capture.AppCaptureDurationGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFileGenerated(handler: (windows.media.capture.AppCaptureRecordOperation?, windows.media.capture.AppCaptureFileGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xf00f69e5u, 0x9ee6u, 0x5119u, 0x9c39f279f9ffd908uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureRecordOperation(it) }
            val p1 = lent(a1) { windows.media.capture.AppCaptureFileGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc66020a9u, 0x1538u, 0x495cu, 0x9bbb2ba870ec5861uL)
    }
}

object AppCaptureRecordingState {
    const val InProgress: Int = 0
    const val Completed: Int = 1
    const val Failed: Int = 2
}

private fun abiIAppCaptureRecordingStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureRecordingStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureRecordingStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureRecordingStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val errorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureRecordingStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24fc8712u, 0xe305u, 0x490du, 0xb4156b1c9049736buL)
    }
}

private fun abiIAppCaptureServices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureServices_7(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAppCaptureServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureServices(ptr: COpaquePointer) : Inspectable(ptr) {
    fun record(): windows.media.capture.AppCaptureRecordOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureServices_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppCaptureRecordOperation(it) }
    }
    fun recordTimeSpan(startTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): windows.media.capture.AppCaptureRecordOperation? = memScoped {
        val s0 = allocArray<LongVar>(1)
        startTime.write(s0)
        val s1 = allocArray<LongVar>(1)
        duration.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureServices_7(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
        out.value?.let { windows.media.capture.AppCaptureRecordOperation(it) }
    }
    val canCapture: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureServices_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val state: windows.media.capture.AppCaptureState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureServices_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppCaptureState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44fec0b5u, 0x34f5u, 0x4f18u, 0xae8cb9123abbfc0duL)
    }
}

private fun abiIAppCaptureSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_26(self: COpaquePointer?, a0: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_28(self: COpaquePointer?, a0: Long): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_36(self: COpaquePointer?, a0: UByte): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings3_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings4_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings4_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings4_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings4_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppCaptureSettings5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings5_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureSettings5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureSettings5_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppCaptureSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var appCaptureDestinationFolder: windows.storage.StorageFolder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureSettings_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_6(ptr, value?.ptr))
        }
    var audioEncodingBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureSettings_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_8(ptr, value))
        }
    var isAudioCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var customVideoEncodingBitrate: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureSettings_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_12(ptr, value))
        }
    var customVideoEncodingHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureSettings_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_14(ptr, value))
        }
    var customVideoEncodingWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureSettings_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_16(ptr, value))
        }
    var historicalBufferLength: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureSettings_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_18(ptr, value))
        }
    var historicalBufferLengthUnit: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureSettings_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_20(ptr, value))
        }
    var isHistoricalCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isHistoricalCaptureOnBatteryAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_25(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_24(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isHistoricalCaptureOnWirelessDisplayAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_27(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_26(ptr, (if (value) 1 else 0).toUByte()))
        }
    var maximumRecordLength: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppCaptureSettings_29(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAppCaptureSettings_28(ptr, byValue(s0, 8L)))
        }
    var screenshotDestinationFolder: windows.storage.StorageFolder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureSettings_31(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_30(ptr, value?.ptr))
        }
    var videoEncodingBitrateMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureSettings_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_32(ptr, value))
        }
    var videoEncodingResolutionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureSettings_35(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_34(ptr, value))
        }
    var isAppCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_37(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings_36(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isCpuConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_38(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledByPolicy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_39(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMemoryConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_40(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasHardwareEncoder: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings_41(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGpuConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings2_6(query(this@AppCaptureSettings.ptr, guidOf(0xfcb8cee7u, 0xe26bu, 0x476fu, 0x9b1aec342d2a8fdeuL)), out.ptr))
        out.value.toInt() != 0
    }
    val alternateShortcutKeys: windows.media.capture.AppCaptureAlternateShortcutKeys? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppCaptureSettings2_7(query(this@AppCaptureSettings.ptr, guidOf(0xfcb8cee7u, 0xe26bu, 0x476fu, 0x9b1aec342d2a8fdeuL)), out.ptr))
        out.value?.let { windows.media.capture.AppCaptureAlternateShortcutKeys(it) }
    }
    var isMicrophoneCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings3_7(query(this@AppCaptureSettings.ptr, guidOf(0xa93502feu, 0x88c2u, 0x42d6u, 0xaaaa40feffd75aecuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings3_6(query(this@AppCaptureSettings.ptr, guidOf(0xa93502feu, 0x88c2u, 0x42d6u, 0xaaaa40feffd75aecuL)), (if (value) 1 else 0).toUByte()))
        }
    var isMicrophoneCaptureEnabledByDefault: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings4_7(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings4_6(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), (if (value) 1 else 0).toUByte()))
        }
    var systemAudioGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppCaptureSettings4_9(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings4_8(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), value))
        }
    var microphoneGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppCaptureSettings4_11(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings4_10(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), value))
        }
    var videoEncodingFrameRateMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureSettings4_13(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings4_12(query(this@AppCaptureSettings.ptr, guidOf(0x7c2774cu, 0x1a81u, 0x482fu, 0xa244049d95f25b0buL)), value))
        }
    var isEchoCancellationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings5_7(query(this@AppCaptureSettings.ptr, guidOf(0x18894522u, 0xb0e8u, 0x4ba0u, 0x8f133eaa5fa4013buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings5_6(query(this@AppCaptureSettings.ptr, guidOf(0x18894522u, 0xb0e8u, 0x4ba0u, 0x8f133eaa5fa4013buL)), (if (value) 1 else 0).toUByte()))
        }
    var isCursorImageCaptureEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureSettings5_9(query(this@AppCaptureSettings.ptr, guidOf(0x18894522u, 0xb0e8u, 0x4ba0u, 0x8f133eaa5fa4013buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureSettings5_8(query(this@AppCaptureSettings.ptr, guidOf(0x18894522u, 0xb0e8u, 0x4ba0u, 0x8f133eaa5fa4013buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14683a86u, 0x8807u, 0x48d3u, 0x883a970ee4532a39uL)
    }
}

private fun abiIAppCaptureState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureState_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppCaptureState_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppCaptureState_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppCaptureState_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppCaptureState(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTargetRunning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureState_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHistoricalCaptureEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureState_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var shouldCaptureMicrophone: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppCaptureState_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppCaptureState_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun restartMicrophoneCapture(): Unit = memScoped {
        checkHresult(abiIAppCaptureState_10(ptr))
        Unit
    }
    val microphoneCaptureState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppCaptureState_11(ptr, out.ptr))
        out.value
    }
    val microphoneCaptureError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppCaptureState_12(ptr, out.ptr))
        out.value
    }
    fun onMicrophoneCaptureStateChanged(handler: (windows.media.capture.AppCaptureState?, windows.media.capture.AppCaptureMicrophoneCaptureStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xb28a1a3u, 0x372eu, 0x50e9u, 0xa61337b97cfd7a68uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureState(it) }
            val p1 = lent(a1) { windows.media.capture.AppCaptureMicrophoneCaptureStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCaptureTargetClosed(handler: (windows.media.capture.AppCaptureState?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xb74ae481u, 0x777bu, 0x5bc9u, 0x83da562d905a43f1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.AppCaptureState(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73134372u, 0xd4ebu, 0x44ceu, 0x9538465f506ac4eauL)
    }
}

object AppCaptureVideoEncodingBitrateMode {
    const val Custom: Int = 0
    const val High: Int = 1
    const val Standard: Int = 2
}

object AppCaptureVideoEncodingFrameRateMode {
    const val Standard: Int = 0
    const val High: Int = 1
}

object AppCaptureVideoEncodingResolutionMode {
    const val Custom: Int = 0
    const val High: Int = 1
    const val Standard: Int = 2
}

private fun abiICameraCaptureUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiICameraCaptureUI_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class CameraCaptureUI(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Capture.CameraCaptureUI"))
    val photoSettings: windows.media.capture.CameraCaptureUIPhotoCaptureSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraCaptureUI_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CameraCaptureUIPhotoCaptureSettings(it) }
    }
    val videoSettings: windows.media.capture.CameraCaptureUIVideoCaptureSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraCaptureUI_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.CameraCaptureUIVideoCaptureSettings(it) }
    }
    suspend fun captureFileAsync(mode: Int): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICameraCaptureUI_8(ptr, mode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48587540u, 0x6f93u, 0x4bb4u, 0xb8f3e89e48948c91uL)
    }
}

object CameraCaptureUIMaxPhotoResolution {
    const val HighestAvailable: Int = 0
    const val VerySmallQvga: Int = 1
    const val SmallVga: Int = 2
    const val MediumXga: Int = 3
    const val Large3M: Int = 4
    const val VeryLarge5M: Int = 5
}

object CameraCaptureUIMaxVideoResolution {
    const val HighestAvailable: Int = 0
    const val LowDefinition: Int = 1
    const val StandardDefinition: Int = 2
    const val HighDefinition: Int = 3
}

object CameraCaptureUIMode {
    const val PhotoOrVideo: Int = 0
    const val Photo: Int = 1
    const val Video: Int = 2
}

private fun abiICameraCaptureUIPhotoCaptureSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIPhotoCaptureSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIPhotoCaptureSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIPhotoCaptureSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIPhotoCaptureSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIPhotoCaptureSettings_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIPhotoCaptureSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIPhotoCaptureSettings_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIPhotoCaptureSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIPhotoCaptureSettings_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CameraCaptureUIPhotoCaptureSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICameraCaptureUIPhotoCaptureSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIPhotoCaptureSettings_7(ptr, value))
        }
    var maxResolution: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICameraCaptureUIPhotoCaptureSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIPhotoCaptureSettings_9(ptr, value))
        }
    var croppedSizeInPixels: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraCaptureUIPhotoCaptureSettings_10(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICameraCaptureUIPhotoCaptureSettings_11(ptr, byValue(s0, 8L)))
        }
    var croppedAspectRatio: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICameraCaptureUIPhotoCaptureSettings_12(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICameraCaptureUIPhotoCaptureSettings_13(ptr, byValue(s0, 8L)))
        }
    var allowCropping: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICameraCaptureUIPhotoCaptureSettings_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIPhotoCaptureSettings_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9f5be97u, 0x3472u, 0x46a8u, 0x8a9e04ce42ccc97duL)
    }
}

object CameraCaptureUIPhotoFormat {
    const val Jpeg: Int = 0
    const val Png: Int = 1
    const val JpegXR: Int = 2
}

private fun abiICameraCaptureUIVideoCaptureSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIVideoCaptureSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIVideoCaptureSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIVideoCaptureSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIVideoCaptureSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIVideoCaptureSettings_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICameraCaptureUIVideoCaptureSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraCaptureUIVideoCaptureSettings_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CameraCaptureUIVideoCaptureSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICameraCaptureUIVideoCaptureSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIVideoCaptureSettings_7(ptr, value))
        }
    var maxResolution: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICameraCaptureUIVideoCaptureSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIVideoCaptureSettings_9(ptr, value))
        }
    var maxDurationInSeconds: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICameraCaptureUIVideoCaptureSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIVideoCaptureSettings_11(ptr, value))
        }
    var allowTrimming: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICameraCaptureUIVideoCaptureSettings_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICameraCaptureUIVideoCaptureSettings_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64e92d1fu, 0xa28du, 0x425au, 0xb84fe568335ff24euL)
    }
}

object CameraCaptureUIVideoFormat {
    const val Mp4: Int = 0
    const val Wmv: Int = 1
}

private fun abiICameraOptionsUIStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CameraOptionsUI(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun show(mediaCapture: windows.media.capture.MediaCapture?): Unit = memScoped {
            checkHresult(abiICameraOptionsUIStatics_6(factory("Windows.Media.Capture.CameraOptionsUI", guidOf(0x3b0d5e34u, 0x3906u, 0x4b7du, 0x946c7bde844499aeuL)), mediaCapture?.ptr))
            Unit
        }
    
    }
}

private fun abiICapturedFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentTypeProvider_6_12661(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_6_12662(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7_12663(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8_12664(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9_12665(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10_12666(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11_12667(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12_12668(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13_12669(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14_12670(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6_12671(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIOutputStream_7_12672(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6_12673(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiICapturedFrameWithSoftwareBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrame2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrame2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CapturedFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICapturedFrame_6(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICapturedFrame_7(ptr, out.ptr))
        out.value
    }
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6_12661(query(this@CapturedFrame.ptr, guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)), out.ptr))
        takeHstring(out.value)
    }
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6_12662(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7_12663(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8_12664(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9_12665(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10_12666(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11_12667(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12_12668(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13_12669(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14_12670(query(this@CapturedFrame.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6_12671(query(this@CapturedFrame.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7_12672(query(this@CapturedFrame.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@CapturedFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6_12673(query(this@CapturedFrame.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    val softwareBitmap: windows.graphics.imaging.SoftwareBitmap? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameWithSoftwareBitmap_6(query(this@CapturedFrame.ptr, guidOf(0xb58e8b6eu, 0x8503u, 0x49b5u, 0x9e86897d26a3ff3duL)), out.ptr))
        out.value?.let { windows.graphics.imaging.SoftwareBitmap(it) }
    }
    val controlValues: windows.media.capture.CapturedFrameControlValues? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrame2_6(query(this@CapturedFrame.ptr, guidOf(0x543fa6d1u, 0xbd78u, 0x4866u, 0xadda24314bc65deauL)), out.ptr))
        out.value?.let { windows.media.capture.CapturedFrameControlValues(it) }
    }
    val bitmapProperties: windows.graphics.imaging.BitmapPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrame2_7(query(this@CapturedFrame.ptr, guidOf(0x543fa6d1u, 0xbd78u, 0x4866u, 0xadda24314bc65deauL)), out.ptr))
        out.value?.let { windows.graphics.imaging.BitmapPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dd2de1fu, 0x571bu, 0x44d8u, 0x8e80a08a1578766euL)
    }
}

private fun abiICapturedFrameControlValues_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiICapturedFrameControlValues_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_CaptureSceneMode: CValue<GUID> get() = guidOf(0xe20596aau, 0xbbeu, 0x5203u, 0xbe6b6b71ff5b0843uL)

class IReference_CaptureSceneMode(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20596aau, 0xbbeu, 0x5203u, 0xbe6b6b71ff5b0843uL)
    }
}

private fun abiICapturedFrameControlValues_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_MediaCaptureFocusState: CValue<GUID> get() = guidOf(0x58820185u, 0x5da0u, 0x5faau, 0x86da9bd9f03974fauL)

class IReference_MediaCaptureFocusState(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58820185u, 0x5da0u, 0x5faau, 0x86da9bd9f03974fauL)
    }
}

private fun abiICapturedFrameControlValues2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiICapturedFrameControlValues2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedFrameControlValues2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_WhiteBalanceGain: CValue<GUID> get() = guidOf(0x79c7838au, 0x39e2u, 0x5287u, 0xac3bb118db251002uL)

data class WhiteBalanceGain(val r: Double, val g: Double, val b: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = r
        fieldAt<DoubleVar>(memory, 8L).value = g
        fieldAt<DoubleVar>(memory, 16L).value = b
    }

    companion object {
        fun read(memory: COpaquePointer): WhiteBalanceGain = WhiteBalanceGain(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value)
    }
}

class IReference_WhiteBalanceGain(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.media.capture.WhiteBalanceGain get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIReference_1_6_12330(ptr, out))
        windows.media.capture.WhiteBalanceGain.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c7838au, 0x39e2u, 0x5287u, 0xac3bb118db251002uL)
    }
}

private fun abiICapturedFrameControlValues2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CapturedFrameControlValues(ptr: COpaquePointer) : Inspectable(ptr) {
    val exposure: windows.media.capture.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_TimeSpan(it) }
    }
    val exposureCompensation: windows.media.capture.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_Single(it) }
    }
    val isoSpeed: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val focus: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val sceneMode: windows.media.capture.IReference_CaptureSceneMode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_10(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_CaptureSceneMode(it) }
    }
    val flashed: windows.media.capture.IReference_Boolean? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_Boolean(it) }
    }
    val flashPowerPercent: windows.media.capture.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_12(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_Single(it) }
    }
    val whiteBalance: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_13(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val zoomFactor: windows.media.capture.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues_14(ptr, out.ptr))
        out.value?.let { windows.media.capture.IReference_Single(it) }
    }
    val focusState: windows.media.capture.IReference_MediaCaptureFocusState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues2_6(query(this@CapturedFrameControlValues.ptr, guidOf(0x500b2b88u, 0x6d2u, 0x4aa7u, 0xa7dbd37af73321d8uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_MediaCaptureFocusState(it) }
    }
    val isoDigitalGain: windows.media.capture.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues2_7(query(this@CapturedFrameControlValues.ptr, guidOf(0x500b2b88u, 0x6d2u, 0x4aa7u, 0xa7dbd37af73321d8uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_Double(it) }
    }
    val isoAnalogGain: windows.media.capture.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues2_8(query(this@CapturedFrameControlValues.ptr, guidOf(0x500b2b88u, 0x6d2u, 0x4aa7u, 0xa7dbd37af73321d8uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_Double(it) }
    }
    val sensorFrameRate: windows.media.mediaproperties.MediaRatio? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues2_9(query(this@CapturedFrameControlValues.ptr, guidOf(0x500b2b88u, 0x6d2u, 0x4aa7u, 0xa7dbd37af73321d8uL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaRatio(it) }
    }
    val whiteBalanceGain: windows.media.capture.IReference_WhiteBalanceGain? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedFrameControlValues2_10(query(this@CapturedFrameControlValues.ptr, guidOf(0x500b2b88u, 0x6d2u, 0x4aa7u, 0xa7dbd37af73321d8uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_WhiteBalanceGain(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90c65b7fu, 0x4e0du, 0x4ca4u, 0x882d7a144fed0a90uL)
    }
}

private fun abiICapturedPhoto_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICapturedPhoto_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CapturedPhoto(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedPhoto_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val thumbnail: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICapturedPhoto_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0ce7e5au, 0xcfccu, 0x4d6cu, 0x8ad10869208aca16uL)
    }
}

object ForegroundActivationArgument {
    const val SignInRequired: Int = 0
    const val MoreSettings: Int = 1
}

object GameBarCommand {
    const val OpenGameBar: Int = 0
    const val RecordHistoricalBuffer: Int = 1
    const val ToggleStartStopRecord: Int = 2
    const val StartRecord: Int = 3
    const val StopRecord: Int = 4
    const val TakeScreenshot: Int = 5
    const val StartBroadcast: Int = 6
    const val StopBroadcast: Int = 7
    const val PauseBroadcast: Int = 8
    const val ResumeBroadcast: Int = 9
    const val ToggleStartStopBroadcast: Int = 10
    const val ToggleMicrophoneCapture: Int = 11
    const val ToggleCameraCapture: Int = 12
    const val ToggleRecordingIndicator: Int = 13
}

object GameBarCommandOrigin {
    const val ShortcutKey: Int = 0
    const val Cortana: Int = 1
    const val AppCommand: Int = 2
}

private fun abiIGameBarServices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServices_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGameBarServices_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGameBarServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServices_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServices_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServices_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBarServices(ptr: COpaquePointer) : Inspectable(ptr) {
    val targetCapturePolicy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameBarServices_6(ptr, out.ptr))
        out.value
    }
    fun enableCapture(): Unit = memScoped {
        checkHresult(abiIGameBarServices_7(ptr))
        Unit
    }
    fun disableCapture(): Unit = memScoped {
        checkHresult(abiIGameBarServices_8(ptr))
        Unit
    }
    val targetInfo: windows.media.capture.GameBarServicesTargetInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServices_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.GameBarServicesTargetInfo(it) }
    }
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServices_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appBroadcastServices: windows.media.capture.AppBroadcastServices? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServices_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppBroadcastServices(it) }
    }
    val appCaptureServices: windows.media.capture.AppCaptureServices? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServices_12(ptr, out.ptr))
        out.value?.let { windows.media.capture.AppCaptureServices(it) }
    }
    fun onCommandReceived(handler: (windows.media.capture.GameBarServices?, windows.media.capture.GameBarServicesCommandEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xdab4f7eu, 0xbfecu, 0x59e1u, 0x82cfebf64b1db4f3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.GameBarServices(it) }
            val p1 = lent(a1) { windows.media.capture.GameBarServicesCommandEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dbead57u, 0x50a6u, 0x499eu, 0x8c6cd330a7311796uL)
    }
}

private fun abiIGameBarServicesCommandEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServicesCommandEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBarServicesCommandEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val command: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameBarServicesCommandEventArgs_6(ptr, out.ptr))
        out.value
    }
    val origin: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameBarServicesCommandEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74226b2u, 0xf176u, 0x4fcfu, 0x8fbbcf698b2eb8e0uL)
    }
}

object GameBarServicesDisplayMode {
    const val Windowed: Int = 0
    const val FullScreenExclusive: Int = 1
}

private fun abiIGameBarServicesManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBarServicesManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onGameBarServicesCreated(handler: (windows.media.capture.GameBarServicesManager?, windows.media.capture.GameBarServicesManagerGameBarServicesCreatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x2f85b809u, 0x7d8bu, 0x5be4u, 0x9a6981386d874c7fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.GameBarServicesManager(it) }
            val p1 = lent(a1) { windows.media.capture.GameBarServicesManagerGameBarServicesCreatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a4b9cfau, 0x7f8bu, 0x4c60u, 0x9dbb0bcd262dffc6uL)
        fun getDefault(): windows.media.capture.GameBarServicesManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameBarServicesManagerStatics_6(factory("Windows.Media.Capture.GameBarServicesManager", guidOf(0x34c1b616u, 0xff25u, 0x4792u, 0x98f2d3753f15ac13uL)), out.ptr))
            out.value?.let { windows.media.capture.GameBarServicesManager(it) }
        }
    
    }
}

private fun abiIGameBarServicesManagerGameBarServicesCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBarServicesManagerGameBarServicesCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val gameBarServices: windows.media.capture.GameBarServices? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServicesManagerGameBarServicesCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.GameBarServices(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xededbd9cu, 0x143eu, 0x49a3u, 0xa5ea0b1995c8d46euL)
    }
}

private fun abiIGameBarServicesTargetInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServicesTargetInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServicesTargetInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarServicesTargetInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBarServicesTargetInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServicesTargetInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServicesTargetInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val titleId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameBarServicesTargetInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameBarServicesTargetInfo_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4202f92u, 0x1611u, 0x4e05u, 0xb6efdfd737ae33b0uL)
    }
}

object GameBarTargetCapturePolicy {
    const val EnabledBySystem: Int = 0
    const val EnabledByUser: Int = 1
    const val NotEnabled: Int = 2
    const val ProhibitedBySystem: Int = 3
    const val ProhibitedByPublisher: Int = 4
}

object KnownVideoProfile {
    const val VideoRecording: Int = 0
    const val HighQualityPhoto: Int = 1
    const val BalancedVideoAndPhoto: Int = 2
    const val VideoConferencing: Int = 3
    const val PhotoSequence: Int = 4
    const val HighFrameRate: Int = 5
    const val VariablePhotoSequence: Int = 6
    const val HdrWithWcgVideo: Int = 7
    const val HdrWithWcgPhoto: Int = 8
    const val VideoHdr8: Int = 9
    const val CompressedCamera: Int = 10
}

private fun abiILowLagMediaRecording_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagMediaRecording_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagMediaRecording_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagMediaRecording2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILowLagMediaRecording2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MediaCapturePauseResult: CValue<GUID> get() = guidOf(0x202a2618u, 0x5478u, 0x5ebau, 0x9bd39d83f462747euL)

private fun abiILowLagMediaRecording3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_MediaCaptureStopResult: CValue<GUID> get() = guidOf(0xeb798827u, 0xa4a9u, 0x533au, 0x9e830fb085b2ad36uL)

private fun abiILowLagMediaRecording3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLagMediaRecording(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun finishAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun pauseAsync(behavior: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording2_6(query(this@LowLagMediaRecording.ptr, guidOf(0x6369c758u, 0x5644u, 0x41e2u, 0x97af8ef56a25e225uL)), behavior, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun resumeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording2_7(query(this@LowLagMediaRecording.ptr, guidOf(0x6369c758u, 0x5644u, 0x41e2u, 0x97af8ef56a25e225uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun pauseWithResultAsync(behavior: Int): windows.media.capture.MediaCapturePauseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording3_6(query(this@LowLagMediaRecording.ptr, guidOf(0x5c33ab12u, 0x48f7u, 0x47dau, 0xb41e90880a5fe0ecuL)), behavior, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfe726311u, 0x26bfu, 0x51cdu, 0xbdebf40f8f469d0auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.MediaCapturePauseResult(it) }
            }
        }
    }
    suspend fun stopWithResultAsync(): windows.media.capture.MediaCaptureStopResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagMediaRecording3_7(query(this@LowLagMediaRecording.ptr, guidOf(0x5c33ab12u, 0x48f7u, 0x47dau, 0xb41e90880a5fe0ecuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5d4e0674u, 0x1df4u, 0x5326u, 0xba7872f6655d2a76uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.MediaCaptureStopResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c8baf7u, 0xff3fu, 0x49f0u, 0xa477f195e3ce5108uL)
    }
}

val IID_IAsyncOperation_CapturedPhoto: CValue<GUID> get() = guidOf(0xaf5235b1u, 0x4778u, 0x55e1u, 0xb49f608048ea9bd9uL)

private fun abiILowLagPhotoCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoCapture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLagPhotoCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun captureAsync(): windows.media.capture.CapturedPhoto? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagPhotoCapture_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfdb0aa78u, 0x4e1u, 0x56b3u, 0xb6fcf4de79cd41a0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.CapturedPhoto(it) }
            }
        }
    }
    suspend fun finishAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagPhotoCapture_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa37251b7u, 0x6b44u, 0x473du, 0x8f24f703d6c0ec44uL)
    }
}

private fun abiILowLagPhotoSequenceCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceCapture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLagPhotoSequenceCapture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLagPhotoSequenceCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagPhotoSequenceCapture_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagPhotoSequenceCapture_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun finishAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLagPhotoSequenceCapture_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onPhotoCaptured(handler: (windows.media.capture.LowLagPhotoSequenceCapture?, windows.media.capture.PhotoCapturedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xb98aab3au, 0xfe80u, 0x5b27u, 0x88c3e77ff585a96buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.LowLagPhotoSequenceCapture(it) }
            val p1 = lent(a1) { windows.media.capture.PhotoCapturedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cc346bbu, 0xb9a9u, 0x4c91u, 0x8ffa287e9c668669uL)
    }
}

private fun abiIMediaCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaCapture_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIMediaCapture_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaCapture_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_26(self: COpaquePointer?, a0: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaCapture_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCapture_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCapture_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoPreview_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCaptureVideoPreview_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMediaCaptureVideoPreview_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LowLagMediaRecording: CValue<GUID> get() = guidOf(0x4febefccu, 0xbec0u, 0x5433u, 0xa7ba7603d1edc7b9uL)

private fun abiIMediaCapture2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_LowLagPhotoCapture: CValue<GUID> get() = guidOf(0xaf24404bu, 0x7e0du, 0x5ffeu, 0xbbc8aaf6ffe208fcuL)

private fun abiIMediaCapture2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_LowLagPhotoSequenceCapture: CValue<GUID> get() = guidOf(0xac9f0460u, 0x9d14u, 0x5af0u, 0xb17b37ea2d76a80duL)

private fun abiIMediaCapture2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

val IID_IAsyncOperation_VariablePhotoSequenceCapture: CValue<GUID> get() = guidOf(0x327c8bcu, 0x3148u, 0x53f3u, 0x8a3dcdb12e49e132uL)

private fun abiIMediaCapture3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IMediaExtension: CValue<GUID> get() = guidOf(0xf5cb3303u, 0x1c1fu, 0x5d30u, 0xb402efa192e80c49uL)

private fun abiIMediaCapture4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMediaCapture4_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaCapture4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_VideoFrame: CValue<GUID> get() = guidOf(0xf12e515du, 0xac45u, 0x5153u, 0x96b2ce53ab594a57uL)

private fun abiIMediaCapture4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapture4_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AdvancedPhotoCapture: CValue<GUID> get() = guidOf(0x8eb156d9u, 0x2ce4u, 0x5ecdu, 0x81f4a08731fb74cfuL)

private fun abiIMediaCapture4_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture5_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMediaCapture5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_MediaFrameSource: CValue<GUID> get() = guidOf(0x534ea61fu, 0x8be7u, 0x5e93u, 0xb01bae1f9dd242a4uL)

private fun abiIMapView_2_6_12764(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_12765(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_12766(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_MediaFrameSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.media.capture.frames.MediaFrameSource? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_12764(ptr, h0, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSource(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_12765(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_12766(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x534ea61fu, 0x8be7u, 0x5e93u, 0xb01bae1f9dd242a4uL)
    }
}

private fun abiIMediaCapture5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MediaFrameReader: CValue<GUID> get() = guidOf(0xa10cb14du, 0x7935u, 0x5c87u, 0x90268abe792a3be5uL)

private fun abiIMediaCapture5_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture5_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMediaCapture5_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

val IID_IIterable_MediaFrameSource: CValue<GUID> get() = guidOf(0xd447be3u, 0x8c91u, 0x581du, 0x807117984b8b5994uL)

val IID_IIterator_MediaFrameSource: CValue<GUID> get() = guidOf(0xd05e53cdu, 0xbbecu, 0x5fb7u, 0x8e4ede86115b5e88uL)

private fun abiIIterator_1_6_12771(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_12772(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_12773(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_MediaFrameSource(ptr: COpaquePointer) : ComIterator<windows.media.capture.frames.MediaFrameSource?>(ptr) {
    override val current: windows.media.capture.frames.MediaFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_12771(ptr, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSource(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_12772(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_12773(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd05e53cdu, 0xbbecu, 0x5fb7u, 0x8e4ede86115b5e88uL)
    }
}

private fun abiIIterable_1_6_12774(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_MediaFrameSource(ptr: COpaquePointer) : ComIterable<windows.media.capture.frames.MediaFrameSource?>(ptr) {
    override fun first(): windows.media.capture.IIterator_MediaFrameSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_12774(ptr, out.ptr))
        out.value?.let { windows.media.capture.IIterator_MediaFrameSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd447be3u, 0x8c91u, 0x581du, 0x807117984b8b5994uL)
    }
}

val IID_IAsyncOperation_MultiSourceMediaFrameReader: CValue<GUID> get() = guidOf(0x53d56be8u, 0xf110u, 0x5226u, 0x9ce1a8c26a572576uL)

private fun abiIMediaCapture6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCapture7_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMediaCaptureStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_MediaCaptureVideoProfile: CValue<GUID> get() = guidOf(0x75626cf9u, 0x1f99u, 0x5e10u, 0xbd03f2961e85af1fuL)

class IVectorView_MediaCaptureVideoProfile(ptr: COpaquePointer) : ComVector<windows.media.capture.MediaCaptureVideoProfile?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.MediaCaptureVideoProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12407(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12408(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75626cf9u, 0x1f99u, 0x5e10u, 0xbd03f2961e85af1fuL)
    }
}

private fun abiIMediaCaptureStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCaptureStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaCaptureStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MediaCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Capture.MediaCapture"))
    suspend fun initializeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun initializeAsync(mediaCaptureInitializationSettings: windows.media.capture.MediaCaptureInitializationSettings?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_7(ptr, mediaCaptureInitializationSettings?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startRecordToStorageFileAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, file: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_8(ptr, encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startRecordToStreamAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, stream: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_9(ptr, encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startRecordToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customMediaSink: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = customMediaSink?.let { query(it.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_10(ptr, encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startRecordToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customSinkActivationId: String, customSinkSettings: Inspectable?): Unit {
        val operation = memScoped {
            val h1 = hstringOf(customSinkActivationId)
            val q2 = customSinkSettings?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_11(ptr, encodingProfile?.ptr, h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopRecordAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun capturePhotoToStorageFileAsync(type: windows.media.mediaproperties.ImageEncodingProperties?, file: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_13(ptr, type?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun capturePhotoToStreamAsync(type: windows.media.mediaproperties.ImageEncodingProperties?, stream: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_14(ptr, type?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun addEffectAsync(mediaStreamType: Int, effectActivationID: String, effectSettings: Inspectable?): Unit {
        val operation = memScoped {
            val h1 = hstringOf(effectActivationID)
            val q2 = effectSettings?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_15(ptr, mediaStreamType, h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearEffectsAsync(mediaStreamType: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture_16(ptr, mediaStreamType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onFailed(handler: (windows.media.capture.MediaCapture?, windows.media.capture.MediaCaptureFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x2014effbu, 0x5cd8u, 0x4f08u, 0xa3140d360da59f14uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { windows.media.capture.MediaCaptureFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRecordLimitationExceeded(handler: (windows.media.capture.MediaCapture?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate1(guidOf(0x3fae8f2eu, 0x4fe1u, 0x4ffdu, 0xaabae1f1337d4e53uL)) { a0 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            handler(p0)
            p0?.release()
        })
    }
    val mediaCaptureSettings: windows.media.capture.MediaCaptureSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapture_23(ptr, out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureSettings(it) }
    }
    val audioDeviceController: windows.media.devices.AudioDeviceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapture_24(ptr, out.ptr))
        out.value?.let { windows.media.devices.AudioDeviceController(it) }
    }
    val videoDeviceController: windows.media.devices.VideoDeviceController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapture_25(ptr, out.ptr))
        out.value?.let { windows.media.devices.VideoDeviceController(it) }
    }
    fun setPreviewMirroring(value0: Boolean): Unit = memScoped {
        checkHresult(abiIMediaCapture_26(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun getPreviewMirroring(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCapture_27(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setPreviewRotation(value0: Int): Unit = memScoped {
        checkHresult(abiIMediaCapture_28(ptr, value0))
        Unit
    }
    fun getPreviewRotation(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCapture_29(ptr, out.ptr))
        out.value
    }
    fun setRecordRotation(value0: Int): Unit = memScoped {
        checkHresult(abiIMediaCapture_30(ptr, value0))
        Unit
    }
    fun getRecordRotation(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCapture_31(ptr, out.ptr))
        out.value
    }
    suspend fun startPreviewAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureVideoPreview_6(query(this@MediaCapture.ptr, guidOf(0x27727073u, 0x549eu, 0x447fu, 0xa20a4f03c479d8c0uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startPreviewToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customMediaSink: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = customMediaSink?.let { query(it.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureVideoPreview_7(query(this@MediaCapture.ptr, guidOf(0x27727073u, 0x549eu, 0x447fu, 0xa20a4f03c479d8c0uL)), encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startPreviewToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customSinkActivationId: String, customSinkSettings: Inspectable?): Unit {
        val operation = memScoped {
            val h1 = hstringOf(customSinkActivationId)
            val q2 = customSinkSettings?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureVideoPreview_8(query(this@MediaCapture.ptr, guidOf(0x27727073u, 0x549eu, 0x447fu, 0xa20a4f03c479d8c0uL)), encodingProfile?.ptr, h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopPreviewAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureVideoPreview_9(query(this@MediaCapture.ptr, guidOf(0x27727073u, 0x549eu, 0x447fu, 0xa20a4f03c479d8c0uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun prepareLowLagRecordToStorageFileAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, file: Inspectable?): windows.media.capture.LowLagMediaRecording? {
        val operation = memScoped {
            val q1 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_6(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x64a8f80cu, 0xe646u, 0x52bbu, 0x8f4b2a1d6b0b8219uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagMediaRecording(it) }
            }
        }
    }
    suspend fun prepareLowLagRecordToStreamAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, stream: Inspectable?): windows.media.capture.LowLagMediaRecording? {
        val operation = memScoped {
            val q1 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_7(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x64a8f80cu, 0xe646u, 0x52bbu, 0x8f4b2a1d6b0b8219uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagMediaRecording(it) }
            }
        }
    }
    suspend fun prepareLowLagRecordToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customMediaSink: Inspectable?): windows.media.capture.LowLagMediaRecording? {
        val operation = memScoped {
            val q1 = customMediaSink?.let { query(it.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_8(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), encodingProfile?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x64a8f80cu, 0xe646u, 0x52bbu, 0x8f4b2a1d6b0b8219uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagMediaRecording(it) }
            }
        }
    }
    suspend fun prepareLowLagRecordToCustomSinkAsync(encodingProfile: windows.media.mediaproperties.MediaEncodingProfile?, customSinkActivationId: String, customSinkSettings: Inspectable?): windows.media.capture.LowLagMediaRecording? {
        val operation = memScoped {
            val h1 = hstringOf(customSinkActivationId)
            val q2 = customSinkSettings?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_9(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), encodingProfile?.ptr, h1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x64a8f80cu, 0xe646u, 0x52bbu, 0x8f4b2a1d6b0b8219uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagMediaRecording(it) }
            }
        }
    }
    suspend fun prepareLowLagPhotoCaptureAsync(type: windows.media.mediaproperties.ImageEncodingProperties?): windows.media.capture.LowLagPhotoCapture? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_10(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), type?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cebb368u, 0x4e84u, 0x500au, 0x9a5f7b9a1ade1f44uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagPhotoCapture(it) }
            }
        }
    }
    suspend fun prepareLowLagPhotoSequenceCaptureAsync(type: windows.media.mediaproperties.ImageEncodingProperties?): windows.media.capture.LowLagPhotoSequenceCapture? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_11(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), type?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x767e0fdcu, 0x9563u, 0x572du, 0x84e19caab0deb63fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.LowLagPhotoSequenceCapture(it) }
            }
        }
    }
    suspend fun setEncodingPropertiesAsync(mediaStreamType: Int, mediaEncodingProperties: Inspectable?, encoderProperties: windows.media.mediaproperties.MediaPropertySet?): Unit {
        val operation = memScoped {
            val q1 = mediaEncodingProperties?.let { query(it.ptr, guidOf(0xb4002af6u, 0xacd4u, 0x4e5au, 0xa24b5d7498a8b8c4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture2_12(query(this@MediaCapture.ptr, guidOf(0x9cc68260u, 0x7da1u, 0x4043u, 0xb65221b8878daff9uL)), mediaStreamType, q1, encoderProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@MediaCapture.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun prepareVariablePhotoSequenceCaptureAsync(type: windows.media.mediaproperties.ImageEncodingProperties?): windows.media.capture.core.VariablePhotoSequenceCapture? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture3_6(query(this@MediaCapture.ptr, guidOf(0xd4136f30u, 0x1564u, 0x466eu, 0xbc0aaf94e02ab016uL)), type?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x18a55dd3u, 0x1e3u, 0x5ae5u, 0x9b5ec84ad40cf6b7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.core.VariablePhotoSequenceCapture(it) }
            }
        }
    }
    fun onFocusChanged(handler: (windows.media.capture.MediaCapture?, windows.media.capture.MediaCaptureFocusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaCapture.ptr, guidOf(0xd4136f30u, 0x1564u, 0x466eu, 0xbc0aaf94e02ab016uL)), 7, 8, delegate2(guidOf(0x561d9e8u, 0x290u, 0x5332u, 0xb15eb0d51abe737cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { windows.media.capture.MediaCaptureFocusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPhotoConfirmationCaptured(handler: (windows.media.capture.MediaCapture?, windows.media.capture.PhotoConfirmationCapturedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaCapture.ptr, guidOf(0xd4136f30u, 0x1564u, 0x466eu, 0xbc0aaf94e02ab016uL)), 9, 10, delegate2(guidOf(0x37dc3b13u, 0xb096u, 0x5f43u, 0x8104f0dc4302e2b5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { windows.media.capture.PhotoConfirmationCapturedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun addAudioEffectAsync(definition: Inspectable?): windows.media.IMediaExtension? {
        val operation = memScoped {
            val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_6(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9c1b578eu, 0xfb7du, 0x5babu, 0xba3986387fe533b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.IMediaExtension(it) }
            }
        }
    }
    suspend fun addVideoEffectAsync(definition: Inspectable?, mediaStreamType: Int): windows.media.IMediaExtension? {
        val operation = memScoped {
            val q0 = definition?.let { query(it.ptr, guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_7(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), q0, mediaStreamType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9c1b578eu, 0xfb7du, 0x5babu, 0xba3986387fe533b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.IMediaExtension(it) }
            }
        }
    }
    suspend fun pauseRecordAsync(behavior: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_8(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), behavior, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun resumeRecordAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_9(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onCameraStreamStateChanged(handler: (windows.media.capture.MediaCapture?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), 10, 11, delegate2(guidOf(0x44c588f1u, 0x1bb7u, 0x5e12u, 0x84133cf0373c0bc8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val cameraStreamState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCapture4_12(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), out.ptr))
        out.value
    }
    suspend fun getPreviewFrameAsync(): windows.media.VideoFrame? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_13(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6086f2fbu, 0x4a29u, 0x54cau, 0xb6a3f2391a03bc3buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.VideoFrame(it) }
            }
        }
    }
    suspend fun getPreviewFrameAsync(destination: windows.media.VideoFrame?): windows.media.VideoFrame? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_14(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), destination?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6086f2fbu, 0x4a29u, 0x54cau, 0xb6a3f2391a03bc3buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.VideoFrame(it) }
            }
        }
    }
    fun onThermalStatusChanged(handler: (windows.media.capture.MediaCapture?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), 15, 16, delegate2(guidOf(0x44c588f1u, 0x1bb7u, 0x5e12u, 0x84133cf0373c0bc8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val thermalStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCapture4_17(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), out.ptr))
        out.value
    }
    suspend fun prepareAdvancedPhotoCaptureAsync(encodingProperties: windows.media.mediaproperties.ImageEncodingProperties?): windows.media.capture.AdvancedPhotoCapture? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture4_18(query(this@MediaCapture.ptr, guidOf(0xbacd6fd6u, 0xfb08u, 0x4947u, 0xaea2ce14eff0ce13uL)), encodingProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd1dfaec8u, 0xeed3u, 0x5ce3u, 0x983218344c98fa71uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.AdvancedPhotoCapture(it) }
            }
        }
    }
    suspend fun removeEffectAsync(effect: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = effect?.let { query(it.ptr, guidOf(0x7915118u, 0x45dfu, 0x442bu, 0x8a3ff7826a6370abuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_6(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun pauseRecordWithResultAsync(behavior: Int): windows.media.capture.MediaCapturePauseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_7(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), behavior, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfe726311u, 0x26bfu, 0x51cdu, 0xbdebf40f8f469d0auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.MediaCapturePauseResult(it) }
            }
        }
    }
    suspend fun stopRecordWithResultAsync(): windows.media.capture.MediaCaptureStopResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_8(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5d4e0674u, 0x1df4u, 0x5326u, 0xba7872f6655d2a76uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.MediaCaptureStopResult(it) }
            }
        }
    }
    val frameSources: windows.media.capture.IMapView_String_MediaFrameSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapture5_9(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), out.ptr))
        out.value?.let { windows.media.capture.IMapView_String_MediaFrameSource(it) }
    }
    suspend fun createFrameReaderAsync(inputSource: windows.media.capture.frames.MediaFrameSource?): windows.media.capture.frames.MediaFrameReader? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_10(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), inputSource?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa6214dadu, 0xb917u, 0x5c89u, 0xa068e32c9a7037d3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.frames.MediaFrameReader(it) }
            }
        }
    }
    suspend fun createFrameReaderAsync(inputSource: windows.media.capture.frames.MediaFrameSource?, outputSubtype: String): windows.media.capture.frames.MediaFrameReader? {
        val operation = memScoped {
            val h1 = hstringOf(outputSubtype)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_11(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), inputSource?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa6214dadu, 0xb917u, 0x5c89u, 0xa068e32c9a7037d3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.frames.MediaFrameReader(it) }
            }
        }
    }
    suspend fun createFrameReaderAsync(inputSource: windows.media.capture.frames.MediaFrameSource?, outputSubtype: String, outputSize: windows.graphics.imaging.BitmapSize): windows.media.capture.frames.MediaFrameReader? {
        val operation = memScoped {
            val h1 = hstringOf(outputSubtype)
            val s2 = allocArray<LongVar>(1)
            outputSize.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture5_12(query(this@MediaCapture.ptr, guidOf(0xda787c22u, 0x3a9bu, 0x4720u, 0xa71e97900a316e5auL)), inputSource?.ptr, h1, byValue(s2, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa6214dadu, 0xb917u, 0x5c89u, 0xa068e32c9a7037d3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.frames.MediaFrameReader(it) }
            }
        }
    }
    fun onCaptureDeviceExclusiveControlStatusChanged(handler: (windows.media.capture.MediaCapture?, windows.media.capture.MediaCaptureDeviceExclusiveControlStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MediaCapture.ptr, guidOf(0x228948bdu, 0x4b20u, 0x4bb1u, 0x9fd6a583212a1012uL)), 6, 7, delegate2(guidOf(0x5c91f8bau, 0xb379u, 0x53ffu, 0xa28824e7883bf592uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCapture(it) }
            val p1 = lent(a1) { windows.media.capture.MediaCaptureDeviceExclusiveControlStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createMultiSourceFrameReaderAsync(inputSources: Inspectable?): windows.media.capture.frames.MultiSourceMediaFrameReader? {
        val operation = memScoped {
            val q0 = inputSources?.let { query(it.ptr, guidOf(0xd447be3u, 0x8c91u, 0x581du, 0x807117984b8b5994uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCapture6_8(query(this@MediaCapture.ptr, guidOf(0x228948bdu, 0x4b20u, 0x4bb1u, 0x9fd6a583212a1012uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x69993778u, 0xa48cu, 0x50ccu, 0xa6f05368f58a297auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.capture.frames.MultiSourceMediaFrameReader(it) }
            }
        }
    }
    fun createRelativePanelWatcher(captureMode: Int, displayRegion: windows.ui.windowmanagement.DisplayRegion?): windows.media.capture.MediaCaptureRelativePanelWatcher? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapture7_6(query(this@MediaCapture.ptr, guidOf(0x9169f102u, 0x8888u, 0x541au, 0x95bc24e4d462542auL)), captureMode, displayRegion?.ptr, out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureRelativePanelWatcher(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc61afbb4u, 0xfb10u, 0x4a34u, 0xac18ca80d9c8e7eeuL)
        fun isVideoProfileSupported(videoDeviceId: String): Boolean = memScoped {
            val h0 = hstringOf(videoDeviceId)
            val out = alloc<UByteVar>()
            checkHresult(abiIMediaCaptureStatics_6(factory("Windows.Media.Capture.MediaCapture", guidOf(0xacef81ffu, 0x99edu, 0x4645u, 0x965e1925cfc63834uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun findAllVideoProfiles(videoDeviceId: String): windows.media.capture.IVectorView_MediaCaptureVideoProfile? = memScoped {
            val h0 = hstringOf(videoDeviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureStatics_7(factory("Windows.Media.Capture.MediaCapture", guidOf(0xacef81ffu, 0x99edu, 0x4645u, 0x965e1925cfc63834uL)), h0, out.ptr))
            out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfile(it) }
        }
    
        fun findConcurrentProfiles(videoDeviceId: String): windows.media.capture.IVectorView_MediaCaptureVideoProfile? = memScoped {
            val h0 = hstringOf(videoDeviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureStatics_8(factory("Windows.Media.Capture.MediaCapture", guidOf(0xacef81ffu, 0x99edu, 0x4645u, 0x965e1925cfc63834uL)), h0, out.ptr))
            out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfile(it) }
        }
    
        fun findKnownVideoProfiles(videoDeviceId: String, name: Int): windows.media.capture.IVectorView_MediaCaptureVideoProfile? = memScoped {
            val h0 = hstringOf(videoDeviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMediaCaptureStatics_9(factory("Windows.Media.Capture.MediaCapture", guidOf(0xacef81ffu, 0x99edu, 0x4645u, 0x965e1925cfc63834uL)), h0, name, out.ptr))
            out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfile(it) }
        }
    
    }
}

object MediaCaptureDeviceExclusiveControlReleaseMode {
    const val OnDispose: Int = 0
    const val OnAllStreamsStopped: Int = 1
}

object MediaCaptureDeviceExclusiveControlStatus {
    const val ExclusiveControlAvailable: Int = 0
    const val SharedReadOnlyAvailable: Int = 1
}

private fun abiIMediaCaptureDeviceExclusiveControlStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureDeviceExclusiveControlStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureDeviceExclusiveControlStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureDeviceExclusiveControlStatusChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureDeviceExclusiveControlStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d2f920du, 0xa588u, 0x43c6u, 0x89d65ad322af006auL)
    }
}

private fun abiIMediaCaptureFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureFailedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val code: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaCaptureFailedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80fde3f4u, 0x54c4u, 0x42c0u, 0x8d19cea1a87ca18buL)
    }
}

private fun abiIMediaCaptureFocusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureFocusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val focusState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureFocusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81e1bc7fu, 0x2277u, 0x493eu, 0xabeed3f44ff98c04uL)
    }
}

private fun abiIMediaCaptureInitializationSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings5_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings5_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaCaptureInitializationSettings6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings6_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaCaptureInitializationSettings7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings7_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureInitializationSettings7_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureInitializationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Capture.MediaCaptureInitializationSettings"))
    var audioDeviceId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCaptureInitializationSettings_6(ptr, h0))
        }
    var videoDeviceId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMediaCaptureInitializationSettings_8(ptr, h0))
        }
    var streamingCaptureMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings_10(ptr, value))
        }
    var photoCaptureSource: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings_12(ptr, value))
        }
    var mediaCategory: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings2_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x404e0626u, 0xc9dcu, 0x43e9u, 0xaee4e6bf1b57b44cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings2_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x404e0626u, 0xc9dcu, 0x43e9u, 0xaee4e6bf1b57b44cuL)), value))
        }
    var audioProcessing: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings2_9(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x404e0626u, 0xc9dcu, 0x43e9u, 0xaee4e6bf1b57b44cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings2_8(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x404e0626u, 0xc9dcu, 0x43e9u, 0xaee4e6bf1b57b44cuL)), value))
        }
    var audioSource: windows.media.core.IMediaSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings3_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x4160519du, 0xbe48u, 0x4730u, 0x81040cf6e9e97948uL)), out.ptr))
        out.value?.let { windows.media.core.IMediaSource(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)) }
            checkHresult(abiIMediaCaptureInitializationSettings3_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x4160519du, 0xbe48u, 0x4730u, 0x81040cf6e9e97948uL)), q0))
        }
    var videoSource: windows.media.core.IMediaSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings3_9(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x4160519du, 0xbe48u, 0x4730u, 0x81040cf6e9e97948uL)), out.ptr))
        out.value?.let { windows.media.core.IMediaSource(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe7bfb599u, 0xa09du, 0x4c21u, 0xbcdf20af4f86b3d9uL)) }
            checkHresult(abiIMediaCaptureInitializationSettings3_8(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x4160519du, 0xbe48u, 0x4730u, 0x81040cf6e9e97948uL)), q0))
        }
    var videoProfile: windows.media.capture.MediaCaptureVideoProfile?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings4_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfile(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings4_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), value?.ptr))
        }
    var previewMediaDescription: windows.media.capture.MediaCaptureVideoProfileMediaDescription?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings4_8(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfileMediaDescription(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings4_9(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), value?.ptr))
        }
    var recordMediaDescription: windows.media.capture.MediaCaptureVideoProfileMediaDescription?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings4_10(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfileMediaDescription(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings4_11(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), value?.ptr))
        }
    var photoMediaDescription: windows.media.capture.MediaCaptureVideoProfileMediaDescription?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings4_12(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfileMediaDescription(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings4_13(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xf502a537u, 0x4cb7u, 0x4d28u, 0x95ed4f9f012e0518uL)), value?.ptr))
        }
    var sourceGroup: windows.media.capture.frames.MediaFrameSourceGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings5_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings5_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), value?.ptr))
        }
    var sharingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings5_8(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings5_9(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), value))
        }
    var memoryPreference: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureInitializationSettings5_10(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings5_11(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xd5a2e3b8u, 0x2626u, 0x4e94u, 0xb7b35308a0f64b1auL)), value))
        }
    var alwaysPlaySystemShutterSound: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureInitializationSettings6_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xb2e26b47u, 0x3db1u, 0x4d33u, 0xab630ffa09056585uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings6_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0xb2e26b47u, 0x3db1u, 0x4d33u, 0xab630ffa09056585uL)), (if (value) 1 else 0).toUByte()))
        }
    var deviceUriPasswordCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings7_6(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x41546967u, 0xf58au, 0x5d82u, 0x9ef4ed572fb5e34euL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings7_7(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x41546967u, 0xf58au, 0x5d82u, 0x9ef4ed572fb5e34euL)), value?.ptr))
        }
    var deviceUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureInitializationSettings7_8(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x41546967u, 0xf58au, 0x5d82u, 0x9ef4ed572fb5e34euL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMediaCaptureInitializationSettings7_9(query(this@MediaCaptureInitializationSettings.ptr, guidOf(0x41546967u, 0xf58au, 0x5d82u, 0x9ef4ed572fb5e34euL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9782ba70u, 0xea65u, 0x4900u, 0x93568ca887726884uL)
    }
}

object MediaCaptureMemoryPreference {
    const val Auto: Int = 0
    const val Cpu: Int = 1
}

private fun abiIMediaCapturePauseResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCapturePauseResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCapturePauseResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val lastFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCapturePauseResult_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    val recordDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCapturePauseResult_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@MediaCapturePauseResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaec47ca3u, 0x4477u, 0x4b04u, 0xa06f2c1c5182fe9duL)
    }
}

private fun abiIMediaCaptureRelativePanelWatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureRelativePanelWatcher_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaCaptureRelativePanelWatcher_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MediaCaptureRelativePanelWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    val relativePanel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureRelativePanelWatcher_6(ptr, out.ptr))
        out.value
    }
    fun onChanged(handler: (windows.media.capture.MediaCaptureRelativePanelWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xe4314ca0u, 0x8288u, 0x5965u, 0xa0d367d0b532bdc5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.MediaCaptureRelativePanelWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIMediaCaptureRelativePanelWatcher_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIMediaCaptureRelativePanelWatcher_10(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@MediaCaptureRelativePanelWatcher.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d896566u, 0x4beu, 0x5b89u, 0xb30ebd34a9f12db0uL)
    }
}

private fun abiIMediaCaptureSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_12330(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIMediaCaptureSettings2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureSettings3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val videoDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val streamingCaptureMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureSettings_8(ptr, out.ptr))
        out.value
    }
    val photoCaptureSource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureSettings_9(ptr, out.ptr))
        out.value
    }
    val videoDeviceCharacteristic: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureSettings_10(ptr, out.ptr))
        out.value
    }
    val concurrentRecordAndPhotoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureSettings2_6(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value.toInt() != 0
    }
    val concurrentRecordAndPhotoSequenceSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureSettings2_7(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value.toInt() != 0
    }
    val cameraSoundRequiredForRegion: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureSettings2_8(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value.toInt() != 0
    }
    val horizontal35mmEquivalentFocalLength: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings2_9(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val pitchOffsetDegrees: windows.media.capture.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings2_10(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_Int32(it) }
    }
    val vertical35mmEquivalentFocalLength: windows.media.capture.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings2_11(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value?.let { windows.media.capture.IReference_UInt32(it) }
    }
    val mediaCategory: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureSettings2_12(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value
    }
    val audioProcessing: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMediaCaptureSettings2_13(query(this@MediaCaptureSettings.ptr, guidOf(0x6f9e7cfbu, 0xfa9fu, 0x4b13u, 0x9cbe5ab94f1f3493uL)), out.ptr))
        out.value
    }
    val direct3D11Device: windows.graphics.directx.direct3d11.IDirect3DDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureSettings3_6(query(this@MediaCaptureSettings.ptr, guidOf(0x303c67c2u, 0x8058u, 0x4b1bu, 0xb8778c2ef3528440uL)), out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d83aafeu, 0x6d45u, 0x4477u, 0x8dc4ac5bc01c4091uL)
    }
}

object MediaCaptureSharingMode {
    const val ExclusiveControl: Int = 0
    const val SharedReadOnly: Int = 1
}

private fun abiIMediaCaptureStopResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureStopResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureStopResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val lastFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureStopResult_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    val recordDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaCaptureStopResult_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12563(query(this@MediaCaptureStopResult.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9db6a2au, 0xa092u, 0x4ad1u, 0x97d4f201f9d082dbuL)
    }
}

object MediaCaptureThermalStatus {
    const val Normal: Int = 0
    const val Overheated: Int = 1
}

private fun abiIMediaCaptureVideoProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaCaptureVideoProfileMediaDescription: CValue<GUID> get() = guidOf(0x726c7c8cu, 0x789eu, 0x5fcbu, 0xb31ff9d9d4a3ac42uL)

class IVectorView_MediaCaptureVideoProfileMediaDescription(ptr: COpaquePointer) : ComVector<windows.media.capture.MediaCaptureVideoProfileMediaDescription?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.MediaCaptureVideoProfileMediaDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12407(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.MediaCaptureVideoProfileMediaDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12408(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x726c7c8cu, 0x789eu, 0x5fcbu, 0xb31ff9d9d4a3ac42uL)
    }
}

private fun abiIMediaCaptureVideoProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MediaFrameSourceInfo: CValue<GUID> get() = guidOf(0xdbdb7946u, 0x9b30u, 0x51d0u, 0x9c8cc7105af690e0uL)

class IVectorView_MediaFrameSourceInfo(ptr: COpaquePointer) : ComVector<windows.media.capture.frames.MediaFrameSourceInfo?>(ptr) {
    override operator fun get(index: UInt): windows.media.capture.frames.MediaFrameSourceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12407(ptr, index, out.ptr))
        out.value?.let { windows.media.capture.frames.MediaFrameSourceInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12408(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbdb7946u, 0x9b30u, 0x51d0u, 0x9c8cc7105af690e0uL)
    }
}

private fun abiIMediaCaptureVideoProfile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_Guid_Object: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)

class IMapView_Guid_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_12765(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d2c732u, 0xbbc1u, 0x5ef4u, 0x869f5007ceb55f6euL)
    }
}

private fun abiIMediaCaptureVideoProfile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureVideoProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val videoDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedPreviewMediaDescription: windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription(it) }
    }
    val supportedRecordMediaDescription: windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription(it) }
    }
    val supportedPhotoMediaDescription: windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_10(ptr, out.ptr))
        out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfileMediaDescription(it) }
    }
    fun getConcurrency(): windows.media.capture.IVectorView_MediaCaptureVideoProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile_11(ptr, out.ptr))
        out.value?.let { windows.media.capture.IVectorView_MediaCaptureVideoProfile(it) }
    }
    val frameSourceInfos: windows.media.capture.IVectorView_MediaFrameSourceInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile2_6(query(this@MediaCaptureVideoProfile.ptr, guidOf(0x97ddc95fu, 0x94ceu, 0x468fu, 0x9316fc5bc2638f6buL)), out.ptr))
        out.value?.let { windows.media.capture.IVectorView_MediaFrameSourceInfo(it) }
    }
    val properties: windows.media.capture.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfile2_7(query(this@MediaCaptureVideoProfile.ptr, guidOf(0x97ddc95fu, 0x94ceu, 0x468fu, 0x9316fc5bc2638f6buL)), out.ptr))
        out.value?.let { windows.media.capture.IMapView_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21a073bfu, 0xa3eeu, 0x4ecfu, 0x9ef650b0bc4e1305uL)
    }
}

private fun abiIMediaCaptureVideoProfileMediaDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaCaptureVideoProfileMediaDescription2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaCaptureVideoProfileMediaDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription_6(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription_7(ptr, out.ptr))
        out.value
    }
    val frameRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription_8(ptr, out.ptr))
        out.value
    }
    val isVariablePhotoSequenceSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHdrVideoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val subtype: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription2_6(query(this@MediaCaptureVideoProfileMediaDescription.ptr, guidOf(0xc6a6ef13u, 0x322du, 0x413au, 0xb85a68a88e02f4e9uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.media.capture.IMapView_Guid_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaCaptureVideoProfileMediaDescription2_7(query(this@MediaCaptureVideoProfileMediaDescription.ptr, guidOf(0xc6a6ef13u, 0x322du, 0x413au, 0xb85a68a88e02f4e9uL)), out.ptr))
        out.value?.let { windows.media.capture.IMapView_Guid_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8012afefu, 0xb691u, 0x49ffu, 0x83f2c1e76eaaea1buL)
    }
}

object MediaCategory {
    const val Other: Int = 0
    const val Communications: Int = 1
    const val Media: Int = 2
    const val GameChat: Int = 3
    const val Speech: Int = 4
    const val FarFieldSpeech: Int = 5
    const val UniformSpeech: Int = 6
    const val VoiceTyping: Int = 7
}

object MediaStreamType {
    const val VideoPreview: Int = 0
    const val VideoRecord: Int = 1
    const val Audio: Int = 2
    const val Photo: Int = 3
    const val Metadata: Int = 4
}

private fun abiIOptionalReferencePhotoCapturedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOptionalReferencePhotoCapturedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OptionalReferencePhotoCapturedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOptionalReferencePhotoCapturedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val context: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOptionalReferencePhotoCapturedEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x470f88b3u, 0x1e6du, 0x4051u, 0x9c8bf1d85af047b7uL)
    }
}

object PhotoCaptureSource {
    const val Auto: Int = 0
    const val VideoPreview: Int = 1
    const val Photo: Int = 2
}

private fun abiIPhotoCapturedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoCapturedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoCapturedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoCapturedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoCapturedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val thumbnail: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoCapturedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val captureTimeOffset: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhotoCapturedEventArgs_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x373bfbc1u, 0x984eu, 0x4ff0u, 0xbf851c00aabc5a45uL)
    }
}

private fun abiIPhotoConfirmationCapturedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoConfirmationCapturedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoConfirmationCapturedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoConfirmationCapturedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val captureTimeOffset: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhotoConfirmationCapturedEventArgs_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab473672u, 0xc28au, 0x4827u, 0x8f8d3636d3beb51euL)
    }
}

object PowerlineFrequency {
    const val Disabled: Int = 0
    const val FiftyHertz: Int = 1
    const val SixtyHertz: Int = 2
    const val Auto: Int = 3
}

object StreamingCaptureMode {
    const val AudioAndVideo: Int = 0
    const val Audio: Int = 1
    const val Video: Int = 2
}

object VideoDeviceCharacteristic {
    const val AllStreamsIndependent: Int = 0
    const val PreviewRecordStreamsIdentical: Int = 1
    const val PreviewPhotoStreamsIdentical: Int = 2
    const val RecordPhotoStreamsIdentical: Int = 3
    const val AllStreamsIdentical: Int = 4
}

object VideoRotation {
    const val None: Int = 0
    const val Clockwise90Degrees: Int = 1
    const val Clockwise180Degrees: Int = 2
    const val Clockwise270Degrees: Int = 3
}

private fun abiIVideoStreamConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoStreamConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoStreamConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputProperties: windows.media.mediaproperties.VideoEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoStreamConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
    val outputProperties: windows.media.mediaproperties.VideoEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoStreamConfiguration_7(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8770a6fu, 0x4390u, 0x4b5eu, 0xad3e0f8af0963490uL)
    }
}

