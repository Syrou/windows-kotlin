@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.callobj

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

fun CoGetInterceptor(iidIntercepted: CPointer<*>?, punkOuter: CPointer<*>?, iid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 0, "ole32.dll", "CoGetInterceptor").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(iidIntercepted), address(punkOuter), address(iid), address(ppv))

fun CoGetInterceptor(iidIntercepted: CValuesRef<*>?, punkOuter: CValuesRef<*>?, iid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetInterceptor(iidIntercepted?.getPointer(this), punkOuter?.getPointer(this), iid?.getPointer(this), ppv?.getPointer(this)) }

fun CoGetInterceptorFromTypeInfo(iidIntercepted: CPointer<*>?, punkOuter: CPointer<*>?, typeInfo: CPointer<*>?, iid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 1, "ole32.dll", "CoGetInterceptorFromTypeInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(iidIntercepted), address(punkOuter), address(typeInfo), address(iid), address(ppv))

fun CoGetInterceptorFromTypeInfo(iidIntercepted: CValuesRef<*>?, punkOuter: CValuesRef<*>?, typeInfo: CValuesRef<*>?, iid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CoGetInterceptorFromTypeInfo(iidIntercepted?.getPointer(this), punkOuter?.getPointer(this), typeInfo?.getPointer(this), iid?.getPointer(this), ppv?.getPointer(this)) }

class CALLFRAMEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var iMethod: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fHasInValues: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fHasInOutValues: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fHasOutValues: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fDerivesFromIDispatch: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cInInterfacesMax: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cInOutInterfacesMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cOutInterfacesMax: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cTopLevelInInterfaces: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val iid: GUID get() = memberAt(36L)
    var cMethod: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cParams: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class CALLFRAMEPARAMINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fIn: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fOut: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var stackOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbParam: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CALLFRAME_COPY = Int

const val CALLFRAME_COPY_NESTED: Int = 1

const val CALLFRAME_COPY_INDEPENDENT: Int = 2

typealias CALLFRAME_FREE = Int

const val CALLFRAME_FREE_NONE: Int = 0

const val CALLFRAME_FREE_IN: Int = 1

const val CALLFRAME_FREE_INOUT: Int = 2

const val CALLFRAME_FREE_OUT: Int = 4

const val CALLFRAME_FREE_TOP_INOUT: Int = 8

const val CALLFRAME_FREE_TOP_OUT: Int = 16

const val CALLFRAME_FREE_ALL: Int = 31

class CALLFRAME_MARSHALCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var fIn: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var dwDestContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvDestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var punkReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val guidTransferSyntax: GUID get() = memberAt(24L)
}

typealias CALLFRAME_NULL = Int

const val CALLFRAME_NULL_NONE: Int = 0

const val CALLFRAME_NULL_INOUT: Int = 2

const val CALLFRAME_NULL_OUT: Int = 4

const val CALLFRAME_NULL_ALL: Int = 6

typealias CALLFRAME_WALK = Int

const val CALLFRAME_WALK_IN: Int = 1

const val CALLFRAME_WALK_INOUT: Int = 2

const val CALLFRAME_WALK_OUT: Int = 4

