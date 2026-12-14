@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.taskscheduler

import kotlinx.cinterop.*
import windows.runtime.*

const val TASK_SUNDAY: UInt = 0x1u

const val TASK_MONDAY: UInt = 0x2u

const val TASK_TUESDAY: UInt = 0x4u

const val TASK_WEDNESDAY: UInt = 0x8u

const val TASK_THURSDAY: UInt = 0x10u

const val TASK_FRIDAY: UInt = 0x20u

const val TASK_SATURDAY: UInt = 0x40u

const val TASK_FIRST_WEEK: UInt = 0x1u

const val TASK_SECOND_WEEK: UInt = 0x2u

const val TASK_THIRD_WEEK: UInt = 0x3u

const val TASK_FOURTH_WEEK: UInt = 0x4u

const val TASK_LAST_WEEK: UInt = 0x5u

const val TASK_JANUARY: UInt = 0x1u

const val TASK_FEBRUARY: UInt = 0x2u

const val TASK_MARCH: UInt = 0x4u

const val TASK_APRIL: UInt = 0x8u

const val TASK_MAY: UInt = 0x10u

const val TASK_JUNE: UInt = 0x20u

const val TASK_JULY: UInt = 0x40u

const val TASK_AUGUST: UInt = 0x80u

const val TASK_SEPTEMBER: UInt = 0x100u

const val TASK_OCTOBER: UInt = 0x200u

const val TASK_NOVEMBER: UInt = 0x400u

const val TASK_DECEMBER: UInt = 0x800u

const val TASK_FLAG_INTERACTIVE: UInt = 0x1u

const val TASK_FLAG_DELETE_WHEN_DONE: UInt = 0x2u

const val TASK_FLAG_DISABLED: UInt = 0x4u

const val TASK_FLAG_START_ONLY_IF_IDLE: UInt = 0x10u

const val TASK_FLAG_KILL_ON_IDLE_END: UInt = 0x20u

const val TASK_FLAG_DONT_START_IF_ON_BATTERIES: UInt = 0x40u

const val TASK_FLAG_KILL_IF_GOING_ON_BATTERIES: UInt = 0x80u

const val TASK_FLAG_RUN_ONLY_IF_DOCKED: UInt = 0x100u

const val TASK_FLAG_HIDDEN: UInt = 0x200u

const val TASK_FLAG_RUN_IF_CONNECTED_TO_INTERNET: UInt = 0x400u

const val TASK_FLAG_RESTART_ON_IDLE_RESUME: UInt = 0x800u

const val TASK_FLAG_SYSTEM_REQUIRED: UInt = 0x1000u

const val TASK_FLAG_RUN_ONLY_IF_LOGGED_ON: UInt = 0x2000u

const val TASK_TRIGGER_FLAG_HAS_END_DATE: UInt = 0x1u

const val TASK_TRIGGER_FLAG_KILL_AT_DURATION_END: UInt = 0x2u

const val TASK_TRIGGER_FLAG_DISABLED: UInt = 0x4u

const val TASK_MAX_RUN_TIMES: UInt = 0x5a0u

val CLSID_CTask: CValue<GUID> get() = guidOf(0x148bd520u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

val CLSID_CTaskScheduler: CValue<GUID> get() = guidOf(0x148bd52au, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

val LIBID_TaskScheduler: CValue<GUID> get() = guidOf(0xf87369fu, 0xa4e5u, 0x4cfcu, 0xbd3e73e6154572dduL)

class DAILY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var DaysInterval: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

private fun abiIAction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAction(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pId: CPointer<*>?): Int = checkHresult(abiIAction_7(ptr, pId))
    fun get_Id(pId: CValuesRef<*>?): Int = memScoped { get_Id(pId?.getPointer(this)) }
    fun put_Id(Id: CPointer<*>?): Int = checkHresult(abiIAction_8(ptr, Id))
    fun put_Id(Id: CValuesRef<*>?): Int = memScoped { put_Id(Id?.getPointer(this)) }
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiIAction_9(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL)
    }
}

interface IActionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pId: COpaquePointer?): Int
    fun put_Id(Id: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionImpl).get_Type(a0) } },
            ))
        }
    }
}

private fun abiIActionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIActionCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionCollection_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIActionCollection_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIActionCollection_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActionCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActionCollection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIActionCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: Int, ppAction: CPointer<*>?): Int = checkHresult(abiIActionCollection_8(ptr, index, ppAction))
    fun get_Item(index: Int, ppAction: CValuesRef<*>?): Int = memScoped { get_Item(index, ppAction?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiIActionCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun get_XmlText(pText: CPointer<*>?): Int = checkHresult(abiIActionCollection_10(ptr, pText))
    fun get_XmlText(pText: CValuesRef<*>?): Int = memScoped { get_XmlText(pText?.getPointer(this)) }
    fun put_XmlText(text: CPointer<*>?): Int = checkHresult(abiIActionCollection_11(ptr, text))
    fun put_XmlText(text: CValuesRef<*>?): Int = memScoped { put_XmlText(text?.getPointer(this)) }
    fun Create(type: Int, ppAction: CPointer<*>?): Int = checkHresult(abiIActionCollection_12(ptr, type, ppAction))
    fun Create(type: Int, ppAction: CValuesRef<*>?): Int = memScoped { Create(type, ppAction?.getPointer(this)) }
    fun Remove(index: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIActionCollection_13(ptr, index))
    fun Clear(): Int = checkHresult(abiIActionCollection_14(ptr))
    fun get_Context(pContext: CPointer<*>?): Int = checkHresult(abiIActionCollection_15(ptr, pContext))
    fun get_Context(pContext: CValuesRef<*>?): Int = memScoped { get_Context(pContext?.getPointer(this)) }
    fun put_Context(context: CPointer<*>?): Int = checkHresult(abiIActionCollection_16(ptr, context))
    fun put_Context(context: CValuesRef<*>?): Int = memScoped { put_Context(context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2820e19u, 0x7b98u, 0x4ed2u, 0xb2e8fdccceff619buL)
    }
}

interface IActionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get_Item(index: Int, ppAction: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun get_XmlText(pText: COpaquePointer?): Int
    fun put_XmlText(text: COpaquePointer?): Int
    fun Create(type: Int, ppAction: COpaquePointer?): Int
    fun Clear(): Int
    fun get_Context(pContext: COpaquePointer?): Int
    fun put_Context(context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2820e19u, 0x7b98u, 0x4ed2u, 0xb2e8fdccceff619buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2820e19u, 0x7b98u, 0x4ed2u, 0xb2e8fdccceff619buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).get_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).put_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).Create(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).get_Context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActionCollectionImpl).put_Context(a0) } },
            ))
        }
    }
}

private fun abiIBootTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBootTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_Delay(pDelay: CPointer<*>?): Int = checkHresult(abiIBootTrigger_20(ptr, pDelay))
    fun get_Delay(pDelay: CValuesRef<*>?): Int = memScoped { get_Delay(pDelay?.getPointer(this)) }
    fun put_Delay(delay: CPointer<*>?): Int = checkHresult(abiIBootTrigger_21(ptr, delay))
    fun put_Delay(delay: CValuesRef<*>?): Int = memScoped { put_Delay(delay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9c35dau, 0xd357u, 0x41f4u, 0xbbc1207ac1b1f3cbuL)
    }
}

interface IBootTriggerImpl : ITriggerImpl {
    fun get_Delay(pDelay: COpaquePointer?): Int
    fun put_Delay(delay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9c35dau, 0xd357u, 0x41f4u, 0xbbc1207ac1b1f3cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a9c35dau, 0xd357u, 0x41f4u, 0xbbc1207ac1b1f3cbuL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IBootTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).get_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootTriggerImpl).put_Delay(a0) } },
            ))
        }
    }
}

private fun abiIComHandlerAction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComHandlerAction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComHandlerAction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComHandlerAction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IComHandlerAction(ptr: COpaquePointer) : IAction(ptr) {
    fun get_ClassId(pClsid: CPointer<*>?): Int = checkHresult(abiIComHandlerAction_10(ptr, pClsid))
    fun get_ClassId(pClsid: CValuesRef<*>?): Int = memScoped { get_ClassId(pClsid?.getPointer(this)) }
    fun put_ClassId(clsid: CPointer<*>?): Int = checkHresult(abiIComHandlerAction_11(ptr, clsid))
    fun put_ClassId(clsid: CValuesRef<*>?): Int = memScoped { put_ClassId(clsid?.getPointer(this)) }
    fun get_Data(pData: CPointer<*>?): Int = checkHresult(abiIComHandlerAction_12(ptr, pData))
    fun get_Data(pData: CValuesRef<*>?): Int = memScoped { get_Data(pData?.getPointer(this)) }
    fun put_Data(data: CPointer<*>?): Int = checkHresult(abiIComHandlerAction_13(ptr, data))
    fun put_Data(data: CValuesRef<*>?): Int = memScoped { put_Data(data?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d2fd252u, 0x75c5u, 0x4f66u, 0x90ba2a7d8cc3039fuL)
    }
}

interface IComHandlerActionImpl : IActionImpl {
    fun get_ClassId(pClsid: COpaquePointer?): Int
    fun put_ClassId(clsid: COpaquePointer?): Int
    fun get_Data(pData: COpaquePointer?): Int
    fun put_Data(data: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d2fd252u, 0x75c5u, 0x4f66u, 0x90ba2a7d8cc3039fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d2fd252u, 0x75c5u, 0x4f66u, 0x90ba2a7d8cc3039fuL), guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).get_ClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).put_ClassId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComHandlerActionImpl).put_Data(a0) } },
            ))
        }
    }
}

private fun abiIDailyTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDailyTrigger_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDailyTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDailyTrigger_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDailyTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_DaysInterval(pDays: CPointer<*>?): Int = checkHresult(abiIDailyTrigger_20(ptr, pDays))
    fun get_DaysInterval(pDays: CValuesRef<*>?): Int = memScoped { get_DaysInterval(pDays?.getPointer(this)) }
    fun put_DaysInterval(days: Short): Int = checkHresult(abiIDailyTrigger_21(ptr, days))
    fun get_RandomDelay(pRandomDelay: CPointer<*>?): Int = checkHresult(abiIDailyTrigger_22(ptr, pRandomDelay))
    fun get_RandomDelay(pRandomDelay: CValuesRef<*>?): Int = memScoped { get_RandomDelay(pRandomDelay?.getPointer(this)) }
    fun put_RandomDelay(randomDelay: CPointer<*>?): Int = checkHresult(abiIDailyTrigger_23(ptr, randomDelay))
    fun put_RandomDelay(randomDelay: CValuesRef<*>?): Int = memScoped { put_RandomDelay(randomDelay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x126c5cd8u, 0xb288u, 0x41d5u, 0x8dbfe491446adc5cuL)
    }
}

interface IDailyTriggerImpl : ITriggerImpl {
    fun get_DaysInterval(pDays: COpaquePointer?): Int
    fun put_DaysInterval(days: Short): Int
    fun get_RandomDelay(pRandomDelay: COpaquePointer?): Int
    fun put_RandomDelay(randomDelay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x126c5cd8u, 0xb288u, 0x41d5u, 0x8dbfe491446adc5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x126c5cd8u, 0xb288u, 0x41d5u, 0x8dbfe491446adc5cuL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDailyTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_DaysInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDailyTriggerImpl).put_DaysInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).get_RandomDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDailyTriggerImpl).put_RandomDelay(a0) } },
            ))
        }
    }
}

private fun abiIEmailAction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmailAction_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEmailAction(ptr: COpaquePointer) : IAction(ptr) {
    fun get_Server(pServer: CPointer<*>?): Int = checkHresult(abiIEmailAction_10(ptr, pServer))
    fun get_Server(pServer: CValuesRef<*>?): Int = memScoped { get_Server(pServer?.getPointer(this)) }
    fun put_Server(server: CPointer<*>?): Int = checkHresult(abiIEmailAction_11(ptr, server))
    fun put_Server(server: CValuesRef<*>?): Int = memScoped { put_Server(server?.getPointer(this)) }
    fun get_Subject(pSubject: CPointer<*>?): Int = checkHresult(abiIEmailAction_12(ptr, pSubject))
    fun get_Subject(pSubject: CValuesRef<*>?): Int = memScoped { get_Subject(pSubject?.getPointer(this)) }
    fun put_Subject(subject: CPointer<*>?): Int = checkHresult(abiIEmailAction_13(ptr, subject))
    fun put_Subject(subject: CValuesRef<*>?): Int = memScoped { put_Subject(subject?.getPointer(this)) }
    fun get_To(pTo: CPointer<*>?): Int = checkHresult(abiIEmailAction_14(ptr, pTo))
    fun get_To(pTo: CValuesRef<*>?): Int = memScoped { get_To(pTo?.getPointer(this)) }
    fun put_To(to: CPointer<*>?): Int = checkHresult(abiIEmailAction_15(ptr, to))
    fun put_To(to: CValuesRef<*>?): Int = memScoped { put_To(to?.getPointer(this)) }
    fun get_Cc(pCc: CPointer<*>?): Int = checkHresult(abiIEmailAction_16(ptr, pCc))
    fun get_Cc(pCc: CValuesRef<*>?): Int = memScoped { get_Cc(pCc?.getPointer(this)) }
    fun put_Cc(cc: CPointer<*>?): Int = checkHresult(abiIEmailAction_17(ptr, cc))
    fun put_Cc(cc: CValuesRef<*>?): Int = memScoped { put_Cc(cc?.getPointer(this)) }
    fun get_Bcc(pBcc: CPointer<*>?): Int = checkHresult(abiIEmailAction_18(ptr, pBcc))
    fun get_Bcc(pBcc: CValuesRef<*>?): Int = memScoped { get_Bcc(pBcc?.getPointer(this)) }
    fun put_Bcc(bcc: CPointer<*>?): Int = checkHresult(abiIEmailAction_19(ptr, bcc))
    fun put_Bcc(bcc: CValuesRef<*>?): Int = memScoped { put_Bcc(bcc?.getPointer(this)) }
    fun get_ReplyTo(pReplyTo: CPointer<*>?): Int = checkHresult(abiIEmailAction_20(ptr, pReplyTo))
    fun get_ReplyTo(pReplyTo: CValuesRef<*>?): Int = memScoped { get_ReplyTo(pReplyTo?.getPointer(this)) }
    fun put_ReplyTo(replyTo: CPointer<*>?): Int = checkHresult(abiIEmailAction_21(ptr, replyTo))
    fun put_ReplyTo(replyTo: CValuesRef<*>?): Int = memScoped { put_ReplyTo(replyTo?.getPointer(this)) }
    fun get_From(pFrom: CPointer<*>?): Int = checkHresult(abiIEmailAction_22(ptr, pFrom))
    fun get_From(pFrom: CValuesRef<*>?): Int = memScoped { get_From(pFrom?.getPointer(this)) }
    fun put_From(from: CPointer<*>?): Int = checkHresult(abiIEmailAction_23(ptr, from))
    fun put_From(from: CValuesRef<*>?): Int = memScoped { put_From(from?.getPointer(this)) }
    fun get_HeaderFields(ppHeaderFields: CPointer<*>?): Int = checkHresult(abiIEmailAction_24(ptr, ppHeaderFields))
    fun get_HeaderFields(ppHeaderFields: CValuesRef<*>?): Int = memScoped { get_HeaderFields(ppHeaderFields?.getPointer(this)) }
    fun put_HeaderFields(pHeaderFields: CPointer<*>?): Int = checkHresult(abiIEmailAction_25(ptr, pHeaderFields))
    fun put_HeaderFields(pHeaderFields: CValuesRef<*>?): Int = memScoped { put_HeaderFields(pHeaderFields?.getPointer(this)) }
    fun get_Body(pBody: CPointer<*>?): Int = checkHresult(abiIEmailAction_26(ptr, pBody))
    fun get_Body(pBody: CValuesRef<*>?): Int = memScoped { get_Body(pBody?.getPointer(this)) }
    fun put_Body(body: CPointer<*>?): Int = checkHresult(abiIEmailAction_27(ptr, body))
    fun put_Body(body: CValuesRef<*>?): Int = memScoped { put_Body(body?.getPointer(this)) }
    fun get_Attachments(pAttachements: CPointer<*>?): Int = checkHresult(abiIEmailAction_28(ptr, pAttachements))
    fun get_Attachments(pAttachements: CValuesRef<*>?): Int = memScoped { get_Attachments(pAttachements?.getPointer(this)) }
    fun put_Attachments(pAttachements: CPointer<*>?): Int = checkHresult(abiIEmailAction_29(ptr, pAttachements))
    fun put_Attachments(pAttachements: CValuesRef<*>?): Int = memScoped { put_Attachments(pAttachements?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f62c64u, 0x7e16u, 0x4314u, 0xa0c20c3683f99d40uL)
    }
}

interface IEmailActionImpl : IActionImpl {
    fun get_Server(pServer: COpaquePointer?): Int
    fun put_Server(server: COpaquePointer?): Int
    fun get_Subject(pSubject: COpaquePointer?): Int
    fun put_Subject(subject: COpaquePointer?): Int
    fun get_To(pTo: COpaquePointer?): Int
    fun put_To(to: COpaquePointer?): Int
    fun get_Cc(pCc: COpaquePointer?): Int
    fun put_Cc(cc: COpaquePointer?): Int
    fun get_Bcc(pBcc: COpaquePointer?): Int
    fun put_Bcc(bcc: COpaquePointer?): Int
    fun get_ReplyTo(pReplyTo: COpaquePointer?): Int
    fun put_ReplyTo(replyTo: COpaquePointer?): Int
    fun get_From(pFrom: COpaquePointer?): Int
    fun put_From(from: COpaquePointer?): Int
    fun get_HeaderFields(ppHeaderFields: COpaquePointer?): Int
    fun put_HeaderFields(pHeaderFields: COpaquePointer?): Int
    fun get_Body(pBody: COpaquePointer?): Int
    fun put_Body(body: COpaquePointer?): Int
    fun get_Attachments(pAttachements: COpaquePointer?): Int
    fun put_Attachments(pAttachements: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f62c64u, 0x7e16u, 0x4314u, 0xa0c20c3683f99d40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10f62c64u, 0x7e16u, 0x4314u, 0xa0c20c3683f99d40uL), guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Server(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Server(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Subject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_To(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_To(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Cc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Cc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Bcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Bcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_ReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_ReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_From(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_From(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_HeaderFields(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_HeaderFields(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Body(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).get_Attachments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmailActionImpl).put_Attachments(a0) } },
            ))
        }
    }
}

private fun abiIEnumWorkItems_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWorkItems_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWorkItems_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWorkItems_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWorkItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgpwszNames: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWorkItems_3(ptr, celt, rgpwszNames, pceltFetched))
    fun Next(celt: UInt, rgpwszNames: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgpwszNames?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumWorkItems_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumWorkItems_5(ptr))
    fun Clone(ppEnumWorkItems: CPointer<*>?): Int = checkHresult(abiIEnumWorkItems_6(ptr, ppEnumWorkItems))
    fun Clone(ppEnumWorkItems: CValuesRef<*>?): Int = memScoped { Clone(ppEnumWorkItems?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd528u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)
    }
}

