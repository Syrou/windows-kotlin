@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ai.machinelearning.winml

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val WINML_TENSOR_DIMENSION_COUNT_MAX: UInt = 0x4u

fun WinMLCreateRuntime(runtime: CPointer<*>?): Int = proc(procs, 0, "winml.dll", "WinMLCreateRuntime").toCPointer<CFunction<(Long) -> Int>>()!!(address(runtime))

fun WinMLCreateRuntime(runtime: CValuesRef<*>?): Int = memScoped { WinMLCreateRuntime(runtime?.getPointer(this)) }

fun MLCreateOperatorRegistry(registry: CPointer<*>?): Int = proc(procs, 1, "windows.ai.machinelearning.dll", "MLCreateOperatorRegistry").toCPointer<CFunction<(Long) -> Int>>()!!(address(registry))

fun MLCreateOperatorRegistry(registry: CValuesRef<*>?): Int = memScoped { MLCreateOperatorRegistry(registry?.getPointer(this)) }

private fun abiIMLOperatorAttributes_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMLOperatorAttributes_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: ULong, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toLong(), address(a4))

private fun abiIMLOperatorAttributes_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMLOperatorAttributes_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IMLOperatorAttributes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAttributeElementCount(name: CPointer<*>?, type: UInt, elementCount: CPointer<*>?): Int = checkHresult(abiIMLOperatorAttributes_3(ptr, name, type, elementCount))
    fun GetAttributeElementCount(name: CValuesRef<*>?, type: UInt, elementCount: CValuesRef<*>?): Int = memScoped { GetAttributeElementCount(name?.getPointer(this), type, elementCount?.getPointer(this)) }
    fun GetAttribute(name: CPointer<*>?, type: UInt, elementCount: UInt, elementByteSize: ULong, value0: CPointer<*>?): Int = checkHresult(abiIMLOperatorAttributes_4(ptr, name, type, elementCount, elementByteSize, value0))
    fun GetAttribute(name: CValuesRef<*>?, type: UInt, elementCount: UInt, elementByteSize: ULong, value0: CValuesRef<*>?): Int = memScoped { GetAttribute(name?.getPointer(this), type, elementCount, elementByteSize, value0?.getPointer(this)) }
    fun GetStringAttributeElementLength(name: CPointer<*>?, elementIndex: UInt, attributeElementByteSize: CPointer<*>?): Int = checkHresult(abiIMLOperatorAttributes_5(ptr, name, elementIndex, attributeElementByteSize))
    fun GetStringAttributeElementLength(name: CValuesRef<*>?, elementIndex: UInt, attributeElementByteSize: CValuesRef<*>?): Int = memScoped { GetStringAttributeElementLength(name?.getPointer(this), elementIndex, attributeElementByteSize?.getPointer(this)) }
    fun GetStringAttributeElement(name: CPointer<*>?, elementIndex: UInt, attributeElementByteSize: UInt, attributeElement: CPointer<*>?): Int = checkHresult(abiIMLOperatorAttributes_6(ptr, name, elementIndex, attributeElementByteSize, attributeElement))
    fun GetStringAttributeElement(name: CValuesRef<*>?, elementIndex: UInt, attributeElementByteSize: UInt, attributeElement: CValuesRef<*>?): Int = memScoped { GetStringAttributeElement(name?.getPointer(this), elementIndex, attributeElementByteSize, attributeElement?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)
    }
}

interface IMLOperatorAttributesImpl {
    fun GetAttributeElementCount(name: COpaquePointer?, type: UInt, elementCount: COpaquePointer?): Int
    fun GetAttribute(name: COpaquePointer?, type: UInt, elementCount: UInt, elementByteSize: ULong, value0: COpaquePointer?): Int
    fun GetStringAttributeElementLength(name: COpaquePointer?, elementIndex: UInt, attributeElementByteSize: COpaquePointer?): Int
    fun GetStringAttributeElement(name: COpaquePointer?, elementIndex: UInt, attributeElementByteSize: UInt, attributeElement: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorAttributesImpl).GetAttributeElementCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IMLOperatorAttributesImpl).GetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorAttributesImpl).GetStringAttributeElementLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMLOperatorAttributesImpl).GetStringAttributeElement(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMLOperatorKernel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMLOperatorKernel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Compute(context: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernel_3(ptr, context))
    fun Compute(context: CValuesRef<*>?): Int = memScoped { Compute(context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c4b4a0u, 0xb467u, 0x4eaau, 0xa1a6b961d8d0ed79uL)
    }
}

interface IMLOperatorKernelImpl {
    fun Compute(context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c4b4a0u, 0xb467u, 0x4eaau, 0xa1a6b961d8d0ed79uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11c4b4a0u, 0xb467u, 0x4eaau, 0xa1a6b961d8d0ed79uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelImpl).Compute(a0) } },
            ))
        }
    }
}

