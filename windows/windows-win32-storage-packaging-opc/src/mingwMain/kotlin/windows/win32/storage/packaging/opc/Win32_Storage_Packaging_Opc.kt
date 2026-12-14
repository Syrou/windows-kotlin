@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.packaging.opc

import kotlinx.cinterop.*
import windows.runtime.*

const val OPC_E_NONCONFORMING_URI: Int = -2142175231

const val OPC_E_RELATIVE_URI_REQUIRED: Int = -2142175230

const val OPC_E_RELATIONSHIP_URI_REQUIRED: Int = -2142175229

const val OPC_E_PART_CANNOT_BE_DIRECTORY: Int = -2142175228

const val OPC_E_UNEXPECTED_CONTENT_TYPE: Int = -2142175227

const val OPC_E_INVALID_CONTENT_TYPE_XML: Int = -2142175226

const val OPC_E_MISSING_CONTENT_TYPES: Int = -2142175225

const val OPC_E_NONCONFORMING_CONTENT_TYPES_XML: Int = -2142175224

const val OPC_E_NONCONFORMING_RELS_XML: Int = -2142175223

const val OPC_E_INVALID_RELS_XML: Int = -2142175222

const val OPC_E_DUPLICATE_PART: Int = -2142175221

const val OPC_E_INVALID_OVERRIDE_PART_NAME: Int = -2142175220

const val OPC_E_DUPLICATE_OVERRIDE_PART: Int = -2142175219

const val OPC_E_INVALID_DEFAULT_EXTENSION: Int = -2142175218

const val OPC_E_DUPLICATE_DEFAULT_EXTENSION: Int = -2142175217

const val OPC_E_INVALID_RELATIONSHIP_ID: Int = -2142175216

const val OPC_E_INVALID_RELATIONSHIP_TYPE: Int = -2142175215

const val OPC_E_INVALID_RELATIONSHIP_TARGET: Int = -2142175214

const val OPC_E_DUPLICATE_RELATIONSHIP: Int = -2142175213

const val OPC_E_CONFLICTING_SETTINGS: Int = -2142175212

const val OPC_E_DUPLICATE_PIECE: Int = -2142175211

const val OPC_E_INVALID_PIECE: Int = -2142175210

const val OPC_E_MISSING_PIECE: Int = -2142175209

const val OPC_E_NO_SUCH_PART: Int = -2142175208

const val OPC_E_DS_SIGNATURE_CORRUPT: Int = -2142175207

const val OPC_E_DS_DIGEST_VALUE_ERROR: Int = -2142175206

const val OPC_E_DS_DUPLICATE_SIGNATURE_ORIGIN_RELATIONSHIP: Int = -2142175205

const val OPC_E_DS_INVALID_SIGNATURE_ORIGIN_RELATIONSHIP: Int = -2142175204

const val OPC_E_DS_INVALID_CERTIFICATE_RELATIONSHIP: Int = -2142175203

const val OPC_E_DS_EXTERNAL_SIGNATURE: Int = -2142175202

const val OPC_E_DS_MISSING_SIGNATURE_ORIGIN_PART: Int = -2142175201

const val OPC_E_DS_MISSING_SIGNATURE_PART: Int = -2142175200

const val OPC_E_DS_INVALID_RELATIONSHIP_TRANSFORM_XML: Int = -2142175199

const val OPC_E_DS_INVALID_CANONICALIZATION_METHOD: Int = -2142175198

const val OPC_E_DS_INVALID_RELATIONSHIPS_SIGNING_OPTION: Int = -2142175197

const val OPC_E_DS_INVALID_OPC_SIGNATURE_TIME_FORMAT: Int = -2142175196

const val OPC_E_DS_PACKAGE_REFERENCE_URI_RESERVED: Int = -2142175195

const val OPC_E_DS_MISSING_SIGNATURE_PROPERTIES_ELEMENT: Int = -2142175194

const val OPC_E_DS_MISSING_SIGNATURE_PROPERTY_ELEMENT: Int = -2142175193

const val OPC_E_DS_DUPLICATE_SIGNATURE_PROPERTY_ELEMENT: Int = -2142175192

const val OPC_E_DS_MISSING_SIGNATURE_TIME_PROPERTY: Int = -2142175191

const val OPC_E_DS_INVALID_SIGNATURE_XML: Int = -2142175190

const val OPC_E_DS_INVALID_SIGNATURE_COUNT: Int = -2142175189

const val OPC_E_DS_MISSING_SIGNATURE_ALGORITHM: Int = -2142175188

const val OPC_E_DS_DUPLICATE_PACKAGE_OBJECT_REFERENCES: Int = -2142175187

const val OPC_E_DS_MISSING_PACKAGE_OBJECT_REFERENCE: Int = -2142175186

const val OPC_E_DS_EXTERNAL_SIGNATURE_REFERENCE: Int = -2142175185

const val OPC_E_DS_REFERENCE_MISSING_CONTENT_TYPE: Int = -2142175184

const val OPC_E_DS_MULTIPLE_RELATIONSHIP_TRANSFORMS: Int = -2142175183

const val OPC_E_DS_MISSING_CANONICALIZATION_TRANSFORM: Int = -2142175182

const val OPC_E_MC_UNEXPECTED_ELEMENT: Int = -2142175181

const val OPC_E_MC_UNEXPECTED_REQUIRES_ATTR: Int = -2142175180

const val OPC_E_MC_MISSING_REQUIRES_ATTR: Int = -2142175179

const val OPC_E_MC_UNEXPECTED_ATTR: Int = -2142175178

const val OPC_E_MC_INVALID_PREFIX_LIST: Int = -2142175177

const val OPC_E_MC_INVALID_QNAME_LIST: Int = -2142175176

const val OPC_E_MC_NESTED_ALTERNATE_CONTENT: Int = -2142175175

const val OPC_E_MC_UNEXPECTED_CHOICE: Int = -2142175174

const val OPC_E_MC_MISSING_CHOICE: Int = -2142175173

const val OPC_E_MC_INVALID_ENUM_TYPE: Int = -2142175172

const val OPC_E_MC_UNKNOWN_NAMESPACE: Int = -2142175170

const val OPC_E_MC_UNKNOWN_PREFIX: Int = -2142175169

const val OPC_E_MC_INVALID_ATTRIBUTES_ON_IGNORABLE_ELEMENT: Int = -2142175168

const val OPC_E_MC_INVALID_XMLNS_ATTRIBUTE: Int = -2142175167

const val OPC_E_INVALID_XML_ENCODING: Int = -2142175166

const val OPC_E_DS_SIGNATURE_REFERENCE_MISSING_URI: Int = -2142175165

const val OPC_E_INVALID_CONTENT_TYPE: Int = -2142175164

const val OPC_E_DS_SIGNATURE_PROPERTY_MISSING_TARGET: Int = -2142175163

const val OPC_E_DS_SIGNATURE_METHOD_NOT_SET: Int = -2142175162

const val OPC_E_DS_DEFAULT_DIGEST_METHOD_NOT_SET: Int = -2142175161

const val OPC_E_NO_SUCH_RELATIONSHIP: Int = -2142175160

const val OPC_E_MC_MULTIPLE_FALLBACK_ELEMENTS: Int = -2142175159

const val OPC_E_MC_INCONSISTENT_PROCESS_CONTENT: Int = -2142175158

const val OPC_E_MC_INCONSISTENT_PRESERVE_ATTRIBUTES: Int = -2142175157

const val OPC_E_MC_INCONSISTENT_PRESERVE_ELEMENTS: Int = -2142175156

const val OPC_E_INVALID_RELATIONSHIP_TARGET_MODE: Int = -2142175155

const val OPC_E_COULD_NOT_RECOVER: Int = -2142175154

const val OPC_E_UNSUPPORTED_PACKAGE: Int = -2142175153

const val OPC_E_ENUM_COLLECTION_CHANGED: Int = -2142175152

const val OPC_E_ENUM_CANNOT_MOVE_NEXT: Int = -2142175151

const val OPC_E_ENUM_CANNOT_MOVE_PREVIOUS: Int = -2142175150

const val OPC_E_ENUM_INVALID_POSITION: Int = -2142175149

const val OPC_E_DS_SIGNATURE_ORIGIN_EXISTS: Int = -2142175148

const val OPC_E_DS_UNSIGNED_PACKAGE: Int = -2142175147

const val OPC_E_DS_MISSING_CERTIFICATE_PART: Int = -2142175146

const val OPC_E_NO_SUCH_SETTINGS: Int = -2142175145

const val OPC_E_ZIP_INCORRECT_DATA_SIZE: Int = -2142171135

const val OPC_E_ZIP_CORRUPTED_ARCHIVE: Int = -2142171134

const val OPC_E_ZIP_COMPRESSION_FAILED: Int = -2142171133

const val OPC_E_ZIP_DECOMPRESSION_FAILED: Int = -2142171132

const val OPC_E_ZIP_INCONSISTENT_FILEITEM: Int = -2142171131

const val OPC_E_ZIP_INCONSISTENT_DIRECTORY: Int = -2142171130

const val OPC_E_ZIP_MISSING_DATA_DESCRIPTOR: Int = -2142171129

const val OPC_E_ZIP_UNSUPPORTEDARCHIVE: Int = -2142171128

const val OPC_E_ZIP_CENTRAL_DIRECTORY_TOO_LARGE: Int = -2142171127

