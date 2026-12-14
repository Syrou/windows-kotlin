@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val TIMERR_NOERROR: UInt = 0x0u

const val TIMERR_NOCANDO: UInt = 0x61u

const val TIMERR_STRUCT: UInt = 0x81u

const val MAXPNAMELEN: UInt = 0x20u

const val MAXERRORLENGTH: UInt = 0x100u

const val MM_MICROSOFT: UInt = 0x1u

const val MM_MIDI_MAPPER: UInt = 0x1u

const val MM_WAVE_MAPPER: UInt = 0x2u

const val MM_SNDBLST_MIDIOUT: UInt = 0x3u

const val MM_SNDBLST_MIDIIN: UInt = 0x4u

const val MM_SNDBLST_SYNTH: UInt = 0x5u

const val MM_SNDBLST_WAVEOUT: UInt = 0x6u

const val MM_SNDBLST_WAVEIN: UInt = 0x7u

const val MM_ADLIB: UInt = 0x9u

const val MM_MPU401_MIDIOUT: UInt = 0xau

const val MM_MPU401_MIDIIN: UInt = 0xbu

const val MM_PC_JOYSTICK: UInt = 0xcu

const val TIME_MS: UInt = 0x1u

const val TIME_SAMPLES: UInt = 0x2u

const val TIME_BYTES: UInt = 0x4u

const val TIME_SMPTE: UInt = 0x8u

const val TIME_MIDI: UInt = 0x10u

const val TIME_TICKS: UInt = 0x20u

const val MM_JOY1MOVE: UInt = 0x3a0u

const val MM_JOY2MOVE: UInt = 0x3a1u

const val MM_JOY1ZMOVE: UInt = 0x3a2u

const val MM_JOY2ZMOVE: UInt = 0x3a3u

const val MM_JOY1BUTTONDOWN: UInt = 0x3b5u

const val MM_JOY2BUTTONDOWN: UInt = 0x3b6u

const val MM_JOY1BUTTONUP: UInt = 0x3b7u

const val MM_JOY2BUTTONUP: UInt = 0x3b8u

const val MM_MCINOTIFY: UInt = 0x3b9u

const val MM_WOM_OPEN: UInt = 0x3bbu

const val MM_WOM_CLOSE: UInt = 0x3bcu

const val MM_WOM_DONE: UInt = 0x3bdu

const val MM_WIM_OPEN: UInt = 0x3beu

const val MM_WIM_CLOSE: UInt = 0x3bfu

const val MM_WIM_DATA: UInt = 0x3c0u

const val MM_MIM_OPEN: UInt = 0x3c1u

const val MM_MIM_CLOSE: UInt = 0x3c2u

const val MM_MIM_DATA: UInt = 0x3c3u

const val MM_MIM_LONGDATA: UInt = 0x3c4u

const val MM_MIM_ERROR: UInt = 0x3c5u

const val MM_MIM_LONGERROR: UInt = 0x3c6u

const val MM_MOM_OPEN: UInt = 0x3c7u

const val MM_MOM_CLOSE: UInt = 0x3c8u

const val MM_MOM_DONE: UInt = 0x3c9u

const val MM_DRVM_OPEN: UInt = 0x3d0u

const val MM_DRVM_CLOSE: UInt = 0x3d1u

const val MM_DRVM_DATA: UInt = 0x3d2u

const val MM_DRVM_ERROR: UInt = 0x3d3u

const val MM_STREAM_OPEN: UInt = 0x3d4u

const val MM_STREAM_CLOSE: UInt = 0x3d5u

const val MM_STREAM_DONE: UInt = 0x3d6u

const val MM_STREAM_ERROR: UInt = 0x3d7u

const val MM_MOM_POSITIONCB: UInt = 0x3cau

const val MM_MCISIGNAL: UInt = 0x3cbu

const val MM_MIM_MOREDATA: UInt = 0x3ccu

const val MM_MIXM_LINE_CHANGE: UInt = 0x3d0u

const val MM_MIXM_CONTROL_CHANGE: UInt = 0x3d1u

const val MMSYSERR_BASE: UInt = 0x0u

const val WAVERR_BASE: UInt = 0x20u

const val MIDIERR_BASE: UInt = 0x40u

const val TIMERR_BASE: UInt = 0x60u

const val JOYERR_BASE: UInt = 0xa0u

const val MCIERR_BASE: UInt = 0x100u

const val MIXERR_BASE: UInt = 0x400u

const val MCI_STRING_OFFSET: UInt = 0x200u

const val MCI_VD_OFFSET: UInt = 0x400u

const val MCI_CD_OFFSET: UInt = 0x440u

const val MCI_WAVE_OFFSET: UInt = 0x480u

const val MCI_SEQ_OFFSET: UInt = 0x4c0u

const val MMSYSERR_NOERROR: UInt = 0x0u

const val MMSYSERR_ERROR: UInt = 0x1u

const val MMSYSERR_BADDEVICEID: UInt = 0x2u

const val MMSYSERR_NOTENABLED: UInt = 0x3u

const val MMSYSERR_ALLOCATED: UInt = 0x4u