interface IEnumWorkItemsImpl {
    fun Next(celt: UInt, rgpwszNames: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnumWorkItems: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd528u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x148bd528u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWorkItemsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWorkItemsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWorkItemsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWorkItemsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEventTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventTrigger_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_Subscription(pQuery: CPointer<*>?): Int = checkHresult(abiIEventTrigger_20(ptr, pQuery))
    fun get_Subscription(pQuery: CValuesRef<*>?): Int = memScoped { get_Subscription(pQuery?.getPointer(this)) }
    fun put_Subscription(query: CPointer<*>?): Int = checkHresult(abiIEventTrigger_21(ptr, query))
    fun put_Subscription(query: CValuesRef<*>?): Int = memScoped { put_Subscription(query?.getPointer(this)) }
    fun get_Delay(pDelay: CPointer<*>?): Int = checkHresult(abiIEventTrigger_22(ptr, pDelay))
    fun get_Delay(pDelay: CValuesRef<*>?): Int = memScoped { get_Delay(pDelay?.getPointer(this)) }
    fun put_Delay(delay: CPointer<*>?): Int = checkHresult(abiIEventTrigger_23(ptr, delay))
    fun put_Delay(delay: CValuesRef<*>?): Int = memScoped { put_Delay(delay?.getPointer(this)) }
    fun get_ValueQueries(ppNamedXPaths: CPointer<*>?): Int = checkHresult(abiIEventTrigger_24(ptr, ppNamedXPaths))
    fun get_ValueQueries(ppNamedXPaths: CValuesRef<*>?): Int = memScoped { get_ValueQueries(ppNamedXPaths?.getPointer(this)) }
    fun put_ValueQueries(pNamedXPaths: CPointer<*>?): Int = checkHresult(abiIEventTrigger_25(ptr, pNamedXPaths))
    fun put_ValueQueries(pNamedXPaths: CValuesRef<*>?): Int = memScoped { put_ValueQueries(pNamedXPaths?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45b0167u, 0x9653u, 0x4eefu, 0xb94f0732ca7af251uL)
    }
}

interface IEventTriggerImpl : ITriggerImpl {
    fun get_Subscription(pQuery: COpaquePointer?): Int
    fun put_Subscription(query: COpaquePointer?): Int
    fun get_Delay(pDelay: COpaquePointer?): Int
    fun put_Delay(delay: COpaquePointer?): Int
    fun get_ValueQueries(ppNamedXPaths: COpaquePointer?): Int
    fun put_ValueQueries(pNamedXPaths: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45b0167u, 0x9653u, 0x4eefu, 0xb94f0732ca7af251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd45b0167u, 0x9653u, 0x4eefu, 0xb94f0732ca7af251uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IEventTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Subscription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_Subscription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).get_ValueQueries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventTriggerImpl).put_ValueQueries(a0) } },
            ))
        }
    }
}

private fun abiIExecAction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IExecAction(ptr: COpaquePointer) : IAction(ptr) {
    fun get_Path(pPath: CPointer<*>?): Int = checkHresult(abiIExecAction_10(ptr, pPath))
    fun get_Path(pPath: CValuesRef<*>?): Int = memScoped { get_Path(pPath?.getPointer(this)) }
    fun put_Path(path: CPointer<*>?): Int = checkHresult(abiIExecAction_11(ptr, path))
    fun put_Path(path: CValuesRef<*>?): Int = memScoped { put_Path(path?.getPointer(this)) }
    fun get_Arguments(pArgument: CPointer<*>?): Int = checkHresult(abiIExecAction_12(ptr, pArgument))
    fun get_Arguments(pArgument: CValuesRef<*>?): Int = memScoped { get_Arguments(pArgument?.getPointer(this)) }
    fun put_Arguments(argument: CPointer<*>?): Int = checkHresult(abiIExecAction_13(ptr, argument))
    fun put_Arguments(argument: CValuesRef<*>?): Int = memScoped { put_Arguments(argument?.getPointer(this)) }
    fun get_WorkingDirectory(pWorkingDirectory: CPointer<*>?): Int = checkHresult(abiIExecAction_14(ptr, pWorkingDirectory))
    fun get_WorkingDirectory(pWorkingDirectory: CValuesRef<*>?): Int = memScoped { get_WorkingDirectory(pWorkingDirectory?.getPointer(this)) }
    fun put_WorkingDirectory(workingDirectory: CPointer<*>?): Int = checkHresult(abiIExecAction_15(ptr, workingDirectory))
    fun put_WorkingDirectory(workingDirectory: CValuesRef<*>?): Int = memScoped { put_WorkingDirectory(workingDirectory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c3d624du, 0xfd6bu, 0x49a3u, 0xb9b709cb3cd3f047uL)
    }
}

interface IExecActionImpl : IActionImpl {
    fun get_Path(pPath: COpaquePointer?): Int
    fun put_Path(path: COpaquePointer?): Int
    fun get_Arguments(pArgument: COpaquePointer?): Int
    fun put_Arguments(argument: COpaquePointer?): Int
    fun get_WorkingDirectory(pWorkingDirectory: COpaquePointer?): Int
    fun put_WorkingDirectory(workingDirectory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c3d624du, 0xfd6bu, 0x49a3u, 0xb9b709cb3cd3f047uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c3d624du, 0xfd6bu, 0x49a3u, 0xb9b709cb3cd3f047uL), guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).get_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).put_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecActionImpl).put_WorkingDirectory(a0) } },
            ))
        }
    }
}

private fun abiIExecAction2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExecAction2_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IExecAction2(ptr: COpaquePointer) : IExecAction(ptr) {
    fun get_HideAppWindow(pHideAppWindow: CPointer<*>?): Int = checkHresult(abiIExecAction2_16(ptr, pHideAppWindow))
    fun get_HideAppWindow(pHideAppWindow: CValuesRef<*>?): Int = memScoped { get_HideAppWindow(pHideAppWindow?.getPointer(this)) }
    fun put_HideAppWindow(hideAppWindow: Short): Int = checkHresult(abiIExecAction2_17(ptr, hideAppWindow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2a82542u, 0xbda5u, 0x4e6bu, 0x9143e2bf4f8987b6uL)
    }
}

interface IExecAction2Impl : IExecActionImpl {
    fun get_HideAppWindow(pHideAppWindow: COpaquePointer?): Int
    fun put_HideAppWindow(hideAppWindow: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2a82542u, 0xbda5u, 0x4e6bu, 0x9143e2bf4f8987b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2a82542u, 0xbda5u, 0x4e6bu, 0x9143e2bf4f8987b6uL), guidOf(0x4c3d624du, 0xfd6bu, 0x49a3u, 0xb9b709cb3cd3f047uL), guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).put_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).put_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExecAction2Impl).get_HideAppWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IExecAction2Impl).put_HideAppWindow(a0) } },
            ))
        }
    }
}

private fun abiIIdleSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIdleSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdleSettings_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IIdleSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IdleDuration(pDelay: CPointer<*>?): Int = checkHresult(abiIIdleSettings_7(ptr, pDelay))
    fun get_IdleDuration(pDelay: CValuesRef<*>?): Int = memScoped { get_IdleDuration(pDelay?.getPointer(this)) }
    fun put_IdleDuration(delay: CPointer<*>?): Int = checkHresult(abiIIdleSettings_8(ptr, delay))
    fun put_IdleDuration(delay: CValuesRef<*>?): Int = memScoped { put_IdleDuration(delay?.getPointer(this)) }
    fun get_WaitTimeout(pTimeout: CPointer<*>?): Int = checkHresult(abiIIdleSettings_9(ptr, pTimeout))
    fun get_WaitTimeout(pTimeout: CValuesRef<*>?): Int = memScoped { get_WaitTimeout(pTimeout?.getPointer(this)) }
    fun put_WaitTimeout(timeout: CPointer<*>?): Int = checkHresult(abiIIdleSettings_10(ptr, timeout))
    fun put_WaitTimeout(timeout: CValuesRef<*>?): Int = memScoped { put_WaitTimeout(timeout?.getPointer(this)) }
    fun get_StopOnIdleEnd(pStop: CPointer<*>?): Int = checkHresult(abiIIdleSettings_11(ptr, pStop))
    fun get_StopOnIdleEnd(pStop: CValuesRef<*>?): Int = memScoped { get_StopOnIdleEnd(pStop?.getPointer(this)) }
    fun put_StopOnIdleEnd(stop: Short): Int = checkHresult(abiIIdleSettings_12(ptr, stop))
    fun get_RestartOnIdle(pRestart: CPointer<*>?): Int = checkHresult(abiIIdleSettings_13(ptr, pRestart))
    fun get_RestartOnIdle(pRestart: CValuesRef<*>?): Int = memScoped { get_RestartOnIdle(pRestart?.getPointer(this)) }
    fun put_RestartOnIdle(restart: Short): Int = checkHresult(abiIIdleSettings_14(ptr, restart))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84594461u, 0x53u, 0x4342u, 0xa8fd088fabf11f32uL)
    }
}

interface IIdleSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IdleDuration(pDelay: COpaquePointer?): Int
    fun put_IdleDuration(delay: COpaquePointer?): Int
    fun get_WaitTimeout(pTimeout: COpaquePointer?): Int
    fun put_WaitTimeout(timeout: COpaquePointer?): Int
    fun get_StopOnIdleEnd(pStop: COpaquePointer?): Int
    fun put_StopOnIdleEnd(stop: Short): Int
    fun get_RestartOnIdle(pRestart: COpaquePointer?): Int
    fun put_RestartOnIdle(restart: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84594461u, 0x53u, 0x4342u, 0xa8fd088fabf11f32uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84594461u, 0x53u, 0x4342u, 0xa8fd088fabf11f32uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).get_IdleDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).put_IdleDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).get_WaitTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).put_WaitTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).get_StopOnIdleEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IIdleSettingsImpl).put_StopOnIdleEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleSettingsImpl).get_RestartOnIdle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IIdleSettingsImpl).put_RestartOnIdle(a0) } },
            ))
        }
    }
}

open class IIdleTrigger(ptr: COpaquePointer) : ITrigger(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd537d2b0u, 0x9fb3u, 0x4d34u, 0x97391ff5ce7b1ef3uL)
    }
}

interface IIdleTriggerImpl : ITriggerImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd537d2b0u, 0x9fb3u, 0x4d34u, 0x97391ff5ce7b1ef3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd537d2b0u, 0x9fb3u, 0x4d34u, 0x97391ff5ce7b1ef3uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdleTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IIdleTriggerImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiILogonTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILogonTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILogonTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILogonTrigger_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILogonTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_Delay(pDelay: CPointer<*>?): Int = checkHresult(abiILogonTrigger_20(ptr, pDelay))
    fun get_Delay(pDelay: CValuesRef<*>?): Int = memScoped { get_Delay(pDelay?.getPointer(this)) }
    fun put_Delay(delay: CPointer<*>?): Int = checkHresult(abiILogonTrigger_21(ptr, delay))
    fun put_Delay(delay: CValuesRef<*>?): Int = memScoped { put_Delay(delay?.getPointer(this)) }
    fun get_UserId(pUser: CPointer<*>?): Int = checkHresult(abiILogonTrigger_22(ptr, pUser))
    fun get_UserId(pUser: CValuesRef<*>?): Int = memScoped { get_UserId(pUser?.getPointer(this)) }
    fun put_UserId(user: CPointer<*>?): Int = checkHresult(abiILogonTrigger_23(ptr, user))
    fun put_UserId(user: CValuesRef<*>?): Int = memScoped { put_UserId(user?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72dade38u, 0xfae4u, 0x4b3eu, 0xbaf45d009af02b1cuL)
    }
}

interface ILogonTriggerImpl : ITriggerImpl {
    fun get_Delay(pDelay: COpaquePointer?): Int
    fun put_Delay(delay: COpaquePointer?): Int
    fun get_UserId(pUser: COpaquePointer?): Int
    fun put_UserId(user: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72dade38u, 0xfae4u, 0x4b3eu, 0xbaf45d009af02b1cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72dade38u, 0xfae4u, 0x4b3eu, 0xbaf45d009af02b1cuL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ILogonTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).get_UserId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogonTriggerImpl).put_UserId(a0) } },
            ))
        }
    }
}

private fun abiIMaintenanceSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMaintenanceSettings_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMaintenanceSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMaintenanceSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_Period(value0: CPointer<*>?): Int = checkHresult(abiIMaintenanceSettings_7(ptr, value0))
    fun put_Period(value0: CValuesRef<*>?): Int = memScoped { put_Period(value0?.getPointer(this)) }
    fun get_Period(target: CPointer<*>?): Int = checkHresult(abiIMaintenanceSettings_8(ptr, target))
    fun get_Period(target: CValuesRef<*>?): Int = memScoped { get_Period(target?.getPointer(this)) }
    fun put_Deadline(value0: CPointer<*>?): Int = checkHresult(abiIMaintenanceSettings_9(ptr, value0))
    fun put_Deadline(value0: CValuesRef<*>?): Int = memScoped { put_Deadline(value0?.getPointer(this)) }
    fun get_Deadline(target: CPointer<*>?): Int = checkHresult(abiIMaintenanceSettings_10(ptr, target))
    fun get_Deadline(target: CValuesRef<*>?): Int = memScoped { get_Deadline(target?.getPointer(this)) }
    fun put_Exclusive(value0: Short): Int = checkHresult(abiIMaintenanceSettings_11(ptr, value0))
    fun get_Exclusive(target: CPointer<*>?): Int = checkHresult(abiIMaintenanceSettings_12(ptr, target))
    fun get_Exclusive(target: CValuesRef<*>?): Int = memScoped { get_Exclusive(target?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6024fa8u, 0x9652u, 0x4adbu, 0xa6bf5cfcd877a7bauL)
    }
}

interface IMaintenanceSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun put_Period(value0: COpaquePointer?): Int
    fun get_Period(target: COpaquePointer?): Int
    fun put_Deadline(value0: COpaquePointer?): Int
    fun get_Deadline(target: COpaquePointer?): Int
    fun put_Exclusive(value0: Short): Int
    fun get_Exclusive(target: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6024fa8u, 0x9652u, 0x4adbu, 0xa6bf5cfcd877a7bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6024fa8u, 0x9652u, 0x4adbu, 0xa6bf5cfcd877a7bauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).put_Period(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).get_Period(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).put_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMaintenanceSettingsImpl).put_Exclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMaintenanceSettingsImpl).get_Exclusive(a0) } },
            ))
        }
    }
}

private fun abiIMonthlyDOWTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyDOWTrigger_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyDOWTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyDOWTrigger_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyDOWTrigger_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyDOWTrigger_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyDOWTrigger_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyDOWTrigger_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyDOWTrigger_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyDOWTrigger_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMonthlyDOWTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_DaysOfWeek(pDays: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_20(ptr, pDays))
    fun get_DaysOfWeek(pDays: CValuesRef<*>?): Int = memScoped { get_DaysOfWeek(pDays?.getPointer(this)) }
    fun put_DaysOfWeek(days: Short): Int = checkHresult(abiIMonthlyDOWTrigger_21(ptr, days))
    fun get_WeeksOfMonth(pWeeks: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_22(ptr, pWeeks))
    fun get_WeeksOfMonth(pWeeks: CValuesRef<*>?): Int = memScoped { get_WeeksOfMonth(pWeeks?.getPointer(this)) }
    fun put_WeeksOfMonth(weeks: Short): Int = checkHresult(abiIMonthlyDOWTrigger_23(ptr, weeks))
    fun get_MonthsOfYear(pMonths: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_24(ptr, pMonths))
    fun get_MonthsOfYear(pMonths: CValuesRef<*>?): Int = memScoped { get_MonthsOfYear(pMonths?.getPointer(this)) }
    fun put_MonthsOfYear(months: Short): Int = checkHresult(abiIMonthlyDOWTrigger_25(ptr, months))
    fun get_RunOnLastWeekOfMonth(pLastWeek: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_26(ptr, pLastWeek))
    fun get_RunOnLastWeekOfMonth(pLastWeek: CValuesRef<*>?): Int = memScoped { get_RunOnLastWeekOfMonth(pLastWeek?.getPointer(this)) }
    fun put_RunOnLastWeekOfMonth(lastWeek: Short): Int = checkHresult(abiIMonthlyDOWTrigger_27(ptr, lastWeek))
    fun get_RandomDelay(pRandomDelay: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_28(ptr, pRandomDelay))
    fun get_RandomDelay(pRandomDelay: CValuesRef<*>?): Int = memScoped { get_RandomDelay(pRandomDelay?.getPointer(this)) }
    fun put_RandomDelay(randomDelay: CPointer<*>?): Int = checkHresult(abiIMonthlyDOWTrigger_29(ptr, randomDelay))
    fun put_RandomDelay(randomDelay: CValuesRef<*>?): Int = memScoped { put_RandomDelay(randomDelay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77d025a3u, 0x90fau, 0x43aau, 0xb52ecda5499b946auL)
    }
}

interface IMonthlyDOWTriggerImpl : ITriggerImpl {
    fun get_DaysOfWeek(pDays: COpaquePointer?): Int
    fun put_DaysOfWeek(days: Short): Int
    fun get_WeeksOfMonth(pWeeks: COpaquePointer?): Int
    fun put_WeeksOfMonth(weeks: Short): Int
    fun get_MonthsOfYear(pMonths: COpaquePointer?): Int
    fun put_MonthsOfYear(months: Short): Int
    fun get_RunOnLastWeekOfMonth(pLastWeek: COpaquePointer?): Int
    fun put_RunOnLastWeekOfMonth(lastWeek: Short): Int
    fun get_RandomDelay(pRandomDelay: COpaquePointer?): Int
    fun put_RandomDelay(randomDelay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77d025a3u, 0x90fau, 0x43aau, 0xb52ecda5499b946auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77d025a3u, 0x90fau, 0x43aau, 0xb52ecda5499b946auL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_DaysOfWeek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_DaysOfWeek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_WeeksOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_WeeksOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_MonthsOfYear(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_MonthsOfYear(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_RunOnLastWeekOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_RunOnLastWeekOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).get_RandomDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyDOWTriggerImpl).put_RandomDelay(a0) } },
            ))
        }
    }
}

private fun abiIMonthlyTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyTrigger_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMonthlyTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyTrigger_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyTrigger_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyTrigger_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMonthlyTrigger_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMonthlyTrigger_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMonthlyTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_DaysOfMonth(pDays: CPointer<*>?): Int = checkHresult(abiIMonthlyTrigger_20(ptr, pDays))
    fun get_DaysOfMonth(pDays: CValuesRef<*>?): Int = memScoped { get_DaysOfMonth(pDays?.getPointer(this)) }
    fun put_DaysOfMonth(days: Int): Int = checkHresult(abiIMonthlyTrigger_21(ptr, days))
    fun get_MonthsOfYear(pMonths: CPointer<*>?): Int = checkHresult(abiIMonthlyTrigger_22(ptr, pMonths))
    fun get_MonthsOfYear(pMonths: CValuesRef<*>?): Int = memScoped { get_MonthsOfYear(pMonths?.getPointer(this)) }
    fun put_MonthsOfYear(months: Short): Int = checkHresult(abiIMonthlyTrigger_23(ptr, months))
    fun get_RunOnLastDayOfMonth(pLastDay: CPointer<*>?): Int = checkHresult(abiIMonthlyTrigger_24(ptr, pLastDay))
    fun get_RunOnLastDayOfMonth(pLastDay: CValuesRef<*>?): Int = memScoped { get_RunOnLastDayOfMonth(pLastDay?.getPointer(this)) }
    fun put_RunOnLastDayOfMonth(lastDay: Short): Int = checkHresult(abiIMonthlyTrigger_25(ptr, lastDay))
    fun get_RandomDelay(pRandomDelay: CPointer<*>?): Int = checkHresult(abiIMonthlyTrigger_26(ptr, pRandomDelay))
    fun get_RandomDelay(pRandomDelay: CValuesRef<*>?): Int = memScoped { get_RandomDelay(pRandomDelay?.getPointer(this)) }
    fun put_RandomDelay(randomDelay: CPointer<*>?): Int = checkHresult(abiIMonthlyTrigger_27(ptr, randomDelay))
    fun put_RandomDelay(randomDelay: CValuesRef<*>?): Int = memScoped { put_RandomDelay(randomDelay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97c45ef1u, 0x6b02u, 0x4a1au, 0x9c0e1ebfba1500acuL)
    }
}

