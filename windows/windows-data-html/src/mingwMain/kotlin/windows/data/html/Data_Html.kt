@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.data.html

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHtmlUtilities_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HtmlUtilities(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun convertToText(html: String): String = memScoped {
            val h0 = hstringOf(html)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHtmlUtilities_6(factory("Windows.Data.Html.HtmlUtilities", guidOf(0xfec00addu, 0x2399u, 0x4facu, 0xb5a705e9acd7181duL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

