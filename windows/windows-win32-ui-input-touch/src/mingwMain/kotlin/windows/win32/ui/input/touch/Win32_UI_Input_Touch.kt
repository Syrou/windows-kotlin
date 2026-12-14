@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.touch

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

fun GetTouchInputInfo(hTouchInput: CPointer<*>?, cInputs: UInt, pInputs: CPointer<*>?, cbSize: Int): Int = proc(procs, 0, "USER32.dll", "GetTouchInputInfo").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hTouchInput), cInputs.toInt(), address(pInputs), cbSize)

fun GetTouchInputInfo(hTouchInput: CValuesRef<*>?, cInputs: UInt, pInputs: CValuesRef<*>?, cbSize: Int): Int = memScoped { GetTouchInputInfo(hTouchInput?.getPointer(this), cInputs, pInputs?.getPointer(this), cbSize) }

fun CloseTouchInputHandle(hTouchInput: CPointer<*>?): Int = proc(procs, 1, "USER32.dll", "CloseTouchInputHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTouchInput))

fun CloseTouchInputHandle(hTouchInput: CValuesRef<*>?): Int = memScoped { CloseTouchInputHandle(hTouchInput?.getPointer(this)) }

fun RegisterTouchWindow(hwnd: CPointer<*>?, ulFlags: UInt): Int = proc(procs, 2, "USER32.dll", "RegisterTouchWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), ulFlags.toInt())

fun RegisterTouchWindow(hwnd: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { RegisterTouchWindow(hwnd?.getPointer(this), ulFlags) }

fun UnregisterTouchWindow(hwnd: CPointer<*>?): Int = proc(procs, 3, "USER32.dll", "UnregisterTouchWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun UnregisterTouchWindow(hwnd: CValuesRef<*>?): Int = memScoped { UnregisterTouchWindow(hwnd?.getPointer(this)) }

fun IsTouchWindow(hwnd: CPointer<*>?, pulFlags: CPointer<*>?): Int = proc(procs, 4, "USER32.dll", "IsTouchWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pulFlags))

fun IsTouchWindow(hwnd: CValuesRef<*>?, pulFlags: CValuesRef<*>?): Int = memScoped { IsTouchWindow(hwnd?.getPointer(this), pulFlags?.getPointer(this)) }

fun GetGestureInfo(hGestureInfo: CPointer<*>?, pGestureInfo: CPointer<*>?): Int = proc(procs, 5, "USER32.dll", "GetGestureInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGestureInfo), address(pGestureInfo))

fun GetGestureInfo(hGestureInfo: CValuesRef<*>?, pGestureInfo: CValuesRef<*>?): Int = memScoped { GetGestureInfo(hGestureInfo?.getPointer(this), pGestureInfo?.getPointer(this)) }

fun GetGestureExtraArgs(hGestureInfo: CPointer<*>?, cbExtraArgs: UInt, pExtraArgs: CPointer<*>?): Int = proc(procs, 6, "USER32.dll", "GetGestureExtraArgs").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGestureInfo), cbExtraArgs.toInt(), address(pExtraArgs))

fun GetGestureExtraArgs(hGestureInfo: CValuesRef<*>?, cbExtraArgs: UInt, pExtraArgs: CValuesRef<*>?): Int = memScoped { GetGestureExtraArgs(hGestureInfo?.getPointer(this), cbExtraArgs, pExtraArgs?.getPointer(this)) }

fun CloseGestureInfoHandle(hGestureInfo: CPointer<*>?): Int = proc(procs, 7, "USER32.dll", "CloseGestureInfoHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hGestureInfo))

fun CloseGestureInfoHandle(hGestureInfo: CValuesRef<*>?): Int = memScoped { CloseGestureInfoHandle(hGestureInfo?.getPointer(this)) }

fun SetGestureConfig(hwnd: CPointer<*>?, dwReserved: UInt, cIDs: UInt, pGestureConfig: CPointer<*>?, cbSize: UInt): Int = proc(procs, 8, "USER32.dll", "SetGestureConfig").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(hwnd), dwReserved.toInt(), cIDs.toInt(), address(pGestureConfig), cbSize.toInt())

fun SetGestureConfig(hwnd: CValuesRef<*>?, dwReserved: UInt, cIDs: UInt, pGestureConfig: CValuesRef<*>?, cbSize: UInt): Int = memScoped { SetGestureConfig(hwnd?.getPointer(this), dwReserved, cIDs, pGestureConfig?.getPointer(this), cbSize) }

fun GetGestureConfig(hwnd: CPointer<*>?, dwReserved: UInt, dwFlags: UInt, pcIDs: CPointer<*>?, pGestureConfig: CPointer<*>?, cbSize: UInt): Int = proc(procs, 9, "USER32.dll", "GetGestureConfig").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(hwnd), dwReserved.toInt(), dwFlags.toInt(), address(pcIDs), address(pGestureConfig), cbSize.toInt())

fun GetGestureConfig(hwnd: CValuesRef<*>?, dwReserved: UInt, dwFlags: UInt, pcIDs: CValuesRef<*>?, pGestureConfig: CValuesRef<*>?, cbSize: UInt): Int = memScoped { GetGestureConfig(hwnd?.getPointer(this), dwReserved, dwFlags, pcIDs?.getPointer(this), pGestureConfig?.getPointer(this), cbSize) }

class GESTURECONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwWant: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwBlock: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias GESTURECONFIG_ID = UInt

const val GID_BEGIN: UInt = 0x1u

const val GID_END: UInt = 0x2u

const val GID_ZOOM: UInt = 0x3u

const val GID_PAN: UInt = 0x4u

const val GID_ROTATE: UInt = 0x5u

const val GID_TWOFINGERTAP: UInt = 0x6u

const val GID_PRESSANDTAP: UInt = 0x7u

const val GID_ROLLOVER: UInt = 0x7u

class GESTUREINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val ptsLocation: platform.windows.POINTS get() = memberAt(24L)
    var dwInstanceID: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwSequenceID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ullArguments: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var cbExtraArgs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class GESTURENOTIFYSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ptsLocation: platform.windows.POINTS get() = memberAt(16L)
    var dwInstanceID: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias HGESTUREINFO = COpaquePointer?

typealias HTOUCHINPUT = COpaquePointer?

private fun abiIInertiaProcessor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_20(self: COpaquePointer?, a0: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_22(self: COpaquePointer?, a0: Float): Int = method(self, 22).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_24(self: COpaquePointer?, a0: Float): Int = method(self, 24).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_26(self: COpaquePointer?, a0: Float): Int = method(self, 26).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_30(self: COpaquePointer?, a0: Float): Int = method(self, 30).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_32(self: COpaquePointer?, a0: Float): Int = method(self, 32).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_34(self: COpaquePointer?, a0: Float): Int = method(self, 34).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_36(self: COpaquePointer?, a0: Float): Int = method(self, 36).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_38(self: COpaquePointer?, a0: Float): Int = method(self, 38).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_40(self: COpaquePointer?, a0: Float): Int = method(self, 40).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_42(self: COpaquePointer?, a0: Float): Int = method(self, 42).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_44(self: COpaquePointer?, a0: Float): Int = method(self, 44).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInertiaProcessor_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_46(self: COpaquePointer?, a0: UInt): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInertiaProcessor_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInertiaProcessor_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInertiaProcessor_49(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIInertiaProcessor_50(self: COpaquePointer?): Int = method(self, 50).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInertiaProcessor_51(self: COpaquePointer?, a0: UInt): Int = method(self, 51).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IInertiaProcessor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_InitialOriginX(x: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_3(ptr, x))
    fun get_InitialOriginX(x: CValuesRef<*>?): Int = memScoped { get_InitialOriginX(x?.getPointer(this)) }
    fun put_InitialOriginX(x: Float): Int = checkHresult(abiIInertiaProcessor_4(ptr, x))
    fun get_InitialOriginY(y: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_5(ptr, y))
    fun get_InitialOriginY(y: CValuesRef<*>?): Int = memScoped { get_InitialOriginY(y?.getPointer(this)) }
    fun put_InitialOriginY(y: Float): Int = checkHresult(abiIInertiaProcessor_6(ptr, y))
    fun get_InitialVelocityX(x: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_7(ptr, x))
    fun get_InitialVelocityX(x: CValuesRef<*>?): Int = memScoped { get_InitialVelocityX(x?.getPointer(this)) }
    fun put_InitialVelocityX(x: Float): Int = checkHresult(abiIInertiaProcessor_8(ptr, x))
    fun get_InitialVelocityY(y: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_9(ptr, y))
    fun get_InitialVelocityY(y: CValuesRef<*>?): Int = memScoped { get_InitialVelocityY(y?.getPointer(this)) }
    fun put_InitialVelocityY(y: Float): Int = checkHresult(abiIInertiaProcessor_10(ptr, y))
    fun get_InitialAngularVelocity(velocity: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_11(ptr, velocity))
    fun get_InitialAngularVelocity(velocity: CValuesRef<*>?): Int = memScoped { get_InitialAngularVelocity(velocity?.getPointer(this)) }
    fun put_InitialAngularVelocity(velocity: Float): Int = checkHresult(abiIInertiaProcessor_12(ptr, velocity))
    fun get_InitialExpansionVelocity(velocity: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_13(ptr, velocity))
    fun get_InitialExpansionVelocity(velocity: CValuesRef<*>?): Int = memScoped { get_InitialExpansionVelocity(velocity?.getPointer(this)) }
    fun put_InitialExpansionVelocity(velocity: Float): Int = checkHresult(abiIInertiaProcessor_14(ptr, velocity))
    fun get_InitialRadius(radius: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_15(ptr, radius))
    fun get_InitialRadius(radius: CValuesRef<*>?): Int = memScoped { get_InitialRadius(radius?.getPointer(this)) }
    fun put_InitialRadius(radius: Float): Int = checkHresult(abiIInertiaProcessor_16(ptr, radius))
    fun get_BoundaryLeft(left: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_17(ptr, left))
    fun get_BoundaryLeft(left: CValuesRef<*>?): Int = memScoped { get_BoundaryLeft(left?.getPointer(this)) }
    fun put_BoundaryLeft(left: Float): Int = checkHresult(abiIInertiaProcessor_18(ptr, left))
    fun get_BoundaryTop(top: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_19(ptr, top))
    fun get_BoundaryTop(top: CValuesRef<*>?): Int = memScoped { get_BoundaryTop(top?.getPointer(this)) }
    fun put_BoundaryTop(top: Float): Int = checkHresult(abiIInertiaProcessor_20(ptr, top))
    fun get_BoundaryRight(right: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_21(ptr, right))
    fun get_BoundaryRight(right: CValuesRef<*>?): Int = memScoped { get_BoundaryRight(right?.getPointer(this)) }
    fun put_BoundaryRight(right: Float): Int = checkHresult(abiIInertiaProcessor_22(ptr, right))
    fun get_BoundaryBottom(bottom: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_23(ptr, bottom))
    fun get_BoundaryBottom(bottom: CValuesRef<*>?): Int = memScoped { get_BoundaryBottom(bottom?.getPointer(this)) }
    fun put_BoundaryBottom(bottom: Float): Int = checkHresult(abiIInertiaProcessor_24(ptr, bottom))
    fun get_ElasticMarginLeft(left: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_25(ptr, left))
    fun get_ElasticMarginLeft(left: CValuesRef<*>?): Int = memScoped { get_ElasticMarginLeft(left?.getPointer(this)) }
    fun put_ElasticMarginLeft(left: Float): Int = checkHresult(abiIInertiaProcessor_26(ptr, left))
    fun get_ElasticMarginTop(top: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_27(ptr, top))
    fun get_ElasticMarginTop(top: CValuesRef<*>?): Int = memScoped { get_ElasticMarginTop(top?.getPointer(this)) }
    fun put_ElasticMarginTop(top: Float): Int = checkHresult(abiIInertiaProcessor_28(ptr, top))
    fun get_ElasticMarginRight(right: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_29(ptr, right))
    fun get_ElasticMarginRight(right: CValuesRef<*>?): Int = memScoped { get_ElasticMarginRight(right?.getPointer(this)) }
    fun put_ElasticMarginRight(right: Float): Int = checkHresult(abiIInertiaProcessor_30(ptr, right))
    fun get_ElasticMarginBottom(bottom: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_31(ptr, bottom))
    fun get_ElasticMarginBottom(bottom: CValuesRef<*>?): Int = memScoped { get_ElasticMarginBottom(bottom?.getPointer(this)) }
    fun put_ElasticMarginBottom(bottom: Float): Int = checkHresult(abiIInertiaProcessor_32(ptr, bottom))
    fun get_DesiredDisplacement(displacement: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_33(ptr, displacement))
    fun get_DesiredDisplacement(displacement: CValuesRef<*>?): Int = memScoped { get_DesiredDisplacement(displacement?.getPointer(this)) }
    fun put_DesiredDisplacement(displacement: Float): Int = checkHresult(abiIInertiaProcessor_34(ptr, displacement))
    fun get_DesiredRotation(rotation: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_35(ptr, rotation))
    fun get_DesiredRotation(rotation: CValuesRef<*>?): Int = memScoped { get_DesiredRotation(rotation?.getPointer(this)) }
    fun put_DesiredRotation(rotation: Float): Int = checkHresult(abiIInertiaProcessor_36(ptr, rotation))
    fun get_DesiredExpansion(expansion: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_37(ptr, expansion))
    fun get_DesiredExpansion(expansion: CValuesRef<*>?): Int = memScoped { get_DesiredExpansion(expansion?.getPointer(this)) }
    fun put_DesiredExpansion(expansion: Float): Int = checkHresult(abiIInertiaProcessor_38(ptr, expansion))
    fun get_DesiredDeceleration(deceleration: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_39(ptr, deceleration))
    fun get_DesiredDeceleration(deceleration: CValuesRef<*>?): Int = memScoped { get_DesiredDeceleration(deceleration?.getPointer(this)) }
    fun put_DesiredDeceleration(deceleration: Float): Int = checkHresult(abiIInertiaProcessor_40(ptr, deceleration))
    fun get_DesiredAngularDeceleration(deceleration: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_41(ptr, deceleration))
    fun get_DesiredAngularDeceleration(deceleration: CValuesRef<*>?): Int = memScoped { get_DesiredAngularDeceleration(deceleration?.getPointer(this)) }
    fun put_DesiredAngularDeceleration(deceleration: Float): Int = checkHresult(abiIInertiaProcessor_42(ptr, deceleration))
    fun get_DesiredExpansionDeceleration(deceleration: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_43(ptr, deceleration))
    fun get_DesiredExpansionDeceleration(deceleration: CValuesRef<*>?): Int = memScoped { get_DesiredExpansionDeceleration(deceleration?.getPointer(this)) }
    fun put_DesiredExpansionDeceleration(deceleration: Float): Int = checkHresult(abiIInertiaProcessor_44(ptr, deceleration))
    fun get_InitialTimestamp(timestamp: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_45(ptr, timestamp))
    fun get_InitialTimestamp(timestamp: CValuesRef<*>?): Int = memScoped { get_InitialTimestamp(timestamp?.getPointer(this)) }
    fun put_InitialTimestamp(timestamp: UInt): Int = checkHresult(abiIInertiaProcessor_46(ptr, timestamp))
    fun Reset(): Int = checkHresult(abiIInertiaProcessor_47(ptr))
    fun Process(completed: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_48(ptr, completed))
    fun Process(completed: CValuesRef<*>?): Int = memScoped { Process(completed?.getPointer(this)) }
    fun ProcessTime(timestamp: UInt, completed: CPointer<*>?): Int = checkHresult(abiIInertiaProcessor_49(ptr, timestamp, completed))
    fun ProcessTime(timestamp: UInt, completed: CValuesRef<*>?): Int = memScoped { ProcessTime(timestamp, completed?.getPointer(this)) }
    fun Complete(): Int = checkHresult(abiIInertiaProcessor_50(ptr))
    fun CompleteTime(timestamp: UInt): Int = checkHresult(abiIInertiaProcessor_51(ptr, timestamp))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18b00c6du, 0xc5eeu, 0x41b1u, 0x90a99d4a929095aduL)
    }
}

interface IInertiaProcessorImpl {
    fun get_InitialOriginX(x: COpaquePointer?): Int
    fun put_InitialOriginX(x: Float): Int
    fun get_InitialOriginY(y: COpaquePointer?): Int
    fun put_InitialOriginY(y: Float): Int
    fun get_InitialVelocityX(x: COpaquePointer?): Int
    fun put_InitialVelocityX(x: Float): Int
    fun get_InitialVelocityY(y: COpaquePointer?): Int
    fun put_InitialVelocityY(y: Float): Int
    fun get_InitialAngularVelocity(velocity: COpaquePointer?): Int
    fun put_InitialAngularVelocity(velocity: Float): Int
    fun get_InitialExpansionVelocity(velocity: COpaquePointer?): Int
    fun put_InitialExpansionVelocity(velocity: Float): Int
    fun get_InitialRadius(radius: COpaquePointer?): Int
    fun put_InitialRadius(radius: Float): Int
    fun get_BoundaryLeft(left: COpaquePointer?): Int
    fun put_BoundaryLeft(left: Float): Int
    fun get_BoundaryTop(top: COpaquePointer?): Int
    fun put_BoundaryTop(top: Float): Int
    fun get_BoundaryRight(right: COpaquePointer?): Int
    fun put_BoundaryRight(right: Float): Int
    fun get_BoundaryBottom(bottom: COpaquePointer?): Int
    fun put_BoundaryBottom(bottom: Float): Int
    fun get_ElasticMarginLeft(left: COpaquePointer?): Int
    fun put_ElasticMarginLeft(left: Float): Int
    fun get_ElasticMarginTop(top: COpaquePointer?): Int
    fun put_ElasticMarginTop(top: Float): Int
    fun get_ElasticMarginRight(right: COpaquePointer?): Int
    fun put_ElasticMarginRight(right: Float): Int
    fun get_ElasticMarginBottom(bottom: COpaquePointer?): Int
    fun put_ElasticMarginBottom(bottom: Float): Int
    fun get_DesiredDisplacement(displacement: COpaquePointer?): Int
    fun put_DesiredDisplacement(displacement: Float): Int
    fun get_DesiredRotation(rotation: COpaquePointer?): Int
    fun put_DesiredRotation(rotation: Float): Int
    fun get_DesiredExpansion(expansion: COpaquePointer?): Int
    fun put_DesiredExpansion(expansion: Float): Int
    fun get_DesiredDeceleration(deceleration: COpaquePointer?): Int
    fun put_DesiredDeceleration(deceleration: Float): Int
    fun get_DesiredAngularDeceleration(deceleration: COpaquePointer?): Int
    fun put_DesiredAngularDeceleration(deceleration: Float): Int
    fun get_DesiredExpansionDeceleration(deceleration: COpaquePointer?): Int
    fun put_DesiredExpansionDeceleration(deceleration: Float): Int
    fun get_InitialTimestamp(timestamp: COpaquePointer?): Int
    fun put_InitialTimestamp(timestamp: UInt): Int
    fun Reset(): Int
    fun Process(completed: COpaquePointer?): Int
    fun ProcessTime(timestamp: UInt, completed: COpaquePointer?): Int
    fun Complete(): Int
    fun CompleteTime(timestamp: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18b00c6du, 0xc5eeu, 0x41b1u, 0x90a99d4a929095aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18b00c6du, 0xc5eeu, 0x41b1u, 0x90a99d4a929095aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialOriginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialOriginX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialOriginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialOriginY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialVelocityX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialVelocityX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialVelocityY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialVelocityY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialAngularVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialAngularVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialExpansionVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialExpansionVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_BoundaryLeft(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_BoundaryLeft(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_BoundaryTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_BoundaryTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_BoundaryRight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_BoundaryRight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_BoundaryBottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_BoundaryBottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_ElasticMarginLeft(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_ElasticMarginLeft(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_ElasticMarginTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_ElasticMarginTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_ElasticMarginRight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_ElasticMarginRight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_ElasticMarginBottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_ElasticMarginBottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredDisplacement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredDisplacement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredExpansion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredExpansion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredAngularDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredAngularDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_DesiredExpansionDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IInertiaProcessorImpl).put_DesiredExpansionDeceleration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).get_InitialTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInertiaProcessorImpl).put_InitialTimestamp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).Process(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).ProcessTime(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInertiaProcessorImpl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IInertiaProcessorImpl).CompleteTime(a0) } },
            ))
        }
    }
}

