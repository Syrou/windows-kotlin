@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.resources

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIResourceLoader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoader2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceLoaderStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResourceLoaderStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResourceLoaderStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ResourceLoader(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Resources.ResourceLoader"))
    constructor(name: String) : this(newResourceLoader0(name))
    fun getString(resource: String): String = memScoped {
        val h0 = hstringOf(resource)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceLoader_6(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    fun getStringForUri(uri: windows.foundation.Uri?): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResourceLoader2_6(query(this@ResourceLoader.ptr, guidOf(0x10eb6ec6u, 0x8138u, 0x48c1u, 0xbc65e1f14207367cuL)), uri?.ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8524908u, 0x16efu, 0x45adu, 0xa602293637d7e61auL)
        fun getStringForReference(uri: windows.foundation.Uri?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics_6(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xbf777ce1u, 0x19c8u, 0x49c2u, 0x953c47e9227b334euL)), uri?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun getForCurrentView(): windows.applicationmodel.resources.ResourceLoader? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics2_6(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xcc04141u, 0x6466u, 0x4989u, 0x94940b82dfc53f1fuL)), out.ptr))
            out.value?.let { windows.applicationmodel.resources.ResourceLoader(it) }
        }
    
        fun getForCurrentView(name: String): windows.applicationmodel.resources.ResourceLoader? = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics2_7(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xcc04141u, 0x6466u, 0x4989u, 0x94940b82dfc53f1fuL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.resources.ResourceLoader(it) }
        }
    
        fun getForViewIndependentUse(): windows.applicationmodel.resources.ResourceLoader? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics2_8(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xcc04141u, 0x6466u, 0x4989u, 0x94940b82dfc53f1fuL)), out.ptr))
            out.value?.let { windows.applicationmodel.resources.ResourceLoader(it) }
        }
    
        fun getForViewIndependentUse(name: String): windows.applicationmodel.resources.ResourceLoader? = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics2_9(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xcc04141u, 0x6466u, 0x4989u, 0x94940b82dfc53f1fuL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.resources.ResourceLoader(it) }
        }
    
        fun getDefaultPriPath(packageFullName: String): String = memScoped {
            val h0 = hstringOf(packageFullName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics4_6(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0x9fb36c32u, 0x6c8cu, 0x4316u, 0x962e909539b5c259uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getForUIContext(context: windows.ui.UIContext?): windows.applicationmodel.resources.ResourceLoader? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIResourceLoaderStatics3_6(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0x64609dfbu, 0x64acu, 0x491bu, 0x81000e558d61c1d0uL)), context?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.resources.ResourceLoader(it) }
        }
    
    }
}

private fun newResourceLoader0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIResourceLoaderFactory_6(factory("Windows.ApplicationModel.Resources.ResourceLoader", guidOf(0xc33a3603u, 0x69dcu, 0x4285u, 0xa077d5c0e47ccbe8uL)), h0, out.ptr))
    out.value!!
}

