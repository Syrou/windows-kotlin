@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.wpf

import kotlinx.cinterop.*
import windows.runtime.*

const val MILBITMAPEFFECT_SDK_VERSION: UInt = 0x1000000u

val CLSID_MILBitmapEffectGroup: CValue<GUID> get() = guidOf(0xac9c1a9au, 0x7e18u, 0x4f64u, 0xac7e47cf7f051e95uL)

val CLSID_MILBitmapEffectBlur: CValue<GUID> get() = guidOf(0xa924df87u, 0x225du, 0x4373u, 0x8f5bb90ec85ae3deuL)

val CLSID_MILBitmapEffectDropShadow: CValue<GUID> get() = guidOf(0x459a3fbeu, 0xd8acu, 0x4692u, 0x874b7a265715aa16uL)

val CLSID_MILBitmapEffectOuterGlow: CValue<GUID> get() = guidOf(0xe2161bddu, 0x7eb6u, 0x4725u, 0x9c0b8a2a1b4f0667uL)

val CLSID_MILBitmapEffectBevel: CValue<GUID> get() = guidOf(0xfd361dbeu, 0x6c9bu, 0x4de0u, 0x8290f6400c2737eduL)

val CLSID_MILBitmapEffectEmboss: CValue<GUID> get() = guidOf(0xcd299846u, 0x824fu, 0x47ecu, 0xa00712aa767f2816uL)

private fun abiIMILBitmapEffect_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMILBitmapEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffect_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOutput(uiIndex: UInt, pContext: CPointer<*>?, ppBitmapSource: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffect_3(ptr, uiIndex, pContext, ppBitmapSource))
    fun GetOutput(uiIndex: UInt, pContext: CValuesRef<*>?, ppBitmapSource: CValuesRef<*>?): Int = memScoped { GetOutput(uiIndex, pContext?.getPointer(this), ppBitmapSource?.getPointer(this)) }
    fun GetParentEffect(ppParentEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffect_4(ptr, ppParentEffect))
    fun GetParentEffect(ppParentEffect: CValuesRef<*>?): Int = memScoped { GetParentEffect(ppParentEffect?.getPointer(this)) }
    fun SetInputSource(uiIndex: UInt, pBitmapSource: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffect_5(ptr, uiIndex, pBitmapSource))
    fun SetInputSource(uiIndex: UInt, pBitmapSource: CValuesRef<*>?): Int = memScoped { SetInputSource(uiIndex, pBitmapSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a6ff321u, 0xc944u, 0x4a1bu, 0x99449954af301258uL)
    }
}

