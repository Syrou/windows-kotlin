@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.ribbon

import kotlinx.cinterop.*
import windows.runtime.*

const val UI_ALL_COMMANDS: UInt = 0x0u

const val UI_COLLECTION_INVALIDINDEX: UInt = 0xffffffffu

val LIBID_UIRibbon: CValue<GUID> get() = guidOf(0x942f35c2u, 0xe83bu, 0x45efu, 0xb085ac295dd63d5buL)

private fun abiIUIApplication_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), a3, a4)

private fun abiIUIApplication_4(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIUIApplication_5(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

open class IUIApplication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnViewChanged(viewId: UInt, typeID: Int, view: CPointer<*>?, verb: Int, uReasonCode: Int): Int = checkHresult(abiIUIApplication_3(ptr, viewId, typeID, view, verb, uReasonCode))
    fun OnViewChanged(viewId: UInt, typeID: Int, view: CValuesRef<*>?, verb: Int, uReasonCode: Int): Int = memScoped { OnViewChanged(viewId, typeID, view?.getPointer(this), verb, uReasonCode) }
    fun OnCreateUICommand(commandId: UInt, typeID: Int, commandHandler: CPointer<*>?): Int = checkHresult(abiIUIApplication_4(ptr, commandId, typeID, commandHandler))
    fun OnCreateUICommand(commandId: UInt, typeID: Int, commandHandler: CValuesRef<*>?): Int = memScoped { OnCreateUICommand(commandId, typeID, commandHandler?.getPointer(this)) }
    fun OnDestroyUICommand(commandId: UInt, typeID: Int, commandHandler: CPointer<*>?): Int = checkHresult(abiIUIApplication_5(ptr, commandId, typeID, commandHandler))
    fun OnDestroyUICommand(commandId: UInt, typeID: Int, commandHandler: CValuesRef<*>?): Int = memScoped { OnDestroyUICommand(commandId, typeID, commandHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd428903cu, 0x729au, 0x491du, 0x910d682a08ff2522uL)
    }
}

interface IUIApplicationImpl {
    fun OnViewChanged(viewId: UInt, typeID: Int, view: COpaquePointer?, verb: Int, uReasonCode: Int): Int
    fun OnCreateUICommand(commandId: UInt, typeID: Int, commandHandler: COpaquePointer?): Int
    fun OnDestroyUICommand(commandId: UInt, typeID: Int, commandHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd428903cu, 0x729au, 0x491du, 0x910d682a08ff2522uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd428903cu, 0x729au, 0x491du, 0x910d682a08ff2522uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IUIApplicationImpl).OnViewChanged(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIApplicationImpl).OnCreateUICommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIApplicationImpl).OnDestroyUICommand(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUICollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUICollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICollection_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUICollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUICollection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUICollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUICollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIUICollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetItem(index: UInt, item: CPointer<*>?): Int = checkHresult(abiIUICollection_4(ptr, index, item))
    fun GetItem(index: UInt, item: CValuesRef<*>?): Int = memScoped { GetItem(index, item?.getPointer(this)) }
    fun Add(item: CPointer<*>?): Int = checkHresult(abiIUICollection_5(ptr, item))
    fun Add(item: CValuesRef<*>?): Int = memScoped { Add(item?.getPointer(this)) }
    fun Insert(index: UInt, item: CPointer<*>?): Int = checkHresult(abiIUICollection_6(ptr, index, item))
    fun Insert(index: UInt, item: CValuesRef<*>?): Int = memScoped { Insert(index, item?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIUICollection_7(ptr, index))
    fun Replace(indexReplaced: UInt, itemReplaceWith: CPointer<*>?): Int = checkHresult(abiIUICollection_8(ptr, indexReplaced, itemReplaceWith))
    fun Replace(indexReplaced: UInt, itemReplaceWith: CValuesRef<*>?): Int = memScoped { Replace(indexReplaced, itemReplaceWith?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIUICollection_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf4f45bfu, 0x6f9du, 0x4dd7u, 0x9d68d8f9cd18c4dbuL)
    }
}

interface IUICollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetItem(index: UInt, item: COpaquePointer?): Int
    fun Add(item: COpaquePointer?): Int
    fun Insert(index: UInt, item: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun Replace(indexReplaced: UInt, itemReplaceWith: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf4f45bfu, 0x6f9du, 0x4dd7u, 0x9d68d8f9cd18c4dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf4f45bfu, 0x6f9du, 0x4dd7u, 0x9d68d8f9cd18c4dbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).GetItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).Insert(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUICollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).Replace(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUICollectionImpl).Clear() } },
            ))
        }
    }
}

