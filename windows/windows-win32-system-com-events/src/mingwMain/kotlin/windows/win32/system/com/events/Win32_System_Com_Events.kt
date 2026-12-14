@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.events

import kotlinx.cinterop.*
import windows.runtime.*

val CEventClass: CValue<GUID> get() = guidOf(0xcdbec9c0u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL)

val CEventPublisher: CValue<GUID> get() = guidOf(0xab944620u, 0x79c6u, 0x11d1u, 0x88f90080c7d771bfuL)

val CEventSubscription: CValue<GUID> get() = guidOf(0x7542e960u, 0x79c7u, 0x11d1u, 0x88f90080c7d771bfuL)

val CEventSystem: CValue<GUID> get() = guidOf(0x4e14fba2u, 0x2e22u, 0x11d1u, 0x996400c04fbbb345uL)

class COMEVENTSYSCHANGEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var objectId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var partitionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var applicationId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val reserved: CPointer<GUID> get() = arrayMemberAt(32L)
}

typealias EOC_ChangeType = Int

const val EOC_NewObject: Int = 0

const val EOC_ModifiedObject: Int = 1

const val EOC_DeletedObject: Int = 2

val EventObjectChange: CValue<GUID> get() = guidOf(0xd0565000u, 0x9df4u, 0x11d1u, 0xa28100c04fca0aa7uL)

val EventObjectChange2: CValue<GUID> get() = guidOf(0xbb07bacdu, 0xcd56u, 0x4e63u, 0xa8ffcbf0355fb9f4uL)

open class IDontSupportEventSubscription(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784121f1u, 0x62a6u, 0x4b89u, 0x855fd65f296de83auL)
    }
}

interface IDontSupportEventSubscriptionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784121f1u, 0x62a6u, 0x4b89u, 0x855fd65f296de83auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x784121f1u, 0x62a6u, 0x4b89u, 0x855fd65f296de83auL)), listOf(
            ))
        }
    }
}

private fun abiIEnumEventObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumEventObject_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumEventObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumEventObject_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumEventObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppInterface: CPointer<*>?): Int = checkHresult(abiIEnumEventObject_3(ptr, ppInterface))
    fun Clone(ppInterface: CValuesRef<*>?): Int = memScoped { Clone(ppInterface?.getPointer(this)) }
    fun Next(cReqElem: UInt, ppInterface: CPointer<*>?, cRetElem: CPointer<*>?): Int = checkHresult(abiIEnumEventObject_4(ptr, cReqElem, ppInterface, cRetElem))
    fun Next(cReqElem: UInt, ppInterface: CValuesRef<*>?, cRetElem: CValuesRef<*>?): Int = memScoped { Next(cReqElem, ppInterface?.getPointer(this), cRetElem?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumEventObject_5(ptr))
    fun Skip(cSkipElem: UInt): Int = checkHresult(abiIEnumEventObject_6(ptr, cSkipElem))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4a07d63u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)
    }
}