interface IMILBitmapEffectImpl {
    fun GetOutput(uiIndex: UInt, pContext: COpaquePointer?, ppBitmapSource: COpaquePointer?): Int
    fun GetParentEffect(ppParentEffect: COpaquePointer?): Int
    fun SetInputSource(uiIndex: UInt, pBitmapSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a6ff321u, 0xc944u, 0x4a1bu, 0x99449954af301258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a6ff321u, 0xc944u, 0x4a1bu, 0x99449954af301258uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImpl).GetOutput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImpl).GetParentEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImpl).SetInputSource(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectConnections_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectConnections_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffectConnections(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputConnector(uiIndex: UInt, ppConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnections_3(ptr, uiIndex, ppConnector))
    fun GetInputConnector(uiIndex: UInt, ppConnector: CValuesRef<*>?): Int = memScoped { GetInputConnector(uiIndex, ppConnector?.getPointer(this)) }
    fun GetOutputConnector(uiIndex: UInt, ppConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnections_4(ptr, uiIndex, ppConnector))
    fun GetOutputConnector(uiIndex: UInt, ppConnector: CValuesRef<*>?): Int = memScoped { GetOutputConnector(uiIndex, ppConnector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b5d861u, 0x9b1au, 0x4374u, 0x89b0dec4874d6a81uL)
    }
}

interface IMILBitmapEffectConnectionsImpl {
    fun GetInputConnector(uiIndex: UInt, ppConnector: COpaquePointer?): Int
    fun GetOutputConnector(uiIndex: UInt, ppConnector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b5d861u, 0x9b1au, 0x4374u, 0x89b0dec4874d6a81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2b5d861u, 0x9b1au, 0x4374u, 0x89b0dec4874d6a81uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsImpl).GetInputConnector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsImpl).GetOutputConnector(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectConnectionsInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnectionsInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnectionsInfo_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectConnectionsInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffectConnectionsInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNumberInputs(puiNumInputs: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectionsInfo_3(ptr, puiNumInputs))
    fun GetNumberInputs(puiNumInputs: CValuesRef<*>?): Int = memScoped { GetNumberInputs(puiNumInputs?.getPointer(this)) }
    fun GetNumberOutputs(puiNumOutputs: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectionsInfo_4(ptr, puiNumOutputs))
    fun GetNumberOutputs(puiNumOutputs: CValuesRef<*>?): Int = memScoped { GetNumberOutputs(puiNumOutputs?.getPointer(this)) }
    fun GetInputConnectorInfo(uiIndex: UInt, ppConnectorInfo: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectionsInfo_5(ptr, uiIndex, ppConnectorInfo))
    fun GetInputConnectorInfo(uiIndex: UInt, ppConnectorInfo: CValuesRef<*>?): Int = memScoped { GetInputConnectorInfo(uiIndex, ppConnectorInfo?.getPointer(this)) }
    fun GetOutputConnectorInfo(uiIndex: UInt, ppConnectorInfo: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectionsInfo_6(ptr, uiIndex, ppConnectorInfo))
    fun GetOutputConnectorInfo(uiIndex: UInt, ppConnectorInfo: CValuesRef<*>?): Int = memScoped { GetOutputConnectorInfo(uiIndex, ppConnectorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476b538au, 0xc765u, 0x4237u, 0xba4ad6a880ff0cfcuL)
    }
}

interface IMILBitmapEffectConnectionsInfoImpl {
    fun GetNumberInputs(puiNumInputs: COpaquePointer?): Int
    fun GetNumberOutputs(puiNumOutputs: COpaquePointer?): Int
    fun GetInputConnectorInfo(uiIndex: UInt, ppConnectorInfo: COpaquePointer?): Int
    fun GetOutputConnectorInfo(uiIndex: UInt, ppConnectorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476b538au, 0xc765u, 0x4237u, 0xba4ad6a880ff0cfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x476b538au, 0xc765u, 0x4237u, 0xba4ad6a880ff0cfcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsInfoImpl).GetNumberInputs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsInfoImpl).GetNumberOutputs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsInfoImpl).GetInputConnectorInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectionsInfoImpl).GetOutputConnectorInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectConnector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectConnector(ptr: COpaquePointer) : IMILBitmapEffectConnectorInfo(ptr) {
    fun IsConnected(pfConnected: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnector_7(ptr, pfConnected))
    fun IsConnected(pfConnected: CValuesRef<*>?): Int = memScoped { IsConnected(pfConnected?.getPointer(this)) }
    fun GetBitmapEffect(ppEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnector_8(ptr, ppEffect))
    fun GetBitmapEffect(ppEffect: CValuesRef<*>?): Int = memScoped { GetBitmapEffect(ppEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf59567b3u, 0x76c1u, 0x4d47u, 0xba1e79f955e350efuL)
    }
}

interface IMILBitmapEffectConnectorImpl : IMILBitmapEffectConnectorInfoImpl {
    fun IsConnected(pfConnected: COpaquePointer?): Int
    fun GetBitmapEffect(ppEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf59567b3u, 0x76c1u, 0x4d47u, 0xba1e79f955e350efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf59567b3u, 0x76c1u, 0x4d47u, 0xba1e79f955e350efuL), guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).GetIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).GetOptimalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).GetNumberFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorImpl).GetBitmapEffect(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectConnectorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnectorInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnectorInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectConnectorInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffectConnectorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIndex(puiIndex: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectorInfo_3(ptr, puiIndex))
    fun GetIndex(puiIndex: CValuesRef<*>?): Int = memScoped { GetIndex(puiIndex?.getPointer(this)) }
    fun GetOptimalFormat(pFormat: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectorInfo_4(ptr, pFormat))
    fun GetOptimalFormat(pFormat: CValuesRef<*>?): Int = memScoped { GetOptimalFormat(pFormat?.getPointer(this)) }
    fun GetNumberFormats(pulNumberFormats: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectorInfo_5(ptr, pulNumberFormats))
    fun GetNumberFormats(pulNumberFormats: CValuesRef<*>?): Int = memScoped { GetNumberFormats(pulNumberFormats?.getPointer(this)) }
    fun GetFormat(ulIndex: UInt, pFormat: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectConnectorInfo_6(ptr, ulIndex, pFormat))
    fun GetFormat(ulIndex: UInt, pFormat: CValuesRef<*>?): Int = memScoped { GetFormat(ulIndex, pFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)
    }
}