private fun abiIMLOperatorKernelContext_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorKernelContext_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIMLOperatorKernelContext_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorKernelContext_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIMLOperatorKernelContext_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IMLOperatorKernelContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputTensor(inputIndex: UInt, tensor: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelContext_3(ptr, inputIndex, tensor))
    fun GetInputTensor(inputIndex: UInt, tensor: CValuesRef<*>?): Int = memScoped { GetInputTensor(inputIndex, tensor?.getPointer(this)) }
    fun GetOutputTensor(outputIndex: UInt, dimensionCount: UInt, dimensionSizes: CPointer<*>?, tensor: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelContext_4(ptr, outputIndex, dimensionCount, dimensionSizes, tensor))
    fun GetOutputTensor(outputIndex: UInt, dimensionCount: UInt, dimensionSizes: CValuesRef<*>?, tensor: CValuesRef<*>?): Int = memScoped { GetOutputTensor(outputIndex, dimensionCount, dimensionSizes?.getPointer(this), tensor?.getPointer(this)) }
    fun GetOutputTensor_5(outputIndex: UInt, tensor: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelContext_5(ptr, outputIndex, tensor))
    fun GetOutputTensor_5(outputIndex: UInt, tensor: CValuesRef<*>?): Int = memScoped { GetOutputTensor_5(outputIndex, tensor?.getPointer(this)) }
    fun AllocateTemporaryData(size: ULong, data: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelContext_6(ptr, size, data))
    fun AllocateTemporaryData(size: ULong, data: CValuesRef<*>?): Int = memScoped { AllocateTemporaryData(size, data?.getPointer(this)) }
    fun GetExecutionInterface(executionObject: CPointer<*>?): Unit = abiIMLOperatorKernelContext_7(ptr, executionObject)
    fun GetExecutionInterface(executionObject: CValuesRef<*>?): Unit = memScoped { GetExecutionInterface(executionObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82536a28u, 0xf022u, 0x4769u, 0x9d3f8b278f84c0c3uL)
    }
}

interface IMLOperatorKernelContextImpl {
    fun GetInputTensor(inputIndex: UInt, tensor: COpaquePointer?): Int
    fun GetOutputTensor(outputIndex: UInt, dimensionCount: UInt, dimensionSizes: COpaquePointer?, tensor: COpaquePointer?): Int
    fun GetOutputTensor_5(outputIndex: UInt, tensor: COpaquePointer?): Int
    fun AllocateTemporaryData(size: ULong, data: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82536a28u, 0xf022u, 0x4769u, 0x9d3f8b278f84c0c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82536a28u, 0xf022u, 0x4769u, 0x9d3f8b278f84c0c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelContextImpl).GetInputTensor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelContextImpl).GetOutputTensor(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelContextImpl).GetOutputTensor_5(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelContextImpl).AllocateTemporaryData(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIMLOperatorKernelCreationContext_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorKernelCreationContext_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorKernelCreationContext_9(self: COpaquePointer?, a0: UInt): UByte = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorKernelCreationContext_10(self: COpaquePointer?, a0: UInt): UByte = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorKernelCreationContext_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorKernelCreationContext_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorKernelCreationContext_13(self: COpaquePointer?): UByte = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIMLOperatorKernelCreationContext_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLOperatorKernelCreationContext_15(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 15).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IMLOperatorKernelCreationContext(ptr: COpaquePointer) : IMLOperatorAttributes(ptr) {
    fun GetInputCount(): UInt = abiIMLOperatorKernelCreationContext_7(ptr)
    fun GetOutputCount(): UInt = abiIMLOperatorKernelCreationContext_8(ptr)
    fun IsInputValid(inputIndex: UInt): UByte = abiIMLOperatorKernelCreationContext_9(ptr, inputIndex)
    fun IsOutputValid(outputIndex: UInt): UByte = abiIMLOperatorKernelCreationContext_10(ptr, outputIndex)
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelCreationContext_11(ptr, inputIndex, edgeDescription))
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CValuesRef<*>?): Int = memScoped { GetInputEdgeDescription(inputIndex, edgeDescription?.getPointer(this)) }
    fun GetOutputEdgeDescription(outputIndex: UInt, edgeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelCreationContext_12(ptr, outputIndex, edgeDescription))
    fun GetOutputEdgeDescription(outputIndex: UInt, edgeDescription: CValuesRef<*>?): Int = memScoped { GetOutputEdgeDescription(outputIndex, edgeDescription?.getPointer(this)) }
    fun HasTensorShapeDescription(): UByte = abiIMLOperatorKernelCreationContext_13(ptr)
    fun GetTensorShapeDescription(shapeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelCreationContext_14(ptr, shapeDescription))
    fun GetTensorShapeDescription(shapeDescription: CValuesRef<*>?): Int = memScoped { GetTensorShapeDescription(shapeDescription?.getPointer(this)) }
    fun GetExecutionInterface(executionObject: CPointer<*>?): Unit = abiIMLOperatorKernelCreationContext_15(ptr, executionObject)
    fun GetExecutionInterface(executionObject: CValuesRef<*>?): Unit = memScoped { GetExecutionInterface(executionObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5459b53du, 0xa0fcu, 0x4665u, 0xaddd70171ef7e631uL)
    }
}