private fun abiIManipulationProcessor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIManipulationProcessor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIManipulationProcessor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIManipulationProcessor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIManipulationProcessor_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIManipulationProcessor_12(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiIManipulationProcessor_13(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiIManipulationProcessor_14(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiIManipulationProcessor_15(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Float, Float, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3.toInt())

private fun abiIManipulationProcessor_16(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Float, Float, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3.toInt())

private fun abiIManipulationProcessor_17(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Float, Float, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3.toInt())

private fun abiIManipulationProcessor_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationProcessor_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IManipulationProcessor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SupportedManipulations(manipulations: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_3(ptr, manipulations))
    fun get_SupportedManipulations(manipulations: CValuesRef<*>?): Int = memScoped { get_SupportedManipulations(manipulations?.getPointer(this)) }
    fun put_SupportedManipulations(manipulations: Int): Int = checkHresult(abiIManipulationProcessor_4(ptr, manipulations))
    fun get_PivotPointX(pivotPointX: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_5(ptr, pivotPointX))
    fun get_PivotPointX(pivotPointX: CValuesRef<*>?): Int = memScoped { get_PivotPointX(pivotPointX?.getPointer(this)) }
    fun put_PivotPointX(pivotPointX: Float): Int = checkHresult(abiIManipulationProcessor_6(ptr, pivotPointX))
    fun get_PivotPointY(pivotPointY: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_7(ptr, pivotPointY))
    fun get_PivotPointY(pivotPointY: CValuesRef<*>?): Int = memScoped { get_PivotPointY(pivotPointY?.getPointer(this)) }
    fun put_PivotPointY(pivotPointY: Float): Int = checkHresult(abiIManipulationProcessor_8(ptr, pivotPointY))
    fun get_PivotRadius(pivotRadius: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_9(ptr, pivotRadius))
    fun get_PivotRadius(pivotRadius: CValuesRef<*>?): Int = memScoped { get_PivotRadius(pivotRadius?.getPointer(this)) }
    fun put_PivotRadius(pivotRadius: Float): Int = checkHresult(abiIManipulationProcessor_10(ptr, pivotRadius))
    fun CompleteManipulation(): Int = checkHresult(abiIManipulationProcessor_11(ptr))
    fun ProcessDown(manipulatorId: UInt, x: Float, y: Float): Int = checkHresult(abiIManipulationProcessor_12(ptr, manipulatorId, x, y))
    fun ProcessMove(manipulatorId: UInt, x: Float, y: Float): Int = checkHresult(abiIManipulationProcessor_13(ptr, manipulatorId, x, y))
    fun ProcessUp(manipulatorId: UInt, x: Float, y: Float): Int = checkHresult(abiIManipulationProcessor_14(ptr, manipulatorId, x, y))
    fun ProcessDownWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int = checkHresult(abiIManipulationProcessor_15(ptr, manipulatorId, x, y, timestamp))
    fun ProcessMoveWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int = checkHresult(abiIManipulationProcessor_16(ptr, manipulatorId, x, y, timestamp))
    fun ProcessUpWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int = checkHresult(abiIManipulationProcessor_17(ptr, manipulatorId, x, y, timestamp))
    fun GetVelocityX(velocityX: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_18(ptr, velocityX))
    fun GetVelocityX(velocityX: CValuesRef<*>?): Int = memScoped { GetVelocityX(velocityX?.getPointer(this)) }
    fun GetVelocityY(velocityY: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_19(ptr, velocityY))
    fun GetVelocityY(velocityY: CValuesRef<*>?): Int = memScoped { GetVelocityY(velocityY?.getPointer(this)) }
    fun GetExpansionVelocity(expansionVelocity: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_20(ptr, expansionVelocity))
    fun GetExpansionVelocity(expansionVelocity: CValuesRef<*>?): Int = memScoped { GetExpansionVelocity(expansionVelocity?.getPointer(this)) }
    fun GetAngularVelocity(angularVelocity: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_21(ptr, angularVelocity))
    fun GetAngularVelocity(angularVelocity: CValuesRef<*>?): Int = memScoped { GetAngularVelocity(angularVelocity?.getPointer(this)) }
    fun get_MinimumScaleRotateRadius(minRadius: CPointer<*>?): Int = checkHresult(abiIManipulationProcessor_22(ptr, minRadius))
    fun get_MinimumScaleRotateRadius(minRadius: CValuesRef<*>?): Int = memScoped { get_MinimumScaleRotateRadius(minRadius?.getPointer(this)) }
    fun put_MinimumScaleRotateRadius(minRadius: Float): Int = checkHresult(abiIManipulationProcessor_23(ptr, minRadius))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa22ac519u, 0x8300u, 0x48a0u, 0xbef4f1be8737dba4uL)
    }
}