const val OPC_E_ZIP_NAME_TOO_LARGE: Int = -2142171126

const val OPC_E_ZIP_DUPLICATE_NAME: Int = -2142171125

const val OPC_E_ZIP_COMMENT_TOO_LARGE: Int = -2142171124

const val OPC_E_ZIP_EXTRA_FIELDS_TOO_LARGE: Int = -2142171123

const val OPC_E_ZIP_FILE_HEADER_TOO_LARGE: Int = -2142171122

const val OPC_E_ZIP_MISSING_END_OF_CENTRAL_DIRECTORY: Int = -2142171121

const val OPC_E_ZIP_REQUIRES_64_BIT: Int = -2142171120

private fun abiIOpcCertificateEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcCertificateEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcCertificateEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcCertificateEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcCertificateEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcCertificateEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcCertificateEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(certificate: CPointer<*>?): Int = checkHresult(abiIOpcCertificateEnumerator_5(ptr, certificate))
    fun GetCurrent(certificate: CValuesRef<*>?): Int = memScoped { GetCurrent(certificate?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcCertificateEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85131937u, 0x8f24u, 0x421fu, 0xb43959ab24d140b8uL)
    }
}

interface IOpcCertificateEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(certificate: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85131937u, 0x8f24u, 0x421fu, 0xb43959ab24d140b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85131937u, 0x8f24u, 0x421fu, 0xb43959ab24d140b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcCertificateSet_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcCertificateSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcCertificateSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcCertificateSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(certificate: CPointer<*>?): Int = checkHresult(abiIOpcCertificateSet_3(ptr, certificate))
    fun Add(certificate: CValuesRef<*>?): Int = memScoped { Add(certificate?.getPointer(this)) }
    fun Remove(certificate: CPointer<*>?): Int = checkHresult(abiIOpcCertificateSet_4(ptr, certificate))
    fun Remove(certificate: CValuesRef<*>?): Int = memScoped { Remove(certificate?.getPointer(this)) }
    fun GetEnumerator(certificateEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcCertificateSet_5(ptr, certificateEnumerator))
    fun GetEnumerator(certificateEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(certificateEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56ea4325u, 0x8e2du, 0x4167u, 0xb1a4e486d24c8fa7uL)
    }
}

interface IOpcCertificateSetImpl {
    fun Add(certificate: COpaquePointer?): Int
    fun Remove(certificate: COpaquePointer?): Int
    fun GetEnumerator(certificateEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56ea4325u, 0x8e2du, 0x4167u, 0xb1a4e486d24c8fa7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56ea4325u, 0x8e2du, 0x4167u, 0xb1a4e486d24c8fa7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateSetImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateSetImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcCertificateSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcDigitalSignature_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpcDigitalSignature_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcDigitalSignature_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignature_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpcDigitalSignature(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNamespaces(prefixes: CPointer<*>?, namespaces: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_3(ptr, prefixes, namespaces, count))
    fun GetNamespaces(prefixes: CValuesRef<*>?, namespaces: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetNamespaces(prefixes?.getPointer(this), namespaces?.getPointer(this), count?.getPointer(this)) }
    fun GetSignatureId(signatureId: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_4(ptr, signatureId))
    fun GetSignatureId(signatureId: CValuesRef<*>?): Int = memScoped { GetSignatureId(signatureId?.getPointer(this)) }
    fun GetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_5(ptr, signaturePartName))
    fun GetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { GetSignaturePartName(signaturePartName?.getPointer(this)) }
    fun GetSignatureMethod(signatureMethod: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_6(ptr, signatureMethod))
    fun GetSignatureMethod(signatureMethod: CValuesRef<*>?): Int = memScoped { GetSignatureMethod(signatureMethod?.getPointer(this)) }
    fun GetCanonicalizationMethod(canonicalizationMethod: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_7(ptr, canonicalizationMethod))
    fun GetCanonicalizationMethod(canonicalizationMethod: CValuesRef<*>?): Int = memScoped { GetCanonicalizationMethod(canonicalizationMethod?.getPointer(this)) }
    fun GetSignatureValue(signatureValue: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_8(ptr, signatureValue, count))
    fun GetSignatureValue(signatureValue: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetSignatureValue(signatureValue?.getPointer(this), count?.getPointer(this)) }
    fun GetSignaturePartReferenceEnumerator(partReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_9(ptr, partReferenceEnumerator))
    fun GetSignaturePartReferenceEnumerator(partReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetSignaturePartReferenceEnumerator(partReferenceEnumerator?.getPointer(this)) }
    fun GetSignatureRelationshipReferenceEnumerator(relationshipReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_10(ptr, relationshipReferenceEnumerator))
    fun GetSignatureRelationshipReferenceEnumerator(relationshipReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetSignatureRelationshipReferenceEnumerator(relationshipReferenceEnumerator?.getPointer(this)) }
    fun GetSigningTime(signingTime: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_11(ptr, signingTime))
    fun GetSigningTime(signingTime: CValuesRef<*>?): Int = memScoped { GetSigningTime(signingTime?.getPointer(this)) }
    fun GetTimeFormat(timeFormat: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_12(ptr, timeFormat))
    fun GetTimeFormat(timeFormat: CValuesRef<*>?): Int = memScoped { GetTimeFormat(timeFormat?.getPointer(this)) }
    fun GetPackageObjectReference(packageObjectReference: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_13(ptr, packageObjectReference))
    fun GetPackageObjectReference(packageObjectReference: CValuesRef<*>?): Int = memScoped { GetPackageObjectReference(packageObjectReference?.getPointer(this)) }
    fun GetCertificateEnumerator(certificateEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_14(ptr, certificateEnumerator))
    fun GetCertificateEnumerator(certificateEnumerator: CValuesRef<*>?): Int = memScoped { GetCertificateEnumerator(certificateEnumerator?.getPointer(this)) }
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_15(ptr, customReferenceEnumerator))
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetCustomReferenceEnumerator(customReferenceEnumerator?.getPointer(this)) }
    fun GetCustomObjectEnumerator(customObjectEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_16(ptr, customObjectEnumerator))
    fun GetCustomObjectEnumerator(customObjectEnumerator: CValuesRef<*>?): Int = memScoped { GetCustomObjectEnumerator(customObjectEnumerator?.getPointer(this)) }
    fun GetSignatureXml(signatureXml: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignature_17(ptr, signatureXml, count))
    fun GetSignatureXml(signatureXml: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetSignatureXml(signatureXml?.getPointer(this), count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52ab21ddu, 0x1cd0u, 0x4949u, 0xbc800c1232d00cb4uL)
    }
}

interface IOpcDigitalSignatureImpl {
    fun GetNamespaces(prefixes: COpaquePointer?, namespaces: COpaquePointer?, count: COpaquePointer?): Int
    fun GetSignatureId(signatureId: COpaquePointer?): Int
    fun GetSignaturePartName(signaturePartName: COpaquePointer?): Int
    fun GetSignatureMethod(signatureMethod: COpaquePointer?): Int
    fun GetCanonicalizationMethod(canonicalizationMethod: COpaquePointer?): Int
    fun GetSignatureValue(signatureValue: COpaquePointer?, count: COpaquePointer?): Int
    fun GetSignaturePartReferenceEnumerator(partReferenceEnumerator: COpaquePointer?): Int
    fun GetSignatureRelationshipReferenceEnumerator(relationshipReferenceEnumerator: COpaquePointer?): Int
    fun GetSigningTime(signingTime: COpaquePointer?): Int
    fun GetTimeFormat(timeFormat: COpaquePointer?): Int
    fun GetPackageObjectReference(packageObjectReference: COpaquePointer?): Int
    fun GetCertificateEnumerator(certificateEnumerator: COpaquePointer?): Int
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: COpaquePointer?): Int
    fun GetCustomObjectEnumerator(customObjectEnumerator: COpaquePointer?): Int
    fun GetSignatureXml(signatureXml: COpaquePointer?, count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52ab21ddu, 0x1cd0u, 0x4949u, 0xbc800c1232d00cb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52ab21ddu, 0x1cd0u, 0x4949u, 0xbc800c1232d00cb4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetNamespaces(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignaturePartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignatureMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetCanonicalizationMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignatureValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignaturePartReferenceEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignatureRelationshipReferenceEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSigningTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetPackageObjectReference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetCertificateEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetCustomReferenceEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetCustomObjectEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureImpl).GetSignatureXml(a0, a1) } },
            ))
        }
    }
}

private fun abiIOpcDigitalSignatureEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcDigitalSignatureEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(digitalSignature: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureEnumerator_5(ptr, digitalSignature))
    fun GetCurrent(digitalSignature: CValuesRef<*>?): Int = memScoped { GetCurrent(digitalSignature?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x967b6882u, 0xba3u, 0x4358u, 0xb9e7b64c75063c5euL)
    }
}

interface IOpcDigitalSignatureEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(digitalSignature: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x967b6882u, 0xba3u, 0x4358u, 0xb9e7b64c75063c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x967b6882u, 0xba3u, 0x4358u, 0xb9e7b64c75063c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcDigitalSignatureManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcDigitalSignatureManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpcDigitalSignatureManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpcDigitalSignatureManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IOpcDigitalSignatureManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSignatureOriginPartName(signatureOriginPartName: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_3(ptr, signatureOriginPartName))
    fun GetSignatureOriginPartName(signatureOriginPartName: CValuesRef<*>?): Int = memScoped { GetSignatureOriginPartName(signatureOriginPartName?.getPointer(this)) }
    fun SetSignatureOriginPartName(signatureOriginPartName: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_4(ptr, signatureOriginPartName))
    fun SetSignatureOriginPartName(signatureOriginPartName: CValuesRef<*>?): Int = memScoped { SetSignatureOriginPartName(signatureOriginPartName?.getPointer(this)) }
    fun GetSignatureEnumerator(signatureEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_5(ptr, signatureEnumerator))
    fun GetSignatureEnumerator(signatureEnumerator: CValuesRef<*>?): Int = memScoped { GetSignatureEnumerator(signatureEnumerator?.getPointer(this)) }
    fun RemoveSignature(signaturePartName: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_6(ptr, signaturePartName))
    fun RemoveSignature(signaturePartName: CValuesRef<*>?): Int = memScoped { RemoveSignature(signaturePartName?.getPointer(this)) }
    fun CreateSigningOptions(signingOptions: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_7(ptr, signingOptions))
    fun CreateSigningOptions(signingOptions: CValuesRef<*>?): Int = memScoped { CreateSigningOptions(signingOptions?.getPointer(this)) }
    fun Validate(signature: CPointer<*>?, certificate: CPointer<*>?, validationResult: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_8(ptr, signature, certificate, validationResult))
    fun Validate(signature: CValuesRef<*>?, certificate: CValuesRef<*>?, validationResult: CValuesRef<*>?): Int = memScoped { Validate(signature?.getPointer(this), certificate?.getPointer(this), validationResult?.getPointer(this)) }
    fun Sign(certificate: CPointer<*>?, signingOptions: CPointer<*>?, digitalSignature: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_9(ptr, certificate, signingOptions, digitalSignature))
    fun Sign(certificate: CValuesRef<*>?, signingOptions: CValuesRef<*>?, digitalSignature: CValuesRef<*>?): Int = memScoped { Sign(certificate?.getPointer(this), signingOptions?.getPointer(this), digitalSignature?.getPointer(this)) }
    fun ReplaceSignatureXml(signaturePartName: CPointer<*>?, newSignatureXml: CPointer<*>?, count: UInt, digitalSignature: CPointer<*>?): Int = checkHresult(abiIOpcDigitalSignatureManager_10(ptr, signaturePartName, newSignatureXml, count, digitalSignature))
    fun ReplaceSignatureXml(signaturePartName: CValuesRef<*>?, newSignatureXml: CValuesRef<*>?, count: UInt, digitalSignature: CValuesRef<*>?): Int = memScoped { ReplaceSignatureXml(signaturePartName?.getPointer(this), newSignatureXml?.getPointer(this), count, digitalSignature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5e62a0bu, 0x696du, 0x462fu, 0x94df72e33cef2659uL)
    }
}

interface IOpcDigitalSignatureManagerImpl {
    fun GetSignatureOriginPartName(signatureOriginPartName: COpaquePointer?): Int
    fun SetSignatureOriginPartName(signatureOriginPartName: COpaquePointer?): Int
    fun GetSignatureEnumerator(signatureEnumerator: COpaquePointer?): Int
    fun RemoveSignature(signaturePartName: COpaquePointer?): Int
    fun CreateSigningOptions(signingOptions: COpaquePointer?): Int
    fun Validate(signature: COpaquePointer?, certificate: COpaquePointer?, validationResult: COpaquePointer?): Int
    fun Sign(certificate: COpaquePointer?, signingOptions: COpaquePointer?, digitalSignature: COpaquePointer?): Int
    fun ReplaceSignatureXml(signaturePartName: COpaquePointer?, newSignatureXml: COpaquePointer?, count: UInt, digitalSignature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5e62a0bu, 0x696du, 0x462fu, 0x94df72e33cef2659uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5e62a0bu, 0x696du, 0x462fu, 0x94df72e33cef2659uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).GetSignatureOriginPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).SetSignatureOriginPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).GetSignatureEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).RemoveSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).CreateSigningOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).Validate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).Sign(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IOpcDigitalSignatureManagerImpl).ReplaceSignatureXml(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIOpcFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), address(a4))

private fun abiIOpcFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIOpcFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIOpcFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpcFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePackageRootUri(rootUri: CPointer<*>?): Int = checkHresult(abiIOpcFactory_3(ptr, rootUri))
    fun CreatePackageRootUri(rootUri: CValuesRef<*>?): Int = memScoped { CreatePackageRootUri(rootUri?.getPointer(this)) }
    fun CreatePartUri(pwzUri: CPointer<*>?, partUri: CPointer<*>?): Int = checkHresult(abiIOpcFactory_4(ptr, pwzUri, partUri))
    fun CreatePartUri(pwzUri: CValuesRef<*>?, partUri: CValuesRef<*>?): Int = memScoped { CreatePartUri(pwzUri?.getPointer(this), partUri?.getPointer(this)) }
    fun CreateStreamOnFile(filename: CPointer<*>?, ioMode: Int, securityAttributes: CPointer<*>?, dwFlagsAndAttributes: UInt, stream: CPointer<*>?): Int = checkHresult(abiIOpcFactory_5(ptr, filename, ioMode, securityAttributes, dwFlagsAndAttributes, stream))
    fun CreateStreamOnFile(filename: CValuesRef<*>?, ioMode: Int, securityAttributes: CValuesRef<*>?, dwFlagsAndAttributes: UInt, stream: CValuesRef<*>?): Int = memScoped { CreateStreamOnFile(filename?.getPointer(this), ioMode, securityAttributes?.getPointer(this), dwFlagsAndAttributes, stream?.getPointer(this)) }
    fun CreatePackage(`package`: CPointer<*>?): Int = checkHresult(abiIOpcFactory_6(ptr, `package`))
    fun CreatePackage(`package`: CValuesRef<*>?): Int = memScoped { CreatePackage(`package`?.getPointer(this)) }
    fun ReadPackageFromStream(stream: CPointer<*>?, flags: Int, `package`: CPointer<*>?): Int = checkHresult(abiIOpcFactory_7(ptr, stream, flags, `package`))
    fun ReadPackageFromStream(stream: CValuesRef<*>?, flags: Int, `package`: CValuesRef<*>?): Int = memScoped { ReadPackageFromStream(stream?.getPointer(this), flags, `package`?.getPointer(this)) }
    fun WritePackageToStream(`package`: CPointer<*>?, flags: Int, stream: CPointer<*>?): Int = checkHresult(abiIOpcFactory_8(ptr, `package`, flags, stream))
    fun WritePackageToStream(`package`: CValuesRef<*>?, flags: Int, stream: CValuesRef<*>?): Int = memScoped { WritePackageToStream(`package`?.getPointer(this), flags, stream?.getPointer(this)) }
    fun CreateDigitalSignatureManager(`package`: CPointer<*>?, signatureManager: CPointer<*>?): Int = checkHresult(abiIOpcFactory_9(ptr, `package`, signatureManager))
    fun CreateDigitalSignatureManager(`package`: CValuesRef<*>?, signatureManager: CValuesRef<*>?): Int = memScoped { CreateDigitalSignatureManager(`package`?.getPointer(this), signatureManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d0b4446u, 0xcd73u, 0x4ab3u, 0x94f48ccdf6116154uL)
    }
}

interface IOpcFactoryImpl {
    fun CreatePackageRootUri(rootUri: COpaquePointer?): Int
    fun CreatePartUri(pwzUri: COpaquePointer?, partUri: COpaquePointer?): Int
    fun CreateStreamOnFile(filename: COpaquePointer?, ioMode: Int, securityAttributes: COpaquePointer?, dwFlagsAndAttributes: UInt, stream: COpaquePointer?): Int
    fun CreatePackage(`package`: COpaquePointer?): Int
    fun ReadPackageFromStream(stream: COpaquePointer?, flags: Int, `package`: COpaquePointer?): Int
    fun WritePackageToStream(`package`: COpaquePointer?, flags: Int, stream: COpaquePointer?): Int
    fun CreateDigitalSignatureManager(`package`: COpaquePointer?, signatureManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d0b4446u, 0xcd73u, 0x4ab3u, 0x94f48ccdf6116154uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d0b4446u, 0xcd73u, 0x4ab3u, 0x94f48ccdf6116154uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).CreatePackageRootUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).CreatePartUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).CreateStreamOnFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).CreatePackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).ReadPackageFromStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).WritePackageToStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcFactoryImpl).CreateDigitalSignatureManager(a0, a1) } },
            ))
        }
    }
}

private fun abiIOpcPackage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPackage_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcPackage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPartSet(partSet: CPointer<*>?): Int = checkHresult(abiIOpcPackage_3(ptr, partSet))
    fun GetPartSet(partSet: CValuesRef<*>?): Int = memScoped { GetPartSet(partSet?.getPointer(this)) }
    fun GetRelationshipSet(relationshipSet: CPointer<*>?): Int = checkHresult(abiIOpcPackage_4(ptr, relationshipSet))
    fun GetRelationshipSet(relationshipSet: CValuesRef<*>?): Int = memScoped { GetRelationshipSet(relationshipSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee70uL)
    }
}