interface IMonthlyTriggerImpl : ITriggerImpl {
    fun get_DaysOfMonth(pDays: COpaquePointer?): Int
    fun put_DaysOfMonth(days: Int): Int
    fun get_MonthsOfYear(pMonths: COpaquePointer?): Int
    fun put_MonthsOfYear(months: Short): Int
    fun get_RunOnLastDayOfMonth(pLastDay: COpaquePointer?): Int
    fun put_RunOnLastDayOfMonth(lastDay: Short): Int
    fun get_RandomDelay(pRandomDelay: COpaquePointer?): Int
    fun put_RandomDelay(randomDelay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97c45ef1u, 0x6b02u, 0x4a1au, 0x9c0e1ebfba1500acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97c45ef1u, 0x6b02u, 0x4a1au, 0x9c0e1ebfba1500acuL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_DaysOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMonthlyTriggerImpl).put_DaysOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_MonthsOfYear(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyTriggerImpl).put_MonthsOfYear(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_RunOnLastDayOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMonthlyTriggerImpl).put_RunOnLastDayOfMonth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).get_RandomDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMonthlyTriggerImpl).put_RandomDelay(a0) } },
            ))
        }
    }
}

private fun abiINetworkSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetworkSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiINetworkSettings_7(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiINetworkSettings_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Id(pId: CPointer<*>?): Int = checkHresult(abiINetworkSettings_9(ptr, pId))
    fun get_Id(pId: CValuesRef<*>?): Int = memScoped { get_Id(pId?.getPointer(this)) }
    fun put_Id(id: CPointer<*>?): Int = checkHresult(abiINetworkSettings_10(ptr, id))
    fun put_Id(id: CValuesRef<*>?): Int = memScoped { put_Id(id?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7dea84u, 0xc30bu, 0x4245u, 0x80b600e9f646f1b4uL)
    }
}

interface INetworkSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Id(pId: COpaquePointer?): Int
    fun put_Id(id: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7dea84u, 0xc30bu, 0x4245u, 0x80b600e9f646f1b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7dea84u, 0xc30bu, 0x4245u, 0x80b600e9f646f1b4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetworkSettingsImpl).put_Id(a0) } },
            ))
        }
    }
}

private fun abiIPrincipal_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrincipal_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPrincipal(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pId: CPointer<*>?): Int = checkHresult(abiIPrincipal_7(ptr, pId))
    fun get_Id(pId: CValuesRef<*>?): Int = memScoped { get_Id(pId?.getPointer(this)) }
    fun put_Id(Id: CPointer<*>?): Int = checkHresult(abiIPrincipal_8(ptr, Id))
    fun put_Id(Id: CValuesRef<*>?): Int = memScoped { put_Id(Id?.getPointer(this)) }
    fun get_DisplayName(pName: CPointer<*>?): Int = checkHresult(abiIPrincipal_9(ptr, pName))
    fun get_DisplayName(pName: CValuesRef<*>?): Int = memScoped { get_DisplayName(pName?.getPointer(this)) }
    fun put_DisplayName(name: CPointer<*>?): Int = checkHresult(abiIPrincipal_10(ptr, name))
    fun put_DisplayName(name: CValuesRef<*>?): Int = memScoped { put_DisplayName(name?.getPointer(this)) }
    fun get_UserId(pUser: CPointer<*>?): Int = checkHresult(abiIPrincipal_11(ptr, pUser))
    fun get_UserId(pUser: CValuesRef<*>?): Int = memScoped { get_UserId(pUser?.getPointer(this)) }
    fun put_UserId(user: CPointer<*>?): Int = checkHresult(abiIPrincipal_12(ptr, user))
    fun put_UserId(user: CValuesRef<*>?): Int = memScoped { put_UserId(user?.getPointer(this)) }
    fun get_LogonType(pLogon: CPointer<*>?): Int = checkHresult(abiIPrincipal_13(ptr, pLogon))
    fun get_LogonType(pLogon: CValuesRef<*>?): Int = memScoped { get_LogonType(pLogon?.getPointer(this)) }
    fun put_LogonType(logon: Int): Int = checkHresult(abiIPrincipal_14(ptr, logon))
    fun get_GroupId(pGroup: CPointer<*>?): Int = checkHresult(abiIPrincipal_15(ptr, pGroup))
    fun get_GroupId(pGroup: CValuesRef<*>?): Int = memScoped { get_GroupId(pGroup?.getPointer(this)) }
    fun put_GroupId(group: CPointer<*>?): Int = checkHresult(abiIPrincipal_16(ptr, group))
    fun put_GroupId(group: CValuesRef<*>?): Int = memScoped { put_GroupId(group?.getPointer(this)) }
    fun get_RunLevel(pRunLevel: CPointer<*>?): Int = checkHresult(abiIPrincipal_17(ptr, pRunLevel))
    fun get_RunLevel(pRunLevel: CValuesRef<*>?): Int = memScoped { get_RunLevel(pRunLevel?.getPointer(this)) }
    fun put_RunLevel(runLevel: Int): Int = checkHresult(abiIPrincipal_18(ptr, runLevel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd98d51e5u, 0xc9b4u, 0x496au, 0xa9c118980261cf0fuL)
    }
}

interface IPrincipalImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pId: COpaquePointer?): Int
    fun put_Id(Id: COpaquePointer?): Int
    fun get_DisplayName(pName: COpaquePointer?): Int
    fun put_DisplayName(name: COpaquePointer?): Int
    fun get_UserId(pUser: COpaquePointer?): Int
    fun put_UserId(user: COpaquePointer?): Int
    fun get_LogonType(pLogon: COpaquePointer?): Int
    fun put_LogonType(logon: Int): Int
    fun get_GroupId(pGroup: COpaquePointer?): Int
    fun put_GroupId(group: COpaquePointer?): Int
    fun get_RunLevel(pRunLevel: COpaquePointer?): Int
    fun put_RunLevel(runLevel: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd98d51e5u, 0xc9b4u, 0x496au, 0xa9c118980261cf0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd98d51e5u, 0xc9b4u, 0x496au, 0xa9c118980261cf0fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_UserId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).put_UserId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_LogonType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrincipalImpl).put_LogonType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_GroupId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).put_GroupId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipalImpl).get_RunLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrincipalImpl).put_RunLevel(a0) } },
            ))
        }
    }
}

private fun abiIPrincipal2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrincipal2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrincipal2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrincipal2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrincipal2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ProcessTokenSidType(pProcessTokenSidType: CPointer<*>?): Int = checkHresult(abiIPrincipal2_7(ptr, pProcessTokenSidType))
    fun get_ProcessTokenSidType(pProcessTokenSidType: CValuesRef<*>?): Int = memScoped { get_ProcessTokenSidType(pProcessTokenSidType?.getPointer(this)) }
    fun put_ProcessTokenSidType(processTokenSidType: Int): Int = checkHresult(abiIPrincipal2_8(ptr, processTokenSidType))
    fun get_RequiredPrivilegeCount(pCount: CPointer<*>?): Int = checkHresult(abiIPrincipal2_9(ptr, pCount))
    fun get_RequiredPrivilegeCount(pCount: CValuesRef<*>?): Int = memScoped { get_RequiredPrivilegeCount(pCount?.getPointer(this)) }
    fun get_RequiredPrivilege(index: Int, pPrivilege: CPointer<*>?): Int = checkHresult(abiIPrincipal2_10(ptr, index, pPrivilege))
    fun get_RequiredPrivilege(index: Int, pPrivilege: CValuesRef<*>?): Int = memScoped { get_RequiredPrivilege(index, pPrivilege?.getPointer(this)) }
    fun AddRequiredPrivilege(privilege: CPointer<*>?): Int = checkHresult(abiIPrincipal2_11(ptr, privilege))
    fun AddRequiredPrivilege(privilege: CValuesRef<*>?): Int = memScoped { AddRequiredPrivilege(privilege?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x248919aeu, 0xe345u, 0x4a6du, 0x8aebe0d3165c904euL)
    }
}

interface IPrincipal2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_ProcessTokenSidType(pProcessTokenSidType: COpaquePointer?): Int
    fun put_ProcessTokenSidType(processTokenSidType: Int): Int
    fun get_RequiredPrivilegeCount(pCount: COpaquePointer?): Int
    fun get_RequiredPrivilege(index: Int, pPrivilege: COpaquePointer?): Int
    fun AddRequiredPrivilege(privilege: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x248919aeu, 0xe345u, 0x4a6du, 0x8aebe0d3165c904euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x248919aeu, 0xe345u, 0x4a6du, 0x8aebe0d3165c904euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).get_ProcessTokenSidType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrincipal2Impl).put_ProcessTokenSidType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).get_RequiredPrivilegeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).get_RequiredPrivilege(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrincipal2Impl).AddRequiredPrivilege(a0) } },
            ))
        }
    }
}

private fun abiIProvideTaskPage_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IProvideTaskPage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPage(tpType: Int, fPersistChanges: Int, phPage: CPointer<*>?): Int = checkHresult(abiIProvideTaskPage_3(ptr, tpType, fPersistChanges, phPage))
    fun GetPage(tpType: Int, fPersistChanges: Int, phPage: CValuesRef<*>?): Int = memScoped { GetPage(tpType, fPersistChanges, phPage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4086658au, 0xcbbbu, 0x11cfu, 0xb60400c04fd8d565uL)
    }
}

interface IProvideTaskPageImpl {
    fun GetPage(tpType: Int, fPersistChanges: Int, phPage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4086658au, 0xcbbbu, 0x11cfu, 0xb60400c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4086658au, 0xcbbbu, 0x11cfu, 0xb60400c04fd8d565uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IProvideTaskPageImpl).GetPage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRegisteredTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRegisteredTask_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIRegisteredTask_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, a2, address(a3), address(a4)) }

private fun abiIRegisteredTask_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRegisteredTask_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTask_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRegisteredTask_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRegisteredTask_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRegisteredTask_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IRegisteredTask(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_7(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun get_Path(pPath: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_8(ptr, pPath))
    fun get_Path(pPath: CValuesRef<*>?): Int = memScoped { get_Path(pPath?.getPointer(this)) }
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_9(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }
    fun get_Enabled(pEnabled: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_10(ptr, pEnabled))
    fun get_Enabled(pEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pEnabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiIRegisteredTask_11(ptr, enabled))
    fun Run(params: CValue<windows.win32.system.variant.VARIANT>, ppRunningTask: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_12(ptr, params, ppRunningTask))
    fun Run(params: CValue<windows.win32.system.variant.VARIANT>, ppRunningTask: CValuesRef<*>?): Int = memScoped { Run(params, ppRunningTask?.getPointer(this)) }
    fun RunEx(params: CValue<windows.win32.system.variant.VARIANT>, flags: Int, sessionID: Int, user: CPointer<*>?, ppRunningTask: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_13(ptr, params, flags, sessionID, user, ppRunningTask))
    fun RunEx(params: CValue<windows.win32.system.variant.VARIANT>, flags: Int, sessionID: Int, user: CValuesRef<*>?, ppRunningTask: CValuesRef<*>?): Int = memScoped { RunEx(params, flags, sessionID, user?.getPointer(this), ppRunningTask?.getPointer(this)) }
    fun GetInstances(flags: Int, ppRunningTasks: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_14(ptr, flags, ppRunningTasks))
    fun GetInstances(flags: Int, ppRunningTasks: CValuesRef<*>?): Int = memScoped { GetInstances(flags, ppRunningTasks?.getPointer(this)) }
    fun get_LastRunTime(pLastRunTime: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_15(ptr, pLastRunTime))
    fun get_LastRunTime(pLastRunTime: CValuesRef<*>?): Int = memScoped { get_LastRunTime(pLastRunTime?.getPointer(this)) }
    fun get_LastTaskResult(pLastTaskResult: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_16(ptr, pLastTaskResult))
    fun get_LastTaskResult(pLastTaskResult: CValuesRef<*>?): Int = memScoped { get_LastTaskResult(pLastTaskResult?.getPointer(this)) }
    fun get_NumberOfMissedRuns(pNumberOfMissedRuns: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_17(ptr, pNumberOfMissedRuns))
    fun get_NumberOfMissedRuns(pNumberOfMissedRuns: CValuesRef<*>?): Int = memScoped { get_NumberOfMissedRuns(pNumberOfMissedRuns?.getPointer(this)) }
    fun get_NextRunTime(pNextRunTime: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_18(ptr, pNextRunTime))
    fun get_NextRunTime(pNextRunTime: CValuesRef<*>?): Int = memScoped { get_NextRunTime(pNextRunTime?.getPointer(this)) }
    fun get_Definition(ppDefinition: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_19(ptr, ppDefinition))
    fun get_Definition(ppDefinition: CValuesRef<*>?): Int = memScoped { get_Definition(ppDefinition?.getPointer(this)) }
    fun get_Xml(pXml: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_20(ptr, pXml))
    fun get_Xml(pXml: CValuesRef<*>?): Int = memScoped { get_Xml(pXml?.getPointer(this)) }
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_21(ptr, securityInformation, pSddl))
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptor(securityInformation, pSddl?.getPointer(this)) }
    fun SetSecurityDescriptor(sddl: CPointer<*>?, flags: Int): Int = checkHresult(abiIRegisteredTask_22(ptr, sddl, flags))
    fun SetSecurityDescriptor(sddl: CValuesRef<*>?, flags: Int): Int = memScoped { SetSecurityDescriptor(sddl?.getPointer(this), flags) }
    fun Stop(flags: Int): Int = checkHresult(abiIRegisteredTask_23(ptr, flags))
    fun GetRunTimes(pstStart: CPointer<*>?, pstEnd: CPointer<*>?, pCount: CPointer<*>?, pRunTimes: CPointer<*>?): Int = checkHresult(abiIRegisteredTask_24(ptr, pstStart, pstEnd, pCount, pRunTimes))
    fun GetRunTimes(pstStart: CValuesRef<*>?, pstEnd: CValuesRef<*>?, pCount: CValuesRef<*>?, pRunTimes: CValuesRef<*>?): Int = memScoped { GetRunTimes(pstStart?.getPointer(this), pstEnd?.getPointer(this), pCount?.getPointer(this), pRunTimes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c86f320u, 0xdee3u, 0x4dd1u, 0xb972a303f26b061euL)
    }
}

interface IRegisteredTaskImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun get_Path(pPath: COpaquePointer?): Int
    fun get_State(pState: COpaquePointer?): Int
    fun get_Enabled(pEnabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun GetInstances(flags: Int, ppRunningTasks: COpaquePointer?): Int
    fun get_LastRunTime(pLastRunTime: COpaquePointer?): Int
    fun get_LastTaskResult(pLastTaskResult: COpaquePointer?): Int
    fun get_NumberOfMissedRuns(pNumberOfMissedRuns: COpaquePointer?): Int
    fun get_NextRunTime(pNextRunTime: COpaquePointer?): Int
    fun get_Definition(ppDefinition: COpaquePointer?): Int
    fun get_Xml(pXml: COpaquePointer?): Int
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: COpaquePointer?): Int
    fun SetSecurityDescriptor(sddl: COpaquePointer?, flags: Int): Int
    fun Stop(flags: Int): Int
    fun GetRunTimes(pstStart: COpaquePointer?, pstEnd: COpaquePointer?, pCount: COpaquePointer?, pRunTimes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c86f320u, 0xdee3u, 0x4dd1u, 0xb972a303f26b061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c86f320u, 0xdee3u, 0x4dd1u, 0xb972a303f26b061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRegisteredTaskImpl).put_Enabled(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetInstances(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_LastRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_LastTaskResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_NumberOfMissedRuns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_NextRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_Definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRegisteredTaskImpl).SetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRegisteredTaskImpl).Stop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskImpl).GetRunTimes(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRegisteredTaskCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegisteredTaskCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIRegisteredTaskCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRegisteredTaskCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIRegisteredTaskCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppRegisteredTask: CPointer<*>?): Int = checkHresult(abiIRegisteredTaskCollection_8(ptr, index, ppRegisteredTask))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppRegisteredTask: CValuesRef<*>?): Int = memScoped { get_Item(index, ppRegisteredTask?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiIRegisteredTaskCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86627eb4u, 0x42a7u, 0x41e4u, 0xa4d9ac33a72f2d52uL)
    }
}