interface IMLOperatorKernelCreationContextImpl : IMLOperatorAttributesImpl {
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: COpaquePointer?): Int
    fun GetOutputEdgeDescription(outputIndex: UInt, edgeDescription: COpaquePointer?): Int
    fun GetTensorShapeDescription(shapeDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5459b53du, 0xa0fcu, 0x4665u, 0xaddd70171ef7e631uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5459b53du, 0xa0fcu, 0x4665u, 0xaddd70171ef7e631uL), guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetAttributeElementCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetStringAttributeElementLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetStringAttributeElement(a0, a1, a2, a3) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetInputEdgeDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetOutputEdgeDescription(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelCreationContextImpl).GetTensorShapeDescription(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMLOperatorKernelFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMLOperatorKernelFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateKernel(context: CPointer<*>?, kernel: CPointer<*>?): Int = checkHresult(abiIMLOperatorKernelFactory_3(ptr, context, kernel))
    fun CreateKernel(context: CValuesRef<*>?, kernel: CValuesRef<*>?): Int = memScoped { CreateKernel(context?.getPointer(this), kernel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef15ad6fu, 0xdc9u, 0x4908u, 0xab35a575a30dfbf8uL)
    }
}

interface IMLOperatorKernelFactoryImpl {
    fun CreateKernel(context: COpaquePointer?, kernel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef15ad6fu, 0xdc9u, 0x4908u, 0xab35a575a30dfbf8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef15ad6fu, 0xdc9u, 0x4908u, 0xab35a575a30dfbf8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorKernelFactoryImpl).CreateKernel(a0, a1) } },
            ))
        }
    }
}

private fun abiIMLOperatorRegistry_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMLOperatorRegistry_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IMLOperatorRegistry(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterOperatorSetSchema(operatorSetId: CPointer<*>?, baselineVersion: Int, schema: CPointer<*>?, schemaCount: UInt, typeInferrer: CPointer<*>?, shapeInferrer: CPointer<*>?): Int = checkHresult(abiIMLOperatorRegistry_3(ptr, operatorSetId, baselineVersion, schema, schemaCount, typeInferrer, shapeInferrer))
    fun RegisterOperatorSetSchema(operatorSetId: CValuesRef<*>?, baselineVersion: Int, schema: CValuesRef<*>?, schemaCount: UInt, typeInferrer: CValuesRef<*>?, shapeInferrer: CValuesRef<*>?): Int = memScoped { RegisterOperatorSetSchema(operatorSetId?.getPointer(this), baselineVersion, schema?.getPointer(this), schemaCount, typeInferrer?.getPointer(this), shapeInferrer?.getPointer(this)) }
    fun RegisterOperatorKernel(operatorKernel: CPointer<*>?, operatorKernelFactory: CPointer<*>?, shapeInferrer: CPointer<*>?): Int = checkHresult(abiIMLOperatorRegistry_4(ptr, operatorKernel, operatorKernelFactory, shapeInferrer))
    fun RegisterOperatorKernel(operatorKernel: CValuesRef<*>?, operatorKernelFactory: CValuesRef<*>?, shapeInferrer: CValuesRef<*>?): Int = memScoped { RegisterOperatorKernel(operatorKernel?.getPointer(this), operatorKernelFactory?.getPointer(this), shapeInferrer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af9dd2du, 0xb516u, 0x4672u, 0x9ab5530c208493aduL)
    }
}