interface IOpcPackageImpl {
    fun GetPartSet(partSet: COpaquePointer?): Int
    fun GetRelationshipSet(relationshipSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPackageImpl).GetPartSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPackageImpl).GetRelationshipSet(a0) } },
            ))
        }
    }
}

private fun abiIOpcPart_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPart_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPart_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPart_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPart_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcPart(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRelationshipSet(relationshipSet: CPointer<*>?): Int = checkHresult(abiIOpcPart_3(ptr, relationshipSet))
    fun GetRelationshipSet(relationshipSet: CValuesRef<*>?): Int = memScoped { GetRelationshipSet(relationshipSet?.getPointer(this)) }
    fun GetContentStream(stream: CPointer<*>?): Int = checkHresult(abiIOpcPart_4(ptr, stream))
    fun GetContentStream(stream: CValuesRef<*>?): Int = memScoped { GetContentStream(stream?.getPointer(this)) }
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIOpcPart_5(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetContentType(contentType: CPointer<*>?): Int = checkHresult(abiIOpcPart_6(ptr, contentType))
    fun GetContentType(contentType: CValuesRef<*>?): Int = memScoped { GetContentType(contentType?.getPointer(this)) }
    fun GetCompressionOptions(compressionOptions: CPointer<*>?): Int = checkHresult(abiIOpcPart_7(ptr, compressionOptions))
    fun GetCompressionOptions(compressionOptions: CValuesRef<*>?): Int = memScoped { GetCompressionOptions(compressionOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee71uL)
    }
}

interface IOpcPartImpl {
    fun GetRelationshipSet(relationshipSet: COpaquePointer?): Int
    fun GetContentStream(stream: COpaquePointer?): Int
    fun GetName(name: COpaquePointer?): Int
    fun GetContentType(contentType: COpaquePointer?): Int
    fun GetCompressionOptions(compressionOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee71uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartImpl).GetRelationshipSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartImpl).GetContentStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartImpl).GetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartImpl).GetCompressionOptions(a0) } },
            ))
        }
    }
}

private fun abiIOpcPartEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPartEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPartEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPartEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcPartEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcPartEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcPartEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(part: CPointer<*>?): Int = checkHresult(abiIOpcPartEnumerator_5(ptr, part))
    fun GetCurrent(part: CValuesRef<*>?): Int = memScoped { GetCurrent(part?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcPartEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee75uL)
    }
}

interface IOpcPartEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(part: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee75uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcPartSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcPartSet_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIOpcPartSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPartSet_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcPartSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcPartSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPart(name: CPointer<*>?, part: CPointer<*>?): Int = checkHresult(abiIOpcPartSet_3(ptr, name, part))
    fun GetPart(name: CValuesRef<*>?, part: CValuesRef<*>?): Int = memScoped { GetPart(name?.getPointer(this), part?.getPointer(this)) }
    fun CreatePart(name: CPointer<*>?, contentType: CPointer<*>?, compressionOptions: Int, part: CPointer<*>?): Int = checkHresult(abiIOpcPartSet_4(ptr, name, contentType, compressionOptions, part))
    fun CreatePart(name: CValuesRef<*>?, contentType: CValuesRef<*>?, compressionOptions: Int, part: CValuesRef<*>?): Int = memScoped { CreatePart(name?.getPointer(this), contentType?.getPointer(this), compressionOptions, part?.getPointer(this)) }
    fun DeletePart(name: CPointer<*>?): Int = checkHresult(abiIOpcPartSet_5(ptr, name))
    fun DeletePart(name: CValuesRef<*>?): Int = memScoped { DeletePart(name?.getPointer(this)) }
    fun PartExists(name: CPointer<*>?, partExists: CPointer<*>?): Int = checkHresult(abiIOpcPartSet_6(ptr, name, partExists))
    fun PartExists(name: CValuesRef<*>?, partExists: CValuesRef<*>?): Int = memScoped { PartExists(name?.getPointer(this), partExists?.getPointer(this)) }
    fun GetEnumerator(partEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcPartSet_7(ptr, partEnumerator))
    fun GetEnumerator(partEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(partEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee73uL)
    }
}

interface IOpcPartSetImpl {
    fun GetPart(name: COpaquePointer?, part: COpaquePointer?): Int
    fun CreatePart(name: COpaquePointer?, contentType: COpaquePointer?, compressionOptions: Int, part: COpaquePointer?): Int
    fun DeletePart(name: COpaquePointer?): Int
    fun PartExists(name: COpaquePointer?, partExists: COpaquePointer?): Int
    fun GetEnumerator(partEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee73uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee73uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartSetImpl).GetPart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IOpcPartSetImpl).CreatePart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartSetImpl).DeletePart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartSetImpl).PartExists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcPartUri_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcPartUri_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcPartUri_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcPartUri(ptr: COpaquePointer) : IOpcUri(ptr) {
    fun ComparePartUri(partUri: CPointer<*>?, comparisonResult: CPointer<*>?): Int = checkHresult(abiIOpcPartUri_31(ptr, partUri, comparisonResult))
    fun ComparePartUri(partUri: CValuesRef<*>?, comparisonResult: CValuesRef<*>?): Int = memScoped { ComparePartUri(partUri?.getPointer(this), comparisonResult?.getPointer(this)) }
    fun GetSourceUri(sourceUri: CPointer<*>?): Int = checkHresult(abiIOpcPartUri_32(ptr, sourceUri))
    fun GetSourceUri(sourceUri: CValuesRef<*>?): Int = memScoped { GetSourceUri(sourceUri?.getPointer(this)) }
    fun IsRelationshipsPartUri(isRelationshipUri: CPointer<*>?): Int = checkHresult(abiIOpcPartUri_33(ptr, isRelationshipUri))
    fun IsRelationshipsPartUri(isRelationshipUri: CValuesRef<*>?): Int = memScoped { IsRelationshipsPartUri(isRelationshipUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d3babe7u, 0x88b2u, 0x46bau, 0x85cb4203cb016c87uL)
    }
}

interface IOpcPartUriImpl : IOpcUriImpl {
    fun ComparePartUri(partUri: COpaquePointer?, comparisonResult: COpaquePointer?): Int
    fun GetSourceUri(sourceUri: COpaquePointer?): Int
    fun IsRelationshipsPartUri(isRelationshipUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d3babe7u, 0x88b2u, 0x46bau, 0x85cb4203cb016c87uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d3babe7u, 0x88b2u, 0x46bau, 0x85cb4203cb016c87uL), guidOf(0xbc9c1b9bu, 0xd62cu, 0x49ebu, 0xaef03b4e0b28ebeduL), guidOf(0xa39ee748u, 0x6a27u, 0x4817u, 0xa6f213914bef5890uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcPartUriImpl).GetPropertyBSTR(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcPartUriImpl).GetPropertyLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcPartUriImpl).GetPropertyDWORD(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).HasProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetAbsoluteUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetAuthority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetDisplayUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetPathAndQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetRawUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetSchemeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetUserInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetHostType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetScheme(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetRelationshipsPartUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetRelativeUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).CombinePartUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).ComparePartUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).GetSourceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcPartUriImpl).IsRelationshipsPartUri(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationship_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationship_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationship_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationship_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationship_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationship(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetId(relationshipIdentifier: CPointer<*>?): Int = checkHresult(abiIOpcRelationship_3(ptr, relationshipIdentifier))
    fun GetId(relationshipIdentifier: CValuesRef<*>?): Int = memScoped { GetId(relationshipIdentifier?.getPointer(this)) }
    fun GetRelationshipType(relationshipType: CPointer<*>?): Int = checkHresult(abiIOpcRelationship_4(ptr, relationshipType))
    fun GetRelationshipType(relationshipType: CValuesRef<*>?): Int = memScoped { GetRelationshipType(relationshipType?.getPointer(this)) }
    fun GetSourceUri(sourceUri: CPointer<*>?): Int = checkHresult(abiIOpcRelationship_5(ptr, sourceUri))
    fun GetSourceUri(sourceUri: CValuesRef<*>?): Int = memScoped { GetSourceUri(sourceUri?.getPointer(this)) }
    fun GetTargetUri(targetUri: CPointer<*>?): Int = checkHresult(abiIOpcRelationship_6(ptr, targetUri))
    fun GetTargetUri(targetUri: CValuesRef<*>?): Int = memScoped { GetTargetUri(targetUri?.getPointer(this)) }
    fun GetTargetMode(targetMode: CPointer<*>?): Int = checkHresult(abiIOpcRelationship_7(ptr, targetMode))
    fun GetTargetMode(targetMode: CValuesRef<*>?): Int = memScoped { GetTargetMode(targetMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee72uL)
    }
}

interface IOpcRelationshipImpl {
    fun GetId(relationshipIdentifier: COpaquePointer?): Int
    fun GetRelationshipType(relationshipType: COpaquePointer?): Int
    fun GetSourceUri(sourceUri: COpaquePointer?): Int
    fun GetTargetUri(targetUri: COpaquePointer?): Int
    fun GetTargetMode(targetMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee72uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipImpl).GetRelationshipType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipImpl).GetSourceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipImpl).GetTargetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipImpl).GetTargetMode(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationshipEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationshipEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(relationship: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipEnumerator_5(ptr, relationship))
    fun GetCurrent(relationship: CValuesRef<*>?): Int = memScoped { GetCurrent(relationship?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee76uL)
    }
}