interface IEnumEventObjectImpl {
    fun Clone(ppInterface: COpaquePointer?): Int
    fun Next(cReqElem: UInt, ppInterface: COpaquePointer?, cRetElem: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(cSkipElem: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4a07d63u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4a07d63u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumEventObjectImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumEventObjectImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumEventObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumEventObjectImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEventClass_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventClass(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EventClassID(pbstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventClass_7(ptr, pbstrEventClassID))
    fun get_EventClassID(pbstrEventClassID: CValuesRef<*>?): Int = memScoped { get_EventClassID(pbstrEventClassID?.getPointer(this)) }
    fun put_EventClassID(bstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventClass_8(ptr, bstrEventClassID))
    fun put_EventClassID(bstrEventClassID: CValuesRef<*>?): Int = memScoped { put_EventClassID(bstrEventClassID?.getPointer(this)) }
    fun get_EventClassName(pbstrEventClassName: CPointer<*>?): Int = checkHresult(abiIEventClass_9(ptr, pbstrEventClassName))
    fun get_EventClassName(pbstrEventClassName: CValuesRef<*>?): Int = memScoped { get_EventClassName(pbstrEventClassName?.getPointer(this)) }
    fun put_EventClassName(bstrEventClassName: CPointer<*>?): Int = checkHresult(abiIEventClass_10(ptr, bstrEventClassName))
    fun put_EventClassName(bstrEventClassName: CValuesRef<*>?): Int = memScoped { put_EventClassName(bstrEventClassName?.getPointer(this)) }
    fun get_OwnerSID(pbstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventClass_11(ptr, pbstrOwnerSID))
    fun get_OwnerSID(pbstrOwnerSID: CValuesRef<*>?): Int = memScoped { get_OwnerSID(pbstrOwnerSID?.getPointer(this)) }
    fun put_OwnerSID(bstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventClass_12(ptr, bstrOwnerSID))
    fun put_OwnerSID(bstrOwnerSID: CValuesRef<*>?): Int = memScoped { put_OwnerSID(bstrOwnerSID?.getPointer(this)) }
    fun get_FiringInterfaceID(pbstrFiringInterfaceID: CPointer<*>?): Int = checkHresult(abiIEventClass_13(ptr, pbstrFiringInterfaceID))
    fun get_FiringInterfaceID(pbstrFiringInterfaceID: CValuesRef<*>?): Int = memScoped { get_FiringInterfaceID(pbstrFiringInterfaceID?.getPointer(this)) }
    fun put_FiringInterfaceID(bstrFiringInterfaceID: CPointer<*>?): Int = checkHresult(abiIEventClass_14(ptr, bstrFiringInterfaceID))
    fun put_FiringInterfaceID(bstrFiringInterfaceID: CValuesRef<*>?): Int = memScoped { put_FiringInterfaceID(bstrFiringInterfaceID?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIEventClass_15(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIEventClass_16(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_CustomConfigCLSID(pbstrCustomConfigCLSID: CPointer<*>?): Int = checkHresult(abiIEventClass_17(ptr, pbstrCustomConfigCLSID))
    fun get_CustomConfigCLSID(pbstrCustomConfigCLSID: CValuesRef<*>?): Int = memScoped { get_CustomConfigCLSID(pbstrCustomConfigCLSID?.getPointer(this)) }
    fun put_CustomConfigCLSID(bstrCustomConfigCLSID: CPointer<*>?): Int = checkHresult(abiIEventClass_18(ptr, bstrCustomConfigCLSID))
    fun put_CustomConfigCLSID(bstrCustomConfigCLSID: CValuesRef<*>?): Int = memScoped { put_CustomConfigCLSID(bstrCustomConfigCLSID?.getPointer(this)) }
    fun get_TypeLib(pbstrTypeLib: CPointer<*>?): Int = checkHresult(abiIEventClass_19(ptr, pbstrTypeLib))
    fun get_TypeLib(pbstrTypeLib: CValuesRef<*>?): Int = memScoped { get_TypeLib(pbstrTypeLib?.getPointer(this)) }
    fun put_TypeLib(bstrTypeLib: CPointer<*>?): Int = checkHresult(abiIEventClass_20(ptr, bstrTypeLib))
    fun put_TypeLib(bstrTypeLib: CValuesRef<*>?): Int = memScoped { put_TypeLib(bstrTypeLib?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb2b72a0u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL)
    }
}

interface IEventClassImpl : windows.win32.system.com.IDispatchImpl {
    fun get_EventClassID(pbstrEventClassID: COpaquePointer?): Int
    fun put_EventClassID(bstrEventClassID: COpaquePointer?): Int
    fun get_EventClassName(pbstrEventClassName: COpaquePointer?): Int
    fun put_EventClassName(bstrEventClassName: COpaquePointer?): Int
    fun get_OwnerSID(pbstrOwnerSID: COpaquePointer?): Int
    fun put_OwnerSID(bstrOwnerSID: COpaquePointer?): Int
    fun get_FiringInterfaceID(pbstrFiringInterfaceID: COpaquePointer?): Int
    fun put_FiringInterfaceID(bstrFiringInterfaceID: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_CustomConfigCLSID(pbstrCustomConfigCLSID: COpaquePointer?): Int
    fun put_CustomConfigCLSID(bstrCustomConfigCLSID: COpaquePointer?): Int
    fun get_TypeLib(pbstrTypeLib: COpaquePointer?): Int
    fun put_TypeLib(bstrTypeLib: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb2b72a0u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb2b72a0u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_EventClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_EventClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_FiringInterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_FiringInterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_CustomConfigCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_CustomConfigCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).get_TypeLib(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClassImpl).put_TypeLib(a0) } },
            ))
        }
    }
}

private fun abiIEventClass2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEventClass2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventClass2_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IEventClass2(ptr: COpaquePointer) : IEventClass(ptr) {
    fun get_PublisherID(pbstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventClass2_21(ptr, pbstrPublisherID))
    fun get_PublisherID(pbstrPublisherID: CValuesRef<*>?): Int = memScoped { get_PublisherID(pbstrPublisherID?.getPointer(this)) }
    fun put_PublisherID(bstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventClass2_22(ptr, bstrPublisherID))
    fun put_PublisherID(bstrPublisherID: CValuesRef<*>?): Int = memScoped { put_PublisherID(bstrPublisherID?.getPointer(this)) }
    fun get_MultiInterfacePublisherFilterCLSID(pbstrPubFilCLSID: CPointer<*>?): Int = checkHresult(abiIEventClass2_23(ptr, pbstrPubFilCLSID))
    fun get_MultiInterfacePublisherFilterCLSID(pbstrPubFilCLSID: CValuesRef<*>?): Int = memScoped { get_MultiInterfacePublisherFilterCLSID(pbstrPubFilCLSID?.getPointer(this)) }
    fun put_MultiInterfacePublisherFilterCLSID(bstrPubFilCLSID: CPointer<*>?): Int = checkHresult(abiIEventClass2_24(ptr, bstrPubFilCLSID))
    fun put_MultiInterfacePublisherFilterCLSID(bstrPubFilCLSID: CValuesRef<*>?): Int = memScoped { put_MultiInterfacePublisherFilterCLSID(bstrPubFilCLSID?.getPointer(this)) }
    fun get_AllowInprocActivation(pfAllowInprocActivation: CPointer<*>?): Int = checkHresult(abiIEventClass2_25(ptr, pfAllowInprocActivation))
    fun get_AllowInprocActivation(pfAllowInprocActivation: CValuesRef<*>?): Int = memScoped { get_AllowInprocActivation(pfAllowInprocActivation?.getPointer(this)) }
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int = checkHresult(abiIEventClass2_26(ptr, fAllowInprocActivation))
    fun get_FireInParallel(pfFireInParallel: CPointer<*>?): Int = checkHresult(abiIEventClass2_27(ptr, pfFireInParallel))
    fun get_FireInParallel(pfFireInParallel: CValuesRef<*>?): Int = memScoped { get_FireInParallel(pfFireInParallel?.getPointer(this)) }
    fun put_FireInParallel(fFireInParallel: Int): Int = checkHresult(abiIEventClass2_28(ptr, fFireInParallel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb2b72a1u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL)
    }
}

interface IEventClass2Impl : IEventClassImpl {
    fun get_PublisherID(pbstrPublisherID: COpaquePointer?): Int
    fun put_PublisherID(bstrPublisherID: COpaquePointer?): Int
    fun get_MultiInterfacePublisherFilterCLSID(pbstrPubFilCLSID: COpaquePointer?): Int
    fun put_MultiInterfacePublisherFilterCLSID(bstrPubFilCLSID: COpaquePointer?): Int
    fun get_AllowInprocActivation(pfAllowInprocActivation: COpaquePointer?): Int
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int
    fun get_FireInParallel(pfFireInParallel: COpaquePointer?): Int
    fun put_FireInParallel(fFireInParallel: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb2b72a1u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb2b72a1u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL), guidOf(0xfb2b72a0u, 0x7a68u, 0x11d1u, 0x88f90080c7d771bfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_EventClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_EventClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_FiringInterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_FiringInterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_CustomConfigCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_CustomConfigCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_TypeLib(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_TypeLib(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_MultiInterfacePublisherFilterCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).put_MultiInterfacePublisherFilterCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IEventClass2Impl).put_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventClass2Impl).get_FireInParallel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IEventClass2Impl).put_FireInParallel(a0) } },
            ))
        }
    }
}