interface IRegisteredTaskCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86627eb4u, 0x42a7u, 0x41e4u, 0xa4d9ac33a72f2d52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86627eb4u, 0x42a7u, 0x41e4u, 0xa4d9ac33a72f2d52uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegisteredTaskCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIRegistrationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_22(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIRegistrationInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRegistrationInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Description(pDescription: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_7(ptr, pDescription))
    fun get_Description(pDescription: CValuesRef<*>?): Int = memScoped { get_Description(pDescription?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_8(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun get_Author(pAuthor: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_9(ptr, pAuthor))
    fun get_Author(pAuthor: CValuesRef<*>?): Int = memScoped { get_Author(pAuthor?.getPointer(this)) }
    fun put_Author(author: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_10(ptr, author))
    fun put_Author(author: CValuesRef<*>?): Int = memScoped { put_Author(author?.getPointer(this)) }
    fun get_Version(pVersion: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_11(ptr, pVersion))
    fun get_Version(pVersion: CValuesRef<*>?): Int = memScoped { get_Version(pVersion?.getPointer(this)) }
    fun put_Version(version: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_12(ptr, version))
    fun put_Version(version: CValuesRef<*>?): Int = memScoped { put_Version(version?.getPointer(this)) }
    fun get_Date(pDate: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_13(ptr, pDate))
    fun get_Date(pDate: CValuesRef<*>?): Int = memScoped { get_Date(pDate?.getPointer(this)) }
    fun put_Date(date: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_14(ptr, date))
    fun put_Date(date: CValuesRef<*>?): Int = memScoped { put_Date(date?.getPointer(this)) }
    fun get_Documentation(pDocumentation: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_15(ptr, pDocumentation))
    fun get_Documentation(pDocumentation: CValuesRef<*>?): Int = memScoped { get_Documentation(pDocumentation?.getPointer(this)) }
    fun put_Documentation(documentation: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_16(ptr, documentation))
    fun put_Documentation(documentation: CValuesRef<*>?): Int = memScoped { put_Documentation(documentation?.getPointer(this)) }
    fun get_XmlText(pText: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_17(ptr, pText))
    fun get_XmlText(pText: CValuesRef<*>?): Int = memScoped { get_XmlText(pText?.getPointer(this)) }
    fun put_XmlText(text: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_18(ptr, text))
    fun put_XmlText(text: CValuesRef<*>?): Int = memScoped { put_XmlText(text?.getPointer(this)) }
    fun get_URI(pUri: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_19(ptr, pUri))
    fun get_URI(pUri: CValuesRef<*>?): Int = memScoped { get_URI(pUri?.getPointer(this)) }
    fun put_URI(uri: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_20(ptr, uri))
    fun put_URI(uri: CValuesRef<*>?): Int = memScoped { put_URI(uri?.getPointer(this)) }
    fun get_SecurityDescriptor(pSddl: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_21(ptr, pSddl))
    fun get_SecurityDescriptor(pSddl: CValuesRef<*>?): Int = memScoped { get_SecurityDescriptor(pSddl?.getPointer(this)) }
    fun put_SecurityDescriptor(sddl: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIRegistrationInfo_22(ptr, sddl))
    fun get_Source(pSource: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_23(ptr, pSource))
    fun get_Source(pSource: CValuesRef<*>?): Int = memScoped { get_Source(pSource?.getPointer(this)) }
    fun put_Source(source: CPointer<*>?): Int = checkHresult(abiIRegistrationInfo_24(ptr, source))
    fun put_Source(source: CValuesRef<*>?): Int = memScoped { put_Source(source?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x416d8b73u, 0xcb41u, 0x4ea1u, 0x805c9be9a5ac4a74uL)
    }
}

interface IRegistrationInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Description(pDescription: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun get_Author(pAuthor: COpaquePointer?): Int
    fun put_Author(author: COpaquePointer?): Int
    fun get_Version(pVersion: COpaquePointer?): Int
    fun put_Version(version: COpaquePointer?): Int
    fun get_Date(pDate: COpaquePointer?): Int
    fun put_Date(date: COpaquePointer?): Int
    fun get_Documentation(pDocumentation: COpaquePointer?): Int
    fun put_Documentation(documentation: COpaquePointer?): Int
    fun get_XmlText(pText: COpaquePointer?): Int
    fun put_XmlText(text: COpaquePointer?): Int
    fun get_URI(pUri: COpaquePointer?): Int
    fun put_URI(uri: COpaquePointer?): Int
    fun get_SecurityDescriptor(pSddl: COpaquePointer?): Int
    fun get_Source(pSource: COpaquePointer?): Int
    fun put_Source(source: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x416d8b73u, 0xcb41u, 0x4ea1u, 0x805c9be9a5ac4a74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x416d8b73u, 0xcb41u, 0x4ea1u, 0x805c9be9a5ac4a74uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Date(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Date(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Documentation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Documentation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_URI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_URI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_SecurityDescriptor(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).get_Source(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationInfoImpl).put_Source(a0) } },
            ))
        }
    }
}

private fun abiIRegistrationTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRegistrationTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRegistrationTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_Delay(pDelay: CPointer<*>?): Int = checkHresult(abiIRegistrationTrigger_20(ptr, pDelay))
    fun get_Delay(pDelay: CValuesRef<*>?): Int = memScoped { get_Delay(pDelay?.getPointer(this)) }
    fun put_Delay(delay: CPointer<*>?): Int = checkHresult(abiIRegistrationTrigger_21(ptr, delay))
    fun put_Delay(delay: CValuesRef<*>?): Int = memScoped { put_Delay(delay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8fec3au, 0xc218u, 0x4e0cu, 0xb23d629024db91a2uL)
    }
}

interface IRegistrationTriggerImpl : ITriggerImpl {
    fun get_Delay(pDelay: COpaquePointer?): Int
    fun put_Delay(delay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8fec3au, 0xc218u, 0x4e0cu, 0xb23d629024db91a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c8fec3au, 0xc218u, 0x4e0cu, 0xb23d629024db91a2uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRegistrationTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).get_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRegistrationTriggerImpl).put_Delay(a0) } },
            ))
        }
    }
}

private fun abiIRepetitionPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepetitionPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepetitionPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepetitionPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepetitionPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepetitionPattern_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IRepetitionPattern(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Interval(pInterval: CPointer<*>?): Int = checkHresult(abiIRepetitionPattern_7(ptr, pInterval))
    fun get_Interval(pInterval: CValuesRef<*>?): Int = memScoped { get_Interval(pInterval?.getPointer(this)) }
    fun put_Interval(interval: CPointer<*>?): Int = checkHresult(abiIRepetitionPattern_8(ptr, interval))
    fun put_Interval(interval: CValuesRef<*>?): Int = memScoped { put_Interval(interval?.getPointer(this)) }
    fun get_Duration(pDuration: CPointer<*>?): Int = checkHresult(abiIRepetitionPattern_9(ptr, pDuration))
    fun get_Duration(pDuration: CValuesRef<*>?): Int = memScoped { get_Duration(pDuration?.getPointer(this)) }
    fun put_Duration(duration: CPointer<*>?): Int = checkHresult(abiIRepetitionPattern_10(ptr, duration))
    fun put_Duration(duration: CValuesRef<*>?): Int = memScoped { put_Duration(duration?.getPointer(this)) }
    fun get_StopAtDurationEnd(pStop: CPointer<*>?): Int = checkHresult(abiIRepetitionPattern_11(ptr, pStop))
    fun get_StopAtDurationEnd(pStop: CValuesRef<*>?): Int = memScoped { get_StopAtDurationEnd(pStop?.getPointer(this)) }
    fun put_StopAtDurationEnd(stop: Short): Int = checkHresult(abiIRepetitionPattern_12(ptr, stop))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb9acf1u, 0x26beu, 0x400eu, 0x85b5294b9c75dfd6uL)
    }
}

interface IRepetitionPatternImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Interval(pInterval: COpaquePointer?): Int
    fun put_Interval(interval: COpaquePointer?): Int
    fun get_Duration(pDuration: COpaquePointer?): Int
    fun put_Duration(duration: COpaquePointer?): Int
    fun get_StopAtDurationEnd(pStop: COpaquePointer?): Int
    fun put_StopAtDurationEnd(stop: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb9acf1u, 0x26beu, 0x400eu, 0x85b5294b9c75dfd6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fb9acf1u, 0x26beu, 0x400eu, 0x85b5294b9c75dfd6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).get_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).put_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).get_Duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).put_Duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRepetitionPatternImpl).get_StopAtDurationEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRepetitionPatternImpl).put_StopAtDurationEnd(a0) } },
            ))
        }
    }
}

private fun abiIRunningTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTask_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTask_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTask_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTask_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRunningTask_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRunningTask_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRunningTask(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiIRunningTask_7(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun get_InstanceGuid(pGuid: CPointer<*>?): Int = checkHresult(abiIRunningTask_8(ptr, pGuid))
    fun get_InstanceGuid(pGuid: CValuesRef<*>?): Int = memScoped { get_InstanceGuid(pGuid?.getPointer(this)) }
    fun get_Path(pPath: CPointer<*>?): Int = checkHresult(abiIRunningTask_9(ptr, pPath))
    fun get_Path(pPath: CValuesRef<*>?): Int = memScoped { get_Path(pPath?.getPointer(this)) }
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiIRunningTask_10(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }
    fun get_CurrentAction(pName: CPointer<*>?): Int = checkHresult(abiIRunningTask_11(ptr, pName))
    fun get_CurrentAction(pName: CValuesRef<*>?): Int = memScoped { get_CurrentAction(pName?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIRunningTask_12(ptr))
    fun Refresh(): Int = checkHresult(abiIRunningTask_13(ptr))
    fun get_EnginePID(pPID: CPointer<*>?): Int = checkHresult(abiIRunningTask_14(ptr, pPID))
    fun get_EnginePID(pPID: CValuesRef<*>?): Int = memScoped { get_EnginePID(pPID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x653758fbu, 0x7b9au, 0x4f1eu, 0xa471beeb8e9b834euL)
    }
}

interface IRunningTaskImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun get_InstanceGuid(pGuid: COpaquePointer?): Int
    fun get_Path(pPath: COpaquePointer?): Int
    fun get_State(pState: COpaquePointer?): Int
    fun get_CurrentAction(pName: COpaquePointer?): Int
    fun Stop(): Int
    fun Refresh(): Int
    fun get_EnginePID(pPID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x653758fbu, 0x7b9au, 0x4f1eu, 0xa471beeb8e9b834euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x653758fbu, 0x7b9au, 0x4f1eu, 0xa471beeb8e9b834euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_InstanceGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_CurrentAction(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskImpl).get_EnginePID(a0) } },
            ))
        }
    }
}

private fun abiIRunningTaskCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRunningTaskCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIRunningTaskCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRunningTaskCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIRunningTaskCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppRunningTask: CPointer<*>?): Int = checkHresult(abiIRunningTaskCollection_8(ptr, index, ppRunningTask))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppRunningTask: CValuesRef<*>?): Int = memScoped { get_Item(index, ppRunningTask?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiIRunningTaskCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a67614bu, 0x6828u, 0x4fecu, 0xaa546d52e8f1f2dbuL)
    }
}

interface IRunningTaskCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a67614bu, 0x6828u, 0x4fecu, 0xaa546d52e8f1f2dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a67614bu, 0x6828u, 0x4fecu, 0xaa546d52e8f1f2dbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRunningTaskCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIScheduledWorkItem_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIScheduledWorkItem_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledWorkItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIScheduledWorkItem_7(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIScheduledWorkItem_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIScheduledWorkItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_10(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIScheduledWorkItem_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIScheduledWorkItem_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScheduledWorkItem_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScheduledWorkItem_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIScheduledWorkItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_22(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIScheduledWorkItem_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIScheduledWorkItem_24(self: COpaquePointer?, a0: UShort): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledWorkItem_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_26(self: COpaquePointer?, a0: UShort): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledWorkItem_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_28(self: COpaquePointer?, a0: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledWorkItem_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledWorkItem_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIScheduledWorkItem_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IScheduledWorkItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTrigger(piNewTrigger: CPointer<*>?, ppTrigger: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_3(ptr, piNewTrigger, ppTrigger))
    fun CreateTrigger(piNewTrigger: CValuesRef<*>?, ppTrigger: CValuesRef<*>?): Int = memScoped { CreateTrigger(piNewTrigger?.getPointer(this), ppTrigger?.getPointer(this)) }
    fun DeleteTrigger(iTrigger: UShort): Int = checkHresult(abiIScheduledWorkItem_4(ptr, iTrigger))
    fun GetTriggerCount(pwCount: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_5(ptr, pwCount))
    fun GetTriggerCount(pwCount: CValuesRef<*>?): Int = memScoped { GetTriggerCount(pwCount?.getPointer(this)) }
    fun GetTrigger(iTrigger: UShort, ppTrigger: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_6(ptr, iTrigger, ppTrigger))
    fun GetTrigger(iTrigger: UShort, ppTrigger: CValuesRef<*>?): Int = memScoped { GetTrigger(iTrigger, ppTrigger?.getPointer(this)) }
    fun GetTriggerString(iTrigger: UShort, ppwszTrigger: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_7(ptr, iTrigger, ppwszTrigger))
    fun GetTriggerString(iTrigger: UShort, ppwszTrigger: CValuesRef<*>?): Int = memScoped { GetTriggerString(iTrigger, ppwszTrigger?.getPointer(this)) }
    fun GetRunTimes(pstBegin: CPointer<*>?, pstEnd: CPointer<*>?, pCount: CPointer<*>?, rgstTaskTimes: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_8(ptr, pstBegin, pstEnd, pCount, rgstTaskTimes))
    fun GetRunTimes(pstBegin: CValuesRef<*>?, pstEnd: CValuesRef<*>?, pCount: CValuesRef<*>?, rgstTaskTimes: CValuesRef<*>?): Int = memScoped { GetRunTimes(pstBegin?.getPointer(this), pstEnd?.getPointer(this), pCount?.getPointer(this), rgstTaskTimes?.getPointer(this)) }
    fun GetNextRunTime(pstNextRun: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_9(ptr, pstNextRun))
    fun GetNextRunTime(pstNextRun: CValuesRef<*>?): Int = memScoped { GetNextRunTime(pstNextRun?.getPointer(this)) }
    fun SetIdleWait(wIdleMinutes: UShort, wDeadlineMinutes: UShort): Int = checkHresult(abiIScheduledWorkItem_10(ptr, wIdleMinutes, wDeadlineMinutes))
    fun GetIdleWait(pwIdleMinutes: CPointer<*>?, pwDeadlineMinutes: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_11(ptr, pwIdleMinutes, pwDeadlineMinutes))
    fun GetIdleWait(pwIdleMinutes: CValuesRef<*>?, pwDeadlineMinutes: CValuesRef<*>?): Int = memScoped { GetIdleWait(pwIdleMinutes?.getPointer(this), pwDeadlineMinutes?.getPointer(this)) }
    fun Run(): Int = checkHresult(abiIScheduledWorkItem_12(ptr))
    fun Terminate(): Int = checkHresult(abiIScheduledWorkItem_13(ptr))
    fun EditWorkItem(hParent: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIScheduledWorkItem_14(ptr, hParent, dwReserved))
    fun EditWorkItem(hParent: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { EditWorkItem(hParent?.getPointer(this), dwReserved) }
    fun GetMostRecentRunTime(pstLastRun: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_15(ptr, pstLastRun))
    fun GetMostRecentRunTime(pstLastRun: CValuesRef<*>?): Int = memScoped { GetMostRecentRunTime(pstLastRun?.getPointer(this)) }
    fun GetStatus(phrStatus: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_16(ptr, phrStatus))
    fun GetStatus(phrStatus: CValuesRef<*>?): Int = memScoped { GetStatus(phrStatus?.getPointer(this)) }
    fun GetExitCode(pdwExitCode: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_17(ptr, pdwExitCode))
    fun GetExitCode(pdwExitCode: CValuesRef<*>?): Int = memScoped { GetExitCode(pdwExitCode?.getPointer(this)) }
    fun SetComment(pwszComment: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_18(ptr, pwszComment))
    fun SetComment(pwszComment: CValuesRef<*>?): Int = memScoped { SetComment(pwszComment?.getPointer(this)) }
    fun GetComment(ppwszComment: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_19(ptr, ppwszComment))
    fun GetComment(ppwszComment: CValuesRef<*>?): Int = memScoped { GetComment(ppwszComment?.getPointer(this)) }
    fun SetCreator(pwszCreator: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_20(ptr, pwszCreator))
    fun SetCreator(pwszCreator: CValuesRef<*>?): Int = memScoped { SetCreator(pwszCreator?.getPointer(this)) }
    fun GetCreator(ppwszCreator: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_21(ptr, ppwszCreator))
    fun GetCreator(ppwszCreator: CValuesRef<*>?): Int = memScoped { GetCreator(ppwszCreator?.getPointer(this)) }
    fun SetWorkItemData(cbData: UShort, rgbData: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_22(ptr, cbData, rgbData))
    fun SetWorkItemData(cbData: UShort, rgbData: CValuesRef<*>?): Int = memScoped { SetWorkItemData(cbData, rgbData?.getPointer(this)) }
    fun GetWorkItemData(pcbData: CPointer<*>?, prgbData: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_23(ptr, pcbData, prgbData))
    fun GetWorkItemData(pcbData: CValuesRef<*>?, prgbData: CValuesRef<*>?): Int = memScoped { GetWorkItemData(pcbData?.getPointer(this), prgbData?.getPointer(this)) }
    fun SetErrorRetryCount(wRetryCount: UShort): Int = checkHresult(abiIScheduledWorkItem_24(ptr, wRetryCount))
    fun GetErrorRetryCount(pwRetryCount: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_25(ptr, pwRetryCount))
    fun GetErrorRetryCount(pwRetryCount: CValuesRef<*>?): Int = memScoped { GetErrorRetryCount(pwRetryCount?.getPointer(this)) }
    fun SetErrorRetryInterval(wRetryInterval: UShort): Int = checkHresult(abiIScheduledWorkItem_26(ptr, wRetryInterval))
    fun GetErrorRetryInterval(pwRetryInterval: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_27(ptr, pwRetryInterval))
    fun GetErrorRetryInterval(pwRetryInterval: CValuesRef<*>?): Int = memScoped { GetErrorRetryInterval(pwRetryInterval?.getPointer(this)) }
    fun SetFlags(dwFlags: UInt): Int = checkHresult(abiIScheduledWorkItem_28(ptr, dwFlags))
    fun GetFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_29(ptr, pdwFlags))
    fun GetFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pdwFlags?.getPointer(this)) }
    fun SetAccountInformation(pwszAccountName: CPointer<*>?, pwszPassword: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_30(ptr, pwszAccountName, pwszPassword))
    fun SetAccountInformation(pwszAccountName: CValuesRef<*>?, pwszPassword: CValuesRef<*>?): Int = memScoped { SetAccountInformation(pwszAccountName?.getPointer(this), pwszPassword?.getPointer(this)) }
    fun GetAccountInformation(ppwszAccountName: CPointer<*>?): Int = checkHresult(abiIScheduledWorkItem_31(ptr, ppwszAccountName))
    fun GetAccountInformation(ppwszAccountName: CValuesRef<*>?): Int = memScoped { GetAccountInformation(ppwszAccountName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b952f0u, 0xa4b1u, 0x11d0u, 0x997d00aa006887ecuL)
    }
}

interface IScheduledWorkItemImpl {
    fun CreateTrigger(piNewTrigger: COpaquePointer?, ppTrigger: COpaquePointer?): Int
    fun DeleteTrigger(iTrigger: UShort): Int
    fun GetTriggerCount(pwCount: COpaquePointer?): Int
    fun GetTrigger(iTrigger: UShort, ppTrigger: COpaquePointer?): Int
    fun GetTriggerString(iTrigger: UShort, ppwszTrigger: COpaquePointer?): Int
    fun GetRunTimes(pstBegin: COpaquePointer?, pstEnd: COpaquePointer?, pCount: COpaquePointer?, rgstTaskTimes: COpaquePointer?): Int
    fun GetNextRunTime(pstNextRun: COpaquePointer?): Int
    fun SetIdleWait(wIdleMinutes: UShort, wDeadlineMinutes: UShort): Int
    fun GetIdleWait(pwIdleMinutes: COpaquePointer?, pwDeadlineMinutes: COpaquePointer?): Int
    fun Run(): Int
    fun Terminate(): Int
    fun EditWorkItem(hParent: COpaquePointer?, dwReserved: UInt): Int
    fun GetMostRecentRunTime(pstLastRun: COpaquePointer?): Int
    fun GetStatus(phrStatus: COpaquePointer?): Int
    fun GetExitCode(pdwExitCode: COpaquePointer?): Int
    fun SetComment(pwszComment: COpaquePointer?): Int
    fun GetComment(ppwszComment: COpaquePointer?): Int
    fun SetCreator(pwszCreator: COpaquePointer?): Int
    fun GetCreator(ppwszCreator: COpaquePointer?): Int
    fun SetWorkItemData(cbData: UShort, rgbData: COpaquePointer?): Int
    fun GetWorkItemData(pcbData: COpaquePointer?, prgbData: COpaquePointer?): Int
    fun SetErrorRetryCount(wRetryCount: UShort): Int
    fun GetErrorRetryCount(pwRetryCount: COpaquePointer?): Int
    fun SetErrorRetryInterval(wRetryInterval: UShort): Int
    fun GetErrorRetryInterval(pwRetryInterval: COpaquePointer?): Int
    fun SetFlags(dwFlags: UInt): Int
    fun GetFlags(pdwFlags: COpaquePointer?): Int
    fun SetAccountInformation(pwszAccountName: COpaquePointer?, pwszPassword: COpaquePointer?): Int
    fun GetAccountInformation(ppwszAccountName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b952f0u, 0xa4b1u, 0x11d0u, 0x997d00aa006887ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6b952f0u, 0xa4b1u, 0x11d0u, 0x997d00aa006887ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).CreateTrigger(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IScheduledWorkItemImpl).DeleteTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetTriggerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetTrigger(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetTriggerString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetRunTimes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetNextRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IScheduledWorkItemImpl).SetIdleWait(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetIdleWait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).Run() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).Terminate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IScheduledWorkItemImpl).EditWorkItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetMostRecentRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetExitCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).SetComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).SetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).SetWorkItemData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetWorkItemData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IScheduledWorkItemImpl).SetErrorRetryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetErrorRetryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IScheduledWorkItemImpl).SetErrorRetryInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetErrorRetryInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IScheduledWorkItemImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).SetAccountInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduledWorkItemImpl).GetAccountInformation(a0) } },
            ))
        }
    }
}

