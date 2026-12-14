@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_9459(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9460(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9459(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9460(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIApplicationLanguagesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApplicationLanguagesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationLanguagesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationLanguagesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationLanguagesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ApplicationLanguages(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getLanguagesForUser(user: windows.system.User?): windows.globalization.IVectorView_String? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationLanguagesStatics2_6(factory("Windows.Globalization.ApplicationLanguages", guidOf(0x1df0de4fu, 0x72bu, 0x4d7bu, 0x8f06cb2db40f2bb5uL)), user?.ptr, out.ptr))
            out.value?.let { windows.globalization.IVectorView_String(it) }
        }
    
        var primaryLanguageOverride: String
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationLanguagesStatics_6(factory("Windows.Globalization.ApplicationLanguages", guidOf(0x75b40847u, 0xa4cu, 0x4a92u, 0x9565fd63c95f7aeduL)), out.ptr))
            takeHstring(out.value)
        }
            set(value) = memScoped {
                val h0 = hstringOf(value)
                checkHresult(abiIApplicationLanguagesStatics_7(factory("Windows.Globalization.ApplicationLanguages", guidOf(0x75b40847u, 0xa4cu, 0x4a92u, 0x9565fd63c95f7aeduL)), h0))
            }
    
        val languages: windows.globalization.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationLanguagesStatics_8(factory("Windows.Globalization.ApplicationLanguages", guidOf(0x75b40847u, 0xa4cu, 0x4a92u, 0x9565fd63c95f7aeduL)), out.ptr))
            out.value?.let { windows.globalization.IVectorView_String(it) }
        }
    
        val manifestLanguages: windows.globalization.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationLanguagesStatics_9(factory("Windows.Globalization.ApplicationLanguages", guidOf(0x75b40847u, 0xa4cu, 0x4a92u, 0x9565fd63c95f7aeduL)), out.ptr))
            out.value?.let { windows.globalization.IVectorView_String(it) }
        }
    
    }
}