private fun abiIEventControl_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEventControl_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIEventControl_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IEventControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SetPublisherFilter(methodName: CPointer<*>?, pPublisherFilter: CPointer<*>?): Int = checkHresult(abiIEventControl_7(ptr, methodName, pPublisherFilter))
    fun SetPublisherFilter(methodName: CValuesRef<*>?, pPublisherFilter: CValuesRef<*>?): Int = memScoped { SetPublisherFilter(methodName?.getPointer(this), pPublisherFilter?.getPointer(this)) }
    fun get_AllowInprocActivation(pfAllowInprocActivation: CPointer<*>?): Int = checkHresult(abiIEventControl_8(ptr, pfAllowInprocActivation))
    fun get_AllowInprocActivation(pfAllowInprocActivation: CValuesRef<*>?): Int = memScoped { get_AllowInprocActivation(pfAllowInprocActivation?.getPointer(this)) }
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int = checkHresult(abiIEventControl_9(ptr, fAllowInprocActivation))
    fun GetSubscriptions(methodName: CPointer<*>?, optionalCriteria: CPointer<*>?, optionalErrorIndex: CPointer<*>?, ppCollection: CPointer<*>?): Int = checkHresult(abiIEventControl_10(ptr, methodName, optionalCriteria, optionalErrorIndex, ppCollection))
    fun GetSubscriptions(methodName: CValuesRef<*>?, optionalCriteria: CValuesRef<*>?, optionalErrorIndex: CValuesRef<*>?, ppCollection: CValuesRef<*>?): Int = memScoped { GetSubscriptions(methodName?.getPointer(this), optionalCriteria?.getPointer(this), optionalErrorIndex?.getPointer(this), ppCollection?.getPointer(this)) }
    fun SetDefaultQuery(methodName: CPointer<*>?, criteria: CPointer<*>?, errorIndex: CPointer<*>?): Int = checkHresult(abiIEventControl_11(ptr, methodName, criteria, errorIndex))
    fun SetDefaultQuery(methodName: CValuesRef<*>?, criteria: CValuesRef<*>?, errorIndex: CValuesRef<*>?): Int = memScoped { SetDefaultQuery(methodName?.getPointer(this), criteria?.getPointer(this), errorIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x343e2f4u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL)
    }
}

interface IEventControlImpl : windows.win32.system.com.IDispatchImpl {
    fun SetPublisherFilter(methodName: COpaquePointer?, pPublisherFilter: COpaquePointer?): Int
    fun get_AllowInprocActivation(pfAllowInprocActivation: COpaquePointer?): Int
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int
    fun GetSubscriptions(methodName: COpaquePointer?, optionalCriteria: COpaquePointer?, optionalErrorIndex: COpaquePointer?, ppCollection: COpaquePointer?): Int
    fun SetDefaultQuery(methodName: COpaquePointer?, criteria: COpaquePointer?, errorIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x343e2f4u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x343e2f4u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).SetPublisherFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).get_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IEventControlImpl).put_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).GetSubscriptions(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEventControlImpl).SetDefaultQuery(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIEventObjectChange_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEventObjectChange_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEventObjectChange_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IEventObjectChange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ChangedSubscription(changeType: Int, bstrSubscriptionID: CPointer<*>?): Int = checkHresult(abiIEventObjectChange_3(ptr, changeType, bstrSubscriptionID))
    fun ChangedSubscription(changeType: Int, bstrSubscriptionID: CValuesRef<*>?): Int = memScoped { ChangedSubscription(changeType, bstrSubscriptionID?.getPointer(this)) }
    fun ChangedEventClass(changeType: Int, bstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventObjectChange_4(ptr, changeType, bstrEventClassID))
    fun ChangedEventClass(changeType: Int, bstrEventClassID: CValuesRef<*>?): Int = memScoped { ChangedEventClass(changeType, bstrEventClassID?.getPointer(this)) }
    fun ChangedPublisher(changeType: Int, bstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventObjectChange_5(ptr, changeType, bstrPublisherID))
    fun ChangedPublisher(changeType: Int, bstrPublisherID: CValuesRef<*>?): Int = memScoped { ChangedPublisher(changeType, bstrPublisherID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4a07d70u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)
    }
}

interface IEventObjectChangeImpl {
    fun ChangedSubscription(changeType: Int, bstrSubscriptionID: COpaquePointer?): Int
    fun ChangedEventClass(changeType: Int, bstrEventClassID: COpaquePointer?): Int
    fun ChangedPublisher(changeType: Int, bstrPublisherID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4a07d70u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4a07d70u, 0x2e25u, 0x11d1u, 0x996400c04fbbb345uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IEventObjectChangeImpl).ChangedSubscription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IEventObjectChangeImpl).ChangedEventClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IEventObjectChangeImpl).ChangedPublisher(a0, a1) } },
            ))
        }
    }
}

private fun abiIEventObjectChange2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventObjectChange2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventObjectChange2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ChangedSubscription(pInfo: CPointer<*>?): Int = checkHresult(abiIEventObjectChange2_3(ptr, pInfo))
    fun ChangedSubscription(pInfo: CValuesRef<*>?): Int = memScoped { ChangedSubscription(pInfo?.getPointer(this)) }
    fun ChangedEventClass(pInfo: CPointer<*>?): Int = checkHresult(abiIEventObjectChange2_4(ptr, pInfo))
    fun ChangedEventClass(pInfo: CValuesRef<*>?): Int = memScoped { ChangedEventClass(pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7701a9c3u, 0xbd68u, 0x438fu, 0x83e067bf4f53a422uL)
    }
}

interface IEventObjectChange2Impl {
    fun ChangedSubscription(pInfo: COpaquePointer?): Int
    fun ChangedEventClass(pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7701a9c3u, 0xbd68u, 0x438fu, 0x83e067bf4f53a422uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7701a9c3u, 0xbd68u, 0x438fu, 0x83e067bf4f53a422uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectChange2Impl).ChangedSubscription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectChange2Impl).ChangedEventClass(a0) } },
            ))
        }
    }
}