interface IManipulationProcessorImpl {
    fun get_SupportedManipulations(manipulations: COpaquePointer?): Int
    fun put_SupportedManipulations(manipulations: Int): Int
    fun get_PivotPointX(pivotPointX: COpaquePointer?): Int
    fun put_PivotPointX(pivotPointX: Float): Int
    fun get_PivotPointY(pivotPointY: COpaquePointer?): Int
    fun put_PivotPointY(pivotPointY: Float): Int
    fun get_PivotRadius(pivotRadius: COpaquePointer?): Int
    fun put_PivotRadius(pivotRadius: Float): Int
    fun CompleteManipulation(): Int
    fun ProcessDown(manipulatorId: UInt, x: Float, y: Float): Int
    fun ProcessMove(manipulatorId: UInt, x: Float, y: Float): Int
    fun ProcessUp(manipulatorId: UInt, x: Float, y: Float): Int
    fun ProcessDownWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int
    fun ProcessMoveWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int
    fun ProcessUpWithTime(manipulatorId: UInt, x: Float, y: Float, timestamp: UInt): Int
    fun GetVelocityX(velocityX: COpaquePointer?): Int
    fun GetVelocityY(velocityY: COpaquePointer?): Int
    fun GetExpansionVelocity(expansionVelocity: COpaquePointer?): Int
    fun GetAngularVelocity(angularVelocity: COpaquePointer?): Int
    fun get_MinimumScaleRotateRadius(minRadius: COpaquePointer?): Int
    fun put_MinimumScaleRotateRadius(minRadius: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa22ac519u, 0x8300u, 0x48a0u, 0xbef4f1be8737dba4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa22ac519u, 0x8300u, 0x48a0u, 0xbef4f1be8737dba4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).get_SupportedManipulations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IManipulationProcessorImpl).put_SupportedManipulations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).get_PivotPointX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IManipulationProcessorImpl).put_PivotPointX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).get_PivotPointY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IManipulationProcessorImpl).put_PivotPointY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).get_PivotRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IManipulationProcessorImpl).put_PivotRadius(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).CompleteManipulation() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float -> implemented(self) { (it as IManipulationProcessorImpl).ProcessDown(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float -> implemented(self) { (it as IManipulationProcessorImpl).ProcessMove(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float -> implemented(self) { (it as IManipulationProcessorImpl).ProcessUp(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IManipulationProcessorImpl).ProcessDownWithTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IManipulationProcessorImpl).ProcessMoveWithTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IManipulationProcessorImpl).ProcessUpWithTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).GetVelocityX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).GetVelocityY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).GetExpansionVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).GetAngularVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IManipulationProcessorImpl).get_MinimumScaleRotateRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IManipulationProcessorImpl).put_MinimumScaleRotateRadius(a0) } },
            ))
        }
    }
}