interface IOpcRelationshipEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(relationship: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee76uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee76uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationshipSelector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSelector_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationshipSelector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelectorType(selector: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelector_3(ptr, selector))
    fun GetSelectorType(selector: CValuesRef<*>?): Int = memScoped { GetSelectorType(selector?.getPointer(this)) }
    fun GetSelectionCriterion(selectionCriterion: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelector_4(ptr, selectionCriterion))
    fun GetSelectionCriterion(selectionCriterion: CValuesRef<*>?): Int = memScoped { GetSelectionCriterion(selectionCriterion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8f26c7fu, 0xb28fu, 0x4899u, 0x84c85d5639ede75fuL)
    }
}

interface IOpcRelationshipSelectorImpl {
    fun GetSelectorType(selector: COpaquePointer?): Int
    fun GetSelectionCriterion(selectionCriterion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8f26c7fu, 0xb28fu, 0x4899u, 0x84c85d5639ede75fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8f26c7fu, 0xb28fu, 0x4899u, 0x84c85d5639ede75fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorImpl).GetSelectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorImpl).GetSelectionCriterion(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationshipSelectorEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSelectorEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSelectorEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSelectorEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationshipSelectorEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(relationshipSelector: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorEnumerator_5(ptr, relationshipSelector))
    fun GetCurrent(relationshipSelector: CValuesRef<*>?): Int = memScoped { GetCurrent(relationshipSelector?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e50a181u, 0xa91bu, 0x48acu, 0x88d2bca3d8f8c0b1uL)
    }
}

interface IOpcRelationshipSelectorEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(relationshipSelector: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e50a181u, 0xa91bu, 0x48acu, 0x88d2bca3d8f8c0b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e50a181u, 0xa91bu, 0x48acu, 0x88d2bca3d8f8c0b1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationshipSelectorSet_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIOpcRelationshipSelectorSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSelectorSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationshipSelectorSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(selector: Int, selectionCriterion: CPointer<*>?, relationshipSelector: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorSet_3(ptr, selector, selectionCriterion, relationshipSelector))
    fun Create(selector: Int, selectionCriterion: CValuesRef<*>?, relationshipSelector: CValuesRef<*>?): Int = memScoped { Create(selector, selectionCriterion?.getPointer(this), relationshipSelector?.getPointer(this)) }
    fun Delete(relationshipSelector: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorSet_4(ptr, relationshipSelector))
    fun Delete(relationshipSelector: CValuesRef<*>?): Int = memScoped { Delete(relationshipSelector?.getPointer(this)) }
    fun GetEnumerator(relationshipSelectorEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSelectorSet_5(ptr, relationshipSelectorEnumerator))
    fun GetEnumerator(relationshipSelectorEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(relationshipSelectorEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e34c269u, 0xa4d3u, 0x47c0u, 0xb5c487ff2b3b6136uL)
    }
}

interface IOpcRelationshipSelectorSetImpl {
    fun Create(selector: Int, selectionCriterion: COpaquePointer?, relationshipSelector: COpaquePointer?): Int
    fun Delete(relationshipSelector: COpaquePointer?): Int
    fun GetEnumerator(relationshipSelectorEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e34c269u, 0xa4d3u, 0x47c0u, 0xb5c487ff2b3b6136uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e34c269u, 0xa4d3u, 0x47c0u, 0xb5c487ff2b3b6136uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorSetImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSelectorSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcRelationshipSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcRelationshipSet_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIOpcRelationshipSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSet_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcRelationshipSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcRelationshipSet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcRelationshipSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcRelationshipSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRelationship(relationshipIdentifier: CPointer<*>?, relationship: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_3(ptr, relationshipIdentifier, relationship))
    fun GetRelationship(relationshipIdentifier: CValuesRef<*>?, relationship: CValuesRef<*>?): Int = memScoped { GetRelationship(relationshipIdentifier?.getPointer(this), relationship?.getPointer(this)) }
    fun CreateRelationship(relationshipIdentifier: CPointer<*>?, relationshipType: CPointer<*>?, targetUri: CPointer<*>?, targetMode: Int, relationship: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_4(ptr, relationshipIdentifier, relationshipType, targetUri, targetMode, relationship))
    fun CreateRelationship(relationshipIdentifier: CValuesRef<*>?, relationshipType: CValuesRef<*>?, targetUri: CValuesRef<*>?, targetMode: Int, relationship: CValuesRef<*>?): Int = memScoped { CreateRelationship(relationshipIdentifier?.getPointer(this), relationshipType?.getPointer(this), targetUri?.getPointer(this), targetMode, relationship?.getPointer(this)) }
    fun DeleteRelationship(relationshipIdentifier: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_5(ptr, relationshipIdentifier))
    fun DeleteRelationship(relationshipIdentifier: CValuesRef<*>?): Int = memScoped { DeleteRelationship(relationshipIdentifier?.getPointer(this)) }
    fun RelationshipExists(relationshipIdentifier: CPointer<*>?, relationshipExists: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_6(ptr, relationshipIdentifier, relationshipExists))
    fun RelationshipExists(relationshipIdentifier: CValuesRef<*>?, relationshipExists: CValuesRef<*>?): Int = memScoped { RelationshipExists(relationshipIdentifier?.getPointer(this), relationshipExists?.getPointer(this)) }
    fun GetEnumerator(relationshipEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_7(ptr, relationshipEnumerator))
    fun GetEnumerator(relationshipEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(relationshipEnumerator?.getPointer(this)) }
    fun GetEnumeratorForType(relationshipType: CPointer<*>?, relationshipEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_8(ptr, relationshipType, relationshipEnumerator))
    fun GetEnumeratorForType(relationshipType: CValuesRef<*>?, relationshipEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumeratorForType(relationshipType?.getPointer(this), relationshipEnumerator?.getPointer(this)) }
    fun GetRelationshipsContentStream(contents: CPointer<*>?): Int = checkHresult(abiIOpcRelationshipSet_9(ptr, contents))
    fun GetRelationshipsContentStream(contents: CValuesRef<*>?): Int = memScoped { GetRelationshipsContentStream(contents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee74uL)
    }
}

interface IOpcRelationshipSetImpl {
    fun GetRelationship(relationshipIdentifier: COpaquePointer?, relationship: COpaquePointer?): Int
    fun CreateRelationship(relationshipIdentifier: COpaquePointer?, relationshipType: COpaquePointer?, targetUri: COpaquePointer?, targetMode: Int, relationship: COpaquePointer?): Int
    fun DeleteRelationship(relationshipIdentifier: COpaquePointer?): Int
    fun RelationshipExists(relationshipIdentifier: COpaquePointer?, relationshipExists: COpaquePointer?): Int
    fun GetEnumerator(relationshipEnumerator: COpaquePointer?): Int
    fun GetEnumeratorForType(relationshipType: COpaquePointer?, relationshipEnumerator: COpaquePointer?): Int
    fun GetRelationshipsContentStream(contents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42195949u, 0x3b79u, 0x4fc8u, 0x89c6fc7fb979ee74uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).GetRelationship(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).CreateRelationship(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).DeleteRelationship(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).RelationshipExists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).GetEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).GetEnumeratorForType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcRelationshipSetImpl).GetRelationshipsContentStream(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureCustomObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpcSignatureCustomObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetXml(xmlMarkup: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObject_3(ptr, xmlMarkup, count))
    fun GetXml(xmlMarkup: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetXml(xmlMarkup?.getPointer(this), count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d77a19eu, 0x62c1u, 0x44e7u, 0xbecd45da5ae51a56uL)
    }
}

interface IOpcSignatureCustomObjectImpl {
    fun GetXml(xmlMarkup: COpaquePointer?, count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d77a19eu, 0x62c1u, 0x44e7u, 0xbecd45da5ae51a56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d77a19eu, 0x62c1u, 0x44e7u, 0xbecd45da5ae51a56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectImpl).GetXml(a0, a1) } },
            ))
        }
    }
}

private fun abiIOpcSignatureCustomObjectEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureCustomObjectEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureCustomObjectEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureCustomObjectEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureCustomObjectEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(customObject: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectEnumerator_5(ptr, customObject))
    fun GetCurrent(customObject: CValuesRef<*>?): Int = memScoped { GetCurrent(customObject?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee4fe1du, 0xe1b0u, 0x4683u, 0x80797ea0fcf80b4cuL)
    }
}

interface IOpcSignatureCustomObjectEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(customObject: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ee4fe1du, 0xe1b0u, 0x4683u, 0x80797ea0fcf80b4cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ee4fe1du, 0xe1b0u, 0x4683u, 0x80797ea0fcf80b4cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureCustomObjectSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIOpcSignatureCustomObjectSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureCustomObjectSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureCustomObjectSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(xmlMarkup: CPointer<*>?, count: UInt, customObject: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectSet_3(ptr, xmlMarkup, count, customObject))
    fun Create(xmlMarkup: CValuesRef<*>?, count: UInt, customObject: CValuesRef<*>?): Int = memScoped { Create(xmlMarkup?.getPointer(this), count, customObject?.getPointer(this)) }
    fun Delete(customObject: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectSet_4(ptr, customObject))
    fun Delete(customObject: CValuesRef<*>?): Int = memScoped { Delete(customObject?.getPointer(this)) }
    fun GetEnumerator(customObjectEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcSignatureCustomObjectSet_5(ptr, customObjectEnumerator))
    fun GetEnumerator(customObjectEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(customObjectEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f792ac5u, 0x7947u, 0x4e11u, 0xbc3d2659ff046ae1uL)
    }
}