interface IMILBitmapEffectConnectorInfoImpl {
    fun GetIndex(puiIndex: COpaquePointer?): Int
    fun GetOptimalFormat(pFormat: COpaquePointer?): Int
    fun GetNumberFormats(pulNumberFormats: COpaquePointer?): Int
    fun GetFormat(ulIndex: UInt, pFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorInfoImpl).GetIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorInfoImpl).GetOptimalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorInfoImpl).GetNumberFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectConnectorInfoImpl).GetFormat(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMILBitmapEffectEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMILBitmapEffectEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PropertyChange(pEffect: CPointer<*>?, bstrPropertyName: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectEvents_3(ptr, pEffect, bstrPropertyName))
    fun PropertyChange(pEffect: CValuesRef<*>?, bstrPropertyName: CValuesRef<*>?): Int = memScoped { PropertyChange(pEffect?.getPointer(this), bstrPropertyName?.getPointer(this)) }
    fun DirtyRegion(pEffect: CPointer<*>?, pRect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectEvents_4(ptr, pEffect, pRect))
    fun DirtyRegion(pEffect: CValuesRef<*>?, pRect: CValuesRef<*>?): Int = memScoped { DirtyRegion(pEffect?.getPointer(this), pRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e880dd8u, 0xf8ceu, 0x457bu, 0x8199d60bb3d7ef98uL)
    }
}

interface IMILBitmapEffectEventsImpl {
    fun PropertyChange(pEffect: COpaquePointer?, bstrPropertyName: COpaquePointer?): Int
    fun DirtyRegion(pEffect: COpaquePointer?, pRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e880dd8u, 0xf8ceu, 0x457bu, 0x8199d60bb3d7ef98uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e880dd8u, 0xf8ceu, 0x457bu, 0x8199d60bb3d7ef98uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectEventsImpl).PropertyChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectEventsImpl).DirtyRegion(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMILBitmapEffectFactory_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectFactory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateEffect(pguidEffect: CPointer<*>?, ppEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectFactory_3(ptr, pguidEffect, ppEffect))
    fun CreateEffect(pguidEffect: CValuesRef<*>?, ppEffect: CValuesRef<*>?): Int = memScoped { CreateEffect(pguidEffect?.getPointer(this), ppEffect?.getPointer(this)) }
    fun CreateContext(ppContext: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectFactory_4(ptr, ppContext))
    fun CreateContext(ppContext: CValuesRef<*>?): Int = memScoped { CreateContext(ppContext?.getPointer(this)) }
    fun CreateEffectOuter(ppEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectFactory_5(ptr, ppEffect))
    fun CreateEffectOuter(ppEffect: CValuesRef<*>?): Int = memScoped { CreateEffectOuter(ppEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a9df34u, 0xa403u, 0x4ec7u, 0xb07ebc0682370845uL)
    }
}