private fun abiICallFrame_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallFrame_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICallFrame_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICallFrame_6(self: COpaquePointer?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiICallFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiICallFrame_8(self: COpaquePointer?, a0: Int): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiICallFrame_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICallFrame_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICallFrame_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICallFrame_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICallFrame_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiICallFrame_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiICallFrame_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiICallFrame_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICallFrame_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICallFrame_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiICallFrame_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiICallFrame_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiICallFrame_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICallFrame(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInfo(pInfo: CPointer<*>?): Int = checkHresult(abiICallFrame_3(ptr, pInfo))
    fun GetInfo(pInfo: CValuesRef<*>?): Int = memScoped { GetInfo(pInfo?.getPointer(this)) }
    fun GetIIDAndMethod(pIID: CPointer<*>?, piMethod: CPointer<*>?): Int = checkHresult(abiICallFrame_4(ptr, pIID, piMethod))
    fun GetIIDAndMethod(pIID: CValuesRef<*>?, piMethod: CValuesRef<*>?): Int = memScoped { GetIIDAndMethod(pIID?.getPointer(this), piMethod?.getPointer(this)) }
    fun GetNames(pwszInterface: CPointer<*>?, pwszMethod: CPointer<*>?): Int = checkHresult(abiICallFrame_5(ptr, pwszInterface, pwszMethod))
    fun GetNames(pwszInterface: CValuesRef<*>?, pwszMethod: CValuesRef<*>?): Int = memScoped { GetNames(pwszInterface?.getPointer(this), pwszMethod?.getPointer(this)) }
    fun GetStackLocation(): COpaquePointer? = abiICallFrame_6(ptr)
    fun SetStackLocation(pvStack: CPointer<*>?): Unit = abiICallFrame_7(ptr, pvStack)
    fun SetStackLocation(pvStack: CValuesRef<*>?): Unit = memScoped { SetStackLocation(pvStack?.getPointer(this)) }
    fun SetReturnValue(hr: Int): Unit = abiICallFrame_8(ptr, hr)
    fun GetReturnValue(): Int = checkHresult(abiICallFrame_9(ptr))
    fun GetParamInfo(iparam: UInt, pInfo: CPointer<*>?): Int = checkHresult(abiICallFrame_10(ptr, iparam, pInfo))
    fun GetParamInfo(iparam: UInt, pInfo: CValuesRef<*>?): Int = memScoped { GetParamInfo(iparam, pInfo?.getPointer(this)) }
    fun SetParam(iparam: UInt, pvar: CPointer<*>?): Int = checkHresult(abiICallFrame_11(ptr, iparam, pvar))
    fun SetParam(iparam: UInt, pvar: CValuesRef<*>?): Int = memScoped { SetParam(iparam, pvar?.getPointer(this)) }
    fun GetParam(iparam: UInt, pvar: CPointer<*>?): Int = checkHresult(abiICallFrame_12(ptr, iparam, pvar))
    fun GetParam(iparam: UInt, pvar: CValuesRef<*>?): Int = memScoped { GetParam(iparam, pvar?.getPointer(this)) }
    fun Copy(copyControl: Int, pWalker: CPointer<*>?, ppFrame: CPointer<*>?): Int = checkHresult(abiICallFrame_13(ptr, copyControl, pWalker, ppFrame))
    fun Copy(copyControl: Int, pWalker: CValuesRef<*>?, ppFrame: CValuesRef<*>?): Int = memScoped { Copy(copyControl, pWalker?.getPointer(this), ppFrame?.getPointer(this)) }
    fun Free(pframeArgsDest: CPointer<*>?, pWalkerDestFree: CPointer<*>?, pWalkerCopy: CPointer<*>?, freeFlags: UInt, pWalkerFree: CPointer<*>?, nullFlags: UInt): Int = checkHresult(abiICallFrame_14(ptr, pframeArgsDest, pWalkerDestFree, pWalkerCopy, freeFlags, pWalkerFree, nullFlags))
    fun Free(pframeArgsDest: CValuesRef<*>?, pWalkerDestFree: CValuesRef<*>?, pWalkerCopy: CValuesRef<*>?, freeFlags: UInt, pWalkerFree: CValuesRef<*>?, nullFlags: UInt): Int = memScoped { Free(pframeArgsDest?.getPointer(this), pWalkerDestFree?.getPointer(this), pWalkerCopy?.getPointer(this), freeFlags, pWalkerFree?.getPointer(this), nullFlags) }
    fun FreeParam(iparam: UInt, freeFlags: UInt, pWalkerFree: CPointer<*>?, nullFlags: UInt): Int = checkHresult(abiICallFrame_15(ptr, iparam, freeFlags, pWalkerFree, nullFlags))
    fun FreeParam(iparam: UInt, freeFlags: UInt, pWalkerFree: CValuesRef<*>?, nullFlags: UInt): Int = memScoped { FreeParam(iparam, freeFlags, pWalkerFree?.getPointer(this), nullFlags) }
    fun WalkFrame(walkWhat: UInt, pWalker: CPointer<*>?): Int = checkHresult(abiICallFrame_16(ptr, walkWhat, pWalker))
    fun WalkFrame(walkWhat: UInt, pWalker: CValuesRef<*>?): Int = memScoped { WalkFrame(walkWhat, pWalker?.getPointer(this)) }
    fun GetMarshalSizeMax(pmshlContext: CPointer<*>?, mshlflags: Int, pcbBufferNeeded: CPointer<*>?): Int = checkHresult(abiICallFrame_17(ptr, pmshlContext, mshlflags, pcbBufferNeeded))
    fun GetMarshalSizeMax(pmshlContext: CValuesRef<*>?, mshlflags: Int, pcbBufferNeeded: CValuesRef<*>?): Int = memScoped { GetMarshalSizeMax(pmshlContext?.getPointer(this), mshlflags, pcbBufferNeeded?.getPointer(this)) }
    fun Marshal(pmshlContext: CPointer<*>?, mshlflags: Int, pBuffer: CPointer<*>?, cbBuffer: UInt, pcbBufferUsed: CPointer<*>?, pdataRep: CPointer<*>?, prpcFlags: CPointer<*>?): Int = checkHresult(abiICallFrame_18(ptr, pmshlContext, mshlflags, pBuffer, cbBuffer, pcbBufferUsed, pdataRep, prpcFlags))
    fun Marshal(pmshlContext: CValuesRef<*>?, mshlflags: Int, pBuffer: CValuesRef<*>?, cbBuffer: UInt, pcbBufferUsed: CValuesRef<*>?, pdataRep: CValuesRef<*>?, prpcFlags: CValuesRef<*>?): Int = memScoped { Marshal(pmshlContext?.getPointer(this), mshlflags, pBuffer?.getPointer(this), cbBuffer, pcbBufferUsed?.getPointer(this), pdataRep?.getPointer(this), prpcFlags?.getPointer(this)) }
    fun Unmarshal(pBuffer: CPointer<*>?, cbBuffer: UInt, dataRep: UInt, pcontext: CPointer<*>?, pcbUnmarshalled: CPointer<*>?): Int = checkHresult(abiICallFrame_19(ptr, pBuffer, cbBuffer, dataRep, pcontext, pcbUnmarshalled))
    fun Unmarshal(pBuffer: CValuesRef<*>?, cbBuffer: UInt, dataRep: UInt, pcontext: CValuesRef<*>?, pcbUnmarshalled: CValuesRef<*>?): Int = memScoped { Unmarshal(pBuffer?.getPointer(this), cbBuffer, dataRep, pcontext?.getPointer(this), pcbUnmarshalled?.getPointer(this)) }
    fun ReleaseMarshalData(pBuffer: CPointer<*>?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: CPointer<*>?): Int = checkHresult(abiICallFrame_20(ptr, pBuffer, cbBuffer, ibFirstRelease, dataRep, pcontext))
    fun ReleaseMarshalData(pBuffer: CValuesRef<*>?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: CValuesRef<*>?): Int = memScoped { ReleaseMarshalData(pBuffer?.getPointer(this), cbBuffer, ibFirstRelease, dataRep, pcontext?.getPointer(this)) }
    fun Invoke(pvReceiver: CPointer<*>?): Int = checkHresult(abiICallFrame_21(ptr, pvReceiver))
    fun Invoke(pvReceiver: CValuesRef<*>?): Int = memScoped { Invoke(pvReceiver?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd573b4b0u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)
    }
}

interface ICallFrameImpl {
    fun GetInfo(pInfo: COpaquePointer?): Int
    fun GetIIDAndMethod(pIID: COpaquePointer?, piMethod: COpaquePointer?): Int
    fun GetNames(pwszInterface: COpaquePointer?, pwszMethod: COpaquePointer?): Int
    fun GetReturnValue(): Int
    fun GetParamInfo(iparam: UInt, pInfo: COpaquePointer?): Int
    fun SetParam(iparam: UInt, pvar: COpaquePointer?): Int
    fun GetParam(iparam: UInt, pvar: COpaquePointer?): Int
    fun Copy(copyControl: Int, pWalker: COpaquePointer?, ppFrame: COpaquePointer?): Int
    fun Free(pframeArgsDest: COpaquePointer?, pWalkerDestFree: COpaquePointer?, pWalkerCopy: COpaquePointer?, freeFlags: UInt, pWalkerFree: COpaquePointer?, nullFlags: UInt): Int
    fun FreeParam(iparam: UInt, freeFlags: UInt, pWalkerFree: COpaquePointer?, nullFlags: UInt): Int
    fun WalkFrame(walkWhat: UInt, pWalker: COpaquePointer?): Int
    fun GetMarshalSizeMax(pmshlContext: COpaquePointer?, mshlflags: Int, pcbBufferNeeded: COpaquePointer?): Int
    fun Marshal(pmshlContext: COpaquePointer?, mshlflags: Int, pBuffer: COpaquePointer?, cbBuffer: UInt, pcbBufferUsed: COpaquePointer?, pdataRep: COpaquePointer?, prpcFlags: COpaquePointer?): Int
    fun Unmarshal(pBuffer: COpaquePointer?, cbBuffer: UInt, dataRep: UInt, pcontext: COpaquePointer?, pcbUnmarshalled: COpaquePointer?): Int
    fun ReleaseMarshalData(pBuffer: COpaquePointer?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: COpaquePointer?): Int
    fun Invoke(pvReceiver: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd573b4b0u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd573b4b0u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetIIDAndMethod(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetNames(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetReturnValue() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetParamInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).SetParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetParam(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).Copy(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ICallFrameImpl).Free(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICallFrameImpl).FreeParam(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).WalkFrame(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).GetMarshalSizeMax(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).Marshal(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).Unmarshal(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).ReleaseMarshalData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICallFrameImpl).Invoke(a0) } },
            ))
        }
    }
}