interface IOpcSignatureCustomObjectSetImpl {
    fun Create(xmlMarkup: COpaquePointer?, count: UInt, customObject: COpaquePointer?): Int
    fun Delete(customObject: COpaquePointer?): Int
    fun GetEnumerator(customObjectEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f792ac5u, 0x7947u, 0x4e11u, 0xbc3d2659ff046ae1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f792ac5u, 0x7947u, 0x4e11u, 0xbc3d2659ff046ae1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectSetImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureCustomObjectSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignaturePartReference_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReference_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReference_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReference_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcSignaturePartReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignaturePartReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPartName(partName: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReference_3(ptr, partName))
    fun GetPartName(partName: CValuesRef<*>?): Int = memScoped { GetPartName(partName?.getPointer(this)) }
    fun GetContentType(contentType: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReference_4(ptr, contentType))
    fun GetContentType(contentType: CValuesRef<*>?): Int = memScoped { GetContentType(contentType?.getPointer(this)) }
    fun GetDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReference_5(ptr, digestMethod))
    fun GetDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { GetDigestMethod(digestMethod?.getPointer(this)) }
    fun GetDigestValue(digestValue: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReference_6(ptr, digestValue, count))
    fun GetDigestValue(digestValue: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetDigestValue(digestValue?.getPointer(this), count?.getPointer(this)) }
    fun GetTransformMethod(transformMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReference_7(ptr, transformMethod))
    fun GetTransformMethod(transformMethod: CValuesRef<*>?): Int = memScoped { GetTransformMethod(transformMethod?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe24231cau, 0x59f4u, 0x484eu, 0xb64b36eeda36072cuL)
    }
}

interface IOpcSignaturePartReferenceImpl {
    fun GetPartName(partName: COpaquePointer?): Int
    fun GetContentType(contentType: COpaquePointer?): Int
    fun GetDigestMethod(digestMethod: COpaquePointer?): Int
    fun GetDigestValue(digestValue: COpaquePointer?, count: COpaquePointer?): Int
    fun GetTransformMethod(transformMethod: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe24231cau, 0x59f4u, 0x484eu, 0xb64b36eeda36072cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe24231cau, 0x59f4u, 0x484eu, 0xb64b36eeda36072cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceImpl).GetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceImpl).GetDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceImpl).GetDigestValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceImpl).GetTransformMethod(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignaturePartReferenceEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReferenceEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReferenceEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReferenceEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignaturePartReferenceEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(partReference: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceEnumerator_5(ptr, partReference))
    fun GetCurrent(partReference: CValuesRef<*>?): Int = memScoped { GetCurrent(partReference?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80eb1561u, 0x8c77u, 0x49cfu, 0x8266459b356ee99auL)
    }
}

interface IOpcSignaturePartReferenceEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(partReference: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80eb1561u, 0x8c77u, 0x49cfu, 0x8266459b356ee99auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80eb1561u, 0x8c77u, 0x49cfu, 0x8266459b356ee99auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignaturePartReferenceSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIOpcSignaturePartReferenceSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignaturePartReferenceSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignaturePartReferenceSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(partUri: CPointer<*>?, digestMethod: CPointer<*>?, transformMethod: Int, partReference: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceSet_3(ptr, partUri, digestMethod, transformMethod, partReference))
    fun Create(partUri: CValuesRef<*>?, digestMethod: CValuesRef<*>?, transformMethod: Int, partReference: CValuesRef<*>?): Int = memScoped { Create(partUri?.getPointer(this), digestMethod?.getPointer(this), transformMethod, partReference?.getPointer(this)) }
    fun Delete(partReference: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceSet_4(ptr, partReference))
    fun Delete(partReference: CValuesRef<*>?): Int = memScoped { Delete(partReference?.getPointer(this)) }
    fun GetEnumerator(partReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcSignaturePartReferenceSet_5(ptr, partReferenceEnumerator))
    fun GetEnumerator(partReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(partReferenceEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c9fe28cu, 0xecd9u, 0x4b22u, 0x9d367fdde670fec0uL)
    }
}

interface IOpcSignaturePartReferenceSetImpl {
    fun Create(partUri: COpaquePointer?, digestMethod: COpaquePointer?, transformMethod: Int, partReference: COpaquePointer?): Int
    fun Delete(partReference: COpaquePointer?): Int
    fun GetEnumerator(partReferenceEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c9fe28cu, 0xecd9u, 0x4b22u, 0x9d367fdde670fec0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c9fe28cu, 0xecd9u, 0x4b22u, 0x9d367fdde670fec0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceSetImpl).Create(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignaturePartReferenceSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureReference_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReference_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReference_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReference_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpcSignatureReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetId(referenceId: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_3(ptr, referenceId))
    fun GetId(referenceId: CValuesRef<*>?): Int = memScoped { GetId(referenceId?.getPointer(this)) }
    fun GetUri(referenceUri: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_4(ptr, referenceUri))
    fun GetUri(referenceUri: CValuesRef<*>?): Int = memScoped { GetUri(referenceUri?.getPointer(this)) }
    fun GetType(type: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_5(ptr, type))
    fun GetType(type: CValuesRef<*>?): Int = memScoped { GetType(type?.getPointer(this)) }
    fun GetTransformMethod(transformMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_6(ptr, transformMethod))
    fun GetTransformMethod(transformMethod: CValuesRef<*>?): Int = memScoped { GetTransformMethod(transformMethod?.getPointer(this)) }
    fun GetDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_7(ptr, digestMethod))
    fun GetDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { GetDigestMethod(digestMethod?.getPointer(this)) }
    fun GetDigestValue(digestValue: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReference_8(ptr, digestValue, count))
    fun GetDigestValue(digestValue: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetDigestValue(digestValue?.getPointer(this), count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b47005eu, 0x3011u, 0x4edcu, 0xbe6f0f65e5ab0342uL)
    }
}

interface IOpcSignatureReferenceImpl {
    fun GetId(referenceId: COpaquePointer?): Int
    fun GetUri(referenceUri: COpaquePointer?): Int
    fun GetType(type: COpaquePointer?): Int
    fun GetTransformMethod(transformMethod: COpaquePointer?): Int
    fun GetDigestMethod(digestMethod: COpaquePointer?): Int
    fun GetDigestValue(digestValue: COpaquePointer?, count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b47005eu, 0x3011u, 0x4edcu, 0xbe6f0f65e5ab0342uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b47005eu, 0x3011u, 0x4edcu, 0xbe6f0f65e5ab0342uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetTransformMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceImpl).GetDigestValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIOpcSignatureReferenceEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReferenceEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReferenceEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReferenceEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureReferenceEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(reference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceEnumerator_5(ptr, reference))
    fun GetCurrent(reference: CValuesRef<*>?): Int = memScoped { GetCurrent(reference?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa59a45u, 0x28b1u, 0x4868u, 0x969efa8097fdc12auL)
    }
}

interface IOpcSignatureReferenceEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(reference: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa59a45u, 0x28b1u, 0x4868u, 0x969efa8097fdc12auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfa59a45u, 0x28b1u, 0x4868u, 0x969efa8097fdc12auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureReferenceSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIOpcSignatureReferenceSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureReferenceSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureReferenceSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(referenceUri: CPointer<*>?, referenceId: CPointer<*>?, type: CPointer<*>?, digestMethod: CPointer<*>?, transformMethod: Int, reference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceSet_3(ptr, referenceUri, referenceId, type, digestMethod, transformMethod, reference))
    fun Create(referenceUri: CValuesRef<*>?, referenceId: CValuesRef<*>?, type: CValuesRef<*>?, digestMethod: CValuesRef<*>?, transformMethod: Int, reference: CValuesRef<*>?): Int = memScoped { Create(referenceUri?.getPointer(this), referenceId?.getPointer(this), type?.getPointer(this), digestMethod?.getPointer(this), transformMethod, reference?.getPointer(this)) }
    fun Delete(reference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceSet_4(ptr, reference))
    fun Delete(reference: CValuesRef<*>?): Int = memScoped { Delete(reference?.getPointer(this)) }
    fun GetEnumerator(referenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcSignatureReferenceSet_5(ptr, referenceEnumerator))
    fun GetEnumerator(referenceEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(referenceEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b02d31u, 0xab12u, 0x42ddu, 0x9e2f2b16761c3c1euL)
    }
}