private fun abiIUICollectionChangedEvent_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt(), address(a4))

open class IUICollectionChangedEvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnChanged(action: Int, oldIndex: UInt, oldItem: CPointer<*>?, newIndex: UInt, newItem: CPointer<*>?): Int = checkHresult(abiIUICollectionChangedEvent_3(ptr, action, oldIndex, oldItem, newIndex, newItem))
    fun OnChanged(action: Int, oldIndex: UInt, oldItem: CValuesRef<*>?, newIndex: UInt, newItem: CValuesRef<*>?): Int = memScoped { OnChanged(action, oldIndex, oldItem?.getPointer(this), newIndex, newItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6502ae91u, 0xa14du, 0x44b5u, 0xbbd062aacc581d52uL)
    }
}

interface IUICollectionChangedEventImpl {
    fun OnChanged(action: Int, oldIndex: UInt, oldItem: COpaquePointer?, newIndex: UInt, newItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6502ae91u, 0xa14du, 0x44b5u, 0xbbd062aacc581d52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6502ae91u, 0xa14du, 0x44b5u, 0xbbd062aacc581d52uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUICollectionChangedEventImpl).OnChanged(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIUICommandHandler_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4))

private fun abiIUICommandHandler_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IUICommandHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Execute(commandId: UInt, verb: Int, key: CPointer<*>?, currentValue: CPointer<*>?, commandExecutionProperties: CPointer<*>?): Int = checkHresult(abiIUICommandHandler_3(ptr, commandId, verb, key, currentValue, commandExecutionProperties))
    fun Execute(commandId: UInt, verb: Int, key: CValuesRef<*>?, currentValue: CValuesRef<*>?, commandExecutionProperties: CValuesRef<*>?): Int = memScoped { Execute(commandId, verb, key?.getPointer(this), currentValue?.getPointer(this), commandExecutionProperties?.getPointer(this)) }
    fun UpdateProperty(commandId: UInt, key: CPointer<*>?, currentValue: CPointer<*>?, newValue: CPointer<*>?): Int = checkHresult(abiIUICommandHandler_4(ptr, commandId, key, currentValue, newValue))
    fun UpdateProperty(commandId: UInt, key: CValuesRef<*>?, currentValue: CValuesRef<*>?, newValue: CValuesRef<*>?): Int = memScoped { UpdateProperty(commandId, key?.getPointer(this), currentValue?.getPointer(this), newValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ae0a2du, 0xdc03u, 0x4c9fu, 0x8883069660d0beb6uL)
    }
}

interface IUICommandHandlerImpl {
    fun Execute(commandId: UInt, verb: Int, key: COpaquePointer?, currentValue: COpaquePointer?, commandExecutionProperties: COpaquePointer?): Int
    fun UpdateProperty(commandId: UInt, key: COpaquePointer?, currentValue: COpaquePointer?, newValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75ae0a2du, 0xdc03u, 0x4c9fu, 0x8883069660d0beb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75ae0a2du, 0xdc03u, 0x4c9fu, 0x8883069660d0beb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUICommandHandlerImpl).Execute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUICommandHandlerImpl).UpdateProperty(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIContextualUI_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IUIContextualUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ShowAtLocation(x: Int, y: Int): Int = checkHresult(abiIUIContextualUI_3(ptr, x, y))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea11f37u, 0x7c46u, 0x437cu, 0x8e55b52122b29293uL)
    }
}