interface IMLOperatorRegistryImpl {
    fun RegisterOperatorSetSchema(operatorSetId: COpaquePointer?, baselineVersion: Int, schema: COpaquePointer?, schemaCount: UInt, typeInferrer: COpaquePointer?, shapeInferrer: COpaquePointer?): Int
    fun RegisterOperatorKernel(operatorKernel: COpaquePointer?, operatorKernelFactory: COpaquePointer?, shapeInferrer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af9dd2du, 0xb516u, 0x4672u, 0x9ab5530c208493aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2af9dd2du, 0xb516u, 0x4672u, 0x9ab5530c208493aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMLOperatorRegistryImpl).RegisterOperatorSetSchema(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorRegistryImpl).RegisterOperatorKernel(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMLOperatorShapeInferenceContext_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorShapeInferenceContext_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorShapeInferenceContext_9(self: COpaquePointer?, a0: UInt): UByte = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorShapeInferenceContext_10(self: COpaquePointer?, a0: UInt): UByte = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorShapeInferenceContext_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorShapeInferenceContext_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorShapeInferenceContext_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMLOperatorShapeInferenceContext_14(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IMLOperatorShapeInferenceContext(ptr: COpaquePointer) : IMLOperatorAttributes(ptr) {
    fun GetInputCount(): UInt = abiIMLOperatorShapeInferenceContext_7(ptr)
    fun GetOutputCount(): UInt = abiIMLOperatorShapeInferenceContext_8(ptr)
    fun IsInputValid(inputIndex: UInt): UByte = abiIMLOperatorShapeInferenceContext_9(ptr, inputIndex)
    fun IsOutputValid(outputIndex: UInt): UByte = abiIMLOperatorShapeInferenceContext_10(ptr, outputIndex)
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorShapeInferenceContext_11(ptr, inputIndex, edgeDescription))
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CValuesRef<*>?): Int = memScoped { GetInputEdgeDescription(inputIndex, edgeDescription?.getPointer(this)) }
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: CPointer<*>?): Int = checkHresult(abiIMLOperatorShapeInferenceContext_12(ptr, inputIndex, dimensionCount))
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: CValuesRef<*>?): Int = memScoped { GetInputTensorDimensionCount(inputIndex, dimensionCount?.getPointer(this)) }
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: CPointer<*>?): Int = checkHresult(abiIMLOperatorShapeInferenceContext_13(ptr, inputIndex, dimensionCount, dimensions))
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: CValuesRef<*>?): Int = memScoped { GetInputTensorShape(inputIndex, dimensionCount, dimensions?.getPointer(this)) }
    fun SetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: CPointer<*>?): Int = checkHresult(abiIMLOperatorShapeInferenceContext_14(ptr, outputIndex, dimensionCount, dimensions))
    fun SetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: CValuesRef<*>?): Int = memScoped { SetOutputTensorShape(outputIndex, dimensionCount, dimensions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105b6b29u, 0x5408u, 0x4a68u, 0x995909b5955a3492uL)
    }
}

interface IMLOperatorShapeInferenceContextImpl : IMLOperatorAttributesImpl {
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: COpaquePointer?): Int
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: COpaquePointer?): Int
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: COpaquePointer?): Int
    fun SetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105b6b29u, 0x5408u, 0x4a68u, 0x995909b5955a3492uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x105b6b29u, 0x5408u, 0x4a68u, 0x995909b5955a3492uL), guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetAttributeElementCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetStringAttributeElementLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetStringAttributeElement(a0, a1, a2, a3) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetInputEdgeDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetInputTensorDimensionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).GetInputTensorShape(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferenceContextImpl).SetOutputTensorShape(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMLOperatorShapeInferrer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMLOperatorShapeInferrer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InferOutputShapes(context: CPointer<*>?): Int = checkHresult(abiIMLOperatorShapeInferrer_3(ptr, context))
    fun InferOutputShapes(context: CValuesRef<*>?): Int = memScoped { InferOutputShapes(context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x540be5beu, 0xa6c9u, 0x40eeu, 0x83f6d2b8b40a7798uL)
    }
}

interface IMLOperatorShapeInferrerImpl {
    fun InferOutputShapes(context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x540be5beu, 0xa6c9u, 0x40eeu, 0x83f6d2b8b40a7798uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x540be5beu, 0xa6c9u, 0x40eeu, 0x83f6d2b8b40a7798uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLOperatorShapeInferrerImpl).InferOutputShapes(a0) } },
            ))
        }
    }
}

private fun abiIMLOperatorTensor_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorTensor_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorTensor_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorTensor_6(self: COpaquePointer?): UByte = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIMLOperatorTensor_7(self: COpaquePointer?): UByte = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIMLOperatorTensor_8(self: COpaquePointer?): COpaquePointer? = method(self, 8).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIMLOperatorTensor_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IMLOperatorTensor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDimensionCount(): UInt = abiIMLOperatorTensor_3(ptr)
    fun GetShape(dimensionCount: UInt, dimensions: CPointer<*>?): Int = checkHresult(abiIMLOperatorTensor_4(ptr, dimensionCount, dimensions))
    fun GetShape(dimensionCount: UInt, dimensions: CValuesRef<*>?): Int = memScoped { GetShape(dimensionCount, dimensions?.getPointer(this)) }
    fun GetTensorDataType(): UInt = abiIMLOperatorTensor_5(ptr)
    fun IsCpuData(): UByte = abiIMLOperatorTensor_6(ptr)
    fun IsDataInterface(): UByte = abiIMLOperatorTensor_7(ptr)
    fun GetData(): COpaquePointer? = abiIMLOperatorTensor_8(ptr)
    fun GetDataInterface(dataInterface: CPointer<*>?): Unit = abiIMLOperatorTensor_9(ptr, dataInterface)
    fun GetDataInterface(dataInterface: CValuesRef<*>?): Unit = memScoped { GetDataInterface(dataInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fe41f41u, 0xf430u, 0x440eu, 0xaece54416dc8b9dbuL)
    }
}

