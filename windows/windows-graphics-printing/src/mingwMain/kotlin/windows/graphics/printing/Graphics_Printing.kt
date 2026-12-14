@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing

import kotlinx.cinterop.*
import windows.runtime.*

class IPrintDocumentSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdedc0c30u, 0xf1ebu, 0x47dfu, 0xaae6ed5427511f01uL)
    }
}

private fun abiIPrintTaskOptionsCore_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

data class PrintPageDescription(val pageSize: windows.foundation.Size, val imageableRect: windows.foundation.Rect, val dpiX: UInt, val dpiY: UInt) {
    fun write(memory: COpaquePointer) {
        pageSize.write(shifted(memory, 0L))
        imageableRect.write(shifted(memory, 8L))
        fieldAt<UIntVar>(memory, 24L).value = dpiX
        fieldAt<UIntVar>(memory, 28L).value = dpiY
    }

    companion object {
        fun read(memory: COpaquePointer): PrintPageDescription = PrintPageDescription(windows.foundation.Size.read(shifted(memory, 0L)), windows.foundation.Rect.read(shifted(memory, 8L)), fieldAt<UIntVar>(memory, 24L).value, fieldAt<UIntVar>(memory, 28L).value)
    }
}

class IPrintTaskOptionsCore(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPageDescription(jobPageNumber: UInt): windows.graphics.printing.PrintPageDescription = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIPrintTaskOptionsCore_6(ptr, jobPageNumber, out))
        windows.graphics.printing.PrintPageDescription.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bdbb474u, 0x4ed1u, 0x41ebu, 0xbe3c72d18ed67337uL)
    }
}

private fun abiIPrintTaskOptionsCoreProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptionsCoreProperties_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptionsCoreProperties_28(self: COpaquePointer?, a0: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IPrintTaskOptionsCoreProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var mediaSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_6(ptr, value))
        }
    var mediaType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_8(ptr, value))
        }
    var orientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_10(ptr, value))
        }
    var printQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_12(ptr, value))
        }
    var colorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_14(ptr, value))
        }
    var duplex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_16(ptr, value))
        }
    var collation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_18(ptr, value))
        }
    var staple: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_20(ptr, value))
        }
    var holePunch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_22(ptr, value))
        }
    var binding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_24(ptr, value))
        }
    val minCopies: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_26(ptr, out.ptr))
        out.value
    }
    val maxCopies: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_27(ptr, out.ptr))
        out.value
    }
    var numberOfCopies: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_28(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_10399(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_10400(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_10401(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10402(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10401(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10402(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_10403(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_10404(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_10405(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_10406(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_10407(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_10408(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_10409(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10399(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10400(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10403(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_10404(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_10405(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10406(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_10407(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10408(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10409(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIPrintTaskOptionsCoreUIConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPrintTaskOptionsCoreUIConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayedOptions: windows.graphics.printing.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionsCoreUIConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62e69e23u, 0x9a1eu, 0x4336u, 0xb74f3cc7f4cff709uL)
    }
}

object PrintBinding {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val None: Int = 3
    const val Bale: Int = 4
    const val BindBottom: Int = 5
    const val BindLeft: Int = 6
    const val BindRight: Int = 7
    const val BindTop: Int = 8
    const val Booklet: Int = 9
    const val EdgeStitchBottom: Int = 10
    const val EdgeStitchLeft: Int = 11
    const val EdgeStitchRight: Int = 12
    const val EdgeStitchTop: Int = 13
    const val Fold: Int = 14
    const val JogOffset: Int = 15
    const val Trim: Int = 16
}

object PrintBordering {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val Bordered: Int = 3
    const val Borderless: Int = 4
}

object PrintCollation {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val Collated: Int = 3
    const val Uncollated: Int = 4
}

object PrintColorMode {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val Color: Int = 3
    const val Grayscale: Int = 4
    const val Monochrome: Int = 5
    const val AutoSelect: Int = 6
}

object PrintDuplex {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val OneSided: Int = 3
    const val TwoSidedShortEdge: Int = 4
    const val TwoSidedLongEdge: Int = 5
}

object PrintHolePunch {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val None: Int = 3
    const val LeftEdge: Int = 4
    const val RightEdge: Int = 5
    const val TopEdge: Int = 6
    const val BottomEdge: Int = 7
}

private fun abiIPrintManagerStatic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPrintManagerStatic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintManagerStatic2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPrintTaskRequested(handler: (windows.graphics.printing.PrintManager?, windows.graphics.printing.PrintTaskRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x8a8cb877u, 0x70c5u, 0x54ceu, 0x8b42d790e2914859uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintManager(it) }
            val p1 = lent(a1) { windows.graphics.printing.PrintTaskRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff2a9694u, 0x8c99u, 0x44fdu, 0xae4a19d9aa9a0f0auL)
        fun getForCurrentView(): windows.graphics.printing.PrintManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintManagerStatic_6(factory("Windows.Graphics.Printing.PrintManager", guidOf(0x58185dcdu, 0xe634u, 0x4654u, 0x84f0e0152a8217acuL)), out.ptr))
            out.value?.let { windows.graphics.printing.PrintManager(it) }
        }
    
        suspend fun showPrintUIAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPrintManagerStatic_7(factory("Windows.Graphics.Printing.PrintManager", guidOf(0x58185dcdu, 0xe634u, 0x4654u, 0x84f0e0152a8217acuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPrintManagerStatic2_6(factory("Windows.Graphics.Printing.PrintManager", guidOf(0x35a99955u, 0xe6abu, 0x4139u, 0x9abdb86a729b3598uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object PrintMediaSize {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val BusinessCard: Int = 3
    const val CreditCard: Int = 4
    const val IsoA0: Int = 5
    const val IsoA1: Int = 6
    const val IsoA10: Int = 7
    const val IsoA2: Int = 8
    const val IsoA3: Int = 9
    const val IsoA3Extra: Int = 10
    const val IsoA3Rotated: Int = 11
    const val IsoA4: Int = 12
    const val IsoA4Extra: Int = 13
    const val IsoA4Rotated: Int = 14
    const val IsoA5: Int = 15
    const val IsoA5Extra: Int = 16
    const val IsoA5Rotated: Int = 17
    const val IsoA6: Int = 18
    const val IsoA6Rotated: Int = 19
    const val IsoA7: Int = 20
    const val IsoA8: Int = 21
    const val IsoA9: Int = 22
    const val IsoB0: Int = 23
    const val IsoB1: Int = 24
    const val IsoB10: Int = 25
    const val IsoB2: Int = 26
    const val IsoB3: Int = 27
    const val IsoB4: Int = 28
    const val IsoB4Envelope: Int = 29
    const val IsoB5Envelope: Int = 30
    const val IsoB5Extra: Int = 31
    const val IsoB7: Int = 32
    const val IsoB8: Int = 33
    const val IsoB9: Int = 34
    const val IsoC0: Int = 35
    const val IsoC1: Int = 36
    const val IsoC10: Int = 37
    const val IsoC2: Int = 38
    const val IsoC3: Int = 39
    const val IsoC3Envelope: Int = 40
    const val IsoC4: Int = 41
    const val IsoC4Envelope: Int = 42
    const val IsoC5: Int = 43
    const val IsoC5Envelope: Int = 44
    const val IsoC6: Int = 45
    const val IsoC6C5Envelope: Int = 46
    const val IsoC6Envelope: Int = 47
    const val IsoC7: Int = 48
    const val IsoC8: Int = 49
    const val IsoC9: Int = 50
    const val IsoDLEnvelope: Int = 51
    const val IsoDLEnvelopeRotated: Int = 52
    const val IsoSRA3: Int = 53
    const val Japan2LPhoto: Int = 54
    const val JapanChou3Envelope: Int = 55
    const val JapanChou3EnvelopeRotated: Int = 56
    const val JapanChou4Envelope: Int = 57
    const val JapanChou4EnvelopeRotated: Int = 58
    const val JapanDoubleHagakiPostcard: Int = 59
    const val JapanDoubleHagakiPostcardRotated: Int = 60
    const val JapanHagakiPostcard: Int = 61
    const val JapanHagakiPostcardRotated: Int = 62
    const val JapanKaku2Envelope: Int = 63
    const val JapanKaku2EnvelopeRotated: Int = 64
    const val JapanKaku3Envelope: Int = 65
    const val JapanKaku3EnvelopeRotated: Int = 66
    const val JapanLPhoto: Int = 67
    const val JapanQuadrupleHagakiPostcard: Int = 68
    const val JapanYou1Envelope: Int = 69
    const val JapanYou2Envelope: Int = 70
    const val JapanYou3Envelope: Int = 71
    const val JapanYou4Envelope: Int = 72
    const val JapanYou4EnvelopeRotated: Int = 73
    const val JapanYou6Envelope: Int = 74
    const val JapanYou6EnvelopeRotated: Int = 75
    const val JisB0: Int = 76
    const val JisB1: Int = 77
    const val JisB10: Int = 78
    const val JisB2: Int = 79
    const val JisB3: Int = 80
    const val JisB4: Int = 81
    const val JisB4Rotated: Int = 82
    const val JisB5: Int = 83
    const val JisB5Rotated: Int = 84
    const val JisB6: Int = 85
    const val JisB6Rotated: Int = 86
    const val JisB7: Int = 87
    const val JisB8: Int = 88
    const val JisB9: Int = 89
    const val NorthAmerica10x11: Int = 90
    const val NorthAmerica10x12: Int = 91
    const val NorthAmerica10x14: Int = 92
    const val NorthAmerica11x17: Int = 93
    const val NorthAmerica14x17: Int = 94
    const val NorthAmerica4x6: Int = 95
    const val NorthAmerica4x8: Int = 96
    const val NorthAmerica5x7: Int = 97
    const val NorthAmerica8x10: Int = 98
    const val NorthAmerica9x11: Int = 99
    const val NorthAmericaArchitectureASheet: Int = 100
    const val NorthAmericaArchitectureBSheet: Int = 101
    const val NorthAmericaArchitectureCSheet: Int = 102
    const val NorthAmericaArchitectureDSheet: Int = 103
    const val NorthAmericaArchitectureESheet: Int = 104
    const val NorthAmericaCSheet: Int = 105
    const val NorthAmericaDSheet: Int = 106
    const val NorthAmericaESheet: Int = 107
    const val NorthAmericaExecutive: Int = 108
    const val NorthAmericaGermanLegalFanfold: Int = 109
    const val NorthAmericaGermanStandardFanfold: Int = 110
    const val NorthAmericaLegal: Int = 111
    const val NorthAmericaLegalExtra: Int = 112
    const val NorthAmericaLetter: Int = 113
    const val NorthAmericaLetterExtra: Int = 114
    const val NorthAmericaLetterPlus: Int = 115
    const val NorthAmericaLetterRotated: Int = 116
    const val NorthAmericaMonarchEnvelope: Int = 117
    const val NorthAmericaNote: Int = 118
    const val NorthAmericaNumber10Envelope: Int = 119
    const val NorthAmericaNumber10EnvelopeRotated: Int = 120
    const val NorthAmericaNumber11Envelope: Int = 121
    const val NorthAmericaNumber12Envelope: Int = 122
    const val NorthAmericaNumber14Envelope: Int = 123
    const val NorthAmericaNumber9Envelope: Int = 124
    const val NorthAmericaPersonalEnvelope: Int = 125
    const val NorthAmericaQuarto: Int = 126
    const val NorthAmericaStatement: Int = 127
    const val NorthAmericaSuperA: Int = 128
    const val NorthAmericaSuperB: Int = 129
    const val NorthAmericaTabloid: Int = 130
    const val NorthAmericaTabloidExtra: Int = 131
    const val OtherMetricA3Plus: Int = 132
    const val OtherMetricA4Plus: Int = 133
    const val OtherMetricFolio: Int = 134
    const val OtherMetricInviteEnvelope: Int = 135
    const val OtherMetricItalianEnvelope: Int = 136
    const val Prc10Envelope: Int = 137
    const val Prc10EnvelopeRotated: Int = 138
    const val Prc16K: Int = 139
    const val Prc16KRotated: Int = 140
    const val Prc1Envelope: Int = 141
    const val Prc1EnvelopeRotated: Int = 142
    const val Prc2Envelope: Int = 143
    const val Prc2EnvelopeRotated: Int = 144
    const val Prc32K: Int = 145
    const val Prc32KBig: Int = 146
    const val Prc32KRotated: Int = 147
    const val Prc3Envelope: Int = 148
    const val Prc3EnvelopeRotated: Int = 149
    const val Prc4Envelope: Int = 150
    const val Prc4EnvelopeRotated: Int = 151
    const val Prc5Envelope: Int = 152
    const val Prc5EnvelopeRotated: Int = 153
    const val Prc6Envelope: Int = 154
    const val Prc6EnvelopeRotated: Int = 155
    const val Prc7Envelope: Int = 156
    const val Prc7EnvelopeRotated: Int = 157
    const val Prc8Envelope: Int = 158
    const val Prc8EnvelopeRotated: Int = 159
    const val Prc9Envelope: Int = 160
    const val Prc9EnvelopeRotated: Int = 161
    const val Roll04Inch: Int = 162
    const val Roll06Inch: Int = 163
    const val Roll08Inch: Int = 164
    const val Roll12Inch: Int = 165
    const val Roll15Inch: Int = 166
    const val Roll18Inch: Int = 167
    const val Roll22Inch: Int = 168
    const val Roll24Inch: Int = 169
    const val Roll30Inch: Int = 170
    const val Roll36Inch: Int = 171
    const val Roll54Inch: Int = 172
}

object PrintMediaType {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val AutoSelect: Int = 3
    const val Archival: Int = 4
    const val BackPrintFilm: Int = 5
    const val Bond: Int = 6
    const val CardStock: Int = 7
    const val Continuous: Int = 8
    const val EnvelopePlain: Int = 9
    const val EnvelopeWindow: Int = 10
    const val Fabric: Int = 11
    const val HighResolution: Int = 12
    const val Label: Int = 13
    const val MultiLayerForm: Int = 14
    const val MultiPartForm: Int = 15
    const val Photographic: Int = 16
    const val PhotographicFilm: Int = 17
    const val PhotographicGlossy: Int = 18
    const val PhotographicHighGloss: Int = 19
    const val PhotographicMatte: Int = 20
    const val PhotographicSatin: Int = 21
    const val PhotographicSemiGloss: Int = 22
    const val Plain: Int = 23
    const val Screen: Int = 24
    const val ScreenPaged: Int = 25
    const val Stationery: Int = 26
    const val TabStockFull: Int = 27
    const val TabStockPreCut: Int = 28
    const val Transparency: Int = 29
    const val TShirtTransfer: Int = 30
    const val None: Int = 31
}

object PrintOrientation {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val Portrait: Int = 3
    const val PortraitFlipped: Int = 4
    const val Landscape: Int = 5
    const val LandscapeFlipped: Int = 6
}

private fun abiIPrintPageInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageInfo_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintPageInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageInfo_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrintPageInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageInfo_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintPageInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageInfo_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintPageInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageInfo_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PrintPageInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing.PrintPageInfo"))
    var mediaSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintPageInfo_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageInfo_6(ptr, value))
        }
    var pageSize: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintPageInfo_9(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrintPageInfo_8(ptr, byValue(s0, 8L)))
        }
    var dpiX: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintPageInfo_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageInfo_10(ptr, value))
        }
    var dpiY: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintPageInfo_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageInfo_12(ptr, value))
        }
    var orientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintPageInfo_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageInfo_14(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd4be9c9u, 0xa6a1u, 0x4adau, 0x930eda872a4f23d3uL)
    }
}

private fun abiIPrintPageRange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIPrintPageRangeFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PrintPageRange(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(firstPage: Int, lastPage: Int) : this(newPrintPageRange0(firstPage, lastPage))
    constructor(page: Int) : this(newPrintPageRange1(page))
    val firstPageNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintPageRange_6(ptr, out.ptr))
        out.value
    }
    val lastPageNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintPageRange_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8a06c54u, 0x6e7cu, 0x51c5u, 0x57fd0660c2d71513uL)
    }
}

private fun newPrintPageRange0(firstPage: Int, lastPage: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrintPageRangeFactory_6(factory("Windows.Graphics.Printing.PrintPageRange", guidOf(0x408fd45fu, 0xe047u, 0x5f85u, 0x7129fb085a4fad14uL)), firstPage, lastPage, out.ptr))
    out.value!!
}

private fun newPrintPageRange1(page: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrintPageRangeFactory_7(factory("Windows.Graphics.Printing.PrintPageRange", guidOf(0x408fd45fu, 0xe047u, 0x5f85u, 0x7129fb085a4fad14uL)), page, out.ptr))
    out.value!!
}

private fun abiIPrintPageRangeOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptions_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintPageRangeOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptions_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintPageRangeOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintPageRangeOptions_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PrintPageRangeOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var allowAllPages: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintPageRangeOptions_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageRangeOptions_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowCurrentPage: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintPageRangeOptions_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageRangeOptions_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowCustomSetOfPages: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintPageRangeOptions_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintPageRangeOptions_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce6db728u, 0x1357u, 0x46b2u, 0xa92379f995f448fcuL)
    }
}

object PrintQuality {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val Automatic: Int = 3
    const val Draft: Int = 4
    const val Fax: Int = 5
    const val High: Int = 6
    const val Normal: Int = 7
    const val Photographic: Int = 8
    const val Text: Int = 9
}

object PrintStaple {
    const val Default: Int = 0
    const val NotAvailable: Int = 1
    const val PrinterCustom: Int = 2
    const val None: Int = 3
    const val StapleTopLeft: Int = 4
    const val StapleTopRight: Int = 5
    const val StapleBottomLeft: Int = 6
    const val StapleBottomRight: Int = 7
    const val StapleDualLeft: Int = 8
    const val StapleDualRight: Int = 9
    const val StapleDualTop: Int = 10
    const val StapleDualBottom: Int = 11
    const val SaddleStitch: Int = 12
}

private fun abiIPrintTask_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskTargetDeviceSupport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskTargetDeviceSupport_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintTaskTargetDeviceSupport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskTargetDeviceSupport_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintTask2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTask2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PrintTask(ptr: COpaquePointer) : Inspectable(ptr) {
    val properties: windows.applicationmodel.datatransfer.DataPackagePropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTask_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackagePropertySet(it) }
    }
    val source: windows.graphics.printing.IPrintDocumentSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTask_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.IPrintDocumentSource(it) }
    }
    val options: windows.graphics.printing.PrintTaskOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTask_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskOptions(it) }
    }
    fun onPreviewing(handler: (windows.graphics.printing.PrintTask?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x4cc141d4u, 0xc0d9u, 0x5220u, 0xb1ce80fff3bd2d44uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintTask(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSubmitting(handler: (windows.graphics.printing.PrintTask?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x4cc141d4u, 0xc0d9u, 0x5220u, 0xb1ce80fff3bd2d44uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintTask(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onProgressing(handler: (windows.graphics.printing.PrintTask?, windows.graphics.printing.PrintTaskProgressingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xc08d0524u, 0x5899u, 0x536cu, 0x8f4655fdaa4cf78buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintTask(it) }
            val p1 = lent(a1) { windows.graphics.printing.PrintTaskProgressingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleted(handler: (windows.graphics.printing.PrintTask?, windows.graphics.printing.PrintTaskCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xb0b02549u, 0xb9adu, 0x5226u, 0x898a7b563b46640cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintTask(it) }
            val p1 = lent(a1) { windows.graphics.printing.PrintTaskCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var isPrinterTargetEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintTaskTargetDeviceSupport_7(query(this@PrintTask.ptr, guidOf(0x295d70c0u, 0xc2cbu, 0x4b7du, 0xb0ea93095091a220uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskTargetDeviceSupport_6(query(this@PrintTask.ptr, guidOf(0x295d70c0u, 0xc2cbu, 0x4b7du, 0xb0ea93095091a220uL)), (if (value) 1 else 0).toUByte()))
        }
    var is3DManufacturingTargetEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintTaskTargetDeviceSupport_9(query(this@PrintTask.ptr, guidOf(0x295d70c0u, 0xc2cbu, 0x4b7du, 0xb0ea93095091a220uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskTargetDeviceSupport_8(query(this@PrintTask.ptr, guidOf(0x295d70c0u, 0xc2cbu, 0x4b7du, 0xb0ea93095091a220uL)), (if (value) 1 else 0).toUByte()))
        }
    var isPreviewEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintTask2_7(query(this@PrintTask.ptr, guidOf(0x36234877u, 0x3e53u, 0x4d9du, 0x8f5e316ac8dedae1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTask2_6(query(this@PrintTask.ptr, guidOf(0x36234877u, 0x3e53u, 0x4d9du, 0x8f5e316ac8dedae1uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61d80247u, 0x6cf6u, 0x4fadu, 0x84e2a5e82e2d4cebuL)
    }
}

private fun abiIPrintTaskCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val completion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bcd34afu, 0x24e9u, 0x4c10u, 0x8d0714c346ba3fceuL)
    }
}

object PrintTaskCompletion {
    const val Abandoned: Int = 0
    const val Canceled: Int = 1
    const val Failed: Int = 2
    const val Submitted: Int = 3
}

private fun abiIPrintTaskOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskOptions_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintTaskOptions_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintTaskOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_PrintPageRange: CValue<GUID> get() = guidOf(0x1d314a18u, 0x2a16u, 0x542fu, 0xa9861b7841b878aauL)

val IID_IVectorView_PrintPageRange: CValue<GUID> get() = guidOf(0x63b11eu, 0x2098u, 0x5effu, 0x965208a3516c99a6uL)

class IVectorView_PrintPageRange(ptr: COpaquePointer) : ComVector<windows.graphics.printing.PrintPageRange?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing.PrintPageRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10401(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing.PrintPageRange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10402(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63b11eu, 0x2098u, 0x5effu, 0x965208a3516c99a6uL)
    }
}

class IVector_PrintPageRange(ptr: COpaquePointer) : ComVector<windows.graphics.printing.PrintPageRange?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing.PrintPageRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10399(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing.PrintPageRange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10400(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.printing.IVectorView_PrintPageRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10403(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.IVectorView_PrintPageRange(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.printing.PrintPageRange?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10404(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.printing.PrintPageRange?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10405(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10406(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.printing.PrintPageRange?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10407(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10408(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10409(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d314a18u, 0x2a16u, 0x542fu, 0xa9861b7841b878aauL)
    }
}

private fun abiIPrintTaskOptions2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPageDescription(jobPageNumber: UInt): windows.graphics.printing.PrintPageDescription = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIPrintTaskOptionsCore_6(ptr, jobPageNumber, out))
        windows.graphics.printing.PrintPageDescription.read(out)
    }
    var mediaSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_7(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_6(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var mediaType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_9(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_8(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var orientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_11(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_10(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var printQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_13(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_12(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var colorMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_15(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_14(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var duplex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_17(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_16(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var collation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_19(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_18(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var staple: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_21(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_20(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var holePunch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_23(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_22(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    var binding: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_25(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_24(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    val minCopies: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_26(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
    val maxCopies: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_27(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
    var numberOfCopies: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskOptionsCoreProperties_29(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptionsCoreProperties_28(query(this@PrintTaskOptions.ptr, guidOf(0xc1b71832u, 0x9e93u, 0x4e55u, 0x814b3326a59efce1uL)), value))
        }
    val displayedOptions: windows.graphics.printing.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptionsCoreUIConfiguration_6(query(this@PrintTaskOptions.ptr, guidOf(0x62e69e23u, 0x9a1eu, 0x4336u, 0xb74f3cc7f4cff709uL)), out.ptr))
        out.value?.let { windows.graphics.printing.IVector_String(it) }
    }
    var bordering: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTaskOptions_7(query(this@PrintTaskOptions.ptr, guidOf(0x5a0a66bbu, 0xd289u, 0x41bbu, 0x96dd57e28338ae3fuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTaskOptions_6(query(this@PrintTaskOptions.ptr, guidOf(0x5a0a66bbu, 0xd289u, 0x41bbu, 0x96dd57e28338ae3fuL)), value))
        }
    fun getPagePrintTicket(printPageInfo: windows.graphics.printing.PrintPageInfo?): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptions_8(query(this@PrintTaskOptions.ptr, guidOf(0x5a0a66bbu, 0xd289u, 0x41bbu, 0x96dd57e28338ae3fuL)), printPageInfo?.ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val pageRangeOptions: windows.graphics.printing.PrintPageRangeOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptions2_6(query(this@PrintTaskOptions.ptr, guidOf(0xeb9b1606u, 0x9a36u, 0x4b59u, 0x8617b217849262e1uL)), out.ptr))
        out.value?.let { windows.graphics.printing.PrintPageRangeOptions(it) }
    }
    val customPageRanges: windows.graphics.printing.IVector_PrintPageRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskOptions2_7(query(this@PrintTaskOptions.ptr, guidOf(0xeb9b1606u, 0x9a36u, 0x4b59u, 0x8617b217849262e1uL)), out.ptr))
        out.value?.let { windows.graphics.printing.IVector_PrintPageRange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bdbb474u, 0x4ed1u, 0x41ebu, 0xbe3c72d18ed67337uL)
    }
}

private fun abiIPrintTaskProgressingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskProgressingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val documentPageCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintTaskProgressingEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x810cd3cbu, 0xb410u, 0x4282u, 0xa0735ac378234174uL)
    }
}

private fun abiIPrintTaskRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskRequest_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTaskRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintTaskRequest_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun createPrintTask(title: String, handler0: (windows.graphics.printing.PrintTaskSourceRequestedArgs?) -> Unit): windows.graphics.printing.PrintTask? = memScoped {
        val h0 = hstringOf(title)
        val d1 = delegate1(guidOf(0x6c109fa8u, 0x5cb6u, 0x4b3au, 0x8663f39cb02dc9b4uL)) { a0 ->
            val p0 = lent(a0) { windows.graphics.printing.PrintTaskSourceRequestedArgs(it) }
            handler0(p0)
            p0?.release()
        }
        defer { releaseRef(d1) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskRequest_7(ptr, h0, d1, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTask(it) }
    }
    fun getDeferral(): windows.graphics.printing.PrintTaskRequestedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskRequest_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskRequestedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ff61e2eu, 0x2722u, 0x4240u, 0xa67cf364849a17f3uL)
    }
}

private fun abiIPrintTaskRequestedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintTaskRequestedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIPrintTaskRequestedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfefb3f0u, 0xce3eu, 0x42c7u, 0x949664800c622c44uL)
    }
}

private fun abiIPrintTaskRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.graphics.printing.PrintTaskRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0aff924u, 0xa31bu, 0x454cu, 0xa7b65d0cc522fc16uL)
    }
}

private fun abiIPrintTaskSourceRequestedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskSourceRequestedArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskSourceRequestedArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskSourceRequestedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintTaskSourceRequestedArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun setSource(source: Inspectable?): Unit = memScoped {
        val q0 = source?.let { query(it.ptr, guidOf(0xdedc0c30u, 0xf1ebu, 0x47dfu, 0xaae6ed5427511f01uL)) }
        checkHresult(abiIPrintTaskSourceRequestedArgs_7(ptr, q0))
        Unit
    }
    fun getDeferral(): windows.graphics.printing.PrintTaskSourceRequestedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskSourceRequestedArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskSourceRequestedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9f067beu, 0xf456u, 0x41f0u, 0x9c985ce73e851410uL)
    }
}

private fun abiIPrintTaskSourceRequestedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintTaskSourceRequestedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIPrintTaskSourceRequestedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a1560d1u, 0x6992u, 0x4d9du, 0x85554ca4563fb166uL)
    }
}

private fun abiIStandardPrintTaskOptionsStatic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardPrintTaskOptionsStatic2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StandardPrintTaskOptions(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val mediaSize: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_6(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mediaType: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_7(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val orientation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_8(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val printQuality: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_9(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val colorMode: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_10(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val duplex: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_11(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val collation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_12(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val staple: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_13(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val holePunch: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_14(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val binding: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_15(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val copies: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_16(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nUp: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_17(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val inputBin: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic_18(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xb4483d26u, 0xdd0u, 0x4cd4u, 0xbaff930fc7d6a574uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val customPageRanges: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic3_6(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0xbbf68e86u, 0x3858u, 0x41b3u, 0xa79955dd9888d475uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bordering: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardPrintTaskOptionsStatic2_6(factory("Windows.Graphics.Printing.StandardPrintTaskOptions", guidOf(0x3be38bf4u, 0x7a44u, 0x4269u, 0x9a5281261e289ee9uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