interface IUIContextualUIImpl {
    fun ShowAtLocation(x: Int, y: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea11f37u, 0x7c46u, 0x437cu, 0x8e55b52122b29293uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeea11f37u, 0x7c46u, 0x437cu, 0x8e55b52122b29293uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IUIContextualUIImpl).ShowAtLocation(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIEventLogger_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IUIEventLogger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUIEvent(pEventParams: CPointer<*>?): Unit = abiIUIEventLogger_3(ptr, pEventParams)
    fun OnUIEvent(pEventParams: CValuesRef<*>?): Unit = memScoped { OnUIEvent(pEventParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec3e1034u, 0xdbf4u, 0x41a1u, 0x95d503e0f1026e05uL)
    }
}

interface IUIEventLoggerImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec3e1034u, 0xdbf4u, 0x41a1u, 0x95d503e0f1026e05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec3e1034u, 0xdbf4u, 0x41a1u, 0x95d503e0f1026e05uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIUIEventingManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIEventingManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetEventLogger(eventLogger: CPointer<*>?): Int = checkHresult(abiIUIEventingManager_3(ptr, eventLogger))
    fun SetEventLogger(eventLogger: CValuesRef<*>?): Int = memScoped { SetEventLogger(eventLogger?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3be6ea7fu, 0x9a9bu, 0x4198u, 0x93689b0f923bd534uL)
    }
}

interface IUIEventingManagerImpl {
    fun SetEventLogger(eventLogger: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3be6ea7fu, 0x9a9bu, 0x4198u, 0x93689b0f923bd534uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3be6ea7fu, 0x9a9bu, 0x4198u, 0x93689b0f923bd534uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIEventingManagerImpl).SetEventLogger(a0) } },
            ))
        }
    }
}

private fun abiIUIFramework_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIFramework_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIFramework_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIFramework_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIUIFramework_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIUIFramework_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIUIFramework_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIUIFramework_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIFramework_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUIFramework(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(frameWnd: CPointer<*>?, application: CPointer<*>?): Int = checkHresult(abiIUIFramework_3(ptr, frameWnd, application))
    fun Initialize(frameWnd: CValuesRef<*>?, application: CValuesRef<*>?): Int = memScoped { Initialize(frameWnd?.getPointer(this), application?.getPointer(this)) }
    fun Destroy(): Int = checkHresult(abiIUIFramework_4(ptr))
    fun LoadUI(instance: CPointer<*>?, resourceName: CPointer<*>?): Int = checkHresult(abiIUIFramework_5(ptr, instance, resourceName))
    fun LoadUI(instance: CValuesRef<*>?, resourceName: CValuesRef<*>?): Int = memScoped { LoadUI(instance?.getPointer(this), resourceName?.getPointer(this)) }
    fun GetView(viewId: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIUIFramework_6(ptr, viewId, riid, ppv))
    fun GetView(viewId: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetView(viewId, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetUICommandProperty(commandId: UInt, key: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIUIFramework_7(ptr, commandId, key, value0))
    fun GetUICommandProperty(commandId: UInt, key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetUICommandProperty(commandId, key?.getPointer(this), value0?.getPointer(this)) }
    fun SetUICommandProperty(commandId: UInt, key: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIUIFramework_8(ptr, commandId, key, value0))
    fun SetUICommandProperty(commandId: UInt, key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetUICommandProperty(commandId, key?.getPointer(this), value0?.getPointer(this)) }
    fun InvalidateUICommand(commandId: UInt, flags: Int, key: CPointer<*>?): Int = checkHresult(abiIUIFramework_9(ptr, commandId, flags, key))
    fun InvalidateUICommand(commandId: UInt, flags: Int, key: CValuesRef<*>?): Int = memScoped { InvalidateUICommand(commandId, flags, key?.getPointer(this)) }
    fun FlushPendingInvalidations(): Int = checkHresult(abiIUIFramework_10(ptr))
    fun SetModes(iModes: Int): Int = checkHresult(abiIUIFramework_11(ptr, iModes))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4f0385du, 0x6872u, 0x43a8u, 0xad094c339cb3f5c5uL)
    }
}