interface IOpcSignatureReferenceSetImpl {
    fun Create(referenceUri: COpaquePointer?, referenceId: COpaquePointer?, type: COpaquePointer?, digestMethod: COpaquePointer?, transformMethod: Int, reference: COpaquePointer?): Int
    fun Delete(reference: COpaquePointer?): Int
    fun GetEnumerator(referenceEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b02d31u, 0xab12u, 0x42ddu, 0x9e2f2b16761c3c1euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf3b02d31u, 0xab12u, 0x42ddu, 0x9e2f2b16761c3c1euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceSetImpl).Create(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureReferenceSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureRelationshipReference_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReference_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReference_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcSignatureRelationshipReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureRelationshipReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSourceUri(sourceUri: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_3(ptr, sourceUri))
    fun GetSourceUri(sourceUri: CValuesRef<*>?): Int = memScoped { GetSourceUri(sourceUri?.getPointer(this)) }
    fun GetDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_4(ptr, digestMethod))
    fun GetDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { GetDigestMethod(digestMethod?.getPointer(this)) }
    fun GetDigestValue(digestValue: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_5(ptr, digestValue, count))
    fun GetDigestValue(digestValue: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetDigestValue(digestValue?.getPointer(this), count?.getPointer(this)) }
    fun GetTransformMethod(transformMethod: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_6(ptr, transformMethod))
    fun GetTransformMethod(transformMethod: CValuesRef<*>?): Int = memScoped { GetTransformMethod(transformMethod?.getPointer(this)) }
    fun GetRelationshipSigningOption(relationshipSigningOption: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_7(ptr, relationshipSigningOption))
    fun GetRelationshipSigningOption(relationshipSigningOption: CValuesRef<*>?): Int = memScoped { GetRelationshipSigningOption(relationshipSigningOption?.getPointer(this)) }
    fun GetRelationshipSelectorEnumerator(selectorEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReference_8(ptr, selectorEnumerator))
    fun GetRelationshipSelectorEnumerator(selectorEnumerator: CValuesRef<*>?): Int = memScoped { GetRelationshipSelectorEnumerator(selectorEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57babac6u, 0x9d4au, 0x4e50u, 0x8b86e5d4051eae7cuL)
    }
}

interface IOpcSignatureRelationshipReferenceImpl {
    fun GetSourceUri(sourceUri: COpaquePointer?): Int
    fun GetDigestMethod(digestMethod: COpaquePointer?): Int
    fun GetDigestValue(digestValue: COpaquePointer?, count: COpaquePointer?): Int
    fun GetTransformMethod(transformMethod: COpaquePointer?): Int
    fun GetRelationshipSigningOption(relationshipSigningOption: COpaquePointer?): Int
    fun GetRelationshipSelectorEnumerator(selectorEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57babac6u, 0x9d4au, 0x4e50u, 0x8b86e5d4051eae7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57babac6u, 0x9d4au, 0x4e50u, 0x8b86e5d4051eae7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetSourceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetDigestValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetTransformMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetRelationshipSigningOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceImpl).GetRelationshipSelectorEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureRelationshipReferenceEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReferenceEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReferenceEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReferenceEnumerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureRelationshipReferenceEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceEnumerator_3(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }
    fun MovePrevious(hasPrevious: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceEnumerator_4(ptr, hasPrevious))
    fun MovePrevious(hasPrevious: CValuesRef<*>?): Int = memScoped { MovePrevious(hasPrevious?.getPointer(this)) }
    fun GetCurrent(relationshipReference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceEnumerator_5(ptr, relationshipReference))
    fun GetCurrent(relationshipReference: CValuesRef<*>?): Int = memScoped { GetCurrent(relationshipReference?.getPointer(this)) }
    fun Clone(copy: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceEnumerator_6(ptr, copy))
    fun Clone(copy: CValuesRef<*>?): Int = memScoped { Clone(copy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x773ba3e4u, 0xf021u, 0x48e4u, 0xaa049816db5d3495uL)
    }
}

interface IOpcSignatureRelationshipReferenceEnumeratorImpl {
    fun MoveNext(hasNext: COpaquePointer?): Int
    fun MovePrevious(hasPrevious: COpaquePointer?): Int
    fun GetCurrent(relationshipReference: COpaquePointer?): Int
    fun Clone(copy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x773ba3e4u, 0xf021u, 0x48e4u, 0xaa049816db5d3495uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x773ba3e4u, 0xf021u, 0x48e4u, 0xaa049816db5d3495uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceEnumeratorImpl).MovePrevious(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceEnumeratorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOpcSignatureRelationshipReferenceSet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), a4, address(a5))

private fun abiIOpcSignatureRelationshipReferenceSet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReferenceSet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSignatureRelationshipReferenceSet_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSignatureRelationshipReferenceSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(sourceUri: CPointer<*>?, digestMethod: CPointer<*>?, relationshipSigningOption: Int, selectorSet: CPointer<*>?, transformMethod: Int, relationshipReference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceSet_3(ptr, sourceUri, digestMethod, relationshipSigningOption, selectorSet, transformMethod, relationshipReference))
    fun Create(sourceUri: CValuesRef<*>?, digestMethod: CValuesRef<*>?, relationshipSigningOption: Int, selectorSet: CValuesRef<*>?, transformMethod: Int, relationshipReference: CValuesRef<*>?): Int = memScoped { Create(sourceUri?.getPointer(this), digestMethod?.getPointer(this), relationshipSigningOption, selectorSet?.getPointer(this), transformMethod, relationshipReference?.getPointer(this)) }
    fun CreateRelationshipSelectorSet(selectorSet: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceSet_4(ptr, selectorSet))
    fun CreateRelationshipSelectorSet(selectorSet: CValuesRef<*>?): Int = memScoped { CreateRelationshipSelectorSet(selectorSet?.getPointer(this)) }
    fun Delete(relationshipReference: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceSet_5(ptr, relationshipReference))
    fun Delete(relationshipReference: CValuesRef<*>?): Int = memScoped { Delete(relationshipReference?.getPointer(this)) }
    fun GetEnumerator(relationshipReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIOpcSignatureRelationshipReferenceSet_6(ptr, relationshipReferenceEnumerator))
    fun GetEnumerator(relationshipReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(relationshipReferenceEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f863ca5u, 0x3631u, 0x404cu, 0x828d807e0715069buL)
    }
}

interface IOpcSignatureRelationshipReferenceSetImpl {
    fun Create(sourceUri: COpaquePointer?, digestMethod: COpaquePointer?, relationshipSigningOption: Int, selectorSet: COpaquePointer?, transformMethod: Int, relationshipReference: COpaquePointer?): Int
    fun CreateRelationshipSelectorSet(selectorSet: COpaquePointer?): Int
    fun Delete(relationshipReference: COpaquePointer?): Int
    fun GetEnumerator(relationshipReferenceEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f863ca5u, 0x3631u, 0x404cu, 0x828d807e0715069buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f863ca5u, 0x3631u, 0x404cu, 0x828d807e0715069buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceSetImpl).Create(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceSetImpl).CreateRelationshipSelectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceSetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSignatureRelationshipReferenceSetImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIOpcSigningOptions_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOpcSigningOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOpcSigningOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcSigningOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpcSigningOptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSignatureId(signatureId: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_3(ptr, signatureId))
    fun GetSignatureId(signatureId: CValuesRef<*>?): Int = memScoped { GetSignatureId(signatureId?.getPointer(this)) }
    fun SetSignatureId(signatureId: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_4(ptr, signatureId))
    fun SetSignatureId(signatureId: CValuesRef<*>?): Int = memScoped { SetSignatureId(signatureId?.getPointer(this)) }
    fun GetSignatureMethod(signatureMethod: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_5(ptr, signatureMethod))
    fun GetSignatureMethod(signatureMethod: CValuesRef<*>?): Int = memScoped { GetSignatureMethod(signatureMethod?.getPointer(this)) }
    fun SetSignatureMethod(signatureMethod: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_6(ptr, signatureMethod))
    fun SetSignatureMethod(signatureMethod: CValuesRef<*>?): Int = memScoped { SetSignatureMethod(signatureMethod?.getPointer(this)) }
    fun GetDefaultDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_7(ptr, digestMethod))
    fun GetDefaultDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { GetDefaultDigestMethod(digestMethod?.getPointer(this)) }
    fun SetDefaultDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_8(ptr, digestMethod))
    fun SetDefaultDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { SetDefaultDigestMethod(digestMethod?.getPointer(this)) }
    fun GetCertificateEmbeddingOption(embeddingOption: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_9(ptr, embeddingOption))
    fun GetCertificateEmbeddingOption(embeddingOption: CValuesRef<*>?): Int = memScoped { GetCertificateEmbeddingOption(embeddingOption?.getPointer(this)) }
    fun SetCertificateEmbeddingOption(embeddingOption: Int): Int = checkHresult(abiIOpcSigningOptions_10(ptr, embeddingOption))
    fun GetTimeFormat(timeFormat: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_11(ptr, timeFormat))
    fun GetTimeFormat(timeFormat: CValuesRef<*>?): Int = memScoped { GetTimeFormat(timeFormat?.getPointer(this)) }
    fun SetTimeFormat(timeFormat: Int): Int = checkHresult(abiIOpcSigningOptions_12(ptr, timeFormat))
    fun GetSignaturePartReferenceSet(partReferenceSet: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_13(ptr, partReferenceSet))
    fun GetSignaturePartReferenceSet(partReferenceSet: CValuesRef<*>?): Int = memScoped { GetSignaturePartReferenceSet(partReferenceSet?.getPointer(this)) }
    fun GetSignatureRelationshipReferenceSet(relationshipReferenceSet: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_14(ptr, relationshipReferenceSet))
    fun GetSignatureRelationshipReferenceSet(relationshipReferenceSet: CValuesRef<*>?): Int = memScoped { GetSignatureRelationshipReferenceSet(relationshipReferenceSet?.getPointer(this)) }
    fun GetCustomObjectSet(customObjectSet: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_15(ptr, customObjectSet))
    fun GetCustomObjectSet(customObjectSet: CValuesRef<*>?): Int = memScoped { GetCustomObjectSet(customObjectSet?.getPointer(this)) }
    fun GetCustomReferenceSet(customReferenceSet: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_16(ptr, customReferenceSet))
    fun GetCustomReferenceSet(customReferenceSet: CValuesRef<*>?): Int = memScoped { GetCustomReferenceSet(customReferenceSet?.getPointer(this)) }
    fun GetCertificateSet(certificateSet: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_17(ptr, certificateSet))
    fun GetCertificateSet(certificateSet: CValuesRef<*>?): Int = memScoped { GetCertificateSet(certificateSet?.getPointer(this)) }
    fun GetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_18(ptr, signaturePartName))
    fun GetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { GetSignaturePartName(signaturePartName?.getPointer(this)) }
    fun SetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIOpcSigningOptions_19(ptr, signaturePartName))
    fun SetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { SetSignaturePartName(signaturePartName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50d2d6a5u, 0x7aebu, 0x46c0u, 0xb24143ab0e9b407euL)
    }
}

