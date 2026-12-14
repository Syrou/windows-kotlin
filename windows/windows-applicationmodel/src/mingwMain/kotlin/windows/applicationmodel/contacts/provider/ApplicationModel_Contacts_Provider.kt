@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.contacts.provider

import kotlinx.cinterop.*
import windows.runtime.*

object AddContactResult {
    const val Added: Int = 0
    const val AlreadyAdded: Int = 1
    const val Unavailable: Int = 2
}

private fun abiIContactPickerUI_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIContactPickerUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPickerUI_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_2265(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2266(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2265(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2266(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIContactPickerUI_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPickerUI_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPickerUI2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_ContactFieldType: CValue<GUID> get() = guidOf(0x6fdc2115u, 0x1649u, 0x54a4u, 0x8faa3049cefb05a4uL)

private fun abiIVector_1_6_2270(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_2271(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ContactFieldType: CValue<GUID> get() = guidOf(0x39d6abdau, 0xa00au, 0x5777u, 0x861182d7c326c18duL)

class IVectorView_ContactFieldType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_2265(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2266(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39d6abdau, 0xa00au, 0x5777u, 0x861182d7c326c18duL)
    }
}

private fun abiIVector_1_8_2272(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_2273(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_2274(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_2275(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_2276(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_2277(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_2278(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_ContactFieldType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_2270(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2271(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.contacts.provider.IVectorView_ContactFieldType? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2272(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.IVectorView_ContactFieldType(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_2273(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_2274(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2275(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_2276(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2277(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2278(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fdc2115u, 0x1649u, 0x54a4u, 0x8faa3049cefb05a4uL)
    }
}

private fun abiIContactPickerUI2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactPickerUI(ptr: COpaquePointer) : Inspectable(ptr) {
    fun addContact(id: String, contact: windows.applicationmodel.contacts.Contact?): Int = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<IntVar>()
        checkHresult(abiIContactPickerUI_6(ptr, h0, contact?.ptr, out.ptr))
        out.value
    }
    fun removeContact(id: String): Unit = memScoped {
        val h0 = hstringOf(id)
        checkHresult(abiIContactPickerUI_7(ptr, h0))
        Unit
    }
    fun containsContact(id: String): Boolean = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<UByteVar>()
        checkHresult(abiIContactPickerUI_8(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    val desiredFields: windows.applicationmodel.contacts.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPickerUI_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.IVectorView_String(it) }
    }
    val selectionMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactPickerUI_10(ptr, out.ptr))
        out.value
    }
    fun onContactRemoved(handler: (windows.applicationmodel.contacts.provider.ContactPickerUI?, windows.applicationmodel.contacts.provider.ContactRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xa39aeb7eu, 0x765cu, 0x5e83u, 0xb23184bead98e9a0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.contacts.provider.ContactPickerUI(it) }
            val p1 = lent(a1) { windows.applicationmodel.contacts.provider.ContactRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addContact(contact: windows.applicationmodel.contacts.Contact?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIContactPickerUI2_6(query(this@ContactPickerUI.ptr, guidOf(0x6e449e28u, 0x7b25u, 0x4999u, 0x9b0b875400a1e8c8uL)), contact?.ptr, out.ptr))
        out.value
    }
    val desiredFieldsWithContactFieldType: windows.applicationmodel.contacts.provider.IVector_ContactFieldType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPickerUI2_7(query(this@ContactPickerUI.ptr, guidOf(0x6e449e28u, 0x7b25u, 0x4999u, 0x9b0b875400a1e8c8uL)), out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.IVector_ContactFieldType(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2cc1366u, 0xcf66u, 0x43c4u, 0xa96aa5a112db4746uL)
    }
}

private fun abiIContactRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContactRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactRemovedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f354338u, 0x3302u, 0x4d13u, 0xad8dadcc0ff9e47cuL)
    }
}

val IID_IAsyncOperation_Contact: CValue<GUID> get() = guidOf(0x857db963u, 0xf62cu, 0x53c4u, 0xa3a0f6bf0c8fd3d3uL)

private fun abiIContactProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IContactProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getContactFromRemoteIdAsync(contactRemoteId: String): windows.applicationmodel.contacts.Contact? {
        val operation = memScoped {
            val h0 = hstringOf(contactRemoteId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContactProvider_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa1d09beeu, 0xc181u, 0x5419u, 0xbd148223b95f29a1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.contacts.Contact(it) }
            }
        }
    }
    val contactListId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactProvider_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc44bb54bu, 0x732fu, 0x5004u, 0x8cd765d90cf25f42uL)
    }
}