interface IUIFrameworkImpl {
    fun Initialize(frameWnd: COpaquePointer?, application: COpaquePointer?): Int
    fun Destroy(): Int
    fun LoadUI(instance: COpaquePointer?, resourceName: COpaquePointer?): Int
    fun GetView(viewId: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetUICommandProperty(commandId: UInt, key: COpaquePointer?, value0: COpaquePointer?): Int
    fun SetUICommandProperty(commandId: UInt, key: COpaquePointer?, value0: COpaquePointer?): Int
    fun InvalidateUICommand(commandId: UInt, flags: Int, key: COpaquePointer?): Int
    fun FlushPendingInvalidations(): Int
    fun SetModes(iModes: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4f0385du, 0x6872u, 0x43a8u, 0xad094c339cb3f5c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4f0385du, 0x6872u, 0x43a8u, 0xad094c339cb3f5c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).LoadUI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).GetView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).GetUICommandProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).SetUICommandProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).InvalidateUICommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIFrameworkImpl).FlushPendingInvalidations() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIFrameworkImpl).SetModes(a0) } },
            ))
        }
    }
}

private fun abiIUIImage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIImage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBitmap(bitmap: CPointer<*>?): Int = checkHresult(abiIUIImage_3(ptr, bitmap))
    fun GetBitmap(bitmap: CValuesRef<*>?): Int = memScoped { GetBitmap(bitmap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23c8c838u, 0x4de6u, 0x436bu, 0xab015554bb7c30dduL)
    }
}

interface IUIImageImpl {
    fun GetBitmap(bitmap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23c8c838u, 0x4de6u, 0x436bu, 0xab015554bb7c30dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23c8c838u, 0x4de6u, 0x436bu, 0xab015554bb7c30dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIImageImpl).GetBitmap(a0) } },
            ))
        }
    }
}

private fun abiIUIImageFromBitmap_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IUIImageFromBitmap(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateImage(bitmap: CPointer<*>?, options: Int, image: CPointer<*>?): Int = checkHresult(abiIUIImageFromBitmap_3(ptr, bitmap, options, image))
    fun CreateImage(bitmap: CValuesRef<*>?, options: Int, image: CValuesRef<*>?): Int = memScoped { CreateImage(bitmap?.getPointer(this), options, image?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18aba7f3u, 0x4c1cu, 0x4ba2u, 0xbf6cf5c3326fa816uL)
    }
}

interface IUIImageFromBitmapImpl {
    fun CreateImage(bitmap: COpaquePointer?, options: Int, image: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18aba7f3u, 0x4c1cu, 0x4ba2u, 0xbf6cf5c3326fa816uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18aba7f3u, 0x4c1cu, 0x4ba2u, 0xbf6cf5c3326fa816uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIImageFromBitmapImpl).CreateImage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIRibbon_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIRibbon_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIRibbon_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIRibbon(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHeight(cy: CPointer<*>?): Int = checkHresult(abiIUIRibbon_3(ptr, cy))
    fun GetHeight(cy: CValuesRef<*>?): Int = memScoped { GetHeight(cy?.getPointer(this)) }
    fun LoadSettingsFromStream(pStream: CPointer<*>?): Int = checkHresult(abiIUIRibbon_4(ptr, pStream))
    fun LoadSettingsFromStream(pStream: CValuesRef<*>?): Int = memScoped { LoadSettingsFromStream(pStream?.getPointer(this)) }
    fun SaveSettingsToStream(pStream: CPointer<*>?): Int = checkHresult(abiIUIRibbon_5(ptr, pStream))
    fun SaveSettingsToStream(pStream: CValuesRef<*>?): Int = memScoped { SaveSettingsToStream(pStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803982abu, 0x370au, 0x4f7eu, 0xa9e78784036a6e26uL)
    }
}

interface IUIRibbonImpl {
    fun GetHeight(cy: COpaquePointer?): Int
    fun LoadSettingsFromStream(pStream: COpaquePointer?): Int
    fun SaveSettingsToStream(pStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803982abu, 0x370au, 0x4f7eu, 0xa9e78784036a6e26uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x803982abu, 0x370au, 0x4f7eu, 0xa9e78784036a6e26uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIRibbonImpl).GetHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIRibbonImpl).LoadSettingsFromStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIRibbonImpl).SaveSettingsToStream(a0) } },
            ))
        }
    }
}