interface IMILBitmapEffectFactoryImpl {
    fun CreateEffect(pguidEffect: COpaquePointer?, ppEffect: COpaquePointer?): Int
    fun CreateContext(ppContext: COpaquePointer?): Int
    fun CreateEffectOuter(ppEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a9df34u, 0xa403u, 0x4ec7u, 0xb07ebc0682370845uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33a9df34u, 0xa403u, 0x4ec7u, 0xb07ebc0682370845uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectFactoryImpl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectFactoryImpl).CreateContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectFactoryImpl).CreateEffectOuter(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectGroup_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectGroup_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectGroup_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInteriorInputConnector(uiIndex: UInt, ppConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectGroup_3(ptr, uiIndex, ppConnector))
    fun GetInteriorInputConnector(uiIndex: UInt, ppConnector: CValuesRef<*>?): Int = memScoped { GetInteriorInputConnector(uiIndex, ppConnector?.getPointer(this)) }
    fun GetInteriorOutputConnector(uiIndex: UInt, ppConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectGroup_4(ptr, uiIndex, ppConnector))
    fun GetInteriorOutputConnector(uiIndex: UInt, ppConnector: CValuesRef<*>?): Int = memScoped { GetInteriorOutputConnector(uiIndex, ppConnector?.getPointer(this)) }
    fun Add(pEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectGroup_5(ptr, pEffect))
    fun Add(pEffect: CValuesRef<*>?): Int = memScoped { Add(pEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f952360u, 0x698au, 0x4ac6u, 0x81a1bcfdf08eb8e8uL)
    }
}

interface IMILBitmapEffectGroupImpl {
    fun GetInteriorInputConnector(uiIndex: UInt, ppConnector: COpaquePointer?): Int
    fun GetInteriorOutputConnector(uiIndex: UInt, ppConnector: COpaquePointer?): Int
    fun Add(pEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f952360u, 0x698au, 0x4ac6u, 0x81a1bcfdf08eb8e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f952360u, 0x698au, 0x4ac6u, 0x81a1bcfdf08eb8e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImpl).GetInteriorInputConnector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImpl).GetInteriorOutputConnector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImpl).Add(a0) } },
            ))
        }
    }
}

interface IMILBitmapEffectGroupImplImpl {
    fun Preprocess(pContext: COpaquePointer?): Int
    fun GetNumberChildren(puiNumberChildren: COpaquePointer?): Int
    fun GetChildren(pChildren: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78fed518u, 0x1cfcu, 0x4807u, 0x8b856b6e51398f62uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78fed518u, 0x1cfcu, 0x4807u, 0x8b856b6e51398f62uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImplImpl).Preprocess(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImplImpl).GetNumberChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectGroupImplImpl).GetChildren(a0) } },
            ))
        }
    }
}

interface IMILBitmapEffectImplImpl {
    fun IsInPlaceModificationAllowed(pOutputConnector: COpaquePointer?, pfModifyInPlace: COpaquePointer?): Int
    fun SetParentEffect(pParentEffect: COpaquePointer?): Int
    fun GetInputSource(uiIndex: UInt, ppBitmapSource: COpaquePointer?): Int
    fun GetInputSourceBounds(uiIndex: UInt, pRect: COpaquePointer?): Int
    fun GetInputBitmapSource(uiIndex: UInt, pRenderContext: COpaquePointer?, pfModifyInPlace: COpaquePointer?, ppBitmapSource: COpaquePointer?): Int
    fun GetOutputBitmapSource(uiIndex: UInt, pRenderContext: COpaquePointer?, pfModifyInPlace: COpaquePointer?, ppBitmapSource: COpaquePointer?): Int
    fun Initialize(pInner: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc2468f2u, 0x9936u, 0x47beu, 0xb4af06b5df5dbcbbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc2468f2u, 0x9936u, 0x47beu, 0xb4af06b5df5dbcbbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).IsInPlaceModificationAllowed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).SetParentEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).GetInputSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).GetInputSourceBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).GetInputBitmapSource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).GetOutputBitmapSource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectImplImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectInputConnector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectInputConnector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectInputConnector(ptr: COpaquePointer) : IMILBitmapEffectConnector(ptr) {
    fun ConnectTo(pConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectInputConnector_9(ptr, pConnector))
    fun ConnectTo(pConnector: CValuesRef<*>?): Int = memScoped { ConnectTo(pConnector?.getPointer(this)) }
    fun GetConnection(ppConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectInputConnector_10(ptr, ppConnector))
    fun GetConnection(ppConnector: CValuesRef<*>?): Int = memScoped { GetConnection(ppConnector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b4ecaau, 0x7a3cu, 0x45e7u, 0x8573f4b81b60dd6cuL)
    }
}