val InertiaProcessor: CValue<GUID> get() = guidOf(0xabb27087u, 0x4ce0u, 0x4e58u, 0xa0cbe24df96814beuL)

typealias MANIPULATION_PROCESSOR_MANIPULATIONS = Int

const val MANIPULATION_NONE: Int = 0

const val MANIPULATION_TRANSLATE_X: Int = 1

const val MANIPULATION_TRANSLATE_Y: Int = 2

const val MANIPULATION_SCALE: Int = 4

const val MANIPULATION_ROTATE: Int = 8

const val MANIPULATION_ALL: Int = 15

val ManipulationProcessor: CValue<GUID> get() = guidOf(0x597d4fb0u, 0x47fdu, 0x4affu, 0x89b9c6cfae8cf08euL)

typealias REGISTER_TOUCH_WINDOW_FLAGS = UInt

const val TWF_FINETOUCH: UInt = 0x1u

const val TWF_WANTPALM: UInt = 0x2u

typealias TOUCHEVENTF_FLAGS = UInt

const val TOUCHEVENTF_MOVE: UInt = 0x1u

const val TOUCHEVENTF_DOWN: UInt = 0x2u

const val TOUCHEVENTF_UP: UInt = 0x4u

const val TOUCHEVENTF_INRANGE: UInt = 0x8u