private fun abiICallFrameEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICallFrameEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCall(pFrame: CPointer<*>?): Int = checkHresult(abiICallFrameEvents_3(ptr, pFrame))
    fun OnCall(pFrame: CValuesRef<*>?): Int = memScoped { OnCall(pFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd5e0843u, 0xfc91u, 0x11d0u, 0x97d700c04fb9618auL)
    }
}

interface ICallFrameEventsImpl {
    fun OnCall(pFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd5e0843u, 0xfc91u, 0x11d0u, 0x97d700c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd5e0843u, 0xfc91u, 0x11d0u, 0x97d700c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICallFrameEventsImpl).OnCall(a0) } },
            ))
        }
    }
}

private fun abiICallFrameWalker_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class ICallFrameWalker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnWalkInterface(iid: CPointer<*>?, ppvInterface: CPointer<*>?, fIn: Int, fOut: Int): Int = checkHresult(abiICallFrameWalker_3(ptr, iid, ppvInterface, fIn, fOut))
    fun OnWalkInterface(iid: CValuesRef<*>?, ppvInterface: CValuesRef<*>?, fIn: Int, fOut: Int): Int = memScoped { OnWalkInterface(iid?.getPointer(this), ppvInterface?.getPointer(this), fIn, fOut) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b23919u, 0x392du, 0x11d2u, 0xb8a400c04fb9618auL)
    }
}