interface IMLOperatorTensorImpl {
    fun GetShape(dimensionCount: UInt, dimensions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fe41f41u, 0xf430u, 0x440eu, 0xaece54416dc8b9dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fe41f41u, 0xf430u, 0x440eu, 0xaece54416dc8b9dbuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorTensorImpl).GetShape(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIMLOperatorTensorShapeDescription_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorTensorShapeDescription_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMLOperatorTensorShapeDescription_5(self: COpaquePointer?): UByte = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIMLOperatorTensorShapeDescription_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorTensorShapeDescription_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IMLOperatorTensorShapeDescription(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: CPointer<*>?): Int = checkHresult(abiIMLOperatorTensorShapeDescription_3(ptr, inputIndex, dimensionCount))
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: CValuesRef<*>?): Int = memScoped { GetInputTensorDimensionCount(inputIndex, dimensionCount?.getPointer(this)) }
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: CPointer<*>?): Int = checkHresult(abiIMLOperatorTensorShapeDescription_4(ptr, inputIndex, dimensionCount, dimensions))
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: CValuesRef<*>?): Int = memScoped { GetInputTensorShape(inputIndex, dimensionCount, dimensions?.getPointer(this)) }
    fun HasOutputShapeDescription(): UByte = abiIMLOperatorTensorShapeDescription_5(ptr)
    fun GetOutputTensorDimensionCount(outputIndex: UInt, dimensionCount: CPointer<*>?): Int = checkHresult(abiIMLOperatorTensorShapeDescription_6(ptr, outputIndex, dimensionCount))
    fun GetOutputTensorDimensionCount(outputIndex: UInt, dimensionCount: CValuesRef<*>?): Int = memScoped { GetOutputTensorDimensionCount(outputIndex, dimensionCount?.getPointer(this)) }
    fun GetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: CPointer<*>?): Int = checkHresult(abiIMLOperatorTensorShapeDescription_7(ptr, outputIndex, dimensionCount, dimensions))
    fun GetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: CValuesRef<*>?): Int = memScoped { GetOutputTensorShape(outputIndex, dimensionCount, dimensions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf20e8cbeu, 0x3b28u, 0x4248u, 0xbe95f96fbc6e4643uL)
    }
}

interface IMLOperatorTensorShapeDescriptionImpl {
    fun GetInputTensorDimensionCount(inputIndex: UInt, dimensionCount: COpaquePointer?): Int
    fun GetInputTensorShape(inputIndex: UInt, dimensionCount: UInt, dimensions: COpaquePointer?): Int
    fun GetOutputTensorDimensionCount(outputIndex: UInt, dimensionCount: COpaquePointer?): Int
    fun GetOutputTensorShape(outputIndex: UInt, dimensionCount: UInt, dimensions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf20e8cbeu, 0x3b28u, 0x4248u, 0xbe95f96fbc6e4643uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf20e8cbeu, 0x3b28u, 0x4248u, 0xbe95f96fbc6e4643uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorTensorShapeDescriptionImpl).GetInputTensorDimensionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorTensorShapeDescriptionImpl).GetInputTensorShape(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorTensorShapeDescriptionImpl).GetOutputTensorDimensionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorTensorShapeDescriptionImpl).GetOutputTensorShape(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMLOperatorTypeInferenceContext_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorTypeInferenceContext_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIMLOperatorTypeInferenceContext_9(self: COpaquePointer?, a0: UInt): UByte = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorTypeInferenceContext_10(self: COpaquePointer?, a0: UInt): UByte = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIMLOperatorTypeInferenceContext_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLOperatorTypeInferenceContext_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMLOperatorTypeInferenceContext(ptr: COpaquePointer) : IMLOperatorAttributes(ptr) {
    fun GetInputCount(): UInt = abiIMLOperatorTypeInferenceContext_7(ptr)
    fun GetOutputCount(): UInt = abiIMLOperatorTypeInferenceContext_8(ptr)
    fun IsInputValid(inputIndex: UInt): UByte = abiIMLOperatorTypeInferenceContext_9(ptr, inputIndex)
    fun IsOutputValid(outputIndex: UInt): UByte = abiIMLOperatorTypeInferenceContext_10(ptr, outputIndex)
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorTypeInferenceContext_11(ptr, inputIndex, edgeDescription))
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: CValuesRef<*>?): Int = memScoped { GetInputEdgeDescription(inputIndex, edgeDescription?.getPointer(this)) }
    fun SetOutputEdgeDescription(outputIndex: UInt, edgeDescription: CPointer<*>?): Int = checkHresult(abiIMLOperatorTypeInferenceContext_12(ptr, outputIndex, edgeDescription))
    fun SetOutputEdgeDescription(outputIndex: UInt, edgeDescription: CValuesRef<*>?): Int = memScoped { SetOutputEdgeDescription(outputIndex, edgeDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec893bb1u, 0xf938u, 0x427bu, 0x8488c8dcf775f138uL)
    }
}