interface IMILBitmapEffectInputConnectorImpl : IMILBitmapEffectConnectorImpl {
    fun ConnectTo(pConnector: COpaquePointer?): Int
    fun GetConnection(ppConnector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b4ecaau, 0x7a3cu, 0x45e7u, 0x8573f4b81b60dd6cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9b4ecaau, 0x7a3cu, 0x45e7u, 0x8573f4b81b60dd6cuL), guidOf(0xf59567b3u, 0x76c1u, 0x4d47u, 0xba1e79f955e350efuL), guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetOptimalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetNumberFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetBitmapEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).ConnectTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInputConnectorImpl).GetConnection(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectInteriorInputConnector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectInteriorInputConnector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputConnector(pInputConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectInteriorInputConnector_3(ptr, pInputConnector))
    fun GetInputConnector(pInputConnector: CValuesRef<*>?): Int = memScoped { GetInputConnector(pInputConnector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20287e9eu, 0x86a2u, 0x4e15u, 0x953deb1438a5b842uL)
    }
}

interface IMILBitmapEffectInteriorInputConnectorImpl {
    fun GetInputConnector(pInputConnector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20287e9eu, 0x86a2u, 0x4e15u, 0x953deb1438a5b842uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20287e9eu, 0x86a2u, 0x4e15u, 0x953deb1438a5b842uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInteriorInputConnectorImpl).GetInputConnector(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectInteriorOutputConnector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectInteriorOutputConnector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOutputConnector(pOutputConnector: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectInteriorOutputConnector_3(ptr, pOutputConnector))
    fun GetOutputConnector(pOutputConnector: CValuesRef<*>?): Int = memScoped { GetOutputConnector(pOutputConnector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbb6dcu, 0xacc9u, 0x4bfcu, 0xb3448bee383dfefauL)
    }
}

interface IMILBitmapEffectInteriorOutputConnectorImpl {
    fun GetOutputConnector(pOutputConnector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbb6dcu, 0xacc9u, 0x4bfcu, 0xb3448bee383dfefauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbbb6dcu, 0xacc9u, 0x4bfcu, 0xb3448bee383dfefauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectInteriorOutputConnectorImpl).GetOutputConnector(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectOutputConnector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectOutputConnector_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffectOutputConnector(ptr: COpaquePointer) : IMILBitmapEffectConnector(ptr) {
    fun GetNumberConnections(puiNumberConnections: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectOutputConnector_9(ptr, puiNumberConnections))
    fun GetNumberConnections(puiNumberConnections: CValuesRef<*>?): Int = memScoped { GetNumberConnections(puiNumberConnections?.getPointer(this)) }
    fun GetConnection(uiIndex: UInt, ppConnection: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectOutputConnector_10(ptr, uiIndex, ppConnection))
    fun GetConnection(uiIndex: UInt, ppConnection: CValuesRef<*>?): Int = memScoped { GetConnection(uiIndex, ppConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92957aadu, 0x841bu, 0x4866u, 0x82ec8752468b07fduL)
    }
}

interface IMILBitmapEffectOutputConnectorImpl : IMILBitmapEffectConnectorImpl {
    fun GetNumberConnections(puiNumberConnections: COpaquePointer?): Int
    fun GetConnection(uiIndex: UInt, ppConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92957aadu, 0x841bu, 0x4866u, 0x82ec8752468b07fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92957aadu, 0x841bu, 0x4866u, 0x82ec8752468b07fduL), guidOf(0xf59567b3u, 0x76c1u, 0x4d47u, 0xba1e79f955e350efuL), guidOf(0xf66d2e4bu, 0xb46bu, 0x42fcu, 0x859e3da0ecdb3c43uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetOptimalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetNumberFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetBitmapEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetNumberConnections(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImpl).GetConnection(a0, a1) } },
            ))
        }
    }
}