private fun abiIEventObjectCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventObjectCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventObjectCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventObjectCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventObjectCollection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventObjectCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventObjectCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppUnkEnum: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_7(ptr, ppUnkEnum))
    fun get__NewEnum(ppUnkEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnkEnum?.getPointer(this)) }
    fun get_Item(objectID: CPointer<*>?, pItem: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_8(ptr, objectID, pItem))
    fun get_Item(objectID: CValuesRef<*>?, pItem: CValuesRef<*>?): Int = memScoped { get_Item(objectID?.getPointer(this), pItem?.getPointer(this)) }
    fun get_NewEnum(ppEnum: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_9(ptr, ppEnum))
    fun get_NewEnum(ppEnum: CValuesRef<*>?): Int = memScoped { get_NewEnum(ppEnum?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_10(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun Add(item: CPointer<*>?, objectID: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_11(ptr, item, objectID))
    fun Add(item: CValuesRef<*>?, objectID: CValuesRef<*>?): Int = memScoped { Add(item?.getPointer(this), objectID?.getPointer(this)) }
    fun Remove(objectID: CPointer<*>?): Int = checkHresult(abiIEventObjectCollection_12(ptr, objectID))
    fun Remove(objectID: CValuesRef<*>?): Int = memScoped { Remove(objectID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf89ac270u, 0xd4ebu, 0x11d1u, 0xb68200805fc79216uL)
    }
}

interface IEventObjectCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppUnkEnum: COpaquePointer?): Int
    fun get_Item(objectID: COpaquePointer?, pItem: COpaquePointer?): Int
    fun get_NewEnum(ppEnum: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int
    fun Add(item: COpaquePointer?, objectID: COpaquePointer?): Int
    fun Remove(objectID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf89ac270u, 0xd4ebu, 0x11d1u, 0xb68200805fc79216uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf89ac270u, 0xd4ebu, 0x11d1u, 0xb68200805fc79216uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).get_NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventObjectCollectionImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiIEventProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(propertyName: CPointer<*>?): Int = checkHresult(abiIEventProperty_7(ptr, propertyName))
    fun get_Name(propertyName: CValuesRef<*>?): Int = memScoped { get_Name(propertyName?.getPointer(this)) }
    fun put_Name(propertyName: CPointer<*>?): Int = checkHresult(abiIEventProperty_8(ptr, propertyName))
    fun put_Name(propertyName: CValuesRef<*>?): Int = memScoped { put_Name(propertyName?.getPointer(this)) }
    fun get_Value(propertyValue: CPointer<*>?): Int = checkHresult(abiIEventProperty_9(ptr, propertyValue))
    fun get_Value(propertyValue: CValuesRef<*>?): Int = memScoped { get_Value(propertyValue?.getPointer(this)) }
    fun put_Value(propertyValue: CPointer<*>?): Int = checkHresult(abiIEventProperty_10(ptr, propertyValue))
    fun put_Value(propertyValue: CValuesRef<*>?): Int = memScoped { put_Value(propertyValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda538ee2u, 0xf4deu, 0x11d1u, 0xb6bb00805fc79216uL)
    }
}

interface IEventPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(propertyName: COpaquePointer?): Int
    fun put_Name(propertyName: COpaquePointer?): Int
    fun get_Value(propertyValue: COpaquePointer?): Int
    fun put_Value(propertyValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda538ee2u, 0xf4deu, 0x11d1u, 0xb6bb00805fc79216uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda538ee2u, 0xf4deu, 0x11d1u, 0xb6bb00805fc79216uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPropertyImpl).put_Value(a0) } },
            ))
        }
    }
}

private fun abiIEventPublisher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventPublisher_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventPublisher_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventPublisher_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventPublisher(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PublisherID(pbstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventPublisher_7(ptr, pbstrPublisherID))
    fun get_PublisherID(pbstrPublisherID: CValuesRef<*>?): Int = memScoped { get_PublisherID(pbstrPublisherID?.getPointer(this)) }
    fun put_PublisherID(bstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventPublisher_8(ptr, bstrPublisherID))
    fun put_PublisherID(bstrPublisherID: CValuesRef<*>?): Int = memScoped { put_PublisherID(bstrPublisherID?.getPointer(this)) }
    fun get_PublisherName(pbstrPublisherName: CPointer<*>?): Int = checkHresult(abiIEventPublisher_9(ptr, pbstrPublisherName))
    fun get_PublisherName(pbstrPublisherName: CValuesRef<*>?): Int = memScoped { get_PublisherName(pbstrPublisherName?.getPointer(this)) }
    fun put_PublisherName(bstrPublisherName: CPointer<*>?): Int = checkHresult(abiIEventPublisher_10(ptr, bstrPublisherName))
    fun put_PublisherName(bstrPublisherName: CValuesRef<*>?): Int = memScoped { put_PublisherName(bstrPublisherName?.getPointer(this)) }
    fun get_PublisherType(pbstrPublisherType: CPointer<*>?): Int = checkHresult(abiIEventPublisher_11(ptr, pbstrPublisherType))
    fun get_PublisherType(pbstrPublisherType: CValuesRef<*>?): Int = memScoped { get_PublisherType(pbstrPublisherType?.getPointer(this)) }
    fun put_PublisherType(bstrPublisherType: CPointer<*>?): Int = checkHresult(abiIEventPublisher_12(ptr, bstrPublisherType))
    fun put_PublisherType(bstrPublisherType: CValuesRef<*>?): Int = memScoped { put_PublisherType(bstrPublisherType?.getPointer(this)) }
    fun get_OwnerSID(pbstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventPublisher_13(ptr, pbstrOwnerSID))
    fun get_OwnerSID(pbstrOwnerSID: CValuesRef<*>?): Int = memScoped { get_OwnerSID(pbstrOwnerSID?.getPointer(this)) }
    fun put_OwnerSID(bstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventPublisher_14(ptr, bstrOwnerSID))
    fun put_OwnerSID(bstrOwnerSID: CValuesRef<*>?): Int = memScoped { put_OwnerSID(bstrOwnerSID?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIEventPublisher_15(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIEventPublisher_16(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun GetDefaultProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventPublisher_17(ptr, bstrPropertyName, propertyValue))
    fun GetDefaultProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { GetDefaultProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun PutDefaultProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventPublisher_18(ptr, bstrPropertyName, propertyValue))
    fun PutDefaultProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { PutDefaultProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun RemoveDefaultProperty(bstrPropertyName: CPointer<*>?): Int = checkHresult(abiIEventPublisher_19(ptr, bstrPropertyName))
    fun RemoveDefaultProperty(bstrPropertyName: CValuesRef<*>?): Int = memScoped { RemoveDefaultProperty(bstrPropertyName?.getPointer(this)) }
    fun GetDefaultPropertyCollection(collection: CPointer<*>?): Int = checkHresult(abiIEventPublisher_20(ptr, collection))
    fun GetDefaultPropertyCollection(collection: CValuesRef<*>?): Int = memScoped { GetDefaultPropertyCollection(collection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe341516bu, 0x2e32u, 0x11d1u, 0x996400c04fbbb345uL)
    }
}

interface IEventPublisherImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PublisherID(pbstrPublisherID: COpaquePointer?): Int
    fun put_PublisherID(bstrPublisherID: COpaquePointer?): Int
    fun get_PublisherName(pbstrPublisherName: COpaquePointer?): Int
    fun put_PublisherName(bstrPublisherName: COpaquePointer?): Int
    fun get_PublisherType(pbstrPublisherType: COpaquePointer?): Int
    fun put_PublisherType(bstrPublisherType: COpaquePointer?): Int
    fun get_OwnerSID(pbstrOwnerSID: COpaquePointer?): Int
    fun put_OwnerSID(bstrOwnerSID: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun GetDefaultProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun PutDefaultProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun RemoveDefaultProperty(bstrPropertyName: COpaquePointer?): Int
    fun GetDefaultPropertyCollection(collection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe341516bu, 0x2e32u, 0x11d1u, 0x996400c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe341516bu, 0x2e32u, 0x11d1u, 0x996400c04fbbb345uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).get_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).put_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).get_PublisherName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).put_PublisherName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).get_PublisherType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).put_PublisherType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).get_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).put_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).GetDefaultProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).PutDefaultProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).RemoveDefaultProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventPublisherImpl).GetDefaultPropertyCollection(a0) } },
            ))
        }
    }
}