interface IMLOperatorTypeInferenceContextImpl : IMLOperatorAttributesImpl {
    fun GetInputEdgeDescription(inputIndex: UInt, edgeDescription: COpaquePointer?): Int
    fun SetOutputEdgeDescription(outputIndex: UInt, edgeDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec893bb1u, 0xf938u, 0x427bu, 0x8488c8dcf775f138uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec893bb1u, 0xf938u, 0x427bu, 0x8488c8dcf775f138uL), guidOf(0x4b1b1759u, 0xec40u, 0x466cu, 0xaab4beb5347fd24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).GetAttributeElementCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).GetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).GetStringAttributeElementLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).GetStringAttributeElement(a0, a1, a2, a3) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).GetInputEdgeDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferenceContextImpl).SetOutputEdgeDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIMLOperatorTypeInferrer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMLOperatorTypeInferrer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InferOutputTypes(context: CPointer<*>?): Int = checkHresult(abiIMLOperatorTypeInferrer_3(ptr, context))
    fun InferOutputTypes(context: CValuesRef<*>?): Int = memScoped { InferOutputTypes(context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x781aeb48u, 0x9bcbu, 0x4797u, 0xbf778bf455217bebuL)
    }
}

interface IMLOperatorTypeInferrerImpl {
    fun InferOutputTypes(context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x781aeb48u, 0x9bcbu, 0x4797u, 0xbf778bf455217bebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x781aeb48u, 0x9bcbu, 0x4797u, 0xbf778bf455217bebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLOperatorTypeInferrerImpl).InferOutputTypes(a0) } },
            ))
        }
    }
}

private fun abiIWinMLEvaluationContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWinMLEvaluationContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWinMLEvaluationContext_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWinMLEvaluationContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BindValue(pDescriptor: CPointer<*>?): Int = checkHresult(abiIWinMLEvaluationContext_3(ptr, pDescriptor))
    fun BindValue(pDescriptor: CValuesRef<*>?): Int = memScoped { BindValue(pDescriptor?.getPointer(this)) }
    fun GetValueByName(Name: CPointer<*>?, pDescriptor: CPointer<*>?): Int = checkHresult(abiIWinMLEvaluationContext_4(ptr, Name, pDescriptor))
    fun GetValueByName(Name: CValuesRef<*>?, pDescriptor: CValuesRef<*>?): Int = memScoped { GetValueByName(Name?.getPointer(this), pDescriptor?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIWinMLEvaluationContext_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95848f9eu, 0x583du, 0x4054u, 0xaf12916387cd8426uL)
    }
}

interface IWinMLEvaluationContextImpl {
    fun BindValue(pDescriptor: COpaquePointer?): Int
    fun GetValueByName(Name: COpaquePointer?, pDescriptor: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95848f9eu, 0x583du, 0x4054u, 0xaf12916387cd8426uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95848f9eu, 0x583du, 0x4054u, 0xaf12916387cd8426uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWinMLEvaluationContextImpl).BindValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWinMLEvaluationContextImpl).GetValueByName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWinMLEvaluationContextImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWinMLModel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWinMLModel_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWinMLModel_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWinMLModel_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWinMLModel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDescription(ppDescription: CPointer<*>?): Int = checkHresult(abiIWinMLModel_3(ptr, ppDescription))
    fun GetDescription(ppDescription: CValuesRef<*>?): Int = memScoped { GetDescription(ppDescription?.getPointer(this)) }
    fun EnumerateMetadata(Index: UInt, pKey: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIWinMLModel_4(ptr, Index, pKey, pValue))
    fun EnumerateMetadata(Index: UInt, pKey: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { EnumerateMetadata(Index, pKey?.getPointer(this), pValue?.getPointer(this)) }
    fun EnumerateModelInputs(Index: UInt, ppInputDescriptor: CPointer<*>?): Int = checkHresult(abiIWinMLModel_5(ptr, Index, ppInputDescriptor))
    fun EnumerateModelInputs(Index: UInt, ppInputDescriptor: CValuesRef<*>?): Int = memScoped { EnumerateModelInputs(Index, ppInputDescriptor?.getPointer(this)) }
    fun EnumerateModelOutputs(Index: UInt, ppOutputDescriptor: CPointer<*>?): Int = checkHresult(abiIWinMLModel_6(ptr, Index, ppOutputDescriptor))
    fun EnumerateModelOutputs(Index: UInt, ppOutputDescriptor: CValuesRef<*>?): Int = memScoped { EnumerateModelOutputs(Index, ppOutputDescriptor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2eeb6a9u, 0xf31fu, 0x4055u, 0xa521e30b5b33664auL)
    }
}