interface IMILBitmapEffectOutputConnectorImplImpl {
    fun AddBackLink(pConnection: COpaquePointer?): Int
    fun RemoveBackLink(pConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21fae777u, 0x8b39u, 0x4bfau, 0x9f2df3941ed36913uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21fae777u, 0x8b39u, 0x4bfau, 0x9f2df3941ed36913uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImplImpl).AddBackLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectOutputConnectorImplImpl).RemoveBackLink(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectPrimitive_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMILBitmapEffectPrimitive_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Short, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIMILBitmapEffectPrimitive_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Short, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMILBitmapEffectPrimitive_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectPrimitive_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffectPrimitive_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMILBitmapEffectPrimitive(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOutput(uiIndex: UInt, pContext: CPointer<*>?, pfModifyInPlace: CPointer<*>?, ppBitmapSource: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_3(ptr, uiIndex, pContext, pfModifyInPlace, ppBitmapSource))
    fun GetOutput(uiIndex: UInt, pContext: CValuesRef<*>?, pfModifyInPlace: CValuesRef<*>?, ppBitmapSource: CValuesRef<*>?): Int = memScoped { GetOutput(uiIndex, pContext?.getPointer(this), pfModifyInPlace?.getPointer(this), ppBitmapSource?.getPointer(this)) }
    fun TransformPoint(uiIndex: UInt, p: CPointer<*>?, fForwardTransform: Short, pContext: CPointer<*>?, pfPointTransformed: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_4(ptr, uiIndex, p, fForwardTransform, pContext, pfPointTransformed))
    fun TransformPoint(uiIndex: UInt, p: CValuesRef<*>?, fForwardTransform: Short, pContext: CValuesRef<*>?, pfPointTransformed: CValuesRef<*>?): Int = memScoped { TransformPoint(uiIndex, p?.getPointer(this), fForwardTransform, pContext?.getPointer(this), pfPointTransformed?.getPointer(this)) }
    fun TransformRect(uiIndex: UInt, p: CPointer<*>?, fForwardTransform: Short, pContext: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_5(ptr, uiIndex, p, fForwardTransform, pContext))
    fun TransformRect(uiIndex: UInt, p: CValuesRef<*>?, fForwardTransform: Short, pContext: CValuesRef<*>?): Int = memScoped { TransformRect(uiIndex, p?.getPointer(this), fForwardTransform, pContext?.getPointer(this)) }
    fun HasAffineTransform(uiIndex: UInt, pfAffine: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_6(ptr, uiIndex, pfAffine))
    fun HasAffineTransform(uiIndex: UInt, pfAffine: CValuesRef<*>?): Int = memScoped { HasAffineTransform(uiIndex, pfAffine?.getPointer(this)) }
    fun HasInverseTransform(uiIndex: UInt, pfHasInverse: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_7(ptr, uiIndex, pfHasInverse))
    fun HasInverseTransform(uiIndex: UInt, pfHasInverse: CValuesRef<*>?): Int = memScoped { HasInverseTransform(uiIndex, pfHasInverse?.getPointer(this)) }
    fun GetAffineMatrix(uiIndex: UInt, pMatrix: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectPrimitive_8(ptr, uiIndex, pMatrix))
    fun GetAffineMatrix(uiIndex: UInt, pMatrix: CValuesRef<*>?): Int = memScoped { GetAffineMatrix(uiIndex, pMatrix?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67e31025u, 0x3091u, 0x4dfcu, 0x98d6dd494551461duL)
    }
}

interface IMILBitmapEffectPrimitiveImpl {
    fun GetOutput(uiIndex: UInt, pContext: COpaquePointer?, pfModifyInPlace: COpaquePointer?, ppBitmapSource: COpaquePointer?): Int
    fun TransformPoint(uiIndex: UInt, p: COpaquePointer?, fForwardTransform: Short, pContext: COpaquePointer?, pfPointTransformed: COpaquePointer?): Int
    fun TransformRect(uiIndex: UInt, p: COpaquePointer?, fForwardTransform: Short, pContext: COpaquePointer?): Int
    fun HasAffineTransform(uiIndex: UInt, pfAffine: COpaquePointer?): Int
    fun HasInverseTransform(uiIndex: UInt, pfHasInverse: COpaquePointer?): Int
    fun GetAffineMatrix(uiIndex: UInt, pMatrix: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67e31025u, 0x3091u, 0x4dfcu, 0x98d6dd494551461duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x67e31025u, 0x3091u, 0x4dfcu, 0x98d6dd494551461duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).GetOutput(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Short, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).TransformPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).TransformRect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).HasAffineTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).HasInverseTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImpl).GetAffineMatrix(a0, a1) } },
            ))
        }
    }
}