private fun abiICalendar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICalendar_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICalendar_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICalendar_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICalendar_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_34(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_35(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_40(self: COpaquePointer?, a0: Int): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_43(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_45(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_47(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_48(self: COpaquePointer?, a0: Int): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_54(self: COpaquePointer?, a0: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_56(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_59(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_61(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_66(self: COpaquePointer?, a0: Int): Int = method(self, 66).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_67(self: COpaquePointer?, a0: Int): Int = method(self, 67).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_69(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_74(self: COpaquePointer?, a0: Int): Int = method(self, 74).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_75(self: COpaquePointer?, a0: Int): Int = method(self, 75).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_77(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_79(self: COpaquePointer?, a0: Int): Int = method(self, 79).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_80(self: COpaquePointer?, a0: Int): Int = method(self, 80).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_82(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_84(self: COpaquePointer?, a0: Int): Int = method(self, 84).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_85(self: COpaquePointer?, a0: Int): Int = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_87(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_89(self: COpaquePointer?, a0: Int): Int = method(self, 89).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_90(self: COpaquePointer?, a0: Int): Int = method(self, 90).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICalendar_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_92(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_93(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICalendar_94(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICalendar_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_99(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_100(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendar_103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneOnCalendar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneOnCalendar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneOnCalendar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneOnCalendar_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_9568(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_9569(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_9570(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_9568(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_9569(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_9570(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_9571(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.globalization.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_9571(ptr, out.ptr))
        out.value?.let { windows.globalization.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiICalendarFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICalendarFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICalendarFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class Calendar(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languages: Inspectable?) : this(newCalendar0(languages))
    constructor(languages: Inspectable?, calendar: String, clock: String) : this(newCalendar1(languages, calendar, clock))
    constructor() : this(activate("Windows.Globalization.Calendar"))
    constructor(languages: Inspectable?, calendar: String, clock: String, timeZoneId: String) : this(newCalendar0(languages, calendar, clock, timeZoneId))
    fun clone(): windows.globalization.Calendar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_6(ptr, out.ptr))
        out.value?.let { windows.globalization.Calendar(it) }
    }
    fun setToMin(): Unit = memScoped {
        checkHresult(abiICalendar_7(ptr))
        Unit
    }
    fun setToMax(): Unit = memScoped {
        checkHresult(abiICalendar_8(ptr))
        Unit
    }
    val languages: windows.globalization.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_9(ptr, out.ptr))
        out.value?.let { windows.globalization.IVectorView_String(it) }
    }
    var numeralSystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICalendar_11(ptr, h0))
        }
    fun getCalendarSystem(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun changeCalendarSystem(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiICalendar_13(ptr, h0))
        Unit
    }
    fun getClock(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun changeClock(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiICalendar_15(ptr, h0))
        Unit
    }
    fun getDateTime(): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICalendar_16(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun setDateTime(value0: windows.foundation.DateTime): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiICalendar_17(ptr, byValue(s0, 8L)))
        Unit
    }
    fun setToNow(): Unit = memScoped {
        checkHresult(abiICalendar_18(ptr))
        Unit
    }
    val firstEra: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_19(ptr, out.ptr))
        out.value
    }
    val lastEra: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_20(ptr, out.ptr))
        out.value
    }
    val numberOfEras: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_21(ptr, out.ptr))
        out.value
    }
    var era: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_23(ptr, value))
        }
    fun addEras(eras: Int): Unit = memScoped {
        checkHresult(abiICalendar_24(ptr, eras))
        Unit
    }
    fun eraAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_25(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun eraAsString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_26(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    val firstYearInThisEra: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_27(ptr, out.ptr))
        out.value
    }
    val lastYearInThisEra: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_28(ptr, out.ptr))
        out.value
    }
    val numberOfYearsInThisEra: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_29(ptr, out.ptr))
        out.value
    }
    var year: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_30(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_31(ptr, value))
        }
    fun addYears(years: Int): Unit = memScoped {
        checkHresult(abiICalendar_32(ptr, years))
        Unit
    }
    fun yearAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_33(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun yearAsTruncatedString(remainingDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_34(ptr, remainingDigits, out.ptr))
        takeHstring(out.value)
    }
    fun yearAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_35(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    val firstMonthInThisYear: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_36(ptr, out.ptr))
        out.value
    }
    val lastMonthInThisYear: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_37(ptr, out.ptr))
        out.value
    }
    val numberOfMonthsInThisYear: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_38(ptr, out.ptr))
        out.value
    }
    var month: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_39(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_40(ptr, value))
        }
    fun addMonths(months: Int): Unit = memScoped {
        checkHresult(abiICalendar_41(ptr, months))
        Unit
    }
    fun monthAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_42(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun monthAsString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_43(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    fun monthAsSoloString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_44(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun monthAsSoloString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_45(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    fun monthAsNumericString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_46(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun monthAsPaddedNumericString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_47(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    fun addWeeks(weeks: Int): Unit = memScoped {
        checkHresult(abiICalendar_48(ptr, weeks))
        Unit
    }
    val firstDayInThisMonth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_49(ptr, out.ptr))
        out.value
    }
    val lastDayInThisMonth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_50(ptr, out.ptr))
        out.value
    }
    val numberOfDaysInThisMonth: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_51(ptr, out.ptr))
        out.value
    }
    var day: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_52(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_53(ptr, value))
        }
    fun addDays(days: Int): Unit = memScoped {
        checkHresult(abiICalendar_54(ptr, days))
        Unit
    }
    fun dayAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_55(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun dayAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_56(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    val dayOfWeek: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_57(ptr, out.ptr))
        out.value
    }
    fun dayOfWeekAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_58(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun dayOfWeekAsString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_59(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    fun dayOfWeekAsSoloString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_60(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun dayOfWeekAsSoloString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_61(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    val firstPeriodInThisDay: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_62(ptr, out.ptr))
        out.value
    }
    val lastPeriodInThisDay: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_63(ptr, out.ptr))
        out.value
    }
    val numberOfPeriodsInThisDay: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_64(ptr, out.ptr))
        out.value
    }
    var period: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_65(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_66(ptr, value))
        }
    fun addPeriods(periods: Int): Unit = memScoped {
        checkHresult(abiICalendar_67(ptr, periods))
        Unit
    }
    fun periodAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_68(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun periodAsString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_69(ptr, idealLength, out.ptr))
        takeHstring(out.value)
    }
    val firstHourInThisPeriod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_70(ptr, out.ptr))
        out.value
    }
    val lastHourInThisPeriod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_71(ptr, out.ptr))
        out.value
    }
    val numberOfHoursInThisPeriod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_72(ptr, out.ptr))
        out.value
    }
    var hour: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_73(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_74(ptr, value))
        }
    fun addHours(hours: Int): Unit = memScoped {
        checkHresult(abiICalendar_75(ptr, hours))
        Unit
    }
    fun hourAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_76(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun hourAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_77(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    var minute: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_78(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_79(ptr, value))
        }
    fun addMinutes(minutes: Int): Unit = memScoped {
        checkHresult(abiICalendar_80(ptr, minutes))
        Unit
    }
    fun minuteAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_81(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun minuteAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_82(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    var second: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_83(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_84(ptr, value))
        }
    fun addSeconds(seconds: Int): Unit = memScoped {
        checkHresult(abiICalendar_85(ptr, seconds))
        Unit
    }
    fun secondAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_86(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun secondAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_87(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    var nanosecond: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_88(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICalendar_89(ptr, value))
        }
    fun addNanoseconds(nanoseconds: Int): Unit = memScoped {
        checkHresult(abiICalendar_90(ptr, nanoseconds))
        Unit
    }
    fun nanosecondAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_91(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun nanosecondAsPaddedString(minDigits: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_92(ptr, minDigits, out.ptr))
        takeHstring(out.value)
    }
    fun compare(other: windows.globalization.Calendar?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_93(ptr, other?.ptr, out.ptr))
        out.value
    }
    fun compareDateTime(other: windows.foundation.DateTime): Int = memScoped {
        val s0 = allocArray<LongVar>(1)
        other.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_94(ptr, byValue(s0, 8L), out.ptr))
        out.value
    }
    fun copyTo(other: windows.globalization.Calendar?): Unit = memScoped {
        checkHresult(abiICalendar_95(ptr, other?.ptr))
        Unit
    }
    val firstMinuteInThisHour: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_96(ptr, out.ptr))
        out.value
    }
    val lastMinuteInThisHour: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_97(ptr, out.ptr))
        out.value
    }
    val numberOfMinutesInThisHour: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_98(ptr, out.ptr))
        out.value
    }
    val firstSecondInThisMinute: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_99(ptr, out.ptr))
        out.value
    }
    val lastSecondInThisMinute: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_100(ptr, out.ptr))
        out.value
    }
    val numberOfSecondsInThisMinute: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICalendar_101(ptr, out.ptr))
        out.value
    }
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICalendar_102(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isDaylightSavingTime: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICalendar_103(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getTimeZone(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimeZoneOnCalendar_6(query(this@Calendar.ptr, guidOf(0xbb3c25e5u, 0x46cfu, 0x4317u, 0xa3f502621ad54478uL)), out.ptr))
        takeHstring(out.value)
    }
    fun changeTimeZone(timeZoneId: String): Unit = memScoped {
        val h0 = hstringOf(timeZoneId)
        checkHresult(abiITimeZoneOnCalendar_7(query(this@Calendar.ptr, guidOf(0xbb3c25e5u, 0x46cfu, 0x4317u, 0xa3f502621ad54478uL)), h0))
        Unit
    }
    fun timeZoneAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimeZoneOnCalendar_8(query(this@Calendar.ptr, guidOf(0xbb3c25e5u, 0x46cfu, 0x4317u, 0xa3f502621ad54478uL)), out.ptr))
        takeHstring(out.value)
    }
    fun timeZoneAsString(idealLength: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimeZoneOnCalendar_9(query(this@Calendar.ptr, guidOf(0xbb3c25e5u, 0x46cfu, 0x4317u, 0xa3f502621ad54478uL)), idealLength, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca30221du, 0x86d9u, 0x40fbu, 0xa26bd44eb7cf08eauL)
    }
}