interface ICallFrameWalkerImpl {
    fun OnWalkInterface(iid: COpaquePointer?, ppvInterface: COpaquePointer?, fIn: Int, fOut: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b23919u, 0x392du, 0x11d2u, 0xb8a400c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8b23919u, 0x392du, 0x11d2u, 0xb8a400c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as ICallFrameWalkerImpl).OnWalkInterface(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICallIndirect_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICallIndirect_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICallIndirect_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICallIndirect_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICallIndirect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CallIndirect(phrReturn: CPointer<*>?, iMethod: UInt, pvArgs: CPointer<*>?, cbArgs: CPointer<*>?): Int = checkHresult(abiICallIndirect_3(ptr, phrReturn, iMethod, pvArgs, cbArgs))
    fun CallIndirect(phrReturn: CValuesRef<*>?, iMethod: UInt, pvArgs: CValuesRef<*>?, cbArgs: CValuesRef<*>?): Int = memScoped { CallIndirect(phrReturn?.getPointer(this), iMethod, pvArgs?.getPointer(this), cbArgs?.getPointer(this)) }
    fun GetMethodInfo(iMethod: UInt, pInfo: CPointer<*>?, pwszMethod: CPointer<*>?): Int = checkHresult(abiICallIndirect_4(ptr, iMethod, pInfo, pwszMethod))
    fun GetMethodInfo(iMethod: UInt, pInfo: CValuesRef<*>?, pwszMethod: CValuesRef<*>?): Int = memScoped { GetMethodInfo(iMethod, pInfo?.getPointer(this), pwszMethod?.getPointer(this)) }
    fun GetStackSize(iMethod: UInt, cbArgs: CPointer<*>?): Int = checkHresult(abiICallIndirect_5(ptr, iMethod, cbArgs))
    fun GetStackSize(iMethod: UInt, cbArgs: CValuesRef<*>?): Int = memScoped { GetStackSize(iMethod, cbArgs?.getPointer(this)) }
    fun GetIID(piid: CPointer<*>?, pfDerivesFromIDispatch: CPointer<*>?, pcMethod: CPointer<*>?, pwszInterface: CPointer<*>?): Int = checkHresult(abiICallIndirect_6(ptr, piid, pfDerivesFromIDispatch, pcMethod, pwszInterface))
    fun GetIID(piid: CValuesRef<*>?, pfDerivesFromIDispatch: CValuesRef<*>?, pcMethod: CValuesRef<*>?, pwszInterface: CValuesRef<*>?): Int = memScoped { GetIID(piid?.getPointer(this), pfDerivesFromIDispatch?.getPointer(this), pcMethod?.getPointer(this), pwszInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd573b4b1u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)
    }
}

interface ICallIndirectImpl {
    fun CallIndirect(phrReturn: COpaquePointer?, iMethod: UInt, pvArgs: COpaquePointer?, cbArgs: COpaquePointer?): Int
    fun GetMethodInfo(iMethod: UInt, pInfo: COpaquePointer?, pwszMethod: COpaquePointer?): Int
    fun GetStackSize(iMethod: UInt, cbArgs: COpaquePointer?): Int
    fun GetIID(piid: COpaquePointer?, pfDerivesFromIDispatch: COpaquePointer?, pcMethod: COpaquePointer?, pwszInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd573b4b1u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd573b4b1u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICallIndirectImpl).CallIndirect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICallIndirectImpl).GetMethodInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallIndirectImpl).GetStackSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICallIndirectImpl).GetIID(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICallInterceptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallInterceptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICallInterceptor(ptr: COpaquePointer) : ICallIndirect(ptr) {
    fun RegisterSink(psink: CPointer<*>?): Int = checkHresult(abiICallInterceptor_7(ptr, psink))
    fun RegisterSink(psink: CValuesRef<*>?): Int = memScoped { RegisterSink(psink?.getPointer(this)) }
    fun GetRegisteredSink(ppsink: CPointer<*>?): Int = checkHresult(abiICallInterceptor_8(ptr, ppsink))
    fun GetRegisteredSink(ppsink: CValuesRef<*>?): Int = memScoped { GetRegisteredSink(ppsink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60c7ca75u, 0x896du, 0x11d2u, 0xb8b600c04fb9618auL)
    }
}

interface ICallInterceptorImpl : ICallIndirectImpl {
    fun RegisterSink(psink: COpaquePointer?): Int
    fun GetRegisteredSink(ppsink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60c7ca75u, 0x896du, 0x11d2u, 0xb8b600c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60c7ca75u, 0x896du, 0x11d2u, 0xb8b600c04fb9618auL), guidOf(0xd573b4b1u, 0x894eu, 0x11d2u, 0xb8b600c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).CallIndirect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).GetMethodInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).GetStackSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).GetIID(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).RegisterSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICallInterceptorImpl).GetRegisteredSink(a0) } },
            ))
        }
    }
}