const val TOUCHEVENTF_PRIMARY: UInt = 0x10u

const val TOUCHEVENTF_NOCOALESCE: UInt = 0x20u

const val TOUCHEVENTF_PEN: UInt = 0x40u

const val TOUCHEVENTF_PALM: UInt = 0x80u

class TOUCHINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var cxContact: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var cyContact: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias TOUCHINPUTMASKF_MASK = UInt

const val TOUCHINPUTMASKF_TIMEFROMSYSTEM: UInt = 0x1u

const val TOUCHINPUTMASKF_EXTRAINFO: UInt = 0x2u

const val TOUCHINPUTMASKF_CONTACTAREA: UInt = 0x4u

private fun abi_IManipulationEvents_3(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 3).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abi_IManipulationEvents_4(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float, a7: Float, a8: Float, a9: Float, a10: Float, a11: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11)

private fun abi_IManipulationEvents_5(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6)

open class _IManipulationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ManipulationStarted(x: Float, y: Float): Int = checkHresult(abi_IManipulationEvents_3(ptr, x, y))
    fun ManipulationDelta(x: Float, y: Float, translationDeltaX: Float, translationDeltaY: Float, scaleDelta: Float, expansionDelta: Float, rotationDelta: Float, cumulativeTranslationX: Float, cumulativeTranslationY: Float, cumulativeScale: Float, cumulativeExpansion: Float, cumulativeRotation: Float): Int = checkHresult(abi_IManipulationEvents_4(ptr, x, y, translationDeltaX, translationDeltaY, scaleDelta, expansionDelta, rotationDelta, cumulativeTranslationX, cumulativeTranslationY, cumulativeScale, cumulativeExpansion, cumulativeRotation))
    fun ManipulationCompleted(x: Float, y: Float, cumulativeTranslationX: Float, cumulativeTranslationY: Float, cumulativeScale: Float, cumulativeExpansion: Float, cumulativeRotation: Float): Int = checkHresult(abi_IManipulationEvents_5(ptr, x, y, cumulativeTranslationX, cumulativeTranslationY, cumulativeScale, cumulativeExpansion, cumulativeRotation))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f62c8dau, 0x9c53u, 0x4b22u, 0x93df927a862bbb03uL)
    }
}

interface _IManipulationEventsImpl {
    fun ManipulationStarted(x: Float, y: Float): Int
    fun ManipulationDelta(x: Float, y: Float, translationDeltaX: Float, translationDeltaY: Float, scaleDelta: Float, expansionDelta: Float, rotationDelta: Float, cumulativeTranslationX: Float, cumulativeTranslationY: Float, cumulativeScale: Float, cumulativeExpansion: Float, cumulativeRotation: Float): Int
    fun ManipulationCompleted(x: Float, y: Float, cumulativeTranslationX: Float, cumulativeTranslationY: Float, cumulativeScale: Float, cumulativeExpansion: Float, cumulativeRotation: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f62c8dau, 0x9c53u, 0x4b22u, 0x93df927a862bbb03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f62c8dau, 0x9c53u, 0x4b22u, 0x93df927a862bbb03uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as _IManipulationEventsImpl).ManipulationStarted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float, a7: Float, a8: Float, a9: Float, a10: Float, a11: Float -> implemented(self) { (it as _IManipulationEventsImpl).ManipulationDelta(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float -> implemented(self) { (it as _IManipulationEventsImpl).ManipulationCompleted(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