interface IMILBitmapEffectPrimitiveImplImpl {
    fun IsDirty(uiOutputIndex: UInt, pfDirty: COpaquePointer?): Int
    fun IsVolatile(uiOutputIndex: UInt, pfVolatile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce41e00bu, 0xefa6u, 0x44e7u, 0xb007dd042e3ae126uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce41e00bu, 0xefa6u, 0x44e7u, 0xb007dd042e3ae126uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImplImpl).IsDirty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectPrimitiveImplImpl).IsVolatile(a0, a1) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffectRenderContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectRenderContext_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectRenderContext_5(self: COpaquePointer?, a0: Short): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMILBitmapEffectRenderContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectRenderContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffectRenderContext_8(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIMILBitmapEffectRenderContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMILBitmapEffectRenderContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffectRenderContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOutputPixelFormat(format: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_3(ptr, format))
    fun SetOutputPixelFormat(format: CValuesRef<*>?): Int = memScoped { SetOutputPixelFormat(format?.getPointer(this)) }
    fun GetOutputPixelFormat(pFormat: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_4(ptr, pFormat))
    fun GetOutputPixelFormat(pFormat: CValuesRef<*>?): Int = memScoped { GetOutputPixelFormat(pFormat?.getPointer(this)) }
    fun SetUseSoftwareRenderer(fSoftware: Short): Int = checkHresult(abiIMILBitmapEffectRenderContext_5(ptr, fSoftware))
    fun SetInitialTransform(pMatrix: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_6(ptr, pMatrix))
    fun SetInitialTransform(pMatrix: CValuesRef<*>?): Int = memScoped { SetInitialTransform(pMatrix?.getPointer(this)) }
    fun GetFinalTransform(pMatrix: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_7(ptr, pMatrix))
    fun GetFinalTransform(pMatrix: CValuesRef<*>?): Int = memScoped { GetFinalTransform(pMatrix?.getPointer(this)) }
    fun SetOutputDPI(dblDpiX: Double, dblDpiY: Double): Int = checkHresult(abiIMILBitmapEffectRenderContext_8(ptr, dblDpiX, dblDpiY))
    fun GetOutputDPI(pdblDpiX: CPointer<*>?, pdblDpiY: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_9(ptr, pdblDpiX, pdblDpiY))
    fun GetOutputDPI(pdblDpiX: CValuesRef<*>?, pdblDpiY: CValuesRef<*>?): Int = memScoped { GetOutputDPI(pdblDpiX?.getPointer(this), pdblDpiY?.getPointer(this)) }
    fun SetRegionOfInterest(pRect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffectRenderContext_10(ptr, pRect))
    fun SetRegionOfInterest(pRect: CValuesRef<*>?): Int = memScoped { SetRegionOfInterest(pRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12a2ec7eu, 0x2d33u, 0x44b2u, 0xb3341abb7846e390uL)
    }
}

interface IMILBitmapEffectRenderContextImpl {
    fun SetOutputPixelFormat(format: COpaquePointer?): Int
    fun GetOutputPixelFormat(pFormat: COpaquePointer?): Int
    fun SetUseSoftwareRenderer(fSoftware: Short): Int
    fun SetInitialTransform(pMatrix: COpaquePointer?): Int
    fun GetFinalTransform(pMatrix: COpaquePointer?): Int
    fun SetOutputDPI(dblDpiX: Double, dblDpiY: Double): Int
    fun GetOutputDPI(pdblDpiX: COpaquePointer?, pdblDpiY: COpaquePointer?): Int
    fun SetRegionOfInterest(pRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12a2ec7eu, 0x2d33u, 0x44b2u, 0xb3341abb7846e390uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12a2ec7eu, 0x2d33u, 0x44b2u, 0xb3341abb7846e390uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).SetOutputPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).GetOutputPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).SetUseSoftwareRenderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).SetInitialTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).GetFinalTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).SetOutputDPI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).GetOutputDPI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImpl).SetRegionOfInterest(a0) } },
            ))
        }
    }
}