private fun abiICallUnmarshal_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3, a4.toInt(), address(a5), address(a6), address(a7))

private fun abiICallUnmarshal_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

open class ICallUnmarshal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Unmarshal(iMethod: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt, fForceBufferCopy: Int, dataRep: UInt, pcontext: CPointer<*>?, pcbUnmarshalled: CPointer<*>?, ppFrame: CPointer<*>?): Int = checkHresult(abiICallUnmarshal_3(ptr, iMethod, pBuffer, cbBuffer, fForceBufferCopy, dataRep, pcontext, pcbUnmarshalled, ppFrame))
    fun Unmarshal(iMethod: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt, fForceBufferCopy: Int, dataRep: UInt, pcontext: CValuesRef<*>?, pcbUnmarshalled: CValuesRef<*>?, ppFrame: CValuesRef<*>?): Int = memScoped { Unmarshal(iMethod, pBuffer?.getPointer(this), cbBuffer, fForceBufferCopy, dataRep, pcontext?.getPointer(this), pcbUnmarshalled?.getPointer(this), ppFrame?.getPointer(this)) }
    fun ReleaseMarshalData(iMethod: UInt, pBuffer: CPointer<*>?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: CPointer<*>?): Int = checkHresult(abiICallUnmarshal_4(ptr, iMethod, pBuffer, cbBuffer, ibFirstRelease, dataRep, pcontext))
    fun ReleaseMarshalData(iMethod: UInt, pBuffer: CValuesRef<*>?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: CValuesRef<*>?): Int = memScoped { ReleaseMarshalData(iMethod, pBuffer?.getPointer(this), cbBuffer, ibFirstRelease, dataRep, pcontext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5333b003u, 0x2e42u, 0x11d2u, 0xb89d00c04fb9618auL)
    }
}