const val MMSYSERR_INVALHANDLE: UInt = 0x5u

const val MMSYSERR_NODRIVER: UInt = 0x6u

const val MMSYSERR_NOMEM: UInt = 0x7u

const val MMSYSERR_NOTSUPPORTED: UInt = 0x8u

const val MMSYSERR_BADERRNUM: UInt = 0x9u

const val MMSYSERR_INVALFLAG: UInt = 0xau

const val MMSYSERR_INVALPARAM: UInt = 0xbu

const val MMSYSERR_HANDLEBUSY: UInt = 0xcu

const val MMSYSERR_INVALIDALIAS: UInt = 0xdu

const val MMSYSERR_BADDB: UInt = 0xeu

const val MMSYSERR_KEYNOTFOUND: UInt = 0xfu

const val MMSYSERR_READERROR: UInt = 0x10u

const val MMSYSERR_WRITEERROR: UInt = 0x11u

const val MMSYSERR_DELETEERROR: UInt = 0x12u

const val MMSYSERR_VALNOTFOUND: UInt = 0x13u

const val MMSYSERR_NODRIVERCB: UInt = 0x14u

const val MMSYSERR_MOREDATA: UInt = 0x15u

const val MMSYSERR_LASTERROR: UInt = 0x15u

const val TIME_ONESHOT: UInt = 0x0u

const val TIME_PERIODIC: UInt = 0x1u

const val TIME_CALLBACK_FUNCTION: UInt = 0x0u

const val TIME_CALLBACK_EVENT_SET: UInt = 0x10u

const val TIME_CALLBACK_EVENT_PULSE: UInt = 0x20u

const val TIME_KILL_SYNCHRONOUS: UInt = 0x100u

fun timeGetSystemTime(pmmt: CPointer<*>?, cbmmt: UInt): UInt = proc(procs, 0, "WINMM.dll", "timeGetSystemTime").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pmmt), cbmmt.toInt()).toUInt()

fun timeGetSystemTime(pmmt: CValuesRef<*>?, cbmmt: UInt): UInt = memScoped { timeGetSystemTime(pmmt?.getPointer(this), cbmmt) }

fun timeGetTime(): UInt = proc(procs, 1, "WINMM.dll", "timeGetTime").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun timeGetDevCaps(ptc: CPointer<*>?, cbtc: UInt): UInt = proc(procs, 2, "WINMM.dll", "timeGetDevCaps").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ptc), cbtc.toInt()).toUInt()

fun timeGetDevCaps(ptc: CValuesRef<*>?, cbtc: UInt): UInt = memScoped { timeGetDevCaps(ptc?.getPointer(this), cbtc) }

fun timeBeginPeriod(uPeriod: UInt): UInt = proc(procs, 3, "WINMM.dll", "timeBeginPeriod").toCPointer<CFunction<(Int) -> Int>>()!!(uPeriod.toInt()).toUInt()

fun timeEndPeriod(uPeriod: UInt): UInt = proc(procs, 4, "WINMM.dll", "timeEndPeriod").toCPointer<CFunction<(Int) -> Int>>()!!(uPeriod.toInt()).toUInt()

fun timeSetEvent(uDelay: UInt, uResolution: UInt, fptc: CPointer<*>?, dwUser: ULong, fuEvent: UInt): UInt = proc(procs, 5, "WINMM.dll", "timeSetEvent").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Int>>()!!(uDelay.toInt(), uResolution.toInt(), address(fptc), dwUser.toLong(), fuEvent.toInt()).toUInt()

fun timeSetEvent(uDelay: UInt, uResolution: UInt, fptc: CValuesRef<*>?, dwUser: ULong, fuEvent: UInt): UInt = memScoped { timeSetEvent(uDelay, uResolution, fptc?.getPointer(this), dwUser, fuEvent) }

fun timeKillEvent(uTimerID: UInt): UInt = proc(procs, 6, "WINMM.dll", "timeKillEvent").toCPointer<CFunction<(Int) -> Int>>()!!(uTimerID.toInt()).toUInt()