interface IOpcSigningOptionsImpl {
    fun GetSignatureId(signatureId: COpaquePointer?): Int
    fun SetSignatureId(signatureId: COpaquePointer?): Int
    fun GetSignatureMethod(signatureMethod: COpaquePointer?): Int
    fun SetSignatureMethod(signatureMethod: COpaquePointer?): Int
    fun GetDefaultDigestMethod(digestMethod: COpaquePointer?): Int
    fun SetDefaultDigestMethod(digestMethod: COpaquePointer?): Int
    fun GetCertificateEmbeddingOption(embeddingOption: COpaquePointer?): Int
    fun SetCertificateEmbeddingOption(embeddingOption: Int): Int
    fun GetTimeFormat(timeFormat: COpaquePointer?): Int
    fun SetTimeFormat(timeFormat: Int): Int
    fun GetSignaturePartReferenceSet(partReferenceSet: COpaquePointer?): Int
    fun GetSignatureRelationshipReferenceSet(relationshipReferenceSet: COpaquePointer?): Int
    fun GetCustomObjectSet(customObjectSet: COpaquePointer?): Int
    fun GetCustomReferenceSet(customReferenceSet: COpaquePointer?): Int
    fun GetCertificateSet(certificateSet: COpaquePointer?): Int
    fun GetSignaturePartName(signaturePartName: COpaquePointer?): Int
    fun SetSignaturePartName(signaturePartName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50d2d6a5u, 0x7aebu, 0x46c0u, 0xb24143ab0e9b407euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50d2d6a5u, 0x7aebu, 0x46c0u, 0xb24143ab0e9b407euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).SetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetSignatureMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).SetSignatureMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetDefaultDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).SetDefaultDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetCertificateEmbeddingOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOpcSigningOptionsImpl).SetCertificateEmbeddingOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOpcSigningOptionsImpl).SetTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetSignaturePartReferenceSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetSignatureRelationshipReferenceSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetCustomObjectSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetCustomReferenceSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetCertificateSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).GetSignaturePartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcSigningOptionsImpl).SetSignaturePartName(a0) } },
            ))
        }
    }
}

private fun abiIOpcUri_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpcUri_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpcUri_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpcUri(ptr: COpaquePointer) : windows.win32.system.com.IUri(ptr) {
    fun GetRelationshipsPartUri(relationshipPartUri: CPointer<*>?): Int = checkHresult(abiIOpcUri_28(ptr, relationshipPartUri))
    fun GetRelationshipsPartUri(relationshipPartUri: CValuesRef<*>?): Int = memScoped { GetRelationshipsPartUri(relationshipPartUri?.getPointer(this)) }
    fun GetRelativeUri(targetPartUri: CPointer<*>?, relativeUri: CPointer<*>?): Int = checkHresult(abiIOpcUri_29(ptr, targetPartUri, relativeUri))
    fun GetRelativeUri(targetPartUri: CValuesRef<*>?, relativeUri: CValuesRef<*>?): Int = memScoped { GetRelativeUri(targetPartUri?.getPointer(this), relativeUri?.getPointer(this)) }
    fun CombinePartUri(relativeUri: CPointer<*>?, combinedUri: CPointer<*>?): Int = checkHresult(abiIOpcUri_30(ptr, relativeUri, combinedUri))
    fun CombinePartUri(relativeUri: CValuesRef<*>?, combinedUri: CValuesRef<*>?): Int = memScoped { CombinePartUri(relativeUri?.getPointer(this), combinedUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc9c1b9bu, 0xd62cu, 0x49ebu, 0xaef03b4e0b28ebeduL)
    }
}

interface IOpcUriImpl : windows.win32.system.com.IUriImpl {
    fun GetRelationshipsPartUri(relationshipPartUri: COpaquePointer?): Int
    fun GetRelativeUri(targetPartUri: COpaquePointer?, relativeUri: COpaquePointer?): Int
    fun CombinePartUri(relativeUri: COpaquePointer?, combinedUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc9c1b9bu, 0xd62cu, 0x49ebu, 0xaef03b4e0b28ebeduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc9c1b9bu, 0xd62cu, 0x49ebu, 0xaef03b4e0b28ebeduL), guidOf(0xa39ee748u, 0x6a27u, 0x4817u, 0xa6f213914bef5890uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcUriImpl).GetPropertyBSTR(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcUriImpl).GetPropertyLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOpcUriImpl).GetPropertyDWORD(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).HasProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetAbsoluteUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetAuthority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetDisplayUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetPathAndQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetRawUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetSchemeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetUserInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetHostType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetScheme(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetRelationshipsPartUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).GetRelativeUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpcUriImpl).CombinePartUri(a0, a1) } },
            ))
        }
    }
}

typealias OPC_CANONICALIZATION_METHOD = Int

const val OPC_CANONICALIZATION_NONE: Int = 0

const val OPC_CANONICALIZATION_C14N: Int = 1

const val OPC_CANONICALIZATION_C14N_WITH_COMMENTS: Int = 2

typealias OPC_CERTIFICATE_EMBEDDING_OPTION = Int

const val OPC_CERTIFICATE_IN_CERTIFICATE_PART: Int = 0

const val OPC_CERTIFICATE_IN_SIGNATURE_PART: Int = 1

const val OPC_CERTIFICATE_NOT_EMBEDDED: Int = 2

typealias OPC_COMPRESSION_OPTIONS = Int

const val OPC_COMPRESSION_NONE: Int = -1

const val OPC_COMPRESSION_NORMAL: Int = 0

const val OPC_COMPRESSION_MAXIMUM: Int = 1

const val OPC_COMPRESSION_FAST: Int = 2

const val OPC_COMPRESSION_SUPERFAST: Int = 3

typealias OPC_READ_FLAGS = Int

const val OPC_READ_DEFAULT: Int = 0

const val OPC_VALIDATE_ON_LOAD: Int = 1

const val OPC_CACHE_ON_ACCESS: Int = 2

typealias OPC_RELATIONSHIPS_SIGNING_OPTION = Int

const val OPC_RELATIONSHIP_SIGN_USING_SELECTORS: Int = 0

const val OPC_RELATIONSHIP_SIGN_PART: Int = 1

typealias OPC_RELATIONSHIP_SELECTOR = Int

const val OPC_RELATIONSHIP_SELECT_BY_ID: Int = 0

const val OPC_RELATIONSHIP_SELECT_BY_TYPE: Int = 1

typealias OPC_SIGNATURE_TIME_FORMAT = Int

const val OPC_SIGNATURE_TIME_FORMAT_MILLISECONDS: Int = 0

const val OPC_SIGNATURE_TIME_FORMAT_SECONDS: Int = 1

const val OPC_SIGNATURE_TIME_FORMAT_MINUTES: Int = 2

const val OPC_SIGNATURE_TIME_FORMAT_DAYS: Int = 3

const val OPC_SIGNATURE_TIME_FORMAT_MONTHS: Int = 4

const val OPC_SIGNATURE_TIME_FORMAT_YEARS: Int = 5

typealias OPC_SIGNATURE_VALIDATION_RESULT = Int

const val OPC_SIGNATURE_VALID: Int = 0

const val OPC_SIGNATURE_INVALID: Int = -1

typealias OPC_STREAM_IO_MODE = Int

const val OPC_STREAM_IO_READ: Int = 1

const val OPC_STREAM_IO_WRITE: Int = 2

typealias OPC_URI_TARGET_MODE = Int

const val OPC_URI_TARGET_MODE_INTERNAL: Int = 0

const val OPC_URI_TARGET_MODE_EXTERNAL: Int = 1

typealias OPC_WRITE_FLAGS = Int

const val OPC_WRITE_DEFAULT: Int = 0

const val OPC_WRITE_FORCE_ZIP32: Int = 1

val OpcFactory: CValue<GUID> get() = guidOf(0x6b2d6ba0u, 0x9f3eu, 0x4f27u, 0x920b313cc426a39euL)

