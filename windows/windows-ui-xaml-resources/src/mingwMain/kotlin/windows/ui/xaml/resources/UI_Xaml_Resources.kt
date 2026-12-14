@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.resources

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICustomXamlResourceLoaderOverrides_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiICustomXamlResourceLoaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomXamlResourceLoaderStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CustomXamlResourceLoader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getResource(resourceId: String, objectType: String, propertyName: String, propertyType: String): Inspectable? = memScoped {
        val h0 = hstringOf(resourceId)
        val h1 = hstringOf(objectType)
        val h2 = hstringOf(propertyName)
        val h3 = hstringOf(propertyType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomXamlResourceLoaderOverrides_6(query(this@CustomXamlResourceLoader.ptr, guidOf(0xf851e991u, 0xaf02u, 0x46e8u, 0x9af8427b7ebfe9f8uL)), h0, h1, h2, h3, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x511a84abu, 0x4a88u, 0x419fu, 0x852e54083b90b078uL)
        var current: windows.ui.xaml.resources.CustomXamlResourceLoader?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICustomXamlResourceLoaderStatics_6(factory("Windows.UI.Xaml.Resources.CustomXamlResourceLoader", guidOf(0x224ff617u, 0xe4dcu, 0x4c27u, 0xad32db93d5d0e5dauL)), out.ptr))
            out.value?.let { windows.ui.xaml.resources.CustomXamlResourceLoader(it) }
        }
            set(value) = memScoped {
                checkHresult(abiICustomXamlResourceLoaderStatics_7(factory("Windows.UI.Xaml.Resources.CustomXamlResourceLoader", guidOf(0x224ff617u, 0xe4dcu, 0x4c27u, 0xad32db93d5d0e5dauL)), value?.ptr))
            }
    
    }
}