private fun abiIEventSubscription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEventSubscription_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEventSubscription_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventSubscription_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventSubscription_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventSubscription_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventSubscription_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSubscription_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEventSubscription(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SubscriptionID(pbstrSubscriptionID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_7(ptr, pbstrSubscriptionID))
    fun get_SubscriptionID(pbstrSubscriptionID: CValuesRef<*>?): Int = memScoped { get_SubscriptionID(pbstrSubscriptionID?.getPointer(this)) }
    fun put_SubscriptionID(bstrSubscriptionID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_8(ptr, bstrSubscriptionID))
    fun put_SubscriptionID(bstrSubscriptionID: CValuesRef<*>?): Int = memScoped { put_SubscriptionID(bstrSubscriptionID?.getPointer(this)) }
    fun get_SubscriptionName(pbstrSubscriptionName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_9(ptr, pbstrSubscriptionName))
    fun get_SubscriptionName(pbstrSubscriptionName: CValuesRef<*>?): Int = memScoped { get_SubscriptionName(pbstrSubscriptionName?.getPointer(this)) }
    fun put_SubscriptionName(bstrSubscriptionName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_10(ptr, bstrSubscriptionName))
    fun put_SubscriptionName(bstrSubscriptionName: CValuesRef<*>?): Int = memScoped { put_SubscriptionName(bstrSubscriptionName?.getPointer(this)) }
    fun get_PublisherID(pbstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_11(ptr, pbstrPublisherID))
    fun get_PublisherID(pbstrPublisherID: CValuesRef<*>?): Int = memScoped { get_PublisherID(pbstrPublisherID?.getPointer(this)) }
    fun put_PublisherID(bstrPublisherID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_12(ptr, bstrPublisherID))
    fun put_PublisherID(bstrPublisherID: CValuesRef<*>?): Int = memScoped { put_PublisherID(bstrPublisherID?.getPointer(this)) }
    fun get_EventClassID(pbstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_13(ptr, pbstrEventClassID))
    fun get_EventClassID(pbstrEventClassID: CValuesRef<*>?): Int = memScoped { get_EventClassID(pbstrEventClassID?.getPointer(this)) }
    fun put_EventClassID(bstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_14(ptr, bstrEventClassID))
    fun put_EventClassID(bstrEventClassID: CValuesRef<*>?): Int = memScoped { put_EventClassID(bstrEventClassID?.getPointer(this)) }
    fun get_MethodName(pbstrMethodName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_15(ptr, pbstrMethodName))
    fun get_MethodName(pbstrMethodName: CValuesRef<*>?): Int = memScoped { get_MethodName(pbstrMethodName?.getPointer(this)) }
    fun put_MethodName(bstrMethodName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_16(ptr, bstrMethodName))
    fun put_MethodName(bstrMethodName: CValuesRef<*>?): Int = memScoped { put_MethodName(bstrMethodName?.getPointer(this)) }
    fun get_SubscriberCLSID(pbstrSubscriberCLSID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_17(ptr, pbstrSubscriberCLSID))
    fun get_SubscriberCLSID(pbstrSubscriberCLSID: CValuesRef<*>?): Int = memScoped { get_SubscriberCLSID(pbstrSubscriberCLSID?.getPointer(this)) }
    fun put_SubscriberCLSID(bstrSubscriberCLSID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_18(ptr, bstrSubscriberCLSID))
    fun put_SubscriberCLSID(bstrSubscriberCLSID: CValuesRef<*>?): Int = memScoped { put_SubscriberCLSID(bstrSubscriberCLSID?.getPointer(this)) }
    fun get_SubscriberInterface(ppSubscriberInterface: CPointer<*>?): Int = checkHresult(abiIEventSubscription_19(ptr, ppSubscriberInterface))
    fun get_SubscriberInterface(ppSubscriberInterface: CValuesRef<*>?): Int = memScoped { get_SubscriberInterface(ppSubscriberInterface?.getPointer(this)) }
    fun put_SubscriberInterface(pSubscriberInterface: CPointer<*>?): Int = checkHresult(abiIEventSubscription_20(ptr, pSubscriberInterface))
    fun put_SubscriberInterface(pSubscriberInterface: CValuesRef<*>?): Int = memScoped { put_SubscriberInterface(pSubscriberInterface?.getPointer(this)) }
    fun get_PerUser(pfPerUser: CPointer<*>?): Int = checkHresult(abiIEventSubscription_21(ptr, pfPerUser))
    fun get_PerUser(pfPerUser: CValuesRef<*>?): Int = memScoped { get_PerUser(pfPerUser?.getPointer(this)) }
    fun put_PerUser(fPerUser: Int): Int = checkHresult(abiIEventSubscription_22(ptr, fPerUser))
    fun get_OwnerSID(pbstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_23(ptr, pbstrOwnerSID))
    fun get_OwnerSID(pbstrOwnerSID: CValuesRef<*>?): Int = memScoped { get_OwnerSID(pbstrOwnerSID?.getPointer(this)) }
    fun put_OwnerSID(bstrOwnerSID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_24(ptr, bstrOwnerSID))
    fun put_OwnerSID(bstrOwnerSID: CValuesRef<*>?): Int = memScoped { put_OwnerSID(bstrOwnerSID?.getPointer(this)) }
    fun get_Enabled(pfEnabled: CPointer<*>?): Int = checkHresult(abiIEventSubscription_25(ptr, pfEnabled))
    fun get_Enabled(pfEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pfEnabled?.getPointer(this)) }
    fun put_Enabled(fEnabled: Int): Int = checkHresult(abiIEventSubscription_26(ptr, fEnabled))
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIEventSubscription_27(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIEventSubscription_28(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_MachineName(pbstrMachineName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_29(ptr, pbstrMachineName))
    fun get_MachineName(pbstrMachineName: CValuesRef<*>?): Int = memScoped { get_MachineName(pbstrMachineName?.getPointer(this)) }
    fun put_MachineName(bstrMachineName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_30(ptr, bstrMachineName))
    fun put_MachineName(bstrMachineName: CValuesRef<*>?): Int = memScoped { put_MachineName(bstrMachineName?.getPointer(this)) }
    fun GetPublisherProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventSubscription_31(ptr, bstrPropertyName, propertyValue))
    fun GetPublisherProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { GetPublisherProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun PutPublisherProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventSubscription_32(ptr, bstrPropertyName, propertyValue))
    fun PutPublisherProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { PutPublisherProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun RemovePublisherProperty(bstrPropertyName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_33(ptr, bstrPropertyName))
    fun RemovePublisherProperty(bstrPropertyName: CValuesRef<*>?): Int = memScoped { RemovePublisherProperty(bstrPropertyName?.getPointer(this)) }
    fun GetPublisherPropertyCollection(collection: CPointer<*>?): Int = checkHresult(abiIEventSubscription_34(ptr, collection))
    fun GetPublisherPropertyCollection(collection: CValuesRef<*>?): Int = memScoped { GetPublisherPropertyCollection(collection?.getPointer(this)) }
    fun GetSubscriberProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventSubscription_35(ptr, bstrPropertyName, propertyValue))
    fun GetSubscriberProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { GetSubscriberProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun PutSubscriberProperty(bstrPropertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIEventSubscription_36(ptr, bstrPropertyName, propertyValue))
    fun PutSubscriberProperty(bstrPropertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { PutSubscriberProperty(bstrPropertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun RemoveSubscriberProperty(bstrPropertyName: CPointer<*>?): Int = checkHresult(abiIEventSubscription_37(ptr, bstrPropertyName))
    fun RemoveSubscriberProperty(bstrPropertyName: CValuesRef<*>?): Int = memScoped { RemoveSubscriberProperty(bstrPropertyName?.getPointer(this)) }
    fun GetSubscriberPropertyCollection(collection: CPointer<*>?): Int = checkHresult(abiIEventSubscription_38(ptr, collection))
    fun GetSubscriberPropertyCollection(collection: CValuesRef<*>?): Int = memScoped { GetSubscriberPropertyCollection(collection?.getPointer(this)) }
    fun get_InterfaceID(pbstrInterfaceID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_39(ptr, pbstrInterfaceID))
    fun get_InterfaceID(pbstrInterfaceID: CValuesRef<*>?): Int = memScoped { get_InterfaceID(pbstrInterfaceID?.getPointer(this)) }
    fun put_InterfaceID(bstrInterfaceID: CPointer<*>?): Int = checkHresult(abiIEventSubscription_40(ptr, bstrInterfaceID))
    fun put_InterfaceID(bstrInterfaceID: CValuesRef<*>?): Int = memScoped { put_InterfaceID(bstrInterfaceID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a6b0e15u, 0x2e38u, 0x11d1u, 0x996500c04fbbb345uL)
    }
}

interface IEventSubscriptionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SubscriptionID(pbstrSubscriptionID: COpaquePointer?): Int
    fun put_SubscriptionID(bstrSubscriptionID: COpaquePointer?): Int
    fun get_SubscriptionName(pbstrSubscriptionName: COpaquePointer?): Int
    fun put_SubscriptionName(bstrSubscriptionName: COpaquePointer?): Int
    fun get_PublisherID(pbstrPublisherID: COpaquePointer?): Int
    fun put_PublisherID(bstrPublisherID: COpaquePointer?): Int
    fun get_EventClassID(pbstrEventClassID: COpaquePointer?): Int
    fun put_EventClassID(bstrEventClassID: COpaquePointer?): Int
    fun get_MethodName(pbstrMethodName: COpaquePointer?): Int
    fun put_MethodName(bstrMethodName: COpaquePointer?): Int
    fun get_SubscriberCLSID(pbstrSubscriberCLSID: COpaquePointer?): Int
    fun put_SubscriberCLSID(bstrSubscriberCLSID: COpaquePointer?): Int
    fun get_SubscriberInterface(ppSubscriberInterface: COpaquePointer?): Int
    fun put_SubscriberInterface(pSubscriberInterface: COpaquePointer?): Int
    fun get_PerUser(pfPerUser: COpaquePointer?): Int
    fun put_PerUser(fPerUser: Int): Int
    fun get_OwnerSID(pbstrOwnerSID: COpaquePointer?): Int
    fun put_OwnerSID(bstrOwnerSID: COpaquePointer?): Int
    fun get_Enabled(pfEnabled: COpaquePointer?): Int
    fun put_Enabled(fEnabled: Int): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_MachineName(pbstrMachineName: COpaquePointer?): Int
    fun put_MachineName(bstrMachineName: COpaquePointer?): Int
    fun GetPublisherProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun PutPublisherProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun RemovePublisherProperty(bstrPropertyName: COpaquePointer?): Int
    fun GetPublisherPropertyCollection(collection: COpaquePointer?): Int
    fun GetSubscriberProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun PutSubscriberProperty(bstrPropertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun RemoveSubscriberProperty(bstrPropertyName: COpaquePointer?): Int
    fun GetSubscriberPropertyCollection(collection: COpaquePointer?): Int
    fun get_InterfaceID(pbstrInterfaceID: COpaquePointer?): Int
    fun put_InterfaceID(bstrInterfaceID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a6b0e15u, 0x2e38u, 0x11d1u, 0x996500c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a6b0e15u, 0x2e38u, 0x11d1u, 0x996500c04fbbb345uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_SubscriptionID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_SubscriptionID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_SubscriptionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_SubscriptionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_EventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_MethodName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_MethodName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_SubscriberCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_SubscriberCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_SubscriberInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_SubscriberInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_PerUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IEventSubscriptionImpl).put_PerUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_OwnerSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IEventSubscriptionImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_MachineName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_MachineName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetPublisherProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).PutPublisherProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).RemovePublisherProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetPublisherPropertyCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetSubscriberProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).PutSubscriberProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).RemoveSubscriberProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).GetSubscriberPropertyCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).get_InterfaceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSubscriptionImpl).put_InterfaceID(a0) } },
            ))
        }
    }
}