private fun abiISessionStateChangeTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISessionStateChangeTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISessionStateChangeTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISessionStateChangeTrigger_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISessionStateChangeTrigger_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISessionStateChangeTrigger_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISessionStateChangeTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_Delay(pDelay: CPointer<*>?): Int = checkHresult(abiISessionStateChangeTrigger_20(ptr, pDelay))
    fun get_Delay(pDelay: CValuesRef<*>?): Int = memScoped { get_Delay(pDelay?.getPointer(this)) }
    fun put_Delay(delay: CPointer<*>?): Int = checkHresult(abiISessionStateChangeTrigger_21(ptr, delay))
    fun put_Delay(delay: CValuesRef<*>?): Int = memScoped { put_Delay(delay?.getPointer(this)) }
    fun get_UserId(pUser: CPointer<*>?): Int = checkHresult(abiISessionStateChangeTrigger_22(ptr, pUser))
    fun get_UserId(pUser: CValuesRef<*>?): Int = memScoped { get_UserId(pUser?.getPointer(this)) }
    fun put_UserId(user: CPointer<*>?): Int = checkHresult(abiISessionStateChangeTrigger_23(ptr, user))
    fun put_UserId(user: CValuesRef<*>?): Int = memScoped { put_UserId(user?.getPointer(this)) }
    fun get_StateChange(pType: CPointer<*>?): Int = checkHresult(abiISessionStateChangeTrigger_24(ptr, pType))
    fun get_StateChange(pType: CValuesRef<*>?): Int = memScoped { get_StateChange(pType?.getPointer(this)) }
    fun put_StateChange(type: Int): Int = checkHresult(abiISessionStateChangeTrigger_25(ptr, type))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x754da71bu, 0x4385u, 0x4475u, 0x9dd9598294fa3641uL)
    }
}

interface ISessionStateChangeTriggerImpl : ITriggerImpl {
    fun get_Delay(pDelay: COpaquePointer?): Int
    fun put_Delay(delay: COpaquePointer?): Int
    fun get_UserId(pUser: COpaquePointer?): Int
    fun put_UserId(user: COpaquePointer?): Int
    fun get_StateChange(pType: COpaquePointer?): Int
    fun put_StateChange(type: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x754da71bu, 0x4385u, 0x4475u, 0x9dd9598294fa3641uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x754da71bu, 0x4385u, 0x4475u, 0x9dd9598294fa3641uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_Delay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_UserId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_UserId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISessionStateChangeTriggerImpl).get_StateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISessionStateChangeTriggerImpl).put_StateChange(a0) } },
            ))
        }
    }
}

private fun abiIShowMessageAction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShowMessageAction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShowMessageAction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShowMessageAction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IShowMessageAction(ptr: COpaquePointer) : IAction(ptr) {
    fun get_Title(pTitle: CPointer<*>?): Int = checkHresult(abiIShowMessageAction_10(ptr, pTitle))
    fun get_Title(pTitle: CValuesRef<*>?): Int = memScoped { get_Title(pTitle?.getPointer(this)) }
    fun put_Title(title: CPointer<*>?): Int = checkHresult(abiIShowMessageAction_11(ptr, title))
    fun put_Title(title: CValuesRef<*>?): Int = memScoped { put_Title(title?.getPointer(this)) }
    fun get_MessageBody(pMessageBody: CPointer<*>?): Int = checkHresult(abiIShowMessageAction_12(ptr, pMessageBody))
    fun get_MessageBody(pMessageBody: CValuesRef<*>?): Int = memScoped { get_MessageBody(pMessageBody?.getPointer(this)) }
    fun put_MessageBody(messageBody: CPointer<*>?): Int = checkHresult(abiIShowMessageAction_13(ptr, messageBody))
    fun put_MessageBody(messageBody: CValuesRef<*>?): Int = memScoped { put_MessageBody(messageBody?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x505e9e68u, 0xaf89u, 0x46b8u, 0xa30f56162a83d537uL)
    }
}

interface IShowMessageActionImpl : IActionImpl {
    fun get_Title(pTitle: COpaquePointer?): Int
    fun put_Title(title: COpaquePointer?): Int
    fun get_MessageBody(pMessageBody: COpaquePointer?): Int
    fun put_MessageBody(messageBody: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x505e9e68u, 0xaf89u, 0x46b8u, 0xa30f56162a83d537uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x505e9e68u, 0xaf89u, 0x46b8u, 0xa30f56162a83d537uL), guidOf(0xbae54997u, 0x48b1u, 0x4cbeu, 0x9965d6be263ebea4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).put_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).get_MessageBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IShowMessageActionImpl).put_MessageBody(a0) } },
            ))
        }
    }
}

private fun abiITask_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_38(self: COpaquePointer?, a0: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITask_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_40(self: COpaquePointer?, a0: UInt): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITask_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITask_42(self: COpaquePointer?, a0: UInt): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITask_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITask(ptr: COpaquePointer) : IScheduledWorkItem(ptr) {
    fun SetApplicationName(pwszApplicationName: CPointer<*>?): Int = checkHresult(abiITask_32(ptr, pwszApplicationName))
    fun SetApplicationName(pwszApplicationName: CValuesRef<*>?): Int = memScoped { SetApplicationName(pwszApplicationName?.getPointer(this)) }
    fun GetApplicationName(ppwszApplicationName: CPointer<*>?): Int = checkHresult(abiITask_33(ptr, ppwszApplicationName))
    fun GetApplicationName(ppwszApplicationName: CValuesRef<*>?): Int = memScoped { GetApplicationName(ppwszApplicationName?.getPointer(this)) }
    fun SetParameters(pwszParameters: CPointer<*>?): Int = checkHresult(abiITask_34(ptr, pwszParameters))
    fun SetParameters(pwszParameters: CValuesRef<*>?): Int = memScoped { SetParameters(pwszParameters?.getPointer(this)) }
    fun GetParameters(ppwszParameters: CPointer<*>?): Int = checkHresult(abiITask_35(ptr, ppwszParameters))
    fun GetParameters(ppwszParameters: CValuesRef<*>?): Int = memScoped { GetParameters(ppwszParameters?.getPointer(this)) }
    fun SetWorkingDirectory(pwszWorkingDirectory: CPointer<*>?): Int = checkHresult(abiITask_36(ptr, pwszWorkingDirectory))
    fun SetWorkingDirectory(pwszWorkingDirectory: CValuesRef<*>?): Int = memScoped { SetWorkingDirectory(pwszWorkingDirectory?.getPointer(this)) }
    fun GetWorkingDirectory(ppwszWorkingDirectory: CPointer<*>?): Int = checkHresult(abiITask_37(ptr, ppwszWorkingDirectory))
    fun GetWorkingDirectory(ppwszWorkingDirectory: CValuesRef<*>?): Int = memScoped { GetWorkingDirectory(ppwszWorkingDirectory?.getPointer(this)) }
    fun SetPriority(dwPriority: UInt): Int = checkHresult(abiITask_38(ptr, dwPriority))
    fun GetPriority(pdwPriority: CPointer<*>?): Int = checkHresult(abiITask_39(ptr, pdwPriority))
    fun GetPriority(pdwPriority: CValuesRef<*>?): Int = memScoped { GetPriority(pdwPriority?.getPointer(this)) }
    fun SetTaskFlags(dwFlags: UInt): Int = checkHresult(abiITask_40(ptr, dwFlags))
    fun GetTaskFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiITask_41(ptr, pdwFlags))
    fun GetTaskFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetTaskFlags(pdwFlags?.getPointer(this)) }
    fun SetMaxRunTime(dwMaxRunTimeMS: UInt): Int = checkHresult(abiITask_42(ptr, dwMaxRunTimeMS))
    fun GetMaxRunTime(pdwMaxRunTimeMS: CPointer<*>?): Int = checkHresult(abiITask_43(ptr, pdwMaxRunTimeMS))
    fun GetMaxRunTime(pdwMaxRunTimeMS: CValuesRef<*>?): Int = memScoped { GetMaxRunTime(pdwMaxRunTimeMS?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd524u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)
    }
}

interface ITaskImpl : IScheduledWorkItemImpl {
    fun SetApplicationName(pwszApplicationName: COpaquePointer?): Int
    fun GetApplicationName(ppwszApplicationName: COpaquePointer?): Int
    fun SetParameters(pwszParameters: COpaquePointer?): Int
    fun GetParameters(ppwszParameters: COpaquePointer?): Int
    fun SetWorkingDirectory(pwszWorkingDirectory: COpaquePointer?): Int
    fun GetWorkingDirectory(ppwszWorkingDirectory: COpaquePointer?): Int
    fun SetPriority(dwPriority: UInt): Int
    fun GetPriority(pdwPriority: COpaquePointer?): Int
    fun SetTaskFlags(dwFlags: UInt): Int
    fun GetTaskFlags(pdwFlags: COpaquePointer?): Int
    fun SetMaxRunTime(dwMaxRunTimeMS: UInt): Int
    fun GetMaxRunTime(pdwMaxRunTimeMS: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd524u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x148bd524u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL), guidOf(0xa6b952f0u, 0xa4b1u, 0x11d0u, 0x997d00aa006887ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).CreateTrigger(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ITaskImpl).DeleteTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetTriggerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetTrigger(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetTriggerString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetRunTimes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetNextRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as ITaskImpl).SetIdleWait(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetIdleWait(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITaskImpl).Run() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITaskImpl).Terminate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITaskImpl).EditWorkItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetMostRecentRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetExitCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetWorkItemData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetWorkItemData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ITaskImpl).SetErrorRetryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetErrorRetryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ITaskImpl).SetErrorRetryInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetErrorRetryInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITaskImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetAccountInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetAccountInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).SetWorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetWorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITaskImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITaskImpl).SetTaskFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetTaskFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITaskImpl).SetMaxRunTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskImpl).GetMaxRunTime(a0) } },
            ))
        }
    }
}

private fun abiITaskDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskDefinition_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskDefinition(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RegistrationInfo(ppRegistrationInfo: CPointer<*>?): Int = checkHresult(abiITaskDefinition_7(ptr, ppRegistrationInfo))
    fun get_RegistrationInfo(ppRegistrationInfo: CValuesRef<*>?): Int = memScoped { get_RegistrationInfo(ppRegistrationInfo?.getPointer(this)) }
    fun put_RegistrationInfo(pRegistrationInfo: CPointer<*>?): Int = checkHresult(abiITaskDefinition_8(ptr, pRegistrationInfo))
    fun put_RegistrationInfo(pRegistrationInfo: CValuesRef<*>?): Int = memScoped { put_RegistrationInfo(pRegistrationInfo?.getPointer(this)) }
    fun get_Triggers(ppTriggers: CPointer<*>?): Int = checkHresult(abiITaskDefinition_9(ptr, ppTriggers))
    fun get_Triggers(ppTriggers: CValuesRef<*>?): Int = memScoped { get_Triggers(ppTriggers?.getPointer(this)) }
    fun put_Triggers(pTriggers: CPointer<*>?): Int = checkHresult(abiITaskDefinition_10(ptr, pTriggers))
    fun put_Triggers(pTriggers: CValuesRef<*>?): Int = memScoped { put_Triggers(pTriggers?.getPointer(this)) }
    fun get_Settings(ppSettings: CPointer<*>?): Int = checkHresult(abiITaskDefinition_11(ptr, ppSettings))
    fun get_Settings(ppSettings: CValuesRef<*>?): Int = memScoped { get_Settings(ppSettings?.getPointer(this)) }
    fun put_Settings(pSettings: CPointer<*>?): Int = checkHresult(abiITaskDefinition_12(ptr, pSettings))
    fun put_Settings(pSettings: CValuesRef<*>?): Int = memScoped { put_Settings(pSettings?.getPointer(this)) }
    fun get_Data(pData: CPointer<*>?): Int = checkHresult(abiITaskDefinition_13(ptr, pData))
    fun get_Data(pData: CValuesRef<*>?): Int = memScoped { get_Data(pData?.getPointer(this)) }
    fun put_Data(data: CPointer<*>?): Int = checkHresult(abiITaskDefinition_14(ptr, data))
    fun put_Data(data: CValuesRef<*>?): Int = memScoped { put_Data(data?.getPointer(this)) }
    fun get_Principal(ppPrincipal: CPointer<*>?): Int = checkHresult(abiITaskDefinition_15(ptr, ppPrincipal))
    fun get_Principal(ppPrincipal: CValuesRef<*>?): Int = memScoped { get_Principal(ppPrincipal?.getPointer(this)) }
    fun put_Principal(pPrincipal: CPointer<*>?): Int = checkHresult(abiITaskDefinition_16(ptr, pPrincipal))
    fun put_Principal(pPrincipal: CValuesRef<*>?): Int = memScoped { put_Principal(pPrincipal?.getPointer(this)) }
    fun get_Actions(ppActions: CPointer<*>?): Int = checkHresult(abiITaskDefinition_17(ptr, ppActions))
    fun get_Actions(ppActions: CValuesRef<*>?): Int = memScoped { get_Actions(ppActions?.getPointer(this)) }
    fun put_Actions(pActions: CPointer<*>?): Int = checkHresult(abiITaskDefinition_18(ptr, pActions))
    fun put_Actions(pActions: CValuesRef<*>?): Int = memScoped { put_Actions(pActions?.getPointer(this)) }
    fun get_XmlText(pXml: CPointer<*>?): Int = checkHresult(abiITaskDefinition_19(ptr, pXml))
    fun get_XmlText(pXml: CValuesRef<*>?): Int = memScoped { get_XmlText(pXml?.getPointer(this)) }
    fun put_XmlText(xml: CPointer<*>?): Int = checkHresult(abiITaskDefinition_20(ptr, xml))
    fun put_XmlText(xml: CValuesRef<*>?): Int = memScoped { put_XmlText(xml?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5bc8fc5u, 0x536du, 0x4f77u, 0xb852fbc1356fdeb6uL)
    }
}

interface ITaskDefinitionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RegistrationInfo(ppRegistrationInfo: COpaquePointer?): Int
    fun put_RegistrationInfo(pRegistrationInfo: COpaquePointer?): Int
    fun get_Triggers(ppTriggers: COpaquePointer?): Int
    fun put_Triggers(pTriggers: COpaquePointer?): Int
    fun get_Settings(ppSettings: COpaquePointer?): Int
    fun put_Settings(pSettings: COpaquePointer?): Int
    fun get_Data(pData: COpaquePointer?): Int
    fun put_Data(data: COpaquePointer?): Int
    fun get_Principal(ppPrincipal: COpaquePointer?): Int
    fun put_Principal(pPrincipal: COpaquePointer?): Int
    fun get_Actions(ppActions: COpaquePointer?): Int
    fun put_Actions(pActions: COpaquePointer?): Int
    fun get_XmlText(pXml: COpaquePointer?): Int
    fun put_XmlText(xml: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5bc8fc5u, 0x536du, 0x4f77u, 0xb852fbc1356fdeb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5bc8fc5u, 0x536du, 0x4f77u, 0xb852fbc1356fdeb6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_RegistrationInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_RegistrationInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_Triggers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_Triggers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_Principal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_Principal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_Actions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_Actions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).get_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskDefinitionImpl).put_XmlText(a0) } },
            ))
        }
    }
}

private fun abiITaskFolder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskFolder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskFolder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskFolder_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITaskFolder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiITaskFolder_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITaskFolder_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskFolder_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITaskFolder_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITaskFolder_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CValue<windows.win32.system.variant.VARIANT>, a4: CValue<windows.win32.system.variant.VARIANT>, a5: Int, a6: CValue<windows.win32.system.variant.VARIANT>, a7: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a5, byValue(a6.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a7)) }

private fun abiITaskFolder_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CValue<windows.win32.system.variant.VARIANT>, a4: CValue<windows.win32.system.variant.VARIANT>, a5: Int, a6: CValue<windows.win32.system.variant.VARIANT>, a7: CPointer<*>?): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a5, byValue(a6.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a7)) }