private fun abiIUISimplePropertySet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUISimplePropertySet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetValue(key: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIUISimplePropertySet_3(ptr, key, value0))
    fun GetValue(key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetValue(key?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc205bb48u, 0x5b1cu, 0x4219u, 0xa10615bd0a5f24e2uL)
    }
}

interface IUISimplePropertySetImpl {
    fun GetValue(key: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc205bb48u, 0x5b1cu, 0x4219u, 0xa10615bd0a5f24e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc205bb48u, 0x5b1cu, 0x4219u, 0xa10615bd0a5f24e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUISimplePropertySetImpl).GetValue(a0, a1) } },
            ))
        }
    }
}

val UIRibbonFramework: CValue<GUID> get() = guidOf(0x926749fau, 0x2615u, 0x4987u, 0x8845c33e65f2b957uL)

val UIRibbonImageFromBitmapFactory: CValue<GUID> get() = guidOf(0xf7434b6u, 0x59b6u, 0x4250u, 0x999ed168d6ae4293uL)

typealias UI_COLLECTIONCHANGE = Int

const val UI_COLLECTIONCHANGE_INSERT: Int = 0

const val UI_COLLECTIONCHANGE_REMOVE: Int = 1

const val UI_COLLECTIONCHANGE_REPLACE: Int = 2

const val UI_COLLECTIONCHANGE_RESET: Int = 3

typealias UI_COMMANDTYPE = Int

const val UI_COMMANDTYPE_UNKNOWN: Int = 0

const val UI_COMMANDTYPE_GROUP: Int = 1

const val UI_COMMANDTYPE_ACTION: Int = 2

const val UI_COMMANDTYPE_ANCHOR: Int = 3

const val UI_COMMANDTYPE_CONTEXT: Int = 4

const val UI_COMMANDTYPE_COLLECTION: Int = 5

const val UI_COMMANDTYPE_COMMANDCOLLECTION: Int = 6

const val UI_COMMANDTYPE_DECIMAL: Int = 7

const val UI_COMMANDTYPE_BOOLEAN: Int = 8

const val UI_COMMANDTYPE_FONT: Int = 9

const val UI_COMMANDTYPE_RECENTITEMS: Int = 10

const val UI_COMMANDTYPE_COLORANCHOR: Int = 11

const val UI_COMMANDTYPE_COLORCOLLECTION: Int = 12

typealias UI_CONTEXTAVAILABILITY = Int

const val UI_CONTEXTAVAILABILITY_NOTAVAILABLE: Int = 0

const val UI_CONTEXTAVAILABILITY_AVAILABLE: Int = 1

const val UI_CONTEXTAVAILABILITY_ACTIVE: Int = 2

typealias UI_CONTROLDOCK = Int

const val UI_CONTROLDOCK_TOP: Int = 1

const val UI_CONTROLDOCK_BOTTOM: Int = 3

typealias UI_EVENTLOCATION = Int

const val UI_EVENTLOCATION_Ribbon: Int = 0