interface IWinMLModelImpl {
    fun GetDescription(ppDescription: COpaquePointer?): Int
    fun EnumerateMetadata(Index: UInt, pKey: COpaquePointer?, pValue: COpaquePointer?): Int
    fun EnumerateModelInputs(Index: UInt, ppInputDescriptor: COpaquePointer?): Int
    fun EnumerateModelOutputs(Index: UInt, ppOutputDescriptor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2eeb6a9u, 0xf31fu, 0x4055u, 0xa521e30b5b33664auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2eeb6a9u, 0xf31fu, 0x4055u, 0xa521e30b5b33664auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWinMLModelImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWinMLModelImpl).EnumerateMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWinMLModelImpl).EnumerateModelInputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWinMLModelImpl).EnumerateModelOutputs(a0, a1) } },
            ))
        }
    }
}

private fun abiIWinMLRuntime_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWinMLRuntime_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWinMLRuntime_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWinMLRuntime(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadModel(Path: CPointer<*>?, ppModel: CPointer<*>?): Int = checkHresult(abiIWinMLRuntime_3(ptr, Path, ppModel))
    fun LoadModel(Path: CValuesRef<*>?, ppModel: CValuesRef<*>?): Int = memScoped { LoadModel(Path?.getPointer(this), ppModel?.getPointer(this)) }
    fun CreateEvaluationContext(device: CPointer<*>?, ppContext: CPointer<*>?): Int = checkHresult(abiIWinMLRuntime_4(ptr, device, ppContext))
    fun CreateEvaluationContext(device: CValuesRef<*>?, ppContext: CValuesRef<*>?): Int = memScoped { CreateEvaluationContext(device?.getPointer(this), ppContext?.getPointer(this)) }
    fun EvaluateModel(pContext: CPointer<*>?): Int = checkHresult(abiIWinMLRuntime_5(ptr, pContext))
    fun EvaluateModel(pContext: CValuesRef<*>?): Int = memScoped { EvaluateModel(pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0425329u, 0x40aeu, 0x48d9u, 0xbce3829ef7b8a41auL)
    }
}

interface IWinMLRuntimeImpl {
    fun LoadModel(Path: COpaquePointer?, ppModel: COpaquePointer?): Int
    fun CreateEvaluationContext(device: COpaquePointer?, ppContext: COpaquePointer?): Int
    fun EvaluateModel(pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0425329u, 0x40aeu, 0x48d9u, 0xbce3829ef7b8a41auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0425329u, 0x40aeu, 0x48d9u, 0xbce3829ef7b8a41auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWinMLRuntimeImpl).LoadModel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWinMLRuntimeImpl).CreateEvaluationContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWinMLRuntimeImpl).EvaluateModel(a0) } },
            ))
        }
    }
}

private fun abiIWinMLRuntimeFactory_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWinMLRuntimeFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateRuntime(RuntimeType: Int, ppRuntime: CPointer<*>?): Int = checkHresult(abiIWinMLRuntimeFactory_3(ptr, RuntimeType, ppRuntime))
    fun CreateRuntime(RuntimeType: Int, ppRuntime: CValuesRef<*>?): Int = memScoped { CreateRuntime(RuntimeType, ppRuntime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa807b84du, 0x4ae5u, 0x4bc0u, 0xa76a941aa246bd41uL)
    }
}

interface IWinMLRuntimeFactoryImpl {
    fun CreateRuntime(RuntimeType: Int, ppRuntime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa807b84du, 0x4ae5u, 0x4bc0u, 0xa76a941aa246bd41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa807b84du, 0x4ae5u, 0x4bc0u, 0xa76a941aa246bd41uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWinMLRuntimeFactoryImpl).CreateRuntime(a0, a1) } },
            ))
        }
    }
}

class MLOperatorAttribute(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var required: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
}

class MLOperatorAttributeNameValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var reserved: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ints: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var strings: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var floats: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var valueCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias MLOperatorAttributeType = UInt

const val Undefined: UInt = 0x0u

const val Float: UInt = 0x2u

const val Int: UInt = 0x3u

const val String: UInt = 0x4u

const val FloatArray: UInt = 0x7u

const val IntArray: UInt = 0x8u

const val StringArray: UInt = 0x9u

class MLOperatorEdgeDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var reserved: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var tensorDataType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var edgeType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias MLOperatorEdgeType = UInt

const val Tensor: UInt = 0x1u

const val SequenceTensor: UInt = 0x2u

const val Primitive: UInt = 0x3u