private fun abiITaskFolder_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITaskFolder_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ITaskFolder(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiITaskFolder_7(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun get_Path(pPath: CPointer<*>?): Int = checkHresult(abiITaskFolder_8(ptr, pPath))
    fun get_Path(pPath: CValuesRef<*>?): Int = memScoped { get_Path(pPath?.getPointer(this)) }
    fun GetFolder(path: CPointer<*>?, ppFolder: CPointer<*>?): Int = checkHresult(abiITaskFolder_9(ptr, path, ppFolder))
    fun GetFolder(path: CValuesRef<*>?, ppFolder: CValuesRef<*>?): Int = memScoped { GetFolder(path?.getPointer(this), ppFolder?.getPointer(this)) }
    fun GetFolders(flags: Int, ppFolders: CPointer<*>?): Int = checkHresult(abiITaskFolder_10(ptr, flags, ppFolders))
    fun GetFolders(flags: Int, ppFolders: CValuesRef<*>?): Int = memScoped { GetFolders(flags, ppFolders?.getPointer(this)) }
    fun CreateFolder(subFolderName: CPointer<*>?, sddl: CValue<windows.win32.system.variant.VARIANT>, ppFolder: CPointer<*>?): Int = checkHresult(abiITaskFolder_11(ptr, subFolderName, sddl, ppFolder))
    fun CreateFolder(subFolderName: CValuesRef<*>?, sddl: CValue<windows.win32.system.variant.VARIANT>, ppFolder: CValuesRef<*>?): Int = memScoped { CreateFolder(subFolderName?.getPointer(this), sddl, ppFolder?.getPointer(this)) }
    fun DeleteFolder(subFolderName: CPointer<*>?, flags: Int): Int = checkHresult(abiITaskFolder_12(ptr, subFolderName, flags))
    fun DeleteFolder(subFolderName: CValuesRef<*>?, flags: Int): Int = memScoped { DeleteFolder(subFolderName?.getPointer(this), flags) }
    fun GetTask(path: CPointer<*>?, ppTask: CPointer<*>?): Int = checkHresult(abiITaskFolder_13(ptr, path, ppTask))
    fun GetTask(path: CValuesRef<*>?, ppTask: CValuesRef<*>?): Int = memScoped { GetTask(path?.getPointer(this), ppTask?.getPointer(this)) }
    fun GetTasks(flags: Int, ppTasks: CPointer<*>?): Int = checkHresult(abiITaskFolder_14(ptr, flags, ppTasks))
    fun GetTasks(flags: Int, ppTasks: CValuesRef<*>?): Int = memScoped { GetTasks(flags, ppTasks?.getPointer(this)) }
    fun DeleteTask(name: CPointer<*>?, flags: Int): Int = checkHresult(abiITaskFolder_15(ptr, name, flags))
    fun DeleteTask(name: CValuesRef<*>?, flags: Int): Int = memScoped { DeleteTask(name?.getPointer(this), flags) }
    fun RegisterTask(path: CPointer<*>?, xmlText: CPointer<*>?, flags: Int, userId: CValue<windows.win32.system.variant.VARIANT>, password: CValue<windows.win32.system.variant.VARIANT>, logonType: Int, sddl: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiITaskFolder_16(ptr, path, xmlText, flags, userId, password, logonType, sddl, ppTask))
    fun RegisterTask(path: CValuesRef<*>?, xmlText: CValuesRef<*>?, flags: Int, userId: CValue<windows.win32.system.variant.VARIANT>, password: CValue<windows.win32.system.variant.VARIANT>, logonType: Int, sddl: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { RegisterTask(path?.getPointer(this), xmlText?.getPointer(this), flags, userId, password, logonType, sddl, ppTask?.getPointer(this)) }
    fun RegisterTaskDefinition(path: CPointer<*>?, pDefinition: CPointer<*>?, flags: Int, userId: CValue<windows.win32.system.variant.VARIANT>, password: CValue<windows.win32.system.variant.VARIANT>, logonType: Int, sddl: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiITaskFolder_17(ptr, path, pDefinition, flags, userId, password, logonType, sddl, ppTask))
    fun RegisterTaskDefinition(path: CValuesRef<*>?, pDefinition: CValuesRef<*>?, flags: Int, userId: CValue<windows.win32.system.variant.VARIANT>, password: CValue<windows.win32.system.variant.VARIANT>, logonType: Int, sddl: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { RegisterTaskDefinition(path?.getPointer(this), pDefinition?.getPointer(this), flags, userId, password, logonType, sddl, ppTask?.getPointer(this)) }
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: CPointer<*>?): Int = checkHresult(abiITaskFolder_18(ptr, securityInformation, pSddl))
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptor(securityInformation, pSddl?.getPointer(this)) }
    fun SetSecurityDescriptor(sddl: CPointer<*>?, flags: Int): Int = checkHresult(abiITaskFolder_19(ptr, sddl, flags))
    fun SetSecurityDescriptor(sddl: CValuesRef<*>?, flags: Int): Int = memScoped { SetSecurityDescriptor(sddl?.getPointer(this), flags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cfac062u, 0xa080u, 0x4c15u, 0x9a88aa7c2af80dfcuL)
    }
}

interface ITaskFolderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun get_Path(pPath: COpaquePointer?): Int
    fun GetFolder(path: COpaquePointer?, ppFolder: COpaquePointer?): Int
    fun GetFolders(flags: Int, ppFolders: COpaquePointer?): Int
    fun DeleteFolder(subFolderName: COpaquePointer?, flags: Int): Int
    fun GetTask(path: COpaquePointer?, ppTask: COpaquePointer?): Int
    fun GetTasks(flags: Int, ppTasks: COpaquePointer?): Int
    fun DeleteTask(name: COpaquePointer?, flags: Int): Int
    fun GetSecurityDescriptor(securityInformation: Int, pSddl: COpaquePointer?): Int
    fun SetSecurityDescriptor(sddl: COpaquePointer?, flags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cfac062u, 0xa080u, 0x4c15u, 0x9a88aa7c2af80dfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cfac062u, 0xa080u, 0x4c15u, 0x9a88aa7c2af80dfcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetFolders(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITaskFolderImpl).DeleteFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetTask(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetTasks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITaskFolderImpl).DeleteTask(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITaskFolderImpl).GetSecurityDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITaskFolderImpl).SetSecurityDescriptor(a0, a1) } },
            ))
        }
    }
}

private fun abiITaskFolderCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskFolderCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiITaskFolderCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskFolderCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiITaskFolderCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppFolder: CPointer<*>?): Int = checkHresult(abiITaskFolderCollection_8(ptr, index, ppFolder))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppFolder: CValuesRef<*>?): Int = memScoped { get_Item(index, ppFolder?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiITaskFolderCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79184a66u, 0x8664u, 0x423fu, 0x97f1637356a5d812uL)
    }
}

interface ITaskFolderCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79184a66u, 0x8664u, 0x423fu, 0x97f1637356a5d812uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79184a66u, 0x8664u, 0x423fu, 0x97f1637356a5d812uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskFolderCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiITaskHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskHandler_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskHandler_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITaskHandler_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITaskHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(pHandlerServices: CPointer<*>?, data: CPointer<*>?): Int = checkHresult(abiITaskHandler_3(ptr, pHandlerServices, data))
    fun Start(pHandlerServices: CValuesRef<*>?, data: CValuesRef<*>?): Int = memScoped { Start(pHandlerServices?.getPointer(this), data?.getPointer(this)) }
    fun Stop(pRetCode: CPointer<*>?): Int = checkHresult(abiITaskHandler_4(ptr, pRetCode))
    fun Stop(pRetCode: CValuesRef<*>?): Int = memScoped { Stop(pRetCode?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiITaskHandler_5(ptr))
    fun Resume(): Int = checkHresult(abiITaskHandler_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x839d7762u, 0x5121u, 0x4009u, 0x92344f0d19394f04uL)
    }
}

interface ITaskHandlerImpl {
    fun Start(pHandlerServices: COpaquePointer?, data: COpaquePointer?): Int
    fun Stop(pRetCode: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x839d7762u, 0x5121u, 0x4009u, 0x92344f0d19394f04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x839d7762u, 0x5121u, 0x4009u, 0x92344f0d19394f04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskHandlerImpl).Start(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskHandlerImpl).Stop(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITaskHandlerImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITaskHandlerImpl).Resume() } },
            ))
        }
    }
}

private fun abiITaskHandlerStatus_3(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITaskHandlerStatus_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITaskHandlerStatus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UpdateStatus(percentComplete: Short, statusMessage: CPointer<*>?): Int = checkHresult(abiITaskHandlerStatus_3(ptr, percentComplete, statusMessage))
    fun UpdateStatus(percentComplete: Short, statusMessage: CValuesRef<*>?): Int = memScoped { UpdateStatus(percentComplete, statusMessage?.getPointer(this)) }
    fun TaskCompleted(taskErrCode: Int): Int = checkHresult(abiITaskHandlerStatus_4(ptr, taskErrCode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaec7a8fu, 0x27a0u, 0x4ddcu, 0x867514726a01a38auL)
    }
}

interface ITaskHandlerStatusImpl {
    fun UpdateStatus(percentComplete: Short, statusMessage: COpaquePointer?): Int
    fun TaskCompleted(taskErrCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaec7a8fu, 0x27a0u, 0x4ddcu, 0x867514726a01a38auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeaec7a8fu, 0x27a0u, 0x4ddcu, 0x867514726a01a38auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as ITaskHandlerStatusImpl).UpdateStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskHandlerStatusImpl).TaskCompleted(a0) } },
            ))
        }
    }
}

private fun abiITaskNamedValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskNamedValueCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITaskNamedValueCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskNamedValueCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITaskNamedValueCollection_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITaskNamedValueCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITaskNamedValueCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiITaskNamedValueCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: Int, ppPair: CPointer<*>?): Int = checkHresult(abiITaskNamedValueCollection_8(ptr, index, ppPair))
    fun get_Item(index: Int, ppPair: CValuesRef<*>?): Int = memScoped { get_Item(index, ppPair?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiITaskNamedValueCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun Create(name: CPointer<*>?, value0: CPointer<*>?, ppPair: CPointer<*>?): Int = checkHresult(abiITaskNamedValueCollection_10(ptr, name, value0, ppPair))
    fun Create(name: CValuesRef<*>?, value0: CValuesRef<*>?, ppPair: CValuesRef<*>?): Int = memScoped { Create(name?.getPointer(this), value0?.getPointer(this), ppPair?.getPointer(this)) }
    fun Remove(index: Int): Int = checkHresult(abiITaskNamedValueCollection_11(ptr, index))
    fun Clear(): Int = checkHresult(abiITaskNamedValueCollection_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4ef826bu, 0x63c3u, 0x46e4u, 0xa504ef69e4f7ea4duL)
    }
}

interface ITaskNamedValueCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get_Item(index: Int, ppPair: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun Create(name: COpaquePointer?, value0: COpaquePointer?, ppPair: COpaquePointer?): Int
    fun Remove(index: Int): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4ef826bu, 0x63c3u, 0x46e4u, 0xa504ef69e4f7ea4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb4ef826bu, 0x63c3u, 0x46e4u, 0xa504ef69e4f7ea4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskNamedValueCollectionImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITaskNamedValueCollectionImpl).Clear() } },
            ))
        }
    }
}

private fun abiITaskNamedValuePair_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskNamedValuePair_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskNamedValuePair_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskNamedValuePair_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskNamedValuePair(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiITaskNamedValuePair_7(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiITaskNamedValuePair_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Value(pValue: CPointer<*>?): Int = checkHresult(abiITaskNamedValuePair_9(ptr, pValue))
    fun get_Value(pValue: CValuesRef<*>?): Int = memScoped { get_Value(pValue?.getPointer(this)) }
    fun put_Value(value0: CPointer<*>?): Int = checkHresult(abiITaskNamedValuePair_10(ptr, value0))
    fun put_Value(value0: CValuesRef<*>?): Int = memScoped { put_Value(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39038068u, 0x2b46u, 0x4afdu, 0x86627bb6f868d221uL)
    }
}

interface ITaskNamedValuePairImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Value(pValue: COpaquePointer?): Int
    fun put_Value(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39038068u, 0x2b46u, 0x4afdu, 0x86627bb6f868d221uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39038068u, 0x2b46u, 0x4afdu, 0x86627bb6f868d221uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskNamedValuePairImpl).put_Value(a0) } },
            ))
        }
    }
}

private fun abiITaskScheduler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskScheduler_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskScheduler_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskScheduler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITaskScheduler_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskScheduler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITaskScheduler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskScheduler_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITaskScheduler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTargetComputer(pwszComputer: CPointer<*>?): Int = checkHresult(abiITaskScheduler_3(ptr, pwszComputer))
    fun SetTargetComputer(pwszComputer: CValuesRef<*>?): Int = memScoped { SetTargetComputer(pwszComputer?.getPointer(this)) }
    fun GetTargetComputer(ppwszComputer: CPointer<*>?): Int = checkHresult(abiITaskScheduler_4(ptr, ppwszComputer))
    fun GetTargetComputer(ppwszComputer: CValuesRef<*>?): Int = memScoped { GetTargetComputer(ppwszComputer?.getPointer(this)) }
    fun Enum(ppEnumWorkItems: CPointer<*>?): Int = checkHresult(abiITaskScheduler_5(ptr, ppEnumWorkItems))
    fun Enum(ppEnumWorkItems: CValuesRef<*>?): Int = memScoped { Enum(ppEnumWorkItems?.getPointer(this)) }
    fun Activate(pwszName: CPointer<*>?, riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiITaskScheduler_6(ptr, pwszName, riid, ppUnk))
    fun Activate(pwszName: CValuesRef<*>?, riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { Activate(pwszName?.getPointer(this), riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun Delete(pwszName: CPointer<*>?): Int = checkHresult(abiITaskScheduler_7(ptr, pwszName))
    fun Delete(pwszName: CValuesRef<*>?): Int = memScoped { Delete(pwszName?.getPointer(this)) }
    fun NewWorkItem(pwszTaskName: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiITaskScheduler_8(ptr, pwszTaskName, rclsid, riid, ppUnk))
    fun NewWorkItem(pwszTaskName: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { NewWorkItem(pwszTaskName?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun AddWorkItem(pwszTaskName: CPointer<*>?, pWorkItem: CPointer<*>?): Int = checkHresult(abiITaskScheduler_9(ptr, pwszTaskName, pWorkItem))
    fun AddWorkItem(pwszTaskName: CValuesRef<*>?, pWorkItem: CValuesRef<*>?): Int = memScoped { AddWorkItem(pwszTaskName?.getPointer(this), pWorkItem?.getPointer(this)) }
    fun IsOfType(pwszName: CPointer<*>?, riid: CPointer<*>?): Int = checkHresult(abiITaskScheduler_10(ptr, pwszName, riid))
    fun IsOfType(pwszName: CValuesRef<*>?, riid: CValuesRef<*>?): Int = memScoped { IsOfType(pwszName?.getPointer(this), riid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd527u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)
    }
}

interface ITaskSchedulerImpl {
    fun SetTargetComputer(pwszComputer: COpaquePointer?): Int
    fun GetTargetComputer(ppwszComputer: COpaquePointer?): Int
    fun Enum(ppEnumWorkItems: COpaquePointer?): Int
    fun Activate(pwszName: COpaquePointer?, riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun Delete(pwszName: COpaquePointer?): Int
    fun NewWorkItem(pwszTaskName: COpaquePointer?, rclsid: COpaquePointer?, riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun AddWorkItem(pwszTaskName: COpaquePointer?, pWorkItem: COpaquePointer?): Int
    fun IsOfType(pwszName: COpaquePointer?, riid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd527u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x148bd527u, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).SetTargetComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).GetTargetComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).Enum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).NewWorkItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).AddWorkItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskSchedulerImpl).IsOfType(a0, a1) } },
            ))
        }
    }
}

private fun abiITaskService_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskService_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITaskService_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITaskService_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiITaskService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskService_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskService_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskService_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskService(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetFolder(path: CPointer<*>?, ppFolder: CPointer<*>?): Int = checkHresult(abiITaskService_7(ptr, path, ppFolder))
    fun GetFolder(path: CValuesRef<*>?, ppFolder: CValuesRef<*>?): Int = memScoped { GetFolder(path?.getPointer(this), ppFolder?.getPointer(this)) }
    fun GetRunningTasks(flags: Int, ppRunningTasks: CPointer<*>?): Int = checkHresult(abiITaskService_8(ptr, flags, ppRunningTasks))
    fun GetRunningTasks(flags: Int, ppRunningTasks: CValuesRef<*>?): Int = memScoped { GetRunningTasks(flags, ppRunningTasks?.getPointer(this)) }
    fun NewTask(flags: UInt, ppDefinition: CPointer<*>?): Int = checkHresult(abiITaskService_9(ptr, flags, ppDefinition))
    fun NewTask(flags: UInt, ppDefinition: CValuesRef<*>?): Int = memScoped { NewTask(flags, ppDefinition?.getPointer(this)) }
    fun Connect(serverName: CValue<windows.win32.system.variant.VARIANT>, user: CValue<windows.win32.system.variant.VARIANT>, domain: CValue<windows.win32.system.variant.VARIANT>, password: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiITaskService_10(ptr, serverName, user, domain, password))
    fun get_Connected(pConnected: CPointer<*>?): Int = checkHresult(abiITaskService_11(ptr, pConnected))
    fun get_Connected(pConnected: CValuesRef<*>?): Int = memScoped { get_Connected(pConnected?.getPointer(this)) }
    fun get_TargetServer(pServer: CPointer<*>?): Int = checkHresult(abiITaskService_12(ptr, pServer))
    fun get_TargetServer(pServer: CValuesRef<*>?): Int = memScoped { get_TargetServer(pServer?.getPointer(this)) }
    fun get_ConnectedUser(pUser: CPointer<*>?): Int = checkHresult(abiITaskService_13(ptr, pUser))
    fun get_ConnectedUser(pUser: CValuesRef<*>?): Int = memScoped { get_ConnectedUser(pUser?.getPointer(this)) }
    fun get_ConnectedDomain(pDomain: CPointer<*>?): Int = checkHresult(abiITaskService_14(ptr, pDomain))
    fun get_ConnectedDomain(pDomain: CValuesRef<*>?): Int = memScoped { get_ConnectedDomain(pDomain?.getPointer(this)) }
    fun get_HighestVersion(pVersion: CPointer<*>?): Int = checkHresult(abiITaskService_15(ptr, pVersion))
    fun get_HighestVersion(pVersion: CValuesRef<*>?): Int = memScoped { get_HighestVersion(pVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2faba4c7u, 0x4da9u, 0x4013u, 0x969720cc3fd40f85uL)
    }
}

interface ITaskServiceImpl : windows.win32.system.com.IDispatchImpl {
    fun GetFolder(path: COpaquePointer?, ppFolder: COpaquePointer?): Int
    fun GetRunningTasks(flags: Int, ppRunningTasks: COpaquePointer?): Int
    fun NewTask(flags: UInt, ppDefinition: COpaquePointer?): Int
    fun get_Connected(pConnected: COpaquePointer?): Int
    fun get_TargetServer(pServer: COpaquePointer?): Int
    fun get_ConnectedUser(pUser: COpaquePointer?): Int
    fun get_ConnectedDomain(pDomain: COpaquePointer?): Int
    fun get_HighestVersion(pVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2faba4c7u, 0x4da9u, 0x4013u, 0x969720cc3fd40f85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2faba4c7u, 0x4da9u, 0x4013u, 0x969720cc3fd40f85uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).GetFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).GetRunningTasks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).NewTask(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).get_Connected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).get_TargetServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).get_ConnectedUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).get_ConnectedDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskServiceImpl).get_HighestVersion(a0) } },
            ))
        }
    }
}