private fun abiIEventSystem_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIEventSystem_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEventSystem_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEventSystem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEventSystem_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIEventSystem_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IEventSystem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Query(progID: CPointer<*>?, queryCriteria: CPointer<*>?, errorIndex: CPointer<*>?, ppInterface: CPointer<*>?): Int = checkHresult(abiIEventSystem_7(ptr, progID, queryCriteria, errorIndex, ppInterface))
    fun Query(progID: CValuesRef<*>?, queryCriteria: CValuesRef<*>?, errorIndex: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { Query(progID?.getPointer(this), queryCriteria?.getPointer(this), errorIndex?.getPointer(this), ppInterface?.getPointer(this)) }
    fun Store(ProgID: CPointer<*>?, pInterface: CPointer<*>?): Int = checkHresult(abiIEventSystem_8(ptr, ProgID, pInterface))
    fun Store(ProgID: CValuesRef<*>?, pInterface: CValuesRef<*>?): Int = memScoped { Store(ProgID?.getPointer(this), pInterface?.getPointer(this)) }
    fun Remove(progID: CPointer<*>?, queryCriteria: CPointer<*>?, errorIndex: CPointer<*>?): Int = checkHresult(abiIEventSystem_9(ptr, progID, queryCriteria, errorIndex))
    fun Remove(progID: CValuesRef<*>?, queryCriteria: CValuesRef<*>?, errorIndex: CValuesRef<*>?): Int = memScoped { Remove(progID?.getPointer(this), queryCriteria?.getPointer(this), errorIndex?.getPointer(this)) }
    fun get_EventObjectChangeEventClassID(pbstrEventClassID: CPointer<*>?): Int = checkHresult(abiIEventSystem_10(ptr, pbstrEventClassID))
    fun get_EventObjectChangeEventClassID(pbstrEventClassID: CValuesRef<*>?): Int = memScoped { get_EventObjectChangeEventClassID(pbstrEventClassID?.getPointer(this)) }
    fun QueryS(progID: CPointer<*>?, queryCriteria: CPointer<*>?, ppInterface: CPointer<*>?): Int = checkHresult(abiIEventSystem_11(ptr, progID, queryCriteria, ppInterface))
    fun QueryS(progID: CValuesRef<*>?, queryCriteria: CValuesRef<*>?, ppInterface: CValuesRef<*>?): Int = memScoped { QueryS(progID?.getPointer(this), queryCriteria?.getPointer(this), ppInterface?.getPointer(this)) }
    fun RemoveS(progID: CPointer<*>?, queryCriteria: CPointer<*>?): Int = checkHresult(abiIEventSystem_12(ptr, progID, queryCriteria))
    fun RemoveS(progID: CValuesRef<*>?, queryCriteria: CValuesRef<*>?): Int = memScoped { RemoveS(progID?.getPointer(this), queryCriteria?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e14fb9fu, 0x2e22u, 0x11d1u, 0x996400c04fbbb345uL)
    }
}

