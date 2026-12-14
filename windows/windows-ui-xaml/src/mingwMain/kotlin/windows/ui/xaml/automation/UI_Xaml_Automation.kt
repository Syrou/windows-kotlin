@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.automation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAnnotationPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationPatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AnnotationPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd475a0c1u, 0x48b2u, 0x4e40u, 0xa6cf3dc4b638c0deuL)
        val annotationTypeIdProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnnotationPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.AnnotationPatternIdentifiers", guidOf(0xe0e3a35du, 0xd167u, 0x46dcu, 0x95ab330af61aebb5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val annotationTypeNameProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnnotationPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.AnnotationPatternIdentifiers", guidOf(0xe0e3a35du, 0xd167u, 0x46dcu, 0x95ab330af61aebb5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val authorProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnnotationPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.AnnotationPatternIdentifiers", guidOf(0xe0e3a35du, 0xd167u, 0x46dcu, 0x95ab330af61aebb5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val dateTimeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnnotationPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.AnnotationPatternIdentifiers", guidOf(0xe0e3a35du, 0xd167u, 0x46dcu, 0x95ab330af61aebb5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val targetProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnnotationPatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.AnnotationPatternIdentifiers", guidOf(0xe0e3a35du, 0xd167u, 0x46dcu, 0x95ab330af61aebb5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object AnnotationType {
    const val Unknown: Int = 60000
    const val SpellingError: Int = 60001
    const val GrammarError: Int = 60002
    const val Comment: Int = 60003
    const val FormulaError: Int = 60004
    const val TrackChanges: Int = 60005
    const val Header: Int = 60006
    const val Footer: Int = 60007
    const val Highlighted: Int = 60008
    const val Endnote: Int = 60009
    const val Footnote: Int = 60010
    const val InsertionChange: Int = 60011
    const val DeletionChange: Int = 60012
    const val MoveChange: Int = 60013
    const val FormatChange: Int = 60014
    const val UnsyncedChange: Int = 60015
    const val EditingLockedChange: Int = 60016
    const val ExternalChange: Int = 60017
    const val ConflictingChange: Int = 60018
    const val Author: Int = 60019
    const val AdvancedProofingIssue: Int = 60020
    const val DataValidationError: Int = 60021
    const val CircularReferenceError: Int = 60022
}

object AutomationActiveEnd {
    const val None: Int = 0
    const val Start: Int = 1
    const val End: Int = 2
}

object AutomationAnimationStyle {
    const val None: Int = 0
    const val LasVegasLights: Int = 1
    const val BlinkingBackground: Int = 2
    const val SparkleText: Int = 3
    const val MarchingBlackAnts: Int = 4
    const val MarchingRedAnts: Int = 5
    const val Shimmer: Int = 6
    const val Other: Int = 7
}

private fun abiIAutomationAnnotation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationAnnotation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomationAnnotation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationAnnotation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationAnnotationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationAnnotationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationAnnotationFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationAnnotationFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class AutomationAnnotation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Automation.AutomationAnnotation"))
    constructor(type: Int) : this(newAutomationAnnotation0(type))
    constructor(type: Int, element: windows.ui.xaml.UIElement?) : this(newAutomationAnnotation1(type, element))
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationAnnotation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationAnnotation_7(ptr, value))
        }
    var element: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationAnnotation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAutomationAnnotation_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb3c30cau, 0x3d8u, 0x4618u, 0x91bfe4d84f4af318uL)
        val typeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationAnnotationStatics_6(factory("Windows.UI.Xaml.Automation.AutomationAnnotation", guidOf(0xe503eab7u, 0x4ee5u, 0x48cbu, 0xb5b8bbcd46c9d1dauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val elementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationAnnotationStatics_7(factory("Windows.UI.Xaml.Automation.AutomationAnnotation", guidOf(0xe503eab7u, 0x4ee5u, 0x48cbu, 0xb5b8bbcd46c9d1dauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newAutomationAnnotation0(type: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAutomationAnnotationFactory_6(factory("Windows.UI.Xaml.Automation.AutomationAnnotation", guidOf(0x4906fa52u, 0xddc0u, 0x4e69u, 0xb76b019d928d822fuL)), type, out.ptr))
    out.value!!
}

private fun newAutomationAnnotation1(type: Int, element: windows.ui.xaml.UIElement?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAutomationAnnotationFactory_7(factory("Windows.UI.Xaml.Automation.AutomationAnnotation", guidOf(0x4906fa52u, 0xddc0u, 0x4e69u, 0xb76b019d928d822fuL)), type, element?.ptr, out.ptr))
    out.value!!
}

object AutomationBulletStyle {
    const val None: Int = 0
    const val HollowRoundBullet: Int = 1
    const val FilledRoundBullet: Int = 2
    const val HollowSquareBullet: Int = 3
    const val FilledSquareBullet: Int = 4
    const val DashBullet: Int = 5
    const val Other: Int = 6
}

object AutomationCaretBidiMode {
    const val LTR: Int = 0
    const val RTL: Int = 1
}

object AutomationCaretPosition {
    const val Unknown: Int = 0
    const val EndOfLine: Int = 1
    const val BeginningOfLine: Int = 2
}

private fun abiIAutomationElementIdentifiersStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElementIdentifiersStatics7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationElementIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe68a63cfu, 0x4345u, 0x4e2du, 0x8a6a49cce1fa2dccuL)
        val positionInSetProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics3_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xf5cbebdu, 0xb3ebu, 0x4083u, 0xadc70c2f39bb3543uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val sizeOfSetProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics3_7(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xf5cbebdu, 0xb3ebu, 0x4083u, 0xadc70c2f39bb3543uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val levelProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics3_8(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xf5cbebdu, 0xb3ebu, 0x4083u, 0xadc70c2f39bb3543uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val annotationsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics3_9(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xf5cbebdu, 0xb3ebu, 0x4083u, 0xadc70c2f39bb3543uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val cultureProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics6_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xde52b00du, 0x8328u, 0x4eaeu, 0x8035f8db99c8bac4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val acceleratorKeyProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val accessKeyProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val automationIdProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val boundingRectangleProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val classNameProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val clickablePointProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_11(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val controlTypeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_12(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val hasKeyboardFocusProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_13(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val helpTextProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_14(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isContentElementProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_15(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isControlElementProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_16(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isEnabledProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_17(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isKeyboardFocusableProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_18(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isOffscreenProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_19(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isPasswordProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_20(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isRequiredForFormProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_21(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val itemStatusProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_22(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val itemTypeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_23(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val labeledByProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_24(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val localizedControlTypeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_25(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val nameProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_26(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val orientationProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_27(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val liveSettingProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics_28(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x4549399fu, 0x8340u, 0x4d67u, 0xb9bf8c2ac6a0773auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val landmarkTypeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics4_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x5af51f75u, 0x5913u, 0x4d78u, 0xb330a6f50b73ed9buL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val localizedLandmarkTypeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics4_7(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x5af51f75u, 0x5913u, 0x4d78u, 0xb330a6f50b73ed9buL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isDialogProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics8_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x8517b060u, 0x806cu, 0x5dc5u, 0xbc41891bb5a47adfuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isPeripheralProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isDataValidForFormProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_7(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val fullDescriptionProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_8(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val describedByProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_9(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val flowsToProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_10(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val flowsFromProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics5_11(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0x986a8206u, 0xde59u, 0x42f9u, 0xa1e762b8af9e756duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val controlledPeersProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics2_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xb5cbb1e2u, 0xd55fu, 0x46a9u, 0x9eda1a4742515dc3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val headingLevelProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationElementIdentifiersStatics7_6(factory("Windows.UI.Xaml.Automation.AutomationElementIdentifiers", guidOf(0xf1abb2u, 0x742cu, 0x446au, 0xa8f61672b10d2874uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object AutomationFlowDirections {
    const val Default: Int = 0
    const val RightToLeft: Int = 1
    const val BottomToTop: Int = 2
    const val Vertical: Int = 3
}

object AutomationOutlineStyles {
    const val None: Int = 0
    const val Outline: Int = 1
    const val Shadow: Int = 2
    const val Engraved: Int = 3
    const val Embossed: Int = 4
}

private fun abiIAutomationPropertiesStatics8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics8_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics8_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAutomationPropertiesStatics9_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics9_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics9_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAutomationPropertiesStatics5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAutomationPropertiesStatics5_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_DependencyObject: CValue<GUID> get() = guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)

private fun abiIVector_1_6_24661(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_24662(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DependencyObject: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)

private fun abiIVectorView_1_6_24663(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_24664(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DependencyObject(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24663(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24664(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)
    }
}

private fun abiIVector_1_8_24665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_24666(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_24667(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_24668(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_24669(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_24670(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_24671(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_DependencyObject(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24661(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24662(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.automation.IVectorView_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24665(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.IVectorView_DependencyObject(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24666(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24667(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24668(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24669(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24670(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24671(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)
    }
}

private fun abiIAutomationPropertiesStatics5_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics5_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics5_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAutomationPropertiesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics_35(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics6_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics7_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics7_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_UIElement: CValue<GUID> get() = guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)

val IID_IVectorView_UIElement: CValue<GUID> get() = guidOf(0xf3864c10u, 0x14a4u, 0x5516u, 0xb1d963b6579429b1uL)

class IVectorView_UIElement(ptr: COpaquePointer) : ComVector<windows.ui.xaml.UIElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24663(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24664(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3864c10u, 0x14a4u, 0x5516u, 0xb1d963b6579429b1uL)
    }
}

class IVector_UIElement(ptr: COpaquePointer) : ComVector<windows.ui.xaml.UIElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24661(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24662(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.automation.IVectorView_UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24665(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.IVectorView_UIElement(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24666(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24667(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24668(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24669(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24670(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24671(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4c1e3acu, 0x8768u, 0x5b9du, 0xa661f63330b8507buL)
    }
}

private fun abiIAutomationPropertiesStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics4_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics4_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationPropertiesStatics3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAutomationPropertiesStatics3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAutomationPropertiesStatics3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AutomationAnnotation: CValue<GUID> get() = guidOf(0x73596c82u, 0xf6e5u, 0x5b57u, 0x8dc5556cb7a8fbe6uL)

val IID_IVectorView_AutomationAnnotation: CValue<GUID> get() = guidOf(0xa4b8a26cu, 0x9009u, 0x5394u, 0x98c898107e80db61uL)

class IVectorView_AutomationAnnotation(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.AutomationAnnotation?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.AutomationAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_24663(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.AutomationAnnotation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_24664(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4b8a26cu, 0x9009u, 0x5394u, 0x98c898107e80db61uL)
    }
}

class IVector_AutomationAnnotation(ptr: COpaquePointer) : ComVector<windows.ui.xaml.automation.AutomationAnnotation?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.automation.AutomationAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_24661(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.automation.AutomationAnnotation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_24662(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.automation.IVectorView_AutomationAnnotation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_24665(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.automation.IVectorView_AutomationAnnotation(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.automation.AutomationAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_10_24666(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.automation.AutomationAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_11_24667(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_24668(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.automation.AutomationAnnotation?): Unit = memScoped {
        checkHresult(abiIVector_1_13_24669(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_24670(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_24671(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73596c82u, 0xf6e5u, 0x5b57u, 0x8dc5556cb7a8fbe6uL)
    }
}

private fun abiIAutomationPropertiesStatics3_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AutomationProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68d7232cu, 0xe622u, 0x48e9u, 0xaf0b1ffa33cc5cbauL)
        val isDialogProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics8_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x432eca20u, 0x171au, 0x560du, 0x85243e651d3ad6cauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsDialog(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAutomationPropertiesStatics8_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x432eca20u, 0x171au, 0x560du, 0x85243e651d3ad6cauL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsDialog(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics8_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x432eca20u, 0x171au, 0x560du, 0x85243e651d3ad6cauL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val automationControlTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics9_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x2f20b1d1u, 0x87b2u, 0x5562u, 0x8077da593edafd2duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAutomationControlType(element: windows.ui.xaml.UIElement?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics9_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x2f20b1d1u, 0x87b2u, 0x5562u, 0x8077da593edafd2duL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setAutomationControlType(element: windows.ui.xaml.UIElement?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics9_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x2f20b1d1u, 0x87b2u, 0x5562u, 0x8077da593edafd2duL)), element?.ptr, value0))
            Unit
        }
    
        val isPeripheralProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsPeripheral(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAutomationPropertiesStatics5_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsPeripheral(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics5_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val isDataValidForFormProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_9(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsDataValidForForm(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAutomationPropertiesStatics5_10(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsDataValidForForm(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics5_11(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val fullDescriptionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_12(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getFullDescription(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_13(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setFullDescription(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics5_14(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, h1))
            Unit
        }
    
        val localizedControlTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_15(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLocalizedControlType(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_16(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setLocalizedControlType(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics5_17(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, h1))
            Unit
        }
    
        val describedByProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_18(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getDescribedBy(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.automation.IVector_DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_19(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.IVector_DependencyObject(it) }
        }
    
        val flowsToProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_20(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getFlowsTo(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.automation.IVector_DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_21(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.IVector_DependencyObject(it) }
        }
    
        val flowsFromProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_22(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getFlowsFrom(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.automation.IVector_DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics5_23(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xbe35b26u, 0xc8f9u, 0x41a2u, 0xb4dbe6a7a32b0c34uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.IVector_DependencyObject(it) }
        }
    
        val acceleratorKeyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAcceleratorKey(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setAcceleratorKey(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val accessKeyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_9(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAccessKey(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_10(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setAccessKey(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_11(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val automationIdProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_12(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAutomationId(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_13(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setAutomationId(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_14(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val helpTextProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_15(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getHelpText(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_16(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setHelpText(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_17(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val isRequiredForFormProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_18(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsRequiredForForm(element: windows.ui.xaml.DependencyObject?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAutomationPropertiesStatics_19(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsRequiredForForm(element: windows.ui.xaml.DependencyObject?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics_20(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val itemStatusProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_21(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getItemStatus(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_22(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setItemStatus(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_23(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val itemTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_24(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getItemType(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_25(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setItemType(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_26(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val labeledByProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_27(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLabeledBy(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.UIElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_28(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.UIElement(it) }
        }
    
        fun setLabeledBy(element: windows.ui.xaml.DependencyObject?, value0: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics_29(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, value0?.ptr))
            Unit
        }
    
        val nameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_30(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getName(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_31(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setName(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics_32(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, h1))
            Unit
        }
    
        val liveSettingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics_33(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLiveSetting(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics_34(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setLiveSetting(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics_35(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xb618fd7bu, 0x32d0u, 0x4970u, 0x9c427c039ac7be78uL)), element?.ptr, value0))
            Unit
        }
    
        val cultureProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics6_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xc61e030fu, 0xeb49u, 0x4e5du, 0xb0124c1c96c3901buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getCulture(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics6_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xc61e030fu, 0xeb49u, 0x4e5du, 0xb0124c1c96c3901buL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setCulture(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics6_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xc61e030fu, 0xeb49u, 0x4e5du, 0xb0124c1c96c3901buL)), element?.ptr, value0))
            Unit
        }
    
        val headingLevelProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics7_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7e98bf3u, 0x8f91u, 0x4068u, 0xa4adb7b402d10a2cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getHeadingLevel(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics7_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7e98bf3u, 0x8f91u, 0x4068u, 0xa4adb7b402d10a2cuL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setHeadingLevel(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics7_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7e98bf3u, 0x8f91u, 0x4068u, 0xa4adb7b402d10a2cuL)), element?.ptr, value0))
            Unit
        }
    
        val accessibilityViewProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics2_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x3976547fu, 0x7089u, 0x4801u, 0x8f1daab78090d1a0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAccessibilityView(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics2_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x3976547fu, 0x7089u, 0x4801u, 0x8f1daab78090d1a0uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setAccessibilityView(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics2_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x3976547fu, 0x7089u, 0x4801u, 0x8f1daab78090d1a0uL)), element?.ptr, value0))
            Unit
        }
    
        val controlledPeersProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics2_9(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x3976547fu, 0x7089u, 0x4801u, 0x8f1daab78090d1a0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getControlledPeers(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.automation.IVector_UIElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics2_10(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x3976547fu, 0x7089u, 0x4801u, 0x8f1daab78090d1a0uL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.IVector_UIElement(it) }
        }
    
        val landmarkTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics4_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLandmarkType(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics4_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setLandmarkType(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics4_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), element?.ptr, value0))
            Unit
        }
    
        val localizedLandmarkTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics4_9(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLocalizedLandmarkType(element: windows.ui.xaml.DependencyObject?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics4_10(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setLocalizedLandmarkType(element: windows.ui.xaml.DependencyObject?, value0: String): Unit = memScoped {
            val h1 = hstringOf(value0)
            checkHresult(abiIAutomationPropertiesStatics4_11(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0xf7d62655u, 0x311au, 0x4b7cu, 0xa131524e89cd3cf9uL)), element?.ptr, h1))
            Unit
        }
    
        val positionInSetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics3_6(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getPositionInSet(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics3_7(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setPositionInSet(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics3_8(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, value0))
            Unit
        }
    
        val sizeOfSetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics3_9(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getSizeOfSet(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics3_10(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setSizeOfSet(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics3_11(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, value0))
            Unit
        }
    
        val levelProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics3_12(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLevel(element: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIAutomationPropertiesStatics3_13(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, out.ptr))
            out.value
        }
    
        fun setLevel(element: windows.ui.xaml.DependencyObject?, value0: Int): Unit = memScoped {
            checkHresult(abiIAutomationPropertiesStatics3_14(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, value0))
            Unit
        }
    
        val annotationsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics3_15(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getAnnotations(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.automation.IVector_AutomationAnnotation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAutomationPropertiesStatics3_16(factory("Windows.UI.Xaml.Automation.AutomationProperties", guidOf(0x7b75d735u, 0x5cb1u, 0x42adu, 0x9b575faba8c1867fuL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.automation.IVector_AutomationAnnotation(it) }
        }
    
    }
}

class AutomationProperty(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb627195bu, 0x3227u, 0x4e16u, 0x9534ddece30ddb46uL)
    }
}

object AutomationStyleId {
    const val Heading1: Int = 70001
    const val Heading2: Int = 70002
    const val Heading3: Int = 70003
    const val Heading4: Int = 70004
    const val Heading5: Int = 70005
    const val Heading6: Int = 70006
    const val Heading7: Int = 70007
    const val Heading8: Int = 70008
    const val Heading9: Int = 70009
    const val Title: Int = 70010
    const val Subtitle: Int = 70011
    const val Normal: Int = 70012
    const val Emphasis: Int = 70013
    const val Quote: Int = 70014
    const val BulletedList: Int = 70015
}

object AutomationTextDecorationLineStyle {
    const val None: Int = 0
    const val Single: Int = 1
    const val WordsOnly: Int = 2
    const val Double: Int = 3
    const val Dot: Int = 4
    const val Dash: Int = 5
    const val DashDot: Int = 6
    const val DashDotDot: Int = 7
    const val Wavy: Int = 8
    const val ThickSingle: Int = 9
    const val DoubleWavy: Int = 10
    const val ThickWavy: Int = 11
    const val LongDash: Int = 12
    const val ThickDash: Int = 13
    const val ThickDashDot: Int = 14
    const val ThickDashDotDot: Int = 15
    const val ThickDot: Int = 16
    const val ThickLongDash: Int = 17
    const val Other: Int = 18
}

object AutomationTextEditChangeType {
    const val None: Int = 0
    const val AutoCorrect: Int = 1
    const val Composition: Int = 2
    const val CompositionFinalized: Int = 3
}

private fun abiIDockPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DockPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccd7f4e6u, 0xe4f9u, 0x47ffu, 0xbde7378b11f78e09uL)
        val dockPositionProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDockPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.DockPatternIdentifiers", guidOf(0x2b87245cu, 0xed80u, 0x4fe5u, 0x8eb4708a39c841e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object DockPosition {
    const val Top: Int = 0
    const val Left: Int = 1
    const val Bottom: Int = 2
    const val Right: Int = 3
    const val Fill: Int = 4
    const val None: Int = 5
}

private fun abiIDragPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6266e985u, 0x4d07u, 0x4e80u, 0x82eb8f96690a1a0cuL)
        val dropEffectProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.DragPatternIdentifiers", guidOf(0x2a05379du, 0x1755u, 0x4082u, 0x9d9046f1411d7986uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val dropEffectsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.DragPatternIdentifiers", guidOf(0x2a05379du, 0x1755u, 0x4082u, 0x9d9046f1411d7986uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val grabbedItemsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.DragPatternIdentifiers", guidOf(0x2a05379du, 0x1755u, 0x4082u, 0x9d9046f1411d7986uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isGrabbedProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.DragPatternIdentifiers", guidOf(0x2a05379du, 0x1755u, 0x4082u, 0x9d9046f1411d7986uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIDropTargetPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropTargetPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DropTargetPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11865133u, 0xa6feu, 0x4634u, 0xbd180ef612b7b208uL)
        val dropTargetEffectProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDropTargetPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.DropTargetPatternIdentifiers", guidOf(0x1b693304u, 0x89fbu, 0x4b0au, 0x9452ca2c66aaf9f3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val dropTargetEffectsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDropTargetPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.DropTargetPatternIdentifiers", guidOf(0x1b693304u, 0x89fbu, 0x4b0au, 0x9452ca2c66aaf9f3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIExpandCollapsePatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExpandCollapsePatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb006bac0u, 0x751bu, 0x4d55u, 0x92cb613ec1bdf5d0uL)
        val expandCollapseStateProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExpandCollapsePatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.ExpandCollapsePatternIdentifiers", guidOf(0xd7816fd4u, 0x6ee0u, 0x4f38u, 0x8e1456ef21adacfduL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object ExpandCollapseState {
    const val Collapsed: Int = 0
    const val Expanded: Int = 1
    const val PartiallyExpanded: Int = 2
    const val LeafNode: Int = 3
}

private fun abiIGridItemPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemPatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GridItemPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x757744f1u, 0x3285u, 0x4fb1u, 0x803b2545bd431599uL)
        val columnProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridItemPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.GridItemPatternIdentifiers", guidOf(0x217d2402u, 0x5e46u, 0x4d61u, 0x8794b8ee8e774714uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val columnSpanProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridItemPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.GridItemPatternIdentifiers", guidOf(0x217d2402u, 0x5e46u, 0x4d61u, 0x8794b8ee8e774714uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val containingGridProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridItemPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.GridItemPatternIdentifiers", guidOf(0x217d2402u, 0x5e46u, 0x4d61u, 0x8794b8ee8e774714uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridItemPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.GridItemPatternIdentifiers", guidOf(0x217d2402u, 0x5e46u, 0x4d61u, 0x8794b8ee8e774714uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowSpanProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridItemPatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.GridItemPatternIdentifiers", guidOf(0x217d2402u, 0x5e46u, 0x4d61u, 0x8794b8ee8e774714uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIGridPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GridPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc902980fu, 0x96c5u, 0x450cu, 0x90447e52c24f9e94uL)
        val columnCountProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.GridPatternIdentifiers", guidOf(0x7bc452f3u, 0xa181u, 0x4137u, 0x8de91f9b1a8320eduL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowCountProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGridPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.GridPatternIdentifiers", guidOf(0x7bc452f3u, 0xa181u, 0x4137u, 0x8de91f9b1a8320eduL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIMultipleViewPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultipleViewPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MultipleViewPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d5cd3b8u, 0x1e12u, 0x488bu, 0xb0ea5e6cb89816e1uL)
        val currentViewProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMultipleViewPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.MultipleViewPatternIdentifiers", guidOf(0xa9cfa66fu, 0x6b84u, 0x4d71u, 0x9e48d764d3bcda8euL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val supportedViewsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMultipleViewPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.MultipleViewPatternIdentifiers", guidOf(0xa9cfa66fu, 0x6b84u, 0x4d71u, 0x9e48d764d3bcda8euL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIRangeValuePatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValuePatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValuePatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValuePatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValuePatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValuePatternIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RangeValuePatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8760f45u, 0x33c9u, 0x467du, 0xbc9ed1515263ace1uL)
        val isReadOnlyProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val largeChangeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val maximumProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val minimumProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val smallChangeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val valueProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRangeValuePatternIdentifiersStatics_11(factory("Windows.UI.Xaml.Automation.RangeValuePatternIdentifiers", guidOf(0xce23450fu, 0x1c27u, 0x457fu, 0xb8157a5e46863dbbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object RowOrColumnMajor {
    const val RowMajor: Int = 0
    const val ColumnMajor: Int = 1
    const val Indeterminate: Int = 2
}

object ScrollAmount {
    const val LargeDecrement: Int = 0
    const val SmallDecrement: Int = 1
    const val NoAmount: Int = 2
    const val LargeIncrement: Int = 3
    const val SmallIncrement: Int = 4
}

private fun abiIScrollPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollPatternIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScrollPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x366b1003u, 0x425cu, 0x4951u, 0xae83d521e73bc696uL)
        val horizontallyScrollableProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val horizontalScrollPercentProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val horizontalViewSizeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val noScroll: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value
        }
    
        val verticallyScrollableProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val verticalScrollPercentProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_11(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val verticalViewSizeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScrollPatternIdentifiersStatics_12(factory("Windows.UI.Xaml.Automation.ScrollPatternIdentifiers", guidOf(0x4bf8e0a1u, 0xfb7fu, 0x4fa4u, 0x83b3cfaeb103a685uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiISelectionItemPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SelectionItemPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dafa41au, 0x3ef8u, 0x4bb5u, 0xa02b3ee1b2274740uL)
        val isSelectedProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectionItemPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.SelectionItemPatternIdentifiers", guidOf(0xa918d163u, 0x487eu, 0x4e3eu, 0x9f867b44acbe27ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val selectionContainerProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectionItemPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.SelectionItemPatternIdentifiers", guidOf(0xa918d163u, 0x487eu, 0x4e3eu, 0x9f867b44acbe27ceuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiISelectionPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SelectionPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4aa66fb0u, 0xe3f7u, 0x475fu, 0xb78df8a83bb730c4uL)
        val canSelectMultipleProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectionPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.SelectionPatternIdentifiers", guidOf(0x93035b4cu, 0x6b50u, 0x40a1u, 0xb23f5c78ddbd479auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isSelectionRequiredProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectionPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.SelectionPatternIdentifiers", guidOf(0x93035b4cu, 0x6b50u, 0x40a1u, 0xb23f5c78ddbd479auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val selectionProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISelectionPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.SelectionPatternIdentifiers", guidOf(0x93035b4cu, 0x6b50u, 0x40a1u, 0xb23f5c78ddbd479auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiISpreadsheetItemPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpreadsheetItemPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84347e19u, 0xca4bu, 0x46a2u, 0xa794c87928a3b1abuL)
        val formulaProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpreadsheetItemPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.SpreadsheetItemPatternIdentifiers", guidOf(0x43658779u, 0x5380u, 0x4f12u, 0xb468b4f368ad4499uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIStylesPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesPatternIdentifiersStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StylesPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0e4e201u, 0xe89du, 0x436bu, 0x82874f7903466879uL)
        val extendedPropertiesProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val fillColorProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val fillPatternColorProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val fillPatternStyleProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val shapeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val styleIdProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_11(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val styleNameProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStylesPatternIdentifiersStatics_12(factory("Windows.UI.Xaml.Automation.StylesPatternIdentifiers", guidOf(0x528a457au, 0xbc3cu, 0x4d48u, 0x94af1f68703ca296uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object SupportedTextSelection {
    const val None: Int = 0
    const val Single: Int = 1
    const val Multiple: Int = 2
}

object SynchronizedInputType {
    const val KeyUp: Int = 1
    const val KeyDown: Int = 2
    const val LeftMouseUp: Int = 4
    const val LeftMouseDown: Int = 8
    const val RightMouseUp: Int = 16
    const val RightMouseDown: Int = 32
}

private fun abiITableItemPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableItemPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TableItemPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc326e5adu, 0x8077u, 0x4c64u, 0x98e4e83bcf1b4389uL)
        val columnHeaderItemsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITableItemPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.TableItemPatternIdentifiers", guidOf(0x24c4b923u, 0xe9a2u, 0x4de9u, 0xb2a4a8b22d0be362uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowHeaderItemsProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITableItemPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.TableItemPatternIdentifiers", guidOf(0x24c4b923u, 0xe9a2u, 0x4de9u, 0xb2a4a8b22d0be362uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiITablePatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITablePatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITablePatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TablePatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38d104feu, 0xd0cu, 0x412au, 0xbf8d51ede683baf5uL)
        val columnHeadersProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITablePatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.TablePatternIdentifiers", guidOf(0x75073d25u, 0x32c9u, 0x4903u, 0xaecfdc3504cbd244uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowHeadersProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITablePatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.TablePatternIdentifiers", guidOf(0x75073d25u, 0x32c9u, 0x4903u, 0xaecfdc3504cbd244uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val rowOrColumnMajorProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITablePatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.TablePatternIdentifiers", guidOf(0x75073d25u, 0x32c9u, 0x4903u, 0xaecfdc3504cbd244uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiITogglePatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TogglePatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e191f6bu, 0x34d4u, 0x4ae7u, 0x83ac29f88882d985uL)
        val toggleStateProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITogglePatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.TogglePatternIdentifiers", guidOf(0xc7f75544u, 0x14a5u, 0x4f2fu, 0x92fc760524de06eauL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object ToggleState {
    const val Off: Int = 0
    const val On: Int = 1
    const val Indeterminate: Int = 2
}

private fun abiITransformPattern2IdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformPattern2IdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformPattern2IdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformPattern2IdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TransformPattern2Identifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aaa03du, 0xdea7u, 0x402fu, 0x80979a2783d60e5duL)
        val canZoomProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPattern2IdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.TransformPattern2Identifiers", guidOf(0x78963644u, 0x11f0u, 0x467cu, 0xa72b5dac41c1f6feuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val zoomLevelProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPattern2IdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.TransformPattern2Identifiers", guidOf(0x78963644u, 0x11f0u, 0x467cu, 0xa72b5dac41c1f6feuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val maxZoomProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPattern2IdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.TransformPattern2Identifiers", guidOf(0x78963644u, 0x11f0u, 0x467cu, 0xa72b5dac41c1f6feuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val minZoomProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPattern2IdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.TransformPattern2Identifiers", guidOf(0x78963644u, 0x11f0u, 0x467cu, 0xa72b5dac41c1f6feuL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiITransformPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TransformPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4115b8cu, 0xc3c8u, 0x4a37u, 0xb9942709a7811665uL)
        val canMoveProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.TransformPatternIdentifiers", guidOf(0x4570edabu, 0xd705u, 0x40c4u, 0xa1dce9acfcef85f6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val canResizeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.TransformPatternIdentifiers", guidOf(0x4570edabu, 0xd705u, 0x40c4u, 0xa1dce9acfcef85f6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val canRotateProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.TransformPatternIdentifiers", guidOf(0x4570edabu, 0xd705u, 0x40c4u, 0xa1dce9acfcef85f6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

private fun abiIValuePatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValuePatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ValuePatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x425bf64cu, 0x5333u, 0x4e41u, 0xb4702bad14ecd085uL)
        val isReadOnlyProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIValuePatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.ValuePatternIdentifiers", guidOf(0xc247e8f7u, 0xadccu, 0x440fu, 0xb12333788a40525auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val valueProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIValuePatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.ValuePatternIdentifiers", guidOf(0xc247e8f7u, 0xadccu, 0x440fu, 0xb12333788a40525auL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object WindowInteractionState {
    const val Running: Int = 0
    const val Closing: Int = 1
    const val ReadyForUserInteraction: Int = 2
    const val BlockedByModalWindow: Int = 3
    const val NotResponding: Int = 4
}

private fun abiIWindowPatternIdentifiersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowPatternIdentifiersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowPatternIdentifiersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowPatternIdentifiersStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowPatternIdentifiersStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowPatternIdentifiersStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowPatternIdentifiers(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f78bb4u, 0x7032u, 0x41e2u, 0xb79e27b74a8628deuL)
        val canMaximizeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_6(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val canMinimizeProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_7(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isModalProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_8(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val isTopmostProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_9(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val windowInteractionStateProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_10(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
        val windowVisualStateProperty: windows.ui.xaml.automation.AutomationProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowPatternIdentifiersStatics_11(factory("Windows.UI.Xaml.Automation.WindowPatternIdentifiers", guidOf(0x7d0ad06u, 0x6302u, 0x4d29u, 0x878b19da03fc228duL)), out.ptr))
            out.value?.let { windows.ui.xaml.automation.AutomationProperty(it) }
        }
    
    }
}

object WindowVisualState {
    const val Normal: Int = 0
    const val Maximized: Int = 1
    const val Minimized: Int = 2
}

object ZoomUnit {
    const val NoAmount: Int = 0
    const val LargeDecrement: Int = 1
    const val SmallDecrement: Int = 2
    const val LargeIncrement: Int = 3
    const val SmallIncrement: Int = 4
}