private fun abiITaskSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITaskSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITaskSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_30(self: COpaquePointer?, a0: Short): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITaskSettings_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITaskSettings_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_38(self: COpaquePointer?, a0: Short): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_42(self: COpaquePointer?, a0: Short): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_44(self: COpaquePointer?, a0: Short): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AllowDemandStart(pAllowDemandStart: CPointer<*>?): Int = checkHresult(abiITaskSettings_7(ptr, pAllowDemandStart))
    fun get_AllowDemandStart(pAllowDemandStart: CValuesRef<*>?): Int = memScoped { get_AllowDemandStart(pAllowDemandStart?.getPointer(this)) }
    fun put_AllowDemandStart(allowDemandStart: Short): Int = checkHresult(abiITaskSettings_8(ptr, allowDemandStart))
    fun get_RestartInterval(pRestartInterval: CPointer<*>?): Int = checkHresult(abiITaskSettings_9(ptr, pRestartInterval))
    fun get_RestartInterval(pRestartInterval: CValuesRef<*>?): Int = memScoped { get_RestartInterval(pRestartInterval?.getPointer(this)) }
    fun put_RestartInterval(restartInterval: CPointer<*>?): Int = checkHresult(abiITaskSettings_10(ptr, restartInterval))
    fun put_RestartInterval(restartInterval: CValuesRef<*>?): Int = memScoped { put_RestartInterval(restartInterval?.getPointer(this)) }
    fun get_RestartCount(pRestartCount: CPointer<*>?): Int = checkHresult(abiITaskSettings_11(ptr, pRestartCount))
    fun get_RestartCount(pRestartCount: CValuesRef<*>?): Int = memScoped { get_RestartCount(pRestartCount?.getPointer(this)) }
    fun put_RestartCount(restartCount: Int): Int = checkHresult(abiITaskSettings_12(ptr, restartCount))
    fun get_MultipleInstances(pPolicy: CPointer<*>?): Int = checkHresult(abiITaskSettings_13(ptr, pPolicy))
    fun get_MultipleInstances(pPolicy: CValuesRef<*>?): Int = memScoped { get_MultipleInstances(pPolicy?.getPointer(this)) }
    fun put_MultipleInstances(policy: Int): Int = checkHresult(abiITaskSettings_14(ptr, policy))
    fun get_StopIfGoingOnBatteries(pStopIfOnBatteries: CPointer<*>?): Int = checkHresult(abiITaskSettings_15(ptr, pStopIfOnBatteries))
    fun get_StopIfGoingOnBatteries(pStopIfOnBatteries: CValuesRef<*>?): Int = memScoped { get_StopIfGoingOnBatteries(pStopIfOnBatteries?.getPointer(this)) }
    fun put_StopIfGoingOnBatteries(stopIfOnBatteries: Short): Int = checkHresult(abiITaskSettings_16(ptr, stopIfOnBatteries))
    fun get_DisallowStartIfOnBatteries(pDisallowStart: CPointer<*>?): Int = checkHresult(abiITaskSettings_17(ptr, pDisallowStart))
    fun get_DisallowStartIfOnBatteries(pDisallowStart: CValuesRef<*>?): Int = memScoped { get_DisallowStartIfOnBatteries(pDisallowStart?.getPointer(this)) }
    fun put_DisallowStartIfOnBatteries(disallowStart: Short): Int = checkHresult(abiITaskSettings_18(ptr, disallowStart))
    fun get_AllowHardTerminate(pAllowHardTerminate: CPointer<*>?): Int = checkHresult(abiITaskSettings_19(ptr, pAllowHardTerminate))
    fun get_AllowHardTerminate(pAllowHardTerminate: CValuesRef<*>?): Int = memScoped { get_AllowHardTerminate(pAllowHardTerminate?.getPointer(this)) }
    fun put_AllowHardTerminate(allowHardTerminate: Short): Int = checkHresult(abiITaskSettings_20(ptr, allowHardTerminate))
    fun get_StartWhenAvailable(pStartWhenAvailable: CPointer<*>?): Int = checkHresult(abiITaskSettings_21(ptr, pStartWhenAvailable))
    fun get_StartWhenAvailable(pStartWhenAvailable: CValuesRef<*>?): Int = memScoped { get_StartWhenAvailable(pStartWhenAvailable?.getPointer(this)) }
    fun put_StartWhenAvailable(startWhenAvailable: Short): Int = checkHresult(abiITaskSettings_22(ptr, startWhenAvailable))
    fun get_XmlText(pText: CPointer<*>?): Int = checkHresult(abiITaskSettings_23(ptr, pText))
    fun get_XmlText(pText: CValuesRef<*>?): Int = memScoped { get_XmlText(pText?.getPointer(this)) }
    fun put_XmlText(text: CPointer<*>?): Int = checkHresult(abiITaskSettings_24(ptr, text))
    fun put_XmlText(text: CValuesRef<*>?): Int = memScoped { put_XmlText(text?.getPointer(this)) }
    fun get_RunOnlyIfNetworkAvailable(pRunOnlyIfNetworkAvailable: CPointer<*>?): Int = checkHresult(abiITaskSettings_25(ptr, pRunOnlyIfNetworkAvailable))
    fun get_RunOnlyIfNetworkAvailable(pRunOnlyIfNetworkAvailable: CValuesRef<*>?): Int = memScoped { get_RunOnlyIfNetworkAvailable(pRunOnlyIfNetworkAvailable?.getPointer(this)) }
    fun put_RunOnlyIfNetworkAvailable(runOnlyIfNetworkAvailable: Short): Int = checkHresult(abiITaskSettings_26(ptr, runOnlyIfNetworkAvailable))
    fun get_ExecutionTimeLimit(pExecutionTimeLimit: CPointer<*>?): Int = checkHresult(abiITaskSettings_27(ptr, pExecutionTimeLimit))
    fun get_ExecutionTimeLimit(pExecutionTimeLimit: CValuesRef<*>?): Int = memScoped { get_ExecutionTimeLimit(pExecutionTimeLimit?.getPointer(this)) }
    fun put_ExecutionTimeLimit(executionTimeLimit: CPointer<*>?): Int = checkHresult(abiITaskSettings_28(ptr, executionTimeLimit))
    fun put_ExecutionTimeLimit(executionTimeLimit: CValuesRef<*>?): Int = memScoped { put_ExecutionTimeLimit(executionTimeLimit?.getPointer(this)) }
    fun get_Enabled(pEnabled: CPointer<*>?): Int = checkHresult(abiITaskSettings_29(ptr, pEnabled))
    fun get_Enabled(pEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pEnabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiITaskSettings_30(ptr, enabled))
    fun get_DeleteExpiredTaskAfter(pExpirationDelay: CPointer<*>?): Int = checkHresult(abiITaskSettings_31(ptr, pExpirationDelay))
    fun get_DeleteExpiredTaskAfter(pExpirationDelay: CValuesRef<*>?): Int = memScoped { get_DeleteExpiredTaskAfter(pExpirationDelay?.getPointer(this)) }
    fun put_DeleteExpiredTaskAfter(expirationDelay: CPointer<*>?): Int = checkHresult(abiITaskSettings_32(ptr, expirationDelay))
    fun put_DeleteExpiredTaskAfter(expirationDelay: CValuesRef<*>?): Int = memScoped { put_DeleteExpiredTaskAfter(expirationDelay?.getPointer(this)) }
    fun get_Priority(pPriority: CPointer<*>?): Int = checkHresult(abiITaskSettings_33(ptr, pPriority))
    fun get_Priority(pPriority: CValuesRef<*>?): Int = memScoped { get_Priority(pPriority?.getPointer(this)) }
    fun put_Priority(priority: Int): Int = checkHresult(abiITaskSettings_34(ptr, priority))
    fun get_Compatibility(pCompatLevel: CPointer<*>?): Int = checkHresult(abiITaskSettings_35(ptr, pCompatLevel))
    fun get_Compatibility(pCompatLevel: CValuesRef<*>?): Int = memScoped { get_Compatibility(pCompatLevel?.getPointer(this)) }
    fun put_Compatibility(compatLevel: Int): Int = checkHresult(abiITaskSettings_36(ptr, compatLevel))
    fun get_Hidden(pHidden: CPointer<*>?): Int = checkHresult(abiITaskSettings_37(ptr, pHidden))
    fun get_Hidden(pHidden: CValuesRef<*>?): Int = memScoped { get_Hidden(pHidden?.getPointer(this)) }
    fun put_Hidden(hidden: Short): Int = checkHresult(abiITaskSettings_38(ptr, hidden))
    fun get_IdleSettings(ppIdleSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings_39(ptr, ppIdleSettings))
    fun get_IdleSettings(ppIdleSettings: CValuesRef<*>?): Int = memScoped { get_IdleSettings(ppIdleSettings?.getPointer(this)) }
    fun put_IdleSettings(pIdleSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings_40(ptr, pIdleSettings))
    fun put_IdleSettings(pIdleSettings: CValuesRef<*>?): Int = memScoped { put_IdleSettings(pIdleSettings?.getPointer(this)) }
    fun get_RunOnlyIfIdle(pRunOnlyIfIdle: CPointer<*>?): Int = checkHresult(abiITaskSettings_41(ptr, pRunOnlyIfIdle))
    fun get_RunOnlyIfIdle(pRunOnlyIfIdle: CValuesRef<*>?): Int = memScoped { get_RunOnlyIfIdle(pRunOnlyIfIdle?.getPointer(this)) }
    fun put_RunOnlyIfIdle(runOnlyIfIdle: Short): Int = checkHresult(abiITaskSettings_42(ptr, runOnlyIfIdle))
    fun get_WakeToRun(pWake: CPointer<*>?): Int = checkHresult(abiITaskSettings_43(ptr, pWake))
    fun get_WakeToRun(pWake: CValuesRef<*>?): Int = memScoped { get_WakeToRun(pWake?.getPointer(this)) }
    fun put_WakeToRun(wake: Short): Int = checkHresult(abiITaskSettings_44(ptr, wake))
    fun get_NetworkSettings(ppNetworkSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings_45(ptr, ppNetworkSettings))
    fun get_NetworkSettings(ppNetworkSettings: CValuesRef<*>?): Int = memScoped { get_NetworkSettings(ppNetworkSettings?.getPointer(this)) }
    fun put_NetworkSettings(pNetworkSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings_46(ptr, pNetworkSettings))
    fun put_NetworkSettings(pNetworkSettings: CValuesRef<*>?): Int = memScoped { put_NetworkSettings(pNetworkSettings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fd4711du, 0x2d02u, 0x4c8cu, 0x87e3eff699de127euL)
    }
}

interface ITaskSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AllowDemandStart(pAllowDemandStart: COpaquePointer?): Int
    fun put_AllowDemandStart(allowDemandStart: Short): Int
    fun get_RestartInterval(pRestartInterval: COpaquePointer?): Int
    fun put_RestartInterval(restartInterval: COpaquePointer?): Int
    fun get_RestartCount(pRestartCount: COpaquePointer?): Int
    fun put_RestartCount(restartCount: Int): Int
    fun get_MultipleInstances(pPolicy: COpaquePointer?): Int
    fun put_MultipleInstances(policy: Int): Int
    fun get_StopIfGoingOnBatteries(pStopIfOnBatteries: COpaquePointer?): Int
    fun put_StopIfGoingOnBatteries(stopIfOnBatteries: Short): Int
    fun get_DisallowStartIfOnBatteries(pDisallowStart: COpaquePointer?): Int
    fun put_DisallowStartIfOnBatteries(disallowStart: Short): Int
    fun get_AllowHardTerminate(pAllowHardTerminate: COpaquePointer?): Int
    fun put_AllowHardTerminate(allowHardTerminate: Short): Int
    fun get_StartWhenAvailable(pStartWhenAvailable: COpaquePointer?): Int
    fun put_StartWhenAvailable(startWhenAvailable: Short): Int
    fun get_XmlText(pText: COpaquePointer?): Int
    fun put_XmlText(text: COpaquePointer?): Int
    fun get_RunOnlyIfNetworkAvailable(pRunOnlyIfNetworkAvailable: COpaquePointer?): Int
    fun put_RunOnlyIfNetworkAvailable(runOnlyIfNetworkAvailable: Short): Int
    fun get_ExecutionTimeLimit(pExecutionTimeLimit: COpaquePointer?): Int
    fun put_ExecutionTimeLimit(executionTimeLimit: COpaquePointer?): Int
    fun get_Enabled(pEnabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_DeleteExpiredTaskAfter(pExpirationDelay: COpaquePointer?): Int
    fun put_DeleteExpiredTaskAfter(expirationDelay: COpaquePointer?): Int
    fun get_Priority(pPriority: COpaquePointer?): Int
    fun put_Priority(priority: Int): Int
    fun get_Compatibility(pCompatLevel: COpaquePointer?): Int
    fun put_Compatibility(compatLevel: Int): Int
    fun get_Hidden(pHidden: COpaquePointer?): Int
    fun put_Hidden(hidden: Short): Int
    fun get_IdleSettings(ppIdleSettings: COpaquePointer?): Int
    fun put_IdleSettings(pIdleSettings: COpaquePointer?): Int
    fun get_RunOnlyIfIdle(pRunOnlyIfIdle: COpaquePointer?): Int
    fun put_RunOnlyIfIdle(runOnlyIfIdle: Short): Int
    fun get_WakeToRun(pWake: COpaquePointer?): Int
    fun put_WakeToRun(wake: Short): Int
    fun get_NetworkSettings(ppNetworkSettings: COpaquePointer?): Int
    fun put_NetworkSettings(pNetworkSettings: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fd4711du, 0x2d02u, 0x4c8cu, 0x87e3eff699de127euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fd4711du, 0x2d02u, 0x4c8cu, 0x87e3eff699de127euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_AllowDemandStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_AllowDemandStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_RestartInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_RestartInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_RestartCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettingsImpl).put_RestartCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_MultipleInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettingsImpl).put_MultipleInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_StopIfGoingOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_StopIfGoingOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_DisallowStartIfOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_DisallowStartIfOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_AllowHardTerminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_AllowHardTerminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_StartWhenAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_StartWhenAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_RunOnlyIfNetworkAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_RunOnlyIfNetworkAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_DeleteExpiredTaskAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_DeleteExpiredTaskAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettingsImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_Compatibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettingsImpl).put_Compatibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_IdleSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_IdleSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_RunOnlyIfIdle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_RunOnlyIfIdle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_WakeToRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettingsImpl).put_WakeToRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).get_NetworkSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettingsImpl).put_NetworkSettings(a0) } },
            ))
        }
    }
}

private fun abiITaskSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings2_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings2_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITaskSettings2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: CPointer<*>?): Int = checkHresult(abiITaskSettings2_7(ptr, pDisallowStart))
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: CValuesRef<*>?): Int = memScoped { get_DisallowStartOnRemoteAppSession(pDisallowStart?.getPointer(this)) }
    fun put_DisallowStartOnRemoteAppSession(disallowStart: Short): Int = checkHresult(abiITaskSettings2_8(ptr, disallowStart))
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: CPointer<*>?): Int = checkHresult(abiITaskSettings2_9(ptr, pUseUnifiedEngine))
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: CValuesRef<*>?): Int = memScoped { get_UseUnifiedSchedulingEngine(pUseUnifiedEngine?.getPointer(this)) }
    fun put_UseUnifiedSchedulingEngine(useUnifiedEngine: Short): Int = checkHresult(abiITaskSettings2_10(ptr, useUnifiedEngine))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c05c3f0u, 0x6eedu, 0x4c05u, 0xa15fed7d7a98a369uL)
    }
}

interface ITaskSettings2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: COpaquePointer?): Int
    fun put_DisallowStartOnRemoteAppSession(disallowStart: Short): Int
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: COpaquePointer?): Int
    fun put_UseUnifiedSchedulingEngine(useUnifiedEngine: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c05c3f0u, 0x6eedu, 0x4c05u, 0xa15fed7d7a98a369uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c05c3f0u, 0x6eedu, 0x4c05u, 0xa15fed7d7a98a369uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).get_DisallowStartOnRemoteAppSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings2Impl).put_DisallowStartOnRemoteAppSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings2Impl).get_UseUnifiedSchedulingEngine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings2Impl).put_UseUnifiedSchedulingEngine(a0) } },
            ))
        }
    }
}

private fun abiITaskSettings3_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_48(self: COpaquePointer?, a0: Short): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings3_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_50(self: COpaquePointer?, a0: Short): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITaskSettings3_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskSettings3_55(self: COpaquePointer?, a0: Short): Int = method(self, 55).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITaskSettings3(ptr: COpaquePointer) : ITaskSettings(ptr) {
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: CPointer<*>?): Int = checkHresult(abiITaskSettings3_47(ptr, pDisallowStart))
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: CValuesRef<*>?): Int = memScoped { get_DisallowStartOnRemoteAppSession(pDisallowStart?.getPointer(this)) }
    fun put_DisallowStartOnRemoteAppSession(disallowStart: Short): Int = checkHresult(abiITaskSettings3_48(ptr, disallowStart))
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: CPointer<*>?): Int = checkHresult(abiITaskSettings3_49(ptr, pUseUnifiedEngine))
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: CValuesRef<*>?): Int = memScoped { get_UseUnifiedSchedulingEngine(pUseUnifiedEngine?.getPointer(this)) }
    fun put_UseUnifiedSchedulingEngine(useUnifiedEngine: Short): Int = checkHresult(abiITaskSettings3_50(ptr, useUnifiedEngine))
    fun get_MaintenanceSettings(ppMaintenanceSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings3_51(ptr, ppMaintenanceSettings))
    fun get_MaintenanceSettings(ppMaintenanceSettings: CValuesRef<*>?): Int = memScoped { get_MaintenanceSettings(ppMaintenanceSettings?.getPointer(this)) }
    fun put_MaintenanceSettings(pMaintenanceSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings3_52(ptr, pMaintenanceSettings))
    fun put_MaintenanceSettings(pMaintenanceSettings: CValuesRef<*>?): Int = memScoped { put_MaintenanceSettings(pMaintenanceSettings?.getPointer(this)) }
    fun CreateMaintenanceSettings(ppMaintenanceSettings: CPointer<*>?): Int = checkHresult(abiITaskSettings3_53(ptr, ppMaintenanceSettings))
    fun CreateMaintenanceSettings(ppMaintenanceSettings: CValuesRef<*>?): Int = memScoped { CreateMaintenanceSettings(ppMaintenanceSettings?.getPointer(this)) }
    fun get_Volatile(pVolatile: CPointer<*>?): Int = checkHresult(abiITaskSettings3_54(ptr, pVolatile))
    fun get_Volatile(pVolatile: CValuesRef<*>?): Int = memScoped { get_Volatile(pVolatile?.getPointer(this)) }
    fun put_Volatile(Volatile: Short): Int = checkHresult(abiITaskSettings3_55(ptr, Volatile))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad9d0d7u, 0xc7fu, 0x4ebbu, 0x9a5fd1c648dca528uL)
    }
}

interface ITaskSettings3Impl : ITaskSettingsImpl {
    fun get_DisallowStartOnRemoteAppSession(pDisallowStart: COpaquePointer?): Int
    fun put_DisallowStartOnRemoteAppSession(disallowStart: Short): Int
    fun get_UseUnifiedSchedulingEngine(pUseUnifiedEngine: COpaquePointer?): Int
    fun put_UseUnifiedSchedulingEngine(useUnifiedEngine: Short): Int
    fun get_MaintenanceSettings(ppMaintenanceSettings: COpaquePointer?): Int
    fun put_MaintenanceSettings(pMaintenanceSettings: COpaquePointer?): Int
    fun CreateMaintenanceSettings(ppMaintenanceSettings: COpaquePointer?): Int
    fun get_Volatile(pVolatile: COpaquePointer?): Int
    fun put_Volatile(Volatile: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad9d0d7u, 0xc7fu, 0x4ebbu, 0x9a5fd1c648dca528uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad9d0d7u, 0xc7fu, 0x4ebbu, 0x9a5fd1c648dca528uL), guidOf(0x8fd4711du, 0x2d02u, 0x4c8cu, 0x87e3eff699de127euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_AllowDemandStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_AllowDemandStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_RestartInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_RestartInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_RestartCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettings3Impl).put_RestartCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_MultipleInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettings3Impl).put_MultipleInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_StopIfGoingOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_StopIfGoingOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_DisallowStartIfOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_DisallowStartIfOnBatteries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_AllowHardTerminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_AllowHardTerminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_StartWhenAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_StartWhenAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_XmlText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_RunOnlyIfNetworkAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_RunOnlyIfNetworkAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_DeleteExpiredTaskAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_DeleteExpiredTaskAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettings3Impl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_Compatibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITaskSettings3Impl).put_Compatibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_IdleSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_IdleSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_RunOnlyIfIdle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_RunOnlyIfIdle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_WakeToRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_WakeToRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_NetworkSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_NetworkSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_DisallowStartOnRemoteAppSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_DisallowStartOnRemoteAppSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_UseUnifiedSchedulingEngine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_UseUnifiedSchedulingEngine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_MaintenanceSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).put_MaintenanceSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).CreateMaintenanceSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskSettings3Impl).get_Volatile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITaskSettings3Impl).put_Volatile(a0) } },
            ))
        }
    }
}