interface IEventSystemImpl : windows.win32.system.com.IDispatchImpl {
    fun Query(progID: COpaquePointer?, queryCriteria: COpaquePointer?, errorIndex: COpaquePointer?, ppInterface: COpaquePointer?): Int
    fun Store(ProgID: COpaquePointer?, pInterface: COpaquePointer?): Int
    fun Remove(progID: COpaquePointer?, queryCriteria: COpaquePointer?, errorIndex: COpaquePointer?): Int
    fun get_EventObjectChangeEventClassID(pbstrEventClassID: COpaquePointer?): Int
    fun QueryS(progID: COpaquePointer?, queryCriteria: COpaquePointer?, ppInterface: COpaquePointer?): Int
    fun RemoveS(progID: COpaquePointer?, queryCriteria: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e14fb9fu, 0x2e22u, 0x11d1u, 0x996400c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e14fb9fu, 0x2e22u, 0x11d1u, 0x996400c04fbbb345uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).Query(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).Store(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).Remove(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).get_EventObjectChangeEventClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).QueryS(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEventSystemImpl).RemoveS(a0, a1) } },
            ))
        }
    }
}

private fun abiIFiringControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFiringControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun FireSubscription(subscription: CPointer<*>?): Int = checkHresult(abiIFiringControl_7(ptr, subscription))
    fun FireSubscription(subscription: CValuesRef<*>?): Int = memScoped { FireSubscription(subscription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0498c93u, 0x4efeu, 0x11d1u, 0x997100c04fbbb345uL)
    }
}

interface IFiringControlImpl : windows.win32.system.com.IDispatchImpl {
    fun FireSubscription(subscription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0498c93u, 0x4efeu, 0x11d1u, 0x997100c04fbbb345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0498c93u, 0x4efeu, 0x11d1u, 0x997100c04fbbb345uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFiringControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFiringControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFiringControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFiringControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFiringControlImpl).FireSubscription(a0) } },
            ))
        }
    }
}

private fun abiIMultiInterfaceEventControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiInterfaceEventControl_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMultiInterfaceEventControl_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMultiInterfaceEventControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiInterfaceEventControl_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMultiInterfaceEventControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiInterfaceEventControl_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IMultiInterfaceEventControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMultiInterfacePublisherFilter(classFilter: CPointer<*>?): Int = checkHresult(abiIMultiInterfaceEventControl_3(ptr, classFilter))
    fun SetMultiInterfacePublisherFilter(classFilter: CValuesRef<*>?): Int = memScoped { SetMultiInterfacePublisherFilter(classFilter?.getPointer(this)) }
    fun GetSubscriptions(eventIID: CPointer<*>?, bstrMethodName: CPointer<*>?, optionalCriteria: CPointer<*>?, optionalErrorIndex: CPointer<*>?, ppCollection: CPointer<*>?): Int = checkHresult(abiIMultiInterfaceEventControl_4(ptr, eventIID, bstrMethodName, optionalCriteria, optionalErrorIndex, ppCollection))
    fun GetSubscriptions(eventIID: CValuesRef<*>?, bstrMethodName: CValuesRef<*>?, optionalCriteria: CValuesRef<*>?, optionalErrorIndex: CValuesRef<*>?, ppCollection: CValuesRef<*>?): Int = memScoped { GetSubscriptions(eventIID?.getPointer(this), bstrMethodName?.getPointer(this), optionalCriteria?.getPointer(this), optionalErrorIndex?.getPointer(this), ppCollection?.getPointer(this)) }
    fun SetDefaultQuery(eventIID: CPointer<*>?, bstrMethodName: CPointer<*>?, bstrCriteria: CPointer<*>?, errorIndex: CPointer<*>?): Int = checkHresult(abiIMultiInterfaceEventControl_5(ptr, eventIID, bstrMethodName, bstrCriteria, errorIndex))
    fun SetDefaultQuery(eventIID: CValuesRef<*>?, bstrMethodName: CValuesRef<*>?, bstrCriteria: CValuesRef<*>?, errorIndex: CValuesRef<*>?): Int = memScoped { SetDefaultQuery(eventIID?.getPointer(this), bstrMethodName?.getPointer(this), bstrCriteria?.getPointer(this), errorIndex?.getPointer(this)) }
    fun get_AllowInprocActivation(pfAllowInprocActivation: CPointer<*>?): Int = checkHresult(abiIMultiInterfaceEventControl_6(ptr, pfAllowInprocActivation))
    fun get_AllowInprocActivation(pfAllowInprocActivation: CValuesRef<*>?): Int = memScoped { get_AllowInprocActivation(pfAllowInprocActivation?.getPointer(this)) }
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int = checkHresult(abiIMultiInterfaceEventControl_7(ptr, fAllowInprocActivation))
    fun get_FireInParallel(pfFireInParallel: CPointer<*>?): Int = checkHresult(abiIMultiInterfaceEventControl_8(ptr, pfFireInParallel))
    fun get_FireInParallel(pfFireInParallel: CValuesRef<*>?): Int = memScoped { get_FireInParallel(pfFireInParallel?.getPointer(this)) }
    fun put_FireInParallel(fFireInParallel: Int): Int = checkHresult(abiIMultiInterfaceEventControl_9(ptr, fFireInParallel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x343e2f5u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL)
    }
}

interface IMultiInterfaceEventControlImpl {
    fun SetMultiInterfacePublisherFilter(classFilter: COpaquePointer?): Int
    fun GetSubscriptions(eventIID: COpaquePointer?, bstrMethodName: COpaquePointer?, optionalCriteria: COpaquePointer?, optionalErrorIndex: COpaquePointer?, ppCollection: COpaquePointer?): Int
    fun SetDefaultQuery(eventIID: COpaquePointer?, bstrMethodName: COpaquePointer?, bstrCriteria: COpaquePointer?, errorIndex: COpaquePointer?): Int
    fun get_AllowInprocActivation(pfAllowInprocActivation: COpaquePointer?): Int
    fun put_AllowInprocActivation(fAllowInprocActivation: Int): Int
    fun get_FireInParallel(pfFireInParallel: COpaquePointer?): Int
    fun put_FireInParallel(fFireInParallel: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x343e2f5u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x343e2f5u, 0x86f6u, 0x11d1u, 0xb76000c04fb926afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiInterfaceEventControlImpl).SetMultiInterfacePublisherFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMultiInterfaceEventControlImpl).GetSubscriptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMultiInterfaceEventControlImpl).SetDefaultQuery(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiInterfaceEventControlImpl).get_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMultiInterfaceEventControlImpl).put_AllowInprocActivation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiInterfaceEventControlImpl).get_FireInParallel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMultiInterfaceEventControlImpl).put_FireInParallel(a0) } },
            ))
        }
    }
}

private fun abiIMultiInterfacePublisherFilter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiInterfacePublisherFilter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IMultiInterfacePublisherFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pEIC: CPointer<*>?): Int = checkHresult(abiIMultiInterfacePublisherFilter_3(ptr, pEIC))
    fun Initialize(pEIC: CValuesRef<*>?): Int = memScoped { Initialize(pEIC?.getPointer(this)) }
    fun PrepareToFire(iid: CPointer<*>?, methodName: CPointer<*>?, firingControl: CPointer<*>?): Int = checkHresult(abiIMultiInterfacePublisherFilter_4(ptr, iid, methodName, firingControl))
    fun PrepareToFire(iid: CValuesRef<*>?, methodName: CValuesRef<*>?, firingControl: CValuesRef<*>?): Int = memScoped { PrepareToFire(iid?.getPointer(this), methodName?.getPointer(this), firingControl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x465e5cc1u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)
    }
}

interface IMultiInterfacePublisherFilterImpl {
    fun Initialize(pEIC: COpaquePointer?): Int
    fun PrepareToFire(iid: COpaquePointer?, methodName: COpaquePointer?, firingControl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x465e5cc1u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x465e5cc1u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiInterfacePublisherFilterImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMultiInterfacePublisherFilterImpl).PrepareToFire(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPublisherFilter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPublisherFilter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPublisherFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(methodName: CPointer<*>?, dispUserDefined: CPointer<*>?): Int = checkHresult(abiIPublisherFilter_3(ptr, methodName, dispUserDefined))
    fun Initialize(methodName: CValuesRef<*>?, dispUserDefined: CValuesRef<*>?): Int = memScoped { Initialize(methodName?.getPointer(this), dispUserDefined?.getPointer(this)) }
    fun PrepareToFire(methodName: CPointer<*>?, firingControl: CPointer<*>?): Int = checkHresult(abiIPublisherFilter_4(ptr, methodName, firingControl))
    fun PrepareToFire(methodName: CValuesRef<*>?, firingControl: CValuesRef<*>?): Int = memScoped { PrepareToFire(methodName?.getPointer(this), firingControl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x465e5cc0u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)
    }
}

interface IPublisherFilterImpl {
    fun Initialize(methodName: COpaquePointer?, dispUserDefined: COpaquePointer?): Int
    fun PrepareToFire(methodName: COpaquePointer?, firingControl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x465e5cc0u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x465e5cc0u, 0x7b26u, 0x11d1u, 0x88fb0080c7d771bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPublisherFilterImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPublisherFilterImpl).PrepareToFire(a0, a1) } },
            ))
        }
    }
}