class MLOperatorEdgeTypeConstraint(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var typeLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var allowedTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var allowedTypeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias MLOperatorExecutionType = UInt

const val Cpu: UInt = 0x1u

const val D3D12: UInt = 0x2u

class MLOperatorKernelDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var minimumOperatorSetVersion: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var executionType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var typeConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var typeConstraintCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var defaultAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var defaultAttributeCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var options: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var executionOptions: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias MLOperatorKernelOptions = UInt

const val None: UInt = 0x0u

const val AllowDynamicInputShapes: UInt = 0x1u

typealias MLOperatorParameterOptions = UInt

const val Single: UInt = 0x0u

const val Optional: UInt = 0x1u

const val Variadic: UInt = 0x2u

class MLOperatorSchemaDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var operatorSetVersionAtLastChange: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var inputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var inputCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var outputs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var outputCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var typeConstraints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var typeConstraintCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var attributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var attributeCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var defaultAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var defaultAttributeCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class MLOperatorSchemaEdgeDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var reserved: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var typeLabel: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val edgeDescription: MLOperatorEdgeDescription get() = memberAt(0L)
    }

    var options: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var typeFormat: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias MLOperatorSchemaEdgeTypeFormat = Int

const val EdgeDescription: Int = 0

const val Label: Int = 1

class MLOperatorSetId(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var version: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias MLOperatorTensorDataType = UInt

const val UInt8: UInt = 0x2u

const val Int8: UInt = 0x3u

const val UInt16: UInt = 0x4u

const val Int16: UInt = 0x5u

const val Int32: UInt = 0x6u

const val Int64: UInt = 0x7u

const val Bool: UInt = 0x9u

const val Float16: UInt = 0xau

const val Double: UInt = 0xbu

const val UInt32: UInt = 0xcu

const val UInt64: UInt = 0xdu

const val Complex64: UInt = 0xeu

const val Complex128: UInt = 0xfu

class WINML_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val Tensor: WINML_TENSOR_BINDING_DESC get() = memberAt(0L)
        val Sequence: WINML_SEQUENCE_BINDING_DESC get() = memberAt(0L)
        val Map: WINML_MAP_BINDING_DESC get() = memberAt(0L)
        val Image: WINML_IMAGE_BINDING_DESC get() = memberAt(0L)
        val Resource: WINML_RESOURCE_BINDING_DESC get() = memberAt(0L)
    }

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BindType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias WINML_BINDING_TYPE = Int

const val WINML_BINDING_UNDEFINED: Int = 0

const val WINML_BINDING_TENSOR: Int = 1

const val WINML_BINDING_SEQUENCE: Int = 2

const val WINML_BINDING_MAP: Int = 3

const val WINML_BINDING_IMAGE: Int = 4

const val WINML_BINDING_RESOURCE: Int = 5

typealias WINML_FEATURE_TYPE = Int

const val WINML_FEATURE_UNDEFINED: Int = 0

const val WINML_FEATURE_TENSOR: Int = 1

const val WINML_FEATURE_SEQUENCE: Int = 2

const val WINML_FEATURE_MAP: Int = 3

const val WINML_FEATURE_IMAGE: Int = 4

class WINML_IMAGE_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumDimensions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pShape: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WINML_IMAGE_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumDimensions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pShape: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WINML_MAP_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pStringKeys: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pIntKeys: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pStringFields: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pIntFields: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pFloatFields: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pDoubleFields: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var KeyType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(8L)
    var Fields: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
}

class WINML_MAP_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var KeyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Fields: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WINML_MODEL_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Author: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Version: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class WINML_RESOURCE_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumDimensions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pShape: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WINML_RUNTIME_TYPE = Int

const val WINML_RUNTIME_CNTK: Int = 0

class WINML_SEQUENCE_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pStrings: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pInts: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pFloats: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pDoubles: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ElementCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ElementType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class WINML_SEQUENCE_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WINML_TENSOR_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DataType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumDimensions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pShape: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WINML_TENSOR_DATA_TYPE = Int

const val WINML_TENSOR_UNDEFINED: Int = 0

const val WINML_TENSOR_FLOAT: Int = 1

const val WINML_TENSOR_UINT8: Int = 2

const val WINML_TENSOR_INT8: Int = 3

const val WINML_TENSOR_UINT16: Int = 4

const val WINML_TENSOR_INT16: Int = 5

const val WINML_TENSOR_INT32: Int = 6

const val WINML_TENSOR_INT64: Int = 7

const val WINML_TENSOR_STRING: Int = 8

const val WINML_TENSOR_BOOLEAN: Int = 9

const val WINML_TENSOR_FLOAT16: Int = 10

const val WINML_TENSOR_DOUBLE: Int = 11

const val WINML_TENSOR_UINT32: Int = 12

const val WINML_TENSOR_UINT64: Int = 13

const val WINML_TENSOR_COMPLEX64: Int = 14

const val WINML_TENSOR_COMPLEX128: Int = 15

class WINML_TENSOR_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ElementType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumDimensions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pShape: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WINML_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val Tensor: WINML_TENSOR_VARIABLE_DESC get() = memberAt(0L)
        val Sequence: WINML_SEQUENCE_VARIABLE_DESC get() = memberAt(0L)
        val Map: WINML_MAP_VARIABLE_DESC get() = memberAt(0L)
        val Image: WINML_IMAGE_VARIABLE_DESC get() = memberAt(0L)
    }

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FeatureType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Required: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