private fun abiITaskTrigger_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskTrigger_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskTrigger_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskTrigger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTrigger(pTrigger: CPointer<*>?): Int = checkHresult(abiITaskTrigger_3(ptr, pTrigger))
    fun SetTrigger(pTrigger: CValuesRef<*>?): Int = memScoped { SetTrigger(pTrigger?.getPointer(this)) }
    fun GetTrigger(pTrigger: CPointer<*>?): Int = checkHresult(abiITaskTrigger_4(ptr, pTrigger))
    fun GetTrigger(pTrigger: CValuesRef<*>?): Int = memScoped { GetTrigger(pTrigger?.getPointer(this)) }
    fun GetTriggerString(ppwszTrigger: CPointer<*>?): Int = checkHresult(abiITaskTrigger_5(ptr, ppwszTrigger))
    fun GetTriggerString(ppwszTrigger: CValuesRef<*>?): Int = memScoped { GetTriggerString(ppwszTrigger?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd52bu, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)
    }
}

interface ITaskTriggerImpl {
    fun SetTrigger(pTrigger: COpaquePointer?): Int
    fun GetTrigger(pTrigger: COpaquePointer?): Int
    fun GetTriggerString(ppwszTrigger: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148bd52bu, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x148bd52bu, 0xa2abu, 0x11ceu, 0xb11f00aa00530503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskTriggerImpl).SetTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskTriggerImpl).GetTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskTriggerImpl).GetTriggerString(a0) } },
            ))
        }
    }
}

private fun abiITaskVariables_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskVariables_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskVariables_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITaskVariables(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInput(pInput: CPointer<*>?): Int = checkHresult(abiITaskVariables_3(ptr, pInput))
    fun GetInput(pInput: CValuesRef<*>?): Int = memScoped { GetInput(pInput?.getPointer(this)) }
    fun SetOutput(input: CPointer<*>?): Int = checkHresult(abiITaskVariables_4(ptr, input))
    fun SetOutput(input: CValuesRef<*>?): Int = memScoped { SetOutput(input?.getPointer(this)) }
    fun GetContext(pContext: CPointer<*>?): Int = checkHresult(abiITaskVariables_5(ptr, pContext))
    fun GetContext(pContext: CValuesRef<*>?): Int = memScoped { GetContext(pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e4c9351u, 0xd966u, 0x4b8bu, 0xbb87ceba68bb0107uL)
    }
}

interface ITaskVariablesImpl {
    fun GetInput(pInput: COpaquePointer?): Int
    fun SetOutput(input: COpaquePointer?): Int
    fun GetContext(pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e4c9351u, 0xd966u, 0x4b8bu, 0xbb87ceba68bb0107uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e4c9351u, 0xd966u, 0x4b8bu, 0xbb87ceba68bb0107uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskVariablesImpl).GetInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskVariablesImpl).SetOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITaskVariablesImpl).GetContext(a0) } },
            ))
        }
    }
}

private fun abiITimeTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeTrigger_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITimeTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_RandomDelay(pRandomDelay: CPointer<*>?): Int = checkHresult(abiITimeTrigger_20(ptr, pRandomDelay))
    fun get_RandomDelay(pRandomDelay: CValuesRef<*>?): Int = memScoped { get_RandomDelay(pRandomDelay?.getPointer(this)) }
    fun put_RandomDelay(randomDelay: CPointer<*>?): Int = checkHresult(abiITimeTrigger_21(ptr, randomDelay))
    fun put_RandomDelay(randomDelay: CValuesRef<*>?): Int = memScoped { put_RandomDelay(randomDelay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb45747e0u, 0xeba7u, 0x4276u, 0x9f2985c5bb300006uL)
    }
}

interface ITimeTriggerImpl : ITriggerImpl {
    fun get_RandomDelay(pRandomDelay: COpaquePointer?): Int
    fun put_RandomDelay(randomDelay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb45747e0u, 0xeba7u, 0x4276u, 0x9f2985c5bb300006uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb45747e0u, 0xeba7u, 0x4276u, 0x9f2985c5bb300006uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITimeTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).get_RandomDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimeTriggerImpl).put_RandomDelay(a0) } },
            ))
        }
    }
}

private fun abiITrigger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITrigger_19(self: COpaquePointer?, a0: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITrigger(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiITrigger_7(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun get_Id(pId: CPointer<*>?): Int = checkHresult(abiITrigger_8(ptr, pId))
    fun get_Id(pId: CValuesRef<*>?): Int = memScoped { get_Id(pId?.getPointer(this)) }
    fun put_Id(id: CPointer<*>?): Int = checkHresult(abiITrigger_9(ptr, id))
    fun put_Id(id: CValuesRef<*>?): Int = memScoped { put_Id(id?.getPointer(this)) }
    fun get_Repetition(ppRepeat: CPointer<*>?): Int = checkHresult(abiITrigger_10(ptr, ppRepeat))
    fun get_Repetition(ppRepeat: CValuesRef<*>?): Int = memScoped { get_Repetition(ppRepeat?.getPointer(this)) }
    fun put_Repetition(pRepeat: CPointer<*>?): Int = checkHresult(abiITrigger_11(ptr, pRepeat))
    fun put_Repetition(pRepeat: CValuesRef<*>?): Int = memScoped { put_Repetition(pRepeat?.getPointer(this)) }
    fun get_ExecutionTimeLimit(pTimeLimit: CPointer<*>?): Int = checkHresult(abiITrigger_12(ptr, pTimeLimit))
    fun get_ExecutionTimeLimit(pTimeLimit: CValuesRef<*>?): Int = memScoped { get_ExecutionTimeLimit(pTimeLimit?.getPointer(this)) }
    fun put_ExecutionTimeLimit(timelimit: CPointer<*>?): Int = checkHresult(abiITrigger_13(ptr, timelimit))
    fun put_ExecutionTimeLimit(timelimit: CValuesRef<*>?): Int = memScoped { put_ExecutionTimeLimit(timelimit?.getPointer(this)) }
    fun get_StartBoundary(pStart: CPointer<*>?): Int = checkHresult(abiITrigger_14(ptr, pStart))
    fun get_StartBoundary(pStart: CValuesRef<*>?): Int = memScoped { get_StartBoundary(pStart?.getPointer(this)) }
    fun put_StartBoundary(start: CPointer<*>?): Int = checkHresult(abiITrigger_15(ptr, start))
    fun put_StartBoundary(start: CValuesRef<*>?): Int = memScoped { put_StartBoundary(start?.getPointer(this)) }
    fun get_EndBoundary(pEnd: CPointer<*>?): Int = checkHresult(abiITrigger_16(ptr, pEnd))
    fun get_EndBoundary(pEnd: CValuesRef<*>?): Int = memScoped { get_EndBoundary(pEnd?.getPointer(this)) }
    fun put_EndBoundary(end: CPointer<*>?): Int = checkHresult(abiITrigger_17(ptr, end))
    fun put_EndBoundary(end: CValuesRef<*>?): Int = memScoped { put_EndBoundary(end?.getPointer(this)) }
    fun get_Enabled(pEnabled: CPointer<*>?): Int = checkHresult(abiITrigger_18(ptr, pEnabled))
    fun get_Enabled(pEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pEnabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiITrigger_19(ptr, enabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL)
    }
}

interface ITriggerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(pType: COpaquePointer?): Int
    fun get_Id(pId: COpaquePointer?): Int
    fun put_Id(id: COpaquePointer?): Int
    fun get_Repetition(ppRepeat: COpaquePointer?): Int
    fun put_Repetition(pRepeat: COpaquePointer?): Int
    fun get_ExecutionTimeLimit(pTimeLimit: COpaquePointer?): Int
    fun put_ExecutionTimeLimit(timelimit: COpaquePointer?): Int
    fun get_StartBoundary(pStart: COpaquePointer?): Int
    fun put_StartBoundary(start: COpaquePointer?): Int
    fun get_EndBoundary(pEnd: COpaquePointer?): Int
    fun put_EndBoundary(end: COpaquePointer?): Int
    fun get_Enabled(pEnabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITriggerImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiITriggerCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITriggerCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITriggerCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITriggerCollection_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITriggerCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiITriggerCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITriggerCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiITriggerCollection_7(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun get_Item(index: Int, ppTrigger: CPointer<*>?): Int = checkHresult(abiITriggerCollection_8(ptr, index, ppTrigger))
    fun get_Item(index: Int, ppTrigger: CValuesRef<*>?): Int = memScoped { get_Item(index, ppTrigger?.getPointer(this)) }
    fun get__NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiITriggerCollection_9(ptr, ppEnum))
    fun get__NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnum?.getPointer(this)) }
    fun Create(type: Int, ppTrigger: CPointer<*>?): Int = checkHresult(abiITriggerCollection_10(ptr, type, ppTrigger))
    fun Create(type: Int, ppTrigger: CValuesRef<*>?): Int = memScoped { Create(type, ppTrigger?.getPointer(this)) }
    fun Remove(index: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiITriggerCollection_11(ptr, index))
    fun Clear(): Int = checkHresult(abiITriggerCollection_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85df5081u, 0x1b24u, 0x4f32u, 0x878ad9d14df4cb77uL)
    }
}

interface ITriggerCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pCount: COpaquePointer?): Int
    fun get_Item(index: Int, ppTrigger: COpaquePointer?): Int
    fun get__NewEnum(ppEnum: COpaquePointer?): Int
    fun Create(type: Int, ppTrigger: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85df5081u, 0x1b24u, 0x4f32u, 0x878ad9d14df4cb77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85df5081u, 0x1b24u, 0x4f32u, 0x878ad9d14df4cb77uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).Create(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITriggerCollectionImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWeeklyTrigger_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWeeklyTrigger_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWeeklyTrigger_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWeeklyTrigger_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWeeklyTrigger_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWeeklyTrigger_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWeeklyTrigger(ptr: COpaquePointer) : ITrigger(ptr) {
    fun get_DaysOfWeek(pDays: CPointer<*>?): Int = checkHresult(abiIWeeklyTrigger_20(ptr, pDays))
    fun get_DaysOfWeek(pDays: CValuesRef<*>?): Int = memScoped { get_DaysOfWeek(pDays?.getPointer(this)) }
    fun put_DaysOfWeek(days: Short): Int = checkHresult(abiIWeeklyTrigger_21(ptr, days))
    fun get_WeeksInterval(pWeeks: CPointer<*>?): Int = checkHresult(abiIWeeklyTrigger_22(ptr, pWeeks))
    fun get_WeeksInterval(pWeeks: CValuesRef<*>?): Int = memScoped { get_WeeksInterval(pWeeks?.getPointer(this)) }
    fun put_WeeksInterval(weeks: Short): Int = checkHresult(abiIWeeklyTrigger_23(ptr, weeks))
    fun get_RandomDelay(pRandomDelay: CPointer<*>?): Int = checkHresult(abiIWeeklyTrigger_24(ptr, pRandomDelay))
    fun get_RandomDelay(pRandomDelay: CValuesRef<*>?): Int = memScoped { get_RandomDelay(pRandomDelay?.getPointer(this)) }
    fun put_RandomDelay(randomDelay: CPointer<*>?): Int = checkHresult(abiIWeeklyTrigger_25(ptr, randomDelay))
    fun put_RandomDelay(randomDelay: CValuesRef<*>?): Int = memScoped { put_RandomDelay(randomDelay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5038fc98u, 0x82ffu, 0x436du, 0x8728a512a57c9dc1uL)
    }
}

interface IWeeklyTriggerImpl : ITriggerImpl {
    fun get_DaysOfWeek(pDays: COpaquePointer?): Int
    fun put_DaysOfWeek(days: Short): Int
    fun get_WeeksInterval(pWeeks: COpaquePointer?): Int
    fun put_WeeksInterval(weeks: Short): Int
    fun get_RandomDelay(pRandomDelay: COpaquePointer?): Int
    fun put_RandomDelay(randomDelay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5038fc98u, 0x82ffu, 0x436du, 0x8728a512a57c9dc1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5038fc98u, 0x82ffu, 0x436du, 0x8728a512a57c9dc1uL), guidOf(0x9941815u, 0xea89u, 0x4b5bu, 0x89e02a773801fac3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_Repetition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_ExecutionTimeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_StartBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_EndBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWeeklyTriggerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_DaysOfWeek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWeeklyTriggerImpl).put_DaysOfWeek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_WeeksInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWeeklyTriggerImpl).put_WeeksInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).get_RandomDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWeeklyTriggerImpl).put_RandomDelay(a0) } },
            ))
        }
    }
}

class MONTHLYDATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var rgfDays: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgfMonths: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class MONTHLYDOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var wWhichWeek: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var rgfDaysOfTheWeek: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var rgfMonths: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

typealias TASKPAGE = Int

const val TASKPAGE_TASK: Int = 0

const val TASKPAGE_SCHEDULE: Int = 1

const val TASKPAGE_SETTINGS: Int = 2

typealias TASK_ACTION_TYPE = Int

const val TASK_ACTION_EXEC: Int = 0

const val TASK_ACTION_COM_HANDLER: Int = 5

const val TASK_ACTION_SEND_EMAIL: Int = 6

const val TASK_ACTION_SHOW_MESSAGE: Int = 7

typealias TASK_COMPATIBILITY = Int

const val TASK_COMPATIBILITY_AT: Int = 0

const val TASK_COMPATIBILITY_V1: Int = 1

const val TASK_COMPATIBILITY_V2: Int = 2

const val TASK_COMPATIBILITY_V2_1: Int = 3

const val TASK_COMPATIBILITY_V2_2: Int = 4

const val TASK_COMPATIBILITY_V2_3: Int = 5

const val TASK_COMPATIBILITY_V2_4: Int = 6

typealias TASK_CREATION = Int

const val TASK_VALIDATE_ONLY: Int = 1

const val TASK_CREATE: Int = 2

const val TASK_UPDATE: Int = 4

const val TASK_CREATE_OR_UPDATE: Int = 6

const val TASK_DISABLE: Int = 8

const val TASK_DONT_ADD_PRINCIPAL_ACE: Int = 16

const val TASK_IGNORE_REGISTRATION_TRIGGERS: Int = 32

typealias TASK_ENUM_FLAGS = Int

const val TASK_ENUM_HIDDEN: Int = 1

typealias TASK_INSTANCES_POLICY = Int

const val TASK_INSTANCES_PARALLEL: Int = 0

const val TASK_INSTANCES_QUEUE: Int = 1

const val TASK_INSTANCES_IGNORE_NEW: Int = 2

const val TASK_INSTANCES_STOP_EXISTING: Int = 3

typealias TASK_LOGON_TYPE = Int

const val TASK_LOGON_NONE: Int = 0

const val TASK_LOGON_PASSWORD: Int = 1

const val TASK_LOGON_S4U: Int = 2

const val TASK_LOGON_INTERACTIVE_TOKEN: Int = 3

const val TASK_LOGON_GROUP: Int = 4

const val TASK_LOGON_SERVICE_ACCOUNT: Int = 5

const val TASK_LOGON_INTERACTIVE_TOKEN_OR_PASSWORD: Int = 6

typealias TASK_PROCESSTOKENSID_TYPE = Int

const val TASK_PROCESSTOKENSID_NONE: Int = 0

const val TASK_PROCESSTOKENSID_UNRESTRICTED: Int = 1

const val TASK_PROCESSTOKENSID_DEFAULT: Int = 2

typealias TASK_RUNLEVEL_TYPE = Int

const val TASK_RUNLEVEL_LUA: Int = 0

const val TASK_RUNLEVEL_HIGHEST: Int = 1

typealias TASK_RUN_FLAGS = Int

const val TASK_RUN_NO_FLAGS: Int = 0

const val TASK_RUN_AS_SELF: Int = 1

const val TASK_RUN_IGNORE_CONSTRAINTS: Int = 2

const val TASK_RUN_USE_SESSION_ID: Int = 4

const val TASK_RUN_USER_SID: Int = 8

typealias TASK_SESSION_STATE_CHANGE_TYPE = Int

const val TASK_CONSOLE_CONNECT: Int = 1

const val TASK_CONSOLE_DISCONNECT: Int = 2

const val TASK_REMOTE_CONNECT: Int = 3

const val TASK_REMOTE_DISCONNECT: Int = 4

const val TASK_SESSION_LOCK: Int = 7

const val TASK_SESSION_UNLOCK: Int = 8

typealias TASK_STATE = Int

const val TASK_STATE_UNKNOWN: Int = 0

const val TASK_STATE_DISABLED: Int = 1

const val TASK_STATE_QUEUED: Int = 2

const val TASK_STATE_READY: Int = 3

const val TASK_STATE_RUNNING: Int = 4

class TASK_TRIGGER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var cbTriggerSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wBeginYear: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wBeginMonth: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wBeginDay: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wEndYear: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wEndMonth: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wEndDay: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var wStartHour: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wStartMinute: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var MinutesDuration: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinutesInterval: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var TriggerType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val Type: TRIGGER_TYPE_UNION get() = memberAt(36L)
    var Reserved2: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wRandomMinutesInterval: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
}

typealias TASK_TRIGGER_TYPE = Int

const val TASK_TIME_TRIGGER_ONCE: Int = 0

const val TASK_TIME_TRIGGER_DAILY: Int = 1

const val TASK_TIME_TRIGGER_WEEKLY: Int = 2

const val TASK_TIME_TRIGGER_MONTHLYDATE: Int = 3

const val TASK_TIME_TRIGGER_MONTHLYDOW: Int = 4

const val TASK_EVENT_TRIGGER_ON_IDLE: Int = 5

const val TASK_EVENT_TRIGGER_AT_SYSTEMSTART: Int = 6

const val TASK_EVENT_TRIGGER_AT_LOGON: Int = 7

typealias TASK_TRIGGER_TYPE2 = Int

const val TASK_TRIGGER_EVENT: Int = 0

const val TASK_TRIGGER_TIME: Int = 1

const val TASK_TRIGGER_DAILY: Int = 2

const val TASK_TRIGGER_WEEKLY: Int = 3

const val TASK_TRIGGER_MONTHLY: Int = 4

const val TASK_TRIGGER_MONTHLYDOW: Int = 5

const val TASK_TRIGGER_IDLE: Int = 6

const val TASK_TRIGGER_REGISTRATION: Int = 7

const val TASK_TRIGGER_BOOT: Int = 8

const val TASK_TRIGGER_LOGON: Int = 9

const val TASK_TRIGGER_SESSION_STATE_CHANGE: Int = 11

const val TASK_TRIGGER_CUSTOM_TRIGGER_01: Int = 12

class TRIGGER_TYPE_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Daily: DAILY get() = memberAt(0L)
    val Weekly: WEEKLY get() = memberAt(0L)
    val MonthlyDate: MONTHLYDATE get() = memberAt(0L)
    val MonthlyDOW: MONTHLYDOW get() = memberAt(0L)
}

val TaskHandlerPS: CValue<GUID> get() = guidOf(0xf2a69db7u, 0xda2cu, 0x4352u, 0x906686fee6dacac9uL)

val TaskHandlerStatusPS: CValue<GUID> get() = guidOf(0x9f15266du, 0xd7bau, 0x48f0u, 0x93c1e6895f6fe5acuL)

val TaskScheduler: CValue<GUID> get() = guidOf(0xf87369fu, 0xa4e5u, 0x4cfcu, 0xbd3e73e6154572dduL)

class WEEKLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var WeeksInterval: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var rgfDaysOfTheWeek: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