interface IMILBitmapEffectRenderContextImplImpl {
    fun GetUseSoftwareRenderer(pfSoftware: COpaquePointer?): Int
    fun GetTransform(pMatrix: COpaquePointer?): Int
    fun UpdateTransform(pMatrix: COpaquePointer?): Int
    fun GetOutputBounds(pRect: COpaquePointer?): Int
    fun UpdateOutputBounds(pRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d25accbu, 0x797du, 0x4fd2u, 0xb128dffeff84fcc3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d25accbu, 0x797du, 0x4fd2u, 0xb128dffeff84fcc3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImplImpl).GetUseSoftwareRenderer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImplImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImplImpl).UpdateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImplImpl).GetOutputBounds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectRenderContextImplImpl).UpdateOutputBounds(a0) } },
            ))
        }
    }
}

private fun abiIMILBitmapEffects_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffects_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMILBitmapEffects_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMILBitmapEffects_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMILBitmapEffects(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun _NewEnum(ppiuReturn: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffects_3(ptr, ppiuReturn))
    fun _NewEnum(ppiuReturn: CValuesRef<*>?): Int = memScoped { _NewEnum(ppiuReturn?.getPointer(this)) }
    fun get_Parent(ppEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffects_4(ptr, ppEffect))
    fun get_Parent(ppEffect: CValuesRef<*>?): Int = memScoped { get_Parent(ppEffect?.getPointer(this)) }
    fun Item(uindex: UInt, ppEffect: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffects_5(ptr, uindex, ppEffect))
    fun Item(uindex: UInt, ppEffect: CValuesRef<*>?): Int = memScoped { Item(uindex, ppEffect?.getPointer(this)) }
    fun get_Count(puiCount: CPointer<*>?): Int = checkHresult(abiIMILBitmapEffects_6(ptr, puiCount))
    fun get_Count(puiCount: CValuesRef<*>?): Int = memScoped { get_Count(puiCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51ac3dceu, 0x67c5u, 0x448bu, 0x9180ad3eabddd5dduL)
    }
}

interface IMILBitmapEffectsImpl {
    fun _NewEnum(ppiuReturn: COpaquePointer?): Int
    fun get_Parent(ppEffect: COpaquePointer?): Int
    fun Item(uindex: UInt, ppEffect: COpaquePointer?): Int
    fun get_Count(puiCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51ac3dceu, 0x67c5u, 0x448bu, 0x9180ad3eabddd5dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51ac3dceu, 0x67c5u, 0x448bu, 0x9180ad3eabddd5dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectsImpl)._NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMILBitmapEffectsImpl).get_Count(a0) } },
            ))
        }
    }
}

class MILMatrixF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var _11: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var _12: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var _13: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var _14: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var _21: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var _22: Double
        get() = memberAt<DoubleVar>(40L).value
        set(value) {
            memberAt<DoubleVar>(40L).value = value
        }
    var _23: Double
        get() = memberAt<DoubleVar>(48L).value
        set(value) {
            memberAt<DoubleVar>(48L).value = value
        }
    var _24: Double
        get() = memberAt<DoubleVar>(56L).value
        set(value) {
            memberAt<DoubleVar>(56L).value = value
        }
    var _31: Double
        get() = memberAt<DoubleVar>(64L).value
        set(value) {
            memberAt<DoubleVar>(64L).value = value
        }
    var _32: Double
        get() = memberAt<DoubleVar>(72L).value
        set(value) {
            memberAt<DoubleVar>(72L).value = value
        }
    var _33: Double
        get() = memberAt<DoubleVar>(80L).value
        set(value) {
            memberAt<DoubleVar>(80L).value = value
        }
    var _34: Double
        get() = memberAt<DoubleVar>(88L).value
        set(value) {
            memberAt<DoubleVar>(88L).value = value
        }
    var _41: Double
        get() = memberAt<DoubleVar>(96L).value
        set(value) {
            memberAt<DoubleVar>(96L).value = value
        }
    var _42: Double
        get() = memberAt<DoubleVar>(104L).value
        set(value) {
            memberAt<DoubleVar>(104L).value = value
        }
    var _43: Double
        get() = memberAt<DoubleVar>(112L).value
        set(value) {
            memberAt<DoubleVar>(112L).value = value
        }
    var _44: Double
        get() = memberAt<DoubleVar>(120L).value
        set(value) {
            memberAt<DoubleVar>(120L).value = value
        }
}

class MilPoint2D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var X: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var Y: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
}

class MilRectD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var left: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var top: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var right: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var bottom: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
}