private fun abiIReferenceClock_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReferenceClock_4(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIReferenceClock_5(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIReferenceClock_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IReferenceClock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTime(pTime: CPointer<*>?): Int = checkHresult(abiIReferenceClock_3(ptr, pTime))
    fun GetTime(pTime: CValuesRef<*>?): Int = memScoped { GetTime(pTime?.getPointer(this)) }
    fun AdviseTime(baseTime: Long, streamTime: Long, hEvent: CPointer<*>?, pdwAdviseCookie: CPointer<*>?): Int = checkHresult(abiIReferenceClock_4(ptr, baseTime, streamTime, hEvent, pdwAdviseCookie))
    fun AdviseTime(baseTime: Long, streamTime: Long, hEvent: CValuesRef<*>?, pdwAdviseCookie: CValuesRef<*>?): Int = memScoped { AdviseTime(baseTime, streamTime, hEvent?.getPointer(this), pdwAdviseCookie?.getPointer(this)) }
    fun AdvisePeriodic(startTime: Long, periodTime: Long, hSemaphore: CPointer<*>?, pdwAdviseCookie: CPointer<*>?): Int = checkHresult(abiIReferenceClock_5(ptr, startTime, periodTime, hSemaphore, pdwAdviseCookie))
    fun AdvisePeriodic(startTime: Long, periodTime: Long, hSemaphore: CValuesRef<*>?, pdwAdviseCookie: CValuesRef<*>?): Int = memScoped { AdvisePeriodic(startTime, periodTime, hSemaphore?.getPointer(this), pdwAdviseCookie?.getPointer(this)) }
    fun Unadvise(dwAdviseCookie: ULong): Int = checkHresult(abiIReferenceClock_6(ptr, dwAdviseCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56a86897u, 0xad4u, 0x11ceu, 0xb03a0020af0ba770uL)
    }
}

interface IReferenceClockImpl {
    fun GetTime(pTime: COpaquePointer?): Int
    fun AdviseTime(baseTime: Long, streamTime: Long, hEvent: COpaquePointer?, pdwAdviseCookie: COpaquePointer?): Int
    fun AdvisePeriodic(startTime: Long, periodTime: Long, hSemaphore: COpaquePointer?, pdwAdviseCookie: COpaquePointer?): Int
    fun Unadvise(dwAdviseCookie: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56a86897u, 0xad4u, 0x11ceu, 0xb03a0020af0ba770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56a86897u, 0xad4u, 0x11ceu, 0xb03a0020af0ba770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceClockImpl).GetTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IReferenceClockImpl).AdviseTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IReferenceClockImpl).AdvisePeriodic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IReferenceClockImpl).Unadvise(a0) } },
            ))
        }
    }
}

open class IReferenceClock2(ptr: COpaquePointer) : IReferenceClock(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36b73885u, 0xc2c8u, 0x11cfu, 0x8b4600805f6cef60uL)
    }
}

interface IReferenceClock2Impl : IReferenceClockImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36b73885u, 0xc2c8u, 0x11cfu, 0x8b4600805f6cef60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36b73885u, 0xc2c8u, 0x11cfu, 0x8b4600805f6cef60uL), guidOf(0x56a86897u, 0xad4u, 0x11ceu, 0xb03a0020af0ba770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceClock2Impl).GetTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IReferenceClock2Impl).AdviseTime(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IReferenceClock2Impl).AdvisePeriodic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IReferenceClock2Impl).Unadvise(a0) } },
            ))
        }
    }
}

private fun abiIReferenceClockTimerControl_3(self: COpaquePointer?, a0: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIReferenceClockTimerControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IReferenceClockTimerControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDefaultTimerResolution(timerResolution: Long): Int = checkHresult(abiIReferenceClockTimerControl_3(ptr, timerResolution))
    fun GetDefaultTimerResolution(pTimerResolution: CPointer<*>?): Int = checkHresult(abiIReferenceClockTimerControl_4(ptr, pTimerResolution))
    fun GetDefaultTimerResolution(pTimerResolution: CValuesRef<*>?): Int = memScoped { GetDefaultTimerResolution(pTimerResolution?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebec459cu, 0x2ecau, 0x4d42u, 0xa8af30df557614b8uL)
    }
}

interface IReferenceClockTimerControlImpl {
    fun SetDefaultTimerResolution(timerResolution: Long): Int
    fun GetDefaultTimerResolution(pTimerResolution: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebec459cu, 0x2ecau, 0x4d42u, 0xa8af30df557614b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xebec459cu, 0x2ecau, 0x4d42u, 0xa8af30df557614b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IReferenceClockTimerControlImpl).SetDefaultTimerResolution(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReferenceClockTimerControlImpl).GetDefaultTimerResolution(a0) } },
            ))
        }
    }
}

class MMTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        class _smpte_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var hour: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var min: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var sec: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var frame: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
            var fps: UByte
                get() = memberAt<UByteVar>(4L).value
                set(value) {
                    memberAt<UByteVar>(4L).value = value
                }
            var dummy: UByte
                get() = memberAt<UByteVar>(5L).value
                set(value) {
                    memberAt<UByteVar>(5L).value = value
                }
            val pad: CPointer<UByteVar> get() = arrayMemberAt(6L)
        }

        class _midi_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var songptrpos: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var ms: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var sample: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cb: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ticks: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val smpte: _smpte_e__Struct get() = memberAt(0L)
        val midi: _midi_e__Struct get() = memberAt(0L)
    }

    var wType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(4L)
}

class TIMECAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var wPeriodMin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wPeriodMax: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TIMECODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var wFrameRate: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wFrameFract: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
        var dwFrames: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var qw: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class TIMECODE_SAMPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var qwTick: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val timecode: TIMECODE get() = memberAt(8L)
    var dwUser: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias TIMECODE_SAMPLE_FLAGS = UInt

const val ED_DEVCAP_TIMECODE_READ: UInt = 0x1019u

const val ED_DEVCAP_ATN_READ: UInt = 0x13b7u

const val ED_DEVCAP_RTC_READ: UInt = 0x13bau