private fun newCalendar0(languages: Inspectable?): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICalendarFactory_6(factory("Windows.Globalization.Calendar", guidOf(0x83f58412u, 0xe56bu, 0x4c75u, 0xa66e0f63d57758a6uL)), q0, out.ptr))
    out.value!!
}

private fun newCalendar1(languages: Inspectable?, calendar: String, clock: String): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(calendar)
    val h2 = hstringOf(clock)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICalendarFactory_7(factory("Windows.Globalization.Calendar", guidOf(0x83f58412u, 0xe56bu, 0x4c75u, 0xa66e0f63d57758a6uL)), q0, h1, h2, out.ptr))
    out.value!!
}

private fun newCalendar0(languages: Inspectable?, calendar: String, clock: String, timeZoneId: String): COpaquePointer = memScoped {
    val q0 = languages?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(calendar)
    val h2 = hstringOf(clock)
    val h3 = hstringOf(timeZoneId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICalendarFactory2_6(factory("Windows.Globalization.Calendar", guidOf(0xb44b378cu, 0xca7eu, 0x4590u, 0x9e72ea2bec1a5115uL)), q0, h1, h2, h3, out.ptr))
    out.value!!
}

private fun abiICalendarIdentifiersStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICalendarIdentifiersStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CalendarIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val chineseLunar: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics3_6(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x2c225423u, 0x1fadu, 0x40c0u, 0x9334a8eb90db04f5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val japaneseLunar: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics3_7(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x2c225423u, 0x1fadu, 0x40c0u, 0x9334a8eb90db04f5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val koreanLunar: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics3_8(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x2c225423u, 0x1fadu, 0x40c0u, 0x9334a8eb90db04f5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val taiwanLunar: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics3_9(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x2c225423u, 0x1fadu, 0x40c0u, 0x9334a8eb90db04f5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vietnameseLunar: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics3_10(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x2c225423u, 0x1fadu, 0x40c0u, 0x9334a8eb90db04f5uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val persian: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics2_6(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x7df4d488u, 0x5fd0u, 0x42a7u, 0x95b57d98d823075fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gregorian: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_6(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hebrew: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_7(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hijri: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_8(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val japanese: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_9(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val julian: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_10(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val korean: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_11(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val taiwan: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_12(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val thai: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_13(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
        val umAlQura: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICalendarIdentifiersStatics_14(factory("Windows.Globalization.CalendarIdentifiers", guidOf(0x80653f68u, 0x2cb2u, 0x4c1fu, 0xb590f0f52bf4fd1auL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIClockIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClockIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClockIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val twelveHour: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClockIdentifiersStatics_6(factory("Windows.Globalization.ClockIdentifiers", guidOf(0x523805bbu, 0x12ecu, 0x4f83u, 0xbc31b1b4376b0808uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val twentyFourHour: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClockIdentifiersStatics_7(factory("Windows.Globalization.ClockIdentifiers", guidOf(0x523805bbu, 0x12ecu, 0x4f83u, 0xbc31b1b4376b0808uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiICurrencyAmount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyAmount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyAmountFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class CurrencyAmount(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(amount: String, currency: String) : this(newCurrencyAmount0(amount, currency))
    val amount: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICurrencyAmount_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currency: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICurrencyAmount_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74b49942u, 0xeb75u, 0x443au, 0x95b37d723f56f93cuL)
    }
}

private fun newCurrencyAmount0(amount: String, currency: String): COpaquePointer = memScoped {
    val h0 = hstringOf(amount)
    val h1 = hstringOf(currency)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICurrencyAmountFactory_6(factory("Windows.Globalization.CurrencyAmount", guidOf(0x48d7168fu, 0xef3bu, 0x4aeeu, 0xa6a14b036fe03ff0uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiICurrencyIdentifiersStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_99(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_100(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_104(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_105(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_107(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_110(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 110).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 111).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_112(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 112).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 113).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_114(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 114).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_115(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 115).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_116(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 116).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_117(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 117).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 118).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_119(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 119).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 120).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 121).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_122(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 122).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_123(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 123).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_124(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 124).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_125(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 125).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_126(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 126).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_127(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 127).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_128(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 128).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 129).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_130(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 130).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_131(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 131).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_132(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 132).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_133(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 133).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_134(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 134).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_135(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 135).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_136(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 136).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_137(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 137).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_138(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 138).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_139(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 139).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_140(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 140).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_141(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 141).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_142(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 142).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_143(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 143).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_144(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 144).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_145(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 145).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_146(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 146).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_147(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 147).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_148(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 148).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_149(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 149).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_150(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 150).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_151(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 151).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_152(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 152).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_153(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 153).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_154(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 154).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_155(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 155).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_156(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 156).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_157(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 157).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 158).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_159(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 159).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_160(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 160).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_161(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 161).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrencyIdentifiersStatics_162(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 162).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CurrencyIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val mRU: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics3_6(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x4fb23bfau, 0xed25u, 0x4f4du, 0x857f237f1748c21cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sSP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics3_7(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x4fb23bfau, 0xed25u, 0x4f4du, 0x857f237f1748c21cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sTN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics3_8(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x4fb23bfau, 0xed25u, 0x4f4du, 0x857f237f1748c21cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vES: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics3_9(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x4fb23bfau, 0xed25u, 0x4f4du, 0x857f237f1748c21cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bYN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics2_6(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x1814797fu, 0xc3b2u, 0x4c33u, 0x9591980011950d37uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aED: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_6(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aFN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_7(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aLL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_8(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aMD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_9(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aNG: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_10(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aOA: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_11(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aRS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_12(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aUD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_13(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aWG: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_14(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val aZN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_15(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bAM: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_16(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bBD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_17(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bDT: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_18(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bGN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_19(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bHD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_20(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bIF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_21(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bMD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_22(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bND: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_23(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bOB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_24(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bRL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_25(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bSD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_26(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bTN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_27(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bWP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_28(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bYR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_29(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bZD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_30(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cAD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_31(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cDF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_32(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cHF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_33(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cLP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_34(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cNY: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_35(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cOP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_36(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cRC: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_37(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cUP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_38(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cVE: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_39(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cZK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_40(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dJF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_41(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dKK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_42(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dOP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_43(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dZD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_44(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eGP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_45(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eRN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_46(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eTB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_47(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eUR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_48(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val fJD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_49(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val fKP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_50(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gBP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_51(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gEL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_52(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gHS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_53(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gIP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_54(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gMD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_55(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gNF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_56(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gTQ: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_57(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gYD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_58(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hKD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_59(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hNL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_60(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hRK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_61(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hTG: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_62(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hUF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_63(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iDR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_64(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iLS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_65(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iNR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_66(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iQD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_67(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iRR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_68(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val iSK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_69(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val jMD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_70(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val jOD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_71(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val jPY: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_72(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kES: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_73(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kGS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_74(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kHR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_75(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kMF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_76(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kPW: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_77(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kRW: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_78(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kWD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_79(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kYD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_80(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kZT: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_81(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lAK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_82(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lBP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_83(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lKR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_84(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lRD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_85(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lSL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_86(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lTL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_87(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lVL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_88(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lYD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_89(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mAD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_90(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mDL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_91(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mGA: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_92(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mKD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_93(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mMK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_94(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mNT: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_95(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mOP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_96(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mRO: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_97(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mUR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_98(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mVR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_99(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mWK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_100(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mXN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_101(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mYR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_102(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mZN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_103(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nAD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_104(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nGN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_105(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nIO: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_106(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nOK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_107(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nPR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_108(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nZD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_109(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val oMR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_110(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pAB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_111(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pEN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_112(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pGK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_113(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pHP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_114(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pKR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_115(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pLN: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_116(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pYG: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_117(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val qAR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_118(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rON: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_119(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rSD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_120(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rUB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_121(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rWF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_122(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sAR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_123(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sBD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_124(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sCR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_125(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sDG: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_126(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sEK: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_127(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sGD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_128(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sHP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_129(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sLL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_130(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sOS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_131(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sRD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_132(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sTD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_133(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sYP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_134(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sZL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_135(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tHB: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_136(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tJS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_137(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tMT: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_138(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tND: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_139(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tOP: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_140(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tRY: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_141(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tTD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_142(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tWD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_143(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tZS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_144(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uAH: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_145(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uGX: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_146(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uSD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_147(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uYU: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_148(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uZS: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_149(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vEF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_150(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vND: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_151(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vUV: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_152(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wST: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_153(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xAF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_154(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xCD: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_155(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xOF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_156(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xPF: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_157(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val xXX: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_158(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val yER: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_159(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zAR: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_160(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zMW: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_161(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zWL: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrencyIdentifiersStatics_162(factory("Windows.Globalization.CurrencyIdentifiers", guidOf(0x9f1d091bu, 0xd586u, 0x4913u, 0x9b6aa9bd2dc12874uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object DayOfWeek {
    const val Sunday: Int = 0
    const val Monday: Int = 1
    const val Tuesday: Int = 2
    const val Wednesday: Int = 3
    const val Thursday: Int = 4
    const val Friday: Int = 5
    const val Saturday: Int = 6
}

private fun abiIGeographicRegion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegion_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeographicRegionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGeographicRegionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GeographicRegion(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(geographicRegionCode: String) : this(newGeographicRegion0(geographicRegionCode))
    constructor() : this(activate("Windows.Globalization.GeographicRegion"))
    val code: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val codeTwoLetter: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val codeThreeLetter: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val codeThreeDigit: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val nativeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currenciesInUse: windows.globalization.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeographicRegion_12(ptr, out.ptr))
        out.value?.let { windows.globalization.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e9a621u, 0x4a64u, 0x4ed9u, 0x954f9edeb07bd903uL)
        fun isSupported(geographicRegionCode: String): Boolean = memScoped {
            val h0 = hstringOf(geographicRegionCode)
            val out = alloc<UByteVar>()
            checkHresult(abiIGeographicRegionStatics_6(factory("Windows.Globalization.GeographicRegion", guidOf(0x29e28974u, 0x7ad9u, 0x4ef4u, 0x8799b3b44fadec08uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun newGeographicRegion0(geographicRegionCode: String): COpaquePointer = memScoped {
    val h0 = hstringOf(geographicRegionCode)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeographicRegionFactory_6(factory("Windows.Globalization.GeographicRegion", guidOf(0x53425270u, 0x77b4u, 0x426bu, 0x859f81e19d512546uL)), h0, out.ptr))
    out.value!!
}

private fun abiIJapanesePhoneme_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJapanesePhoneme_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJapanesePhoneme_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JapanesePhoneme(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJapanesePhoneme_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val yomiText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJapanesePhoneme_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isPhraseStart: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJapanesePhoneme_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6a9300u, 0xe85bu, 0x43e6u, 0x897d5d82f862df21uL)
    }
}

val IID_IVectorView_JapanesePhoneme: CValue<GUID> get() = guidOf(0x4cdc5bd0u, 0xd4aau, 0x5b60u, 0xbf257144905050f9uL)

class IVectorView_JapanesePhoneme(ptr: COpaquePointer) : ComVector<windows.globalization.JapanesePhoneme?>(ptr) {
    override operator fun get(index: UInt): windows.globalization.JapanesePhoneme? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9459(ptr, index, out.ptr))
        out.value?.let { windows.globalization.JapanesePhoneme(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9460(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cdc5bd0u, 0xd4aau, 0x5b60u, 0xbf257144905050f9uL)
    }
}

private fun abiIJapanesePhoneticAnalyzerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJapanesePhoneticAnalyzerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class JapanesePhoneticAnalyzer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getWords(input: String): windows.globalization.IVectorView_JapanesePhoneme? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJapanesePhoneticAnalyzerStatics_6(factory("Windows.Globalization.JapanesePhoneticAnalyzer", guidOf(0x88ab9e90u, 0x93deu, 0x41b2u, 0xb4d58edb227fd1c2uL)), h0, out.ptr))
            out.value?.let { windows.globalization.IVectorView_JapanesePhoneme(it) }
        }
    
        fun getWords(input: String, monoRuby: Boolean): windows.globalization.IVectorView_JapanesePhoneme? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJapanesePhoneticAnalyzerStatics_7(factory("Windows.Globalization.JapanesePhoneticAnalyzer", guidOf(0x88ab9e90u, 0x93deu, 0x41b2u, 0xb4d58edb227fd1c2uL)), h0, (if (monoRuby) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.globalization.IVectorView_JapanesePhoneme(it) }
        }
    
    }
}

private fun abiILanguage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageExtensionSubtags_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILanguage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguage3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILanguageStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_9781(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_9782(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_8_9783(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_9784(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_9785(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_9786(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_9787(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_9788(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_9789(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_9781(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_9782(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.globalization.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_9783(ptr, out.ptr))
        out.value?.let { windows.globalization.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_9784(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_9785(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_9786(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_9787(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_9788(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_9789(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiILanguageStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILanguageStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Language(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageTag: String) : this(newLanguage0(languageTag))
    val languageTag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val nativeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val script: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguage_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getExtensionSubtags(singleton: String): windows.globalization.IVectorView_String? = memScoped {
        val h0 = hstringOf(singleton)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageExtensionSubtags_6(query(this@Language.ptr, guidOf(0x7d7daf45u, 0x368du, 0x4364u, 0x852bdec927037b85uL)), h0, out.ptr))
        out.value?.let { windows.globalization.IVectorView_String(it) }
    }
    val layoutDirection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILanguage2_6(query(this@Language.ptr, guidOf(0x6a47e5b5u, 0xd94du, 0x4886u, 0xa404a5a5b9d5b494uL)), out.ptr))
        out.value
    }
    val abbreviatedName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguage3_6(query(this@Language.ptr, guidOf(0xc6af3d10u, 0x641au, 0x5ba4u, 0xbb435e12aed75954uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea79a752u, 0xf7c2u, 0x4265u, 0xb1bdc4dec4e4f080uL)
        fun isWellFormed(languageTag: String): Boolean = memScoped {
            val h0 = hstringOf(languageTag)
            val out = alloc<UByteVar>()
            checkHresult(abiILanguageStatics_6(factory("Windows.Globalization.Language", guidOf(0xb23cd557u, 0x865u, 0x46d4u, 0x89b8d59be8990f0duL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        val currentInputMethodLanguageTag: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILanguageStatics_7(factory("Windows.Globalization.Language", guidOf(0xb23cd557u, 0x865u, 0x46d4u, 0x89b8d59be8990f0duL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getMuiCompatibleLanguageListFromLanguageTags(languageTags: Inspectable?): windows.globalization.IVector_String? = memScoped {
            val q0 = languageTags?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILanguageStatics3_6(factory("Windows.Globalization.Language", guidOf(0xd15ecb5au, 0x71deu, 0x5752u, 0x9542fac5b4f27261uL)), q0, out.ptr))
            out.value?.let { windows.globalization.IVector_String(it) }
        }
    
        fun trySetInputMethodLanguageTag(languageTag: String): Boolean = memScoped {
            val h0 = hstringOf(languageTag)
            val out = alloc<UByteVar>()
            checkHresult(abiILanguageStatics2_6(factory("Windows.Globalization.Language", guidOf(0x30199f6eu, 0x914bu, 0x4b2au, 0x9d6ee3b0e27dbe4fuL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun newLanguage0(languageTag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageTag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILanguageFactory_6(factory("Windows.Globalization.Language", guidOf(0x9b0252acu, 0xc27u, 0x44f8u, 0xb7929793fb66c63euL)), h0, out.ptr))
    out.value!!
}

object LanguageLayoutDirection {
    const val Ltr: Int = 0
    const val Rtl: Int = 1
    const val TtbLtr: Int = 2
    const val TtbRtl: Int = 3
}

private fun abiINumeralSystemIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINumeralSystemIdentifiersStatics2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NumeralSystemIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val arab: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_6(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val arabExt: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_7(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bali: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_8(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val beng: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_9(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cham: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_10(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val deva: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_11(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val fullWide: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_12(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val gujr: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_13(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val guru: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_14(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val haniDec: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_15(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val java: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_16(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val kali: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_17(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val khmr: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_18(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val knda: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_19(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lana: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_20(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lanaTham: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_21(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val laoo: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_22(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val latn: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_23(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lepc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_24(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val limb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_25(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mlym: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_26(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mong: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_27(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mtei: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_28(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mymr: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_29(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mymrShan: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_30(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nkoo: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_31(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val olck: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_32(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val orya: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_33(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val saur: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_34(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sund: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_35(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val talu: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_36(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tamlDec: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_37(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val telu: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_38(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val thai: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_39(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tibt: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_40(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vaii: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics_41(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0xa5c662c3u, 0x68c9u, 0x4d3du, 0xb765972029e21decuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val brah: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_6(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val osma: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_7(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mathBold: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_8(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mathDbl: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_9(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mathSans: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_10(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mathSanb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_11(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val mathMono: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_12(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zmthBold: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_13(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zmthDbl: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_14(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zmthSans: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_15(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zmthSanb: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_16(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val zmthMono: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINumeralSystemIdentifiersStatics2_17(factory("Windows.Globalization.NumeralSystemIdentifiers", guidOf(0x7f003228u, 0x9ddbu, 0x4a34u, 0x91040260c091a7c7uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