interface ICallUnmarshalImpl {
    fun Unmarshal(iMethod: UInt, pBuffer: COpaquePointer?, cbBuffer: UInt, fForceBufferCopy: Int, dataRep: UInt, pcontext: COpaquePointer?, pcbUnmarshalled: COpaquePointer?, ppFrame: COpaquePointer?): Int
    fun ReleaseMarshalData(iMethod: UInt, pBuffer: COpaquePointer?, cbBuffer: UInt, ibFirstRelease: UInt, dataRep: UInt, pcontext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5333b003u, 0x2e42u, 0x11d2u, 0xb89d00c04fb9618auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5333b003u, 0x2e42u, 0x11d2u, 0xb89d00c04fb9618auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICallUnmarshalImpl).Unmarshal(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ICallUnmarshalImpl).ReleaseMarshalData(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIInterfaceRelated_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInterfaceRelated_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInterfaceRelated(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIID(iid: CPointer<*>?): Int = checkHresult(abiIInterfaceRelated_3(ptr, iid))
    fun SetIID(iid: CValuesRef<*>?): Int = memScoped { SetIID(iid?.getPointer(this)) }
    fun GetIID(piid: CPointer<*>?): Int = checkHresult(abiIInterfaceRelated_4(ptr, piid))
    fun GetIID(piid: CValuesRef<*>?): Int = memScoped { GetIID(piid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1fb5a79u, 0x7706u, 0x11d1u, 0xadba00c04fc2adc0uL)
    }
}

interface IInterfaceRelatedImpl {
    fun SetIID(iid: COpaquePointer?): Int
    fun GetIID(piid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1fb5a79u, 0x7706u, 0x11d1u, 0xadba00c04fc2adc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1fb5a79u, 0x7706u, 0x11d1u, 0xadba00c04fc2adc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInterfaceRelatedImpl).SetIID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInterfaceRelatedImpl).GetIID(a0) } },
            ))
        }
    }
}