const val UI_EVENTLOCATION_QAT: Int = 1

const val UI_EVENTLOCATION_ApplicationMenu: Int = 2

const val UI_EVENTLOCATION_ContextPopup: Int = 3

class UI_EVENTPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        var Modes: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val Params: UI_EVENTPARAMS_COMMAND get() = memberAt(0L)
    }

    var EventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class UI_EVENTPARAMS_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var CommandID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CommandName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ParentCommandID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ParentCommandName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SelectionIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Location: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

typealias UI_EVENTTYPE = Int

const val UI_EVENTTYPE_ApplicationMenuOpened: Int = 0

const val UI_EVENTTYPE_RibbonMinimized: Int = 1

const val UI_EVENTTYPE_RibbonExpanded: Int = 2

const val UI_EVENTTYPE_ApplicationModeSwitched: Int = 3

const val UI_EVENTTYPE_TabActivated: Int = 4

const val UI_EVENTTYPE_MenuOpened: Int = 5

const val UI_EVENTTYPE_CommandExecuted: Int = 6

const val UI_EVENTTYPE_TooltipShown: Int = 7

typealias UI_EXECUTIONVERB = Int

const val UI_EXECUTIONVERB_EXECUTE: Int = 0

const val UI_EXECUTIONVERB_PREVIEW: Int = 1

const val UI_EXECUTIONVERB_CANCELPREVIEW: Int = 2

typealias UI_FONTDELTASIZE = Int

const val UI_FONTDELTASIZE_GROW: Int = 0

const val UI_FONTDELTASIZE_SHRINK: Int = 1

typealias UI_FONTPROPERTIES = Int

const val UI_FONTPROPERTIES_NOTAVAILABLE: Int = 0

const val UI_FONTPROPERTIES_NOTSET: Int = 1

const val UI_FONTPROPERTIES_SET: Int = 2

typealias UI_FONTUNDERLINE = Int

const val UI_FONTUNDERLINE_NOTAVAILABLE: Int = 0

const val UI_FONTUNDERLINE_NOTSET: Int = 1

const val UI_FONTUNDERLINE_SET: Int = 2

typealias UI_FONTVERTICALPOSITION = Int

const val UI_FONTVERTICALPOSITION_NOTAVAILABLE: Int = 0

const val UI_FONTVERTICALPOSITION_NOTSET: Int = 1

const val UI_FONTVERTICALPOSITION_SUPERSCRIPT: Int = 2

const val UI_FONTVERTICALPOSITION_SUBSCRIPT: Int = 3

typealias UI_INVALIDATIONS = Int

const val UI_INVALIDATIONS_STATE: Int = 1

const val UI_INVALIDATIONS_VALUE: Int = 2

const val UI_INVALIDATIONS_PROPERTY: Int = 4

const val UI_INVALIDATIONS_ALLPROPERTIES: Int = 8

typealias UI_OWNERSHIP = Int

const val UI_OWNERSHIP_TRANSFER: Int = 0

const val UI_OWNERSHIP_COPY: Int = 1

typealias UI_SWATCHCOLORMODE = Int

const val UI_SWATCHCOLORMODE_NORMAL: Int = 0

const val UI_SWATCHCOLORMODE_MONOCHROME: Int = 1

typealias UI_SWATCHCOLORTYPE = Int

const val UI_SWATCHCOLORTYPE_NOCOLOR: Int = 0

const val UI_SWATCHCOLORTYPE_AUTOMATIC: Int = 1

const val UI_SWATCHCOLORTYPE_RGB: Int = 2

typealias UI_VIEWTYPE = Int

const val UI_VIEWTYPE_RIBBON: Int = 1

typealias UI_VIEWVERB = Int

const val UI_VIEWVERB_CREATE: Int = 0

const val UI_VIEWVERB_DESTROY: Int = 1

const val UI_VIEWVERB_SIZE: Int = 2

const val UI_VIEWVERB_ERROR: Int = 3

