@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui

import kotlinx.cinterop.*
import windows.runtime.*

data class Color(val a: UByte, val r: UByte, val g: UByte, val b: UByte) {
    fun write(memory: COpaquePointer) {
        fieldAt<UByteVar>(memory, 0L).value = a
        fieldAt<UByteVar>(memory, 1L).value = r
        fieldAt<UByteVar>(memory, 2L).value = g
        fieldAt<UByteVar>(memory, 3L).value = b
    }

    companion object {
        fun read(memory: COpaquePointer): Color = Color(fieldAt<UByteVar>(memory, 0L).value, fieldAt<UByteVar>(memory, 1L).value, fieldAt<UByteVar>(memory, 2L).value, fieldAt<UByteVar>(memory, 3L).value)
    }
}

private fun abiIColorHelperStatics_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: UByte, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIColorHelperStatics2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class ColorHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x193cfbe7u, 0x65c7u, 0x4540u, 0xad086283ba76879auL)
        fun fromArgb(a: UByte, r: UByte, g: UByte, b: UByte): windows.ui.Color = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorHelperStatics_6(factory("Windows.UI.ColorHelper", guidOf(0x8504dbeau, 0xfb6au, 0x4144u, 0xa6c233499c9284f5uL)), a, r, g, b, out))
            windows.ui.Color.read(out)
        }
    
        fun toDisplayName(color: windows.ui.Color): String = memScoped {
            val s0 = allocArray<LongVar>(1)
            color.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorHelperStatics2_6(factory("Windows.UI.ColorHelper", guidOf(0x24d9af02u, 0x6eb0u, 0x4b94u, 0x855cfcf0818d9a16uL)), byValue(s0, 4L), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIColorsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_99(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_100(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_104(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_105(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_107(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_110(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 110).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_111(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 111).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_112(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 112).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 113).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_114(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 114).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_115(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 115).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_116(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 116).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_117(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 117).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 118).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_119(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 119).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 120).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 121).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_122(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 122).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_123(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 123).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_124(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 124).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_125(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 125).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_126(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 126).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_127(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 127).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_128(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 128).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 129).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_130(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 130).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_131(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 131).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_132(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 132).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_133(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 133).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_134(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 134).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_135(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 135).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_136(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 136).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_137(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 137).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_138(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 138).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_139(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 139).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_140(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 140).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_141(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 141).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_142(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 142).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_143(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 143).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_144(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 144).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_145(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 145).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorsStatics_146(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 146).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Colors(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b8c9326u, 0x4ca6u, 0x4ce5u, 0x89949eff65cabdccuL)
        val aliceBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_6(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val antiqueWhite: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_7(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val aqua: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_8(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val aquamarine: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_9(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val azure: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_10(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val beige: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_11(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val bisque: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_12(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val black: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_13(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val blanchedAlmond: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_14(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val blue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_15(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val blueViolet: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_16(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val brown: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_17(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val burlyWood: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_18(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val cadetBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_19(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val chartreuse: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_20(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val chocolate: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_21(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val coral: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_22(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val cornflowerBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_23(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val cornsilk: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_24(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val crimson: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_25(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val cyan: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_26(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_27(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkCyan: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_28(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkGoldenrod: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_29(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_30(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_31(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkKhaki: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_32(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkMagenta: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_33(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkOliveGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_34(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkOrange: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_35(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkOrchid: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_36(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkRed: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_37(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkSalmon: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_38(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkSeaGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_39(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkSlateBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_40(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkSlateGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_41(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkTurquoise: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_42(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val darkViolet: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_43(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val deepPink: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_44(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val deepSkyBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_45(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val dimGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_46(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val dodgerBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_47(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val firebrick: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_48(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val floralWhite: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_49(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val forestGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_50(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val fuchsia: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_51(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val gainsboro: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_52(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val ghostWhite: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_53(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val gold: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_54(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val goldenrod: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_55(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val gray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_56(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val green: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_57(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val greenYellow: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_58(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val honeydew: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_59(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val hotPink: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_60(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val indianRed: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_61(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val indigo: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_62(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val ivory: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_63(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val khaki: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_64(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lavender: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_65(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lavenderBlush: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_66(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lawnGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_67(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lemonChiffon: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_68(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_69(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightCoral: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_70(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightCyan: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_71(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightGoldenrodYellow: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_72(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_73(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_74(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightPink: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_75(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightSalmon: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_76(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightSeaGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_77(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightSkyBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_78(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightSlateGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_79(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightSteelBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_80(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lightYellow: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_81(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val lime: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_82(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val limeGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_83(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val linen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_84(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val magenta: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_85(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val maroon: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_86(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumAquamarine: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_87(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_88(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumOrchid: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_89(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumPurple: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_90(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumSeaGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_91(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumSlateBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_92(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumSpringGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_93(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumTurquoise: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_94(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mediumVioletRed: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_95(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val midnightBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_96(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mintCream: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_97(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val mistyRose: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_98(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val moccasin: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_99(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val navajoWhite: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_100(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val navy: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_101(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val oldLace: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_102(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val olive: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_103(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val oliveDrab: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_104(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val orange: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_105(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val orangeRed: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_106(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val orchid: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_107(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val paleGoldenrod: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_108(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val paleGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_109(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val paleTurquoise: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_110(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val paleVioletRed: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_111(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val papayaWhip: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_112(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val peachPuff: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_113(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val peru: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_114(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val pink: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_115(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val plum: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_116(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val powderBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_117(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val purple: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_118(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val red: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_119(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val rosyBrown: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_120(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val royalBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_121(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val saddleBrown: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_122(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val salmon: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_123(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val sandyBrown: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_124(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val seaGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_125(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val seaShell: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_126(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val sienna: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_127(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val silver: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_128(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val skyBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_129(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val slateBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_130(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val slateGray: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_131(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val snow: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_132(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val springGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_133(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val steelBlue: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_134(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val tan: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_135(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val teal: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_136(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val thistle: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_137(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val tomato: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_138(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val transparent: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_139(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val turquoise: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_140(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val violet: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_141(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val wheat: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_142(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val white: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_143(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val whiteSmoke: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_144(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val yellow: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_145(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
        val yellowGreen: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIColorsStatics_146(factory("Windows.UI.Colors", guidOf(0xcff52e04u, 0xcca6u, 0x4614u, 0xa17e754910c84a99uL)), out))
            windows.ui.Color.read(out)
        }
    
    }
}

private fun abiIUIContentRoot_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UIContentRoot(ptr: COpaquePointer) : Inspectable(ptr) {
    val uIContext: windows.ui.UIContext? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUIContentRoot_6(ptr, out.ptr))
        out.value?.let { windows.ui.UIContext(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dfcbac6u, 0xb36bu, 0x5cb9u, 0x9bc52b7a0eddc378uL)
    }
}

class UIContext(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb5cfacdu, 0x5bd8u, 0x59d0u, 0xa59e1c17a4d6d243uL)
    }
}

data class WindowId(val value: ULong) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): WindowId = WindowId(fieldAt<ULongVar>(memory, 0L).value)
    }
}

