@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.cryptography

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(471)

typealias ALG_ID = UInt

const val CALG_MD2: UInt = 0x8001u

const val CALG_MD4: UInt = 0x8002u

const val CALG_MD5: UInt = 0x8003u

const val CALG_SHA: UInt = 0x8004u

const val CALG_SHA1: UInt = 0x8004u

const val CALG_MAC: UInt = 0x8005u

const val CALG_RSA_SIGN: UInt = 0x2400u

const val CALG_DSS_SIGN: UInt = 0x2200u

const val CALG_NO_SIGN: UInt = 0x2000u

const val CALG_RSA_KEYX: UInt = 0xa400u

const val CALG_DES: UInt = 0x6601u

const val CALG_3DES_112: UInt = 0x6609u

const val CALG_3DES: UInt = 0x6603u

const val CALG_DESX: UInt = 0x6604u

const val CALG_RC2: UInt = 0x6602u

const val CALG_RC4: UInt = 0x6801u

const val CALG_SEAL: UInt = 0x6802u

const val CALG_DH_SF: UInt = 0xaa01u

const val CALG_DH_EPHEM: UInt = 0xaa02u

const val CALG_AGREEDKEY_ANY: UInt = 0xaa03u

const val CALG_KEA_KEYX: UInt = 0xaa04u

const val CALG_HUGHES_MD5: UInt = 0xa003u

const val CALG_SKIPJACK: UInt = 0x660au

const val CALG_TEK: UInt = 0x660bu

const val CALG_CYLINK_MEK: UInt = 0x660cu

const val CALG_SSL3_SHAMD5: UInt = 0x8008u

const val CALG_SSL3_MASTER: UInt = 0x4c01u

const val CALG_SCHANNEL_MASTER_HASH: UInt = 0x4c02u

const val CALG_SCHANNEL_MAC_KEY: UInt = 0x4c03u

const val CALG_SCHANNEL_ENC_KEY: UInt = 0x4c07u

const val CALG_PCT1_MASTER: UInt = 0x4c04u

const val CALG_SSL2_MASTER: UInt = 0x4c05u

const val CALG_TLS1_MASTER: UInt = 0x4c06u

const val CALG_RC5: UInt = 0x660du

const val CALG_HMAC: UInt = 0x8009u

const val CALG_TLS1PRF: UInt = 0x800au

const val CALG_HASH_REPLACE_OWF: UInt = 0x800bu

const val CALG_AES_128: UInt = 0x660eu

const val CALG_AES_192: UInt = 0x660fu

const val CALG_AES_256: UInt = 0x6610u

const val CALG_AES: UInt = 0x6611u

const val CALG_SHA_256: UInt = 0x800cu

const val CALG_SHA_384: UInt = 0x800du

const val CALG_SHA_512: UInt = 0x800eu

const val CALG_ECDH: UInt = 0xaa05u

const val CALG_ECDH_EPHEM: UInt = 0xae06u

const val CALG_ECMQV: UInt = 0xa001u

const val CALG_ECDSA: UInt = 0x2203u

const val CALG_NULLCIPHER: UInt = 0x6000u

const val CALG_THIRDPARTY_KEY_EXCHANGE: UInt = 0xb000u

const val CALG_THIRDPARTY_SIGNATURE: UInt = 0x3000u

const val CALG_THIRDPARTY_CIPHER: UInt = 0x7000u

const val CALG_THIRDPARTY_HASH: UInt = 0x9000u

class AUTHENTICODE_EXTRA_CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRegPolicySettings: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pSignerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class AUTHENTICODE_EXTRA_CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fCommercial: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class AUTHENTICODE_TS_EXTRA_CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRegPolicySettings: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fCommercial: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

const val CERT_SYSTEM_STORE_CURRENT_USER: UInt = 0x10000u

const val CERT_SYSTEM_STORE_LOCAL_MACHINE: UInt = 0x20000u

const val CERT_COMPARE_SHIFT: Int = 16

const val BCRYPT_OBJECT_ALIGNMENT: UInt = 0x10u

const val BCRYPT_KDF_HASH: String = "HASH"

const val BCRYPT_KDF_HMAC: String = "HMAC"

const val BCRYPT_KDF_TLS_PRF: String = "TLS_PRF"

const val BCRYPT_KDF_SP80056A_CONCAT: String = "SP800_56A_CONCAT"

const val BCRYPT_KDF_RAW_SECRET: String = "TRUNCATE"

const val BCRYPT_KDF_HKDF: String = "HKDF"

const val KDF_HASH_ALGORITHM: UInt = 0x0u

const val KDF_SECRET_PREPEND: UInt = 0x1u

const val KDF_SECRET_APPEND: UInt = 0x2u

const val KDF_HMAC_KEY: UInt = 0x3u

const val KDF_TLS_PRF_LABEL: UInt = 0x4u

const val KDF_TLS_PRF_SEED: UInt = 0x5u

const val KDF_SECRET_HANDLE: UInt = 0x6u

const val KDF_TLS_PRF_PROTOCOL: UInt = 0x7u

const val KDF_ALGORITHMID: UInt = 0x8u

const val KDF_PARTYUINFO: UInt = 0x9u

const val KDF_PARTYVINFO: UInt = 0xau

const val KDF_SUPPPUBINFO: UInt = 0xbu

const val KDF_SUPPPRIVINFO: UInt = 0xcu

const val KDF_LABEL: UInt = 0xdu

const val KDF_CONTEXT: UInt = 0xeu

const val KDF_SALT: UInt = 0xfu

const val KDF_ITERATION_COUNT: UInt = 0x10u

const val KDF_GENERIC_PARAMETER: UInt = 0x11u

const val KDF_KEYBITLENGTH: UInt = 0x12u

const val KDF_HKDF_SALT: UInt = 0x13u

const val KDF_HKDF_INFO: UInt = 0x14u

const val KDF_USE_SECRET_AS_HMAC_KEY_FLAG: UInt = 0x1u

const val BCRYPT_AUTHENTICATED_CIPHER_MODE_INFO_VERSION: UInt = 0x1u

const val BCRYPT_AUTH_MODE_CHAIN_CALLS_FLAG: UInt = 0x1u

const val BCRYPT_AUTH_MODE_IN_PROGRESS_FLAG: UInt = 0x2u

const val BCRYPT_OPAQUE_KEY_BLOB: String = "OpaqueKeyBlob"

const val BCRYPT_KEY_DATA_BLOB: String = "KeyDataBlob"

const val BCRYPT_AES_WRAP_KEY_BLOB: String = "Rfc3565KeyWrapBlob"

const val BCRYPT_PKCS11_RSA_AES_WRAP_KEY_BLOB: String = "PKCS11RsaAesWrapBlob"

const val BCRYPT_PKCS11_RSA_AES_WRAP_BLOB_MAGIC: UInt = 0x57504152u

const val BCRYPT_OBJECT_LENGTH: String = "ObjectLength"

const val BCRYPT_ALGORITHM_NAME: String = "AlgorithmName"

const val BCRYPT_PROVIDER_HANDLE: String = "ProviderHandle"

const val BCRYPT_CHAINING_MODE: String = "ChainingMode"

const val BCRYPT_BLOCK_LENGTH: String = "BlockLength"

const val BCRYPT_KEY_LENGTH: String = "KeyLength"

const val BCRYPT_KEY_OBJECT_LENGTH: String = "KeyObjectLength"

const val BCRYPT_KEY_STRENGTH: String = "KeyStrength"

const val BCRYPT_KEY_LENGTHS: String = "KeyLengths"

const val BCRYPT_BLOCK_SIZE_LIST: String = "BlockSizeList"

const val BCRYPT_EFFECTIVE_KEY_LENGTH: String = "EffectiveKeyLength"

const val BCRYPT_HASH_LENGTH: String = "HashDigestLength"

const val BCRYPT_HASH_OID_LIST: String = "HashOIDList"

const val BCRYPT_PADDING_SCHEMES: String = "PaddingSchemes"

const val BCRYPT_SIGNATURE_LENGTH: String = "SignatureLength"

const val BCRYPT_HASH_BLOCK_LENGTH: String = "HashBlockLength"

const val BCRYPT_AUTH_TAG_LENGTH: String = "AuthTagLength"

const val BCRYPT_FUNCTION_NAME_STRING: String = "FunctionNameString"

const val BCRYPT_CUSTOMIZATION_STRING: String = "CustomizationString"

const val BCRYPT_PRIMITIVE_TYPE: String = "PrimitiveType"

const val BCRYPT_IS_KEYED_HASH: String = "IsKeyedHash"

const val BCRYPT_IS_REUSABLE_HASH: String = "IsReusableHash"

const val BCRYPT_MESSAGE_BLOCK_LENGTH: String = "MessageBlockLength"

const val BCRYPT_PUBLIC_KEY_LENGTH: String = "PublicKeyLength"

const val BCRYPT_PCP_PLATFORM_TYPE_PROPERTY: String = "PCP_PLATFORM_TYPE"

const val BCRYPT_PCP_PROVIDER_VERSION_PROPERTY: String = "PCP_PROVIDER_VERSION"

const val BCRYPT_MULTI_OBJECT_LENGTH: String = "MultiObjectLength"

const val BCRYPT_IS_IFX_TPM_WEAK_KEY: String = "IsIfxTpmWeakKey"

const val BCRYPT_HKDF_HASH_ALGORITHM: String = "HkdfHashAlgorithm"

const val BCRYPT_HKDF_SALT_AND_FINALIZE: String = "HkdfSaltAndFinalize"

const val BCRYPT_HKDF_PRK_AND_FINALIZE: String = "HkdfPrkAndFinalize"

const val BCRYPT_KEM_SHARED_SECRET_LENGTH: String = "KEMSharedSecretLength"

const val BCRYPT_KEM_CIPHERTEXT_LENGTH: String = "KEMCiphertextLength"

const val BCRYPT_PARAMETER_SET_NAME: String = "ParameterSetName"

const val BCRYPT_PARAMETER_SET_NAME_LIST: String = "ParameterSetNameList"

const val BCRYPT_INITIALIZATION_VECTOR: String = "IV"

const val BCRYPT_CHAIN_MODE_NA: String = "ChainingModeN/A"

const val BCRYPT_CHAIN_MODE_CBC: String = "ChainingModeCBC"

const val BCRYPT_CHAIN_MODE_ECB: String = "ChainingModeECB"

const val BCRYPT_CHAIN_MODE_CFB: String = "ChainingModeCFB"

const val BCRYPT_CHAIN_MODE_CCM: String = "ChainingModeCCM"

const val BCRYPT_CHAIN_MODE_GCM: String = "ChainingModeGCM"

const val BCRYPT_SUPPORTED_PAD_ROUTER: UInt = 0x1u

const val BCRYPT_SUPPORTED_PAD_PKCS1_ENC: UInt = 0x2u

const val BCRYPT_SUPPORTED_PAD_PKCS1_SIG: UInt = 0x4u

const val BCRYPT_SUPPORTED_PAD_OAEP: UInt = 0x8u

const val BCRYPT_SUPPORTED_PAD_PSS: UInt = 0x10u

const val BCRYPT_GENERATE_IV: UInt = 0x20u

const val BCRYPT_PAD_PKCS1_OPTIONAL_HASH_OID: UInt = 0x10u

const val BCRYPT_PAD_PQDSA: UInt = 0x20u

const val BCRYPT_MLDSA_EXTERNAL_MU: UInt = 0x40u

const val BCRYPTBUFFER_VERSION: UInt = 0x0u

const val BCRYPT_PUBLIC_KEY_BLOB: String = "PUBLICBLOB"

const val BCRYPT_PRIVATE_KEY_BLOB: String = "PRIVATEBLOB"

const val BCRYPT_RSAPUBLIC_BLOB: String = "RSAPUBLICBLOB"

const val BCRYPT_RSAPRIVATE_BLOB: String = "RSAPRIVATEBLOB"

const val LEGACY_RSAPUBLIC_BLOB: String = "CAPIPUBLICBLOB"

const val LEGACY_RSAPRIVATE_BLOB: String = "CAPIPRIVATEBLOB"

const val BCRYPT_RSAFULLPRIVATE_BLOB: String = "RSAFULLPRIVATEBLOB"

const val BCRYPT_GLOBAL_PARAMETERS: String = "SecretAgreementParam"

const val BCRYPT_PRIVATE_KEY: String = "PrivKeyVal"

const val BCRYPT_ECCPUBLIC_BLOB: String = "ECCPUBLICBLOB"

const val BCRYPT_ECCPRIVATE_BLOB: String = "ECCPRIVATEBLOB"

const val BCRYPT_ECCFULLPUBLIC_BLOB: String = "ECCFULLPUBLICBLOB"

const val BCRYPT_ECCFULLPRIVATE_BLOB: String = "ECCFULLPRIVATEBLOB"

const val SSL_ECCPUBLIC_BLOB: String = "SSLECCPUBLICBLOB"

const val TLS_13_PRE_SHARED_KEY: String = "TLS13PRESHAREDKEY"

const val TLS_KEM_CIPHERTEXT: String = "TLS_KEM_CIPHER_TEXT"

const val TLS_HYBRID_KEYEXCHANGE: String = "TLS_HYBRID_KEYEXCHANGE"

const val TLS_KEM_CIPHERTEXT_MAGIC: UInt = 0x434b4c4du

const val TLS_HYBRID_KEYEXCHANGE_MAGIC: UInt = 0x48534c54u

const val BCRYPT_ECDH_PUBLIC_P256_MAGIC: UInt = 0x314b4345u

const val BCRYPT_ECDH_PRIVATE_P256_MAGIC: UInt = 0x324b4345u

const val BCRYPT_ECDH_PUBLIC_P384_MAGIC: UInt = 0x334b4345u

const val BCRYPT_ECDH_PRIVATE_P384_MAGIC: UInt = 0x344b4345u

const val BCRYPT_ECDH_PUBLIC_P521_MAGIC: UInt = 0x354b4345u

const val BCRYPT_ECDH_PRIVATE_P521_MAGIC: UInt = 0x364b4345u

const val BCRYPT_ECDH_PUBLIC_GENERIC_MAGIC: UInt = 0x504b4345u

const val BCRYPT_ECDH_PRIVATE_GENERIC_MAGIC: UInt = 0x564b4345u

const val BCRYPT_ECDSA_PUBLIC_P256_MAGIC: UInt = 0x31534345u

const val BCRYPT_ECDSA_PRIVATE_P256_MAGIC: UInt = 0x32534345u

const val BCRYPT_ECDSA_PUBLIC_P384_MAGIC: UInt = 0x33534345u

const val BCRYPT_ECDSA_PRIVATE_P384_MAGIC: UInt = 0x34534345u

const val BCRYPT_ECDSA_PUBLIC_P521_MAGIC: UInt = 0x35534345u

const val BCRYPT_ECDSA_PRIVATE_P521_MAGIC: UInt = 0x36534345u

const val BCRYPT_ECDSA_PUBLIC_GENERIC_MAGIC: UInt = 0x50444345u

const val BCRYPT_ECDSA_PRIVATE_GENERIC_MAGIC: UInt = 0x56444345u

const val MAX_HYBRID_KEY_EXCHANGE_BLOBS: UInt = 0x4u

const val BCRYPT_ECC_FULLKEY_BLOB_V1: UInt = 0x1u

const val BCRYPT_DH_PUBLIC_BLOB: String = "DHPUBLICBLOB"

const val BCRYPT_DH_PRIVATE_BLOB: String = "DHPRIVATEBLOB"

const val LEGACY_DH_PUBLIC_BLOB: String = "CAPIDHPUBLICBLOB"

const val LEGACY_DH_PRIVATE_BLOB: String = "CAPIDHPRIVATEBLOB"

const val BCRYPT_DH_PARAMETERS: String = "DHParameters"

const val BCRYPT_DH_PARAMETERS_MAGIC: UInt = 0x4d504844u

const val BCRYPT_DSA_PUBLIC_BLOB: String = "DSAPUBLICBLOB"

const val BCRYPT_DSA_PRIVATE_BLOB: String = "DSAPRIVATEBLOB"

const val LEGACY_DSA_PUBLIC_BLOB: String = "CAPIDSAPUBLICBLOB"

const val LEGACY_DSA_PRIVATE_BLOB: String = "CAPIDSAPRIVATEBLOB"

const val LEGACY_DSA_V2_PUBLIC_BLOB: String = "V2CAPIDSAPUBLICBLOB"

const val LEGACY_DSA_V2_PRIVATE_BLOB: String = "V2CAPIDSAPRIVATEBLOB"

const val BCRYPT_DSA_PUBLIC_MAGIC_V2: UInt = 0x32425044u

const val BCRYPT_DSA_PRIVATE_MAGIC_V2: UInt = 0x32565044u

const val BCRYPT_KEY_DATA_BLOB_MAGIC: UInt = 0x4d42444bu

const val BCRYPT_KEY_DATA_BLOB_VERSION1: UInt = 0x1u

const val BCRYPT_MLDSA_PUBLIC_MAGIC: UInt = 0x4b505344u

const val BCRYPT_MLDSA_PRIVATE_MAGIC: UInt = 0x4b535344u

const val BCRYPT_MLDSA_PRIVATE_SEED_MAGIC: UInt = 0x53535344u

const val BCRYPT_SLHDSA_PUBLIC_MAGIC: UInt = 0x4b504853u

const val BCRYPT_SLHDSA_PRIVATE_MAGIC: UInt = 0x4b534853u

const val BCRYPT_LMS_PUBLIC_MAGIC: UInt = 0x4b504d4cu

const val BCRYPT_XMSS_PUBLIC_MAGIC: UInt = 0x4b504d58u

const val BCRYPT_PQDSA_PUBLIC_BLOB: String = "PQDSAPUBLICBLOB"

const val BCRYPT_PQDSA_PRIVATE_BLOB: String = "PQDSAPRIVATEBLOB"

const val BCRYPT_PQDSA_PRIVATE_SEED_BLOB: String = "PQDSAPRIVATESEEDBLOB"

const val BCRYPT_MLKEM_PUBLIC_MAGIC: UInt = 0x504b4c4du

const val BCRYPT_MLKEM_PRIVATE_MAGIC: UInt = 0x524b4c4du

const val BCRYPT_MLKEM_PRIVATE_SEED_MAGIC: UInt = 0x534b4c4du

const val BCRYPT_MLKEM_PUBLIC_BLOB: String = "MLKEMPUBLICBLOB"

const val BCRYPT_MLKEM_PRIVATE_BLOB: String = "MLKEMPRIVATEBLOB"

const val BCRYPT_MLKEM_PRIVATE_SEED_BLOB: String = "MLKEMPRIVATESEEDBLOB"

const val BCRYPT_MLKEM_ENCAPSULATION_BLOB: String = "MLKEMPUBLICBLOB"

const val BCRYPT_MLKEM_DECAPSULATION_BLOB: String = "MLKEMPRIVATEBLOB"

const val BCRYPT_COMPOSITE_MLDSA_PUBLIC_MAGIC: UInt = 0x4b504d43u

const val BCRYPT_COMPOSITE_MLDSA_PRIVATE_MAGIC: UInt = 0x4b534d43u

const val BCRYPT_COMPOSITE_MLKEM_PUBLIC_MAGIC: UInt = 0x504b4d43u

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_LAMPS_MAGIC: UInt = 0x524b4d43u

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_MAGIC: UInt = 0x524b4d43u

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_IRTF_SEED_MAGIC: UInt = 0x534b4d43u

const val BCRYPT_COMPOSITE_MLKEM_PUBLIC_BLOB: String = "COMPMLKEMPUBLICBLOB"

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_LAMPS_BLOB: String = "COMPMLKEMPRIVATELAMPSBLOB"

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_BLOB: String = "COMPMLKEMPRIVATELAMPSBLOB"

const val BCRYPT_COMPOSITE_MLKEM_PRIVATE_IRTF_SEED_BLOB: String = "COMPMLKEMPRIVATEIRTFSEEDBLOB"

const val BCRYPT_COMPOSITE_MLKEM_ENCAPSULATION_BLOB: String = "COMPMLKEMPUBLICBLOB"

const val BCRYPT_COMPOSITE_MLKEM_DECAPSULATION_BLOB: String = "COMPMLKEMPRIVATELAMPSBLOB"

const val BCRYPT_DSA_PARAMETERS: String = "DSAParameters"

const val BCRYPT_DSA_PARAMETERS_MAGIC: UInt = 0x4d505344u

const val BCRYPT_DSA_PARAMETERS_MAGIC_V2: UInt = 0x324d5044u

const val BCRYPT_ECC_PARAMETERS: String = "ECCParameters"

const val BCRYPT_ECC_CURVE_NAME: String = "ECCCurveName"

const val BCRYPT_ECC_CURVE_NAME_LIST: String = "ECCCurveNameList"

const val BCRYPT_ECC_PARAMETERS_MAGIC: UInt = 0x50434345u

const val BCRYPT_ECC_CURVE_BRAINPOOLP160R1: String = "brainpoolP160r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP160T1: String = "brainpoolP160t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP192R1: String = "brainpoolP192r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP192T1: String = "brainpoolP192t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP224R1: String = "brainpoolP224r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP224T1: String = "brainpoolP224t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP256R1: String = "brainpoolP256r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP256T1: String = "brainpoolP256t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP320R1: String = "brainpoolP320r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP320T1: String = "brainpoolP320t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP384R1: String = "brainpoolP384r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP384T1: String = "brainpoolP384t1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP512R1: String = "brainpoolP512r1"

const val BCRYPT_ECC_CURVE_BRAINPOOLP512T1: String = "brainpoolP512t1"

const val BCRYPT_ECC_CURVE_25519: String = "curve25519"

const val BCRYPT_ECC_CURVE_EC192WAPI: String = "ec192wapi"

const val BCRYPT_ECC_CURVE_NISTP192: String = "nistP192"

const val BCRYPT_ECC_CURVE_NISTP224: String = "nistP224"

const val BCRYPT_ECC_CURVE_NISTP256: String = "nistP256"

const val BCRYPT_ECC_CURVE_NISTP384: String = "nistP384"

const val BCRYPT_ECC_CURVE_NISTP521: String = "nistP521"

const val BCRYPT_ECC_CURVE_NUMSP256T1: String = "numsP256t1"

const val BCRYPT_ECC_CURVE_NUMSP384T1: String = "numsP384t1"

const val BCRYPT_ECC_CURVE_NUMSP512T1: String = "numsP512t1"

const val BCRYPT_ECC_CURVE_SECP160K1: String = "secP160k1"

const val BCRYPT_ECC_CURVE_SECP160R1: String = "secP160r1"

const val BCRYPT_ECC_CURVE_SECP160R2: String = "secP160r2"

const val BCRYPT_ECC_CURVE_SECP192K1: String = "secP192k1"

const val BCRYPT_ECC_CURVE_SECP192R1: String = "secP192r1"

const val BCRYPT_ECC_CURVE_SECP224K1: String = "secP224k1"

const val BCRYPT_ECC_CURVE_SECP224R1: String = "secP224r1"

const val BCRYPT_ECC_CURVE_SECP256K1: String = "secP256k1"

const val BCRYPT_ECC_CURVE_SECP256R1: String = "secP256r1"

const val BCRYPT_ECC_CURVE_SECP384R1: String = "secP384r1"

const val BCRYPT_ECC_CURVE_SECP521R1: String = "secP521r1"

const val BCRYPT_ECC_CURVE_WTLS7: String = "wtls7"

const val BCRYPT_ECC_CURVE_WTLS9: String = "wtls9"

const val BCRYPT_ECC_CURVE_WTLS12: String = "wtls12"

const val BCRYPT_ECC_CURVE_X962P192V1: String = "x962P192v1"

const val BCRYPT_ECC_CURVE_X962P192V2: String = "x962P192v2"

const val BCRYPT_ECC_CURVE_X962P192V3: String = "x962P192v3"

const val BCRYPT_ECC_CURVE_X962P239V1: String = "x962P239v1"

const val BCRYPT_ECC_CURVE_X962P239V2: String = "x962P239v2"

const val BCRYPT_ECC_CURVE_X962P239V3: String = "x962P239v3"

const val BCRYPT_ECC_CURVE_X962P256V1: String = "x962P256v1"

const val BCRYPT_MLDSA_PARAMETER_SET_44: String = "44"

const val BCRYPT_MLDSA_PARAMETER_SET_65: String = "65"

const val BCRYPT_MLDSA_PARAMETER_SET_87: String = "87"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_128S: String = "SHA2-128s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_128S: String = "SHAKE-128s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_128F: String = "SHA2-128f"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_128F: String = "SHAKE-128f"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_192S: String = "SHA2-192s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_192S: String = "SHAKE-192s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_192F: String = "SHA2-192f"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_192F: String = "SHAKE-192f"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_256S: String = "SHA2-256s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_256S: String = "SHAKE-256s"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHA2_256F: String = "SHA2-256f"

const val BCRYPT_SLHDSA_PARAMETER_SET_SHAKE_256F: String = "SHAKE-256f"

const val BCRYPT_MLKEM_PARAMETER_SET_512: String = "512"

const val BCRYPT_MLKEM_PARAMETER_SET_768: String = "768"

const val BCRYPT_MLKEM_PARAMETER_SET_1024: String = "1024"

const val BCRYPT_COMPOSITE_MLDSA_PARAMETER_SET_44_ECDSA_P256_SHA256: String = "44-ECDSA-P256-SHA256"

const val BCRYPT_COMPOSITE_MLDSA_PARAMETER_SET_65_ECDSA_P256_SHA512: String = "65-ECDSA-P256-SHA512"

const val BCRYPT_COMPOSITE_MLDSA_PARAMETER_SET_65_ECDSA_P384_SHA512: String = "65-ECDSA-P384-SHA512"

const val BCRYPT_COMPOSITE_MLDSA_PARAMETER_SET_87_ECDSA_P384_SHA512: String = "87-ECDSA-P384-SHA512"

const val BCRYPT_COMPOSITE_MLKEM_PARAMETER_SET_768_P256: String = "768-P256"

const val BCRYPT_COMPOSITE_MLKEM_PARAMETER_SET_768_X25519: String = "768-X25519"

const val BCRYPT_COMPOSITE_MLKEM_PARAMETER_SET_1024_P384: String = "1024-P384"

const val MS_PRIMITIVE_PROVIDER: String = "Microsoft Primitive Provider"

const val MS_PLATFORM_CRYPTO_PROVIDER: String = "Microsoft Platform Crypto Provider"

const val BCRYPT_RSA_ALGORITHM: String = "RSA"

const val BCRYPT_RSA_SIGN_ALGORITHM: String = "RSA_SIGN"

const val BCRYPT_DH_ALGORITHM: String = "DH"

const val BCRYPT_DSA_ALGORITHM: String = "DSA"

const val BCRYPT_RC2_ALGORITHM: String = "RC2"

const val BCRYPT_RC4_ALGORITHM: String = "RC4"

const val BCRYPT_AES_ALGORITHM: String = "AES"

const val BCRYPT_DES_ALGORITHM: String = "DES"

const val BCRYPT_DESX_ALGORITHM: String = "DESX"

const val BCRYPT_3DES_ALGORITHM: String = "3DES"

const val BCRYPT_3DES_112_ALGORITHM: String = "3DES_112"

const val BCRYPT_MD2_ALGORITHM: String = "MD2"

const val BCRYPT_MD4_ALGORITHM: String = "MD4"

const val BCRYPT_MD5_ALGORITHM: String = "MD5"

const val BCRYPT_SHA1_ALGORITHM: String = "SHA1"

const val BCRYPT_SHA256_ALGORITHM: String = "SHA256"

const val BCRYPT_SHA384_ALGORITHM: String = "SHA384"

const val BCRYPT_SHA512_ALGORITHM: String = "SHA512"

const val BCRYPT_AES_GMAC_ALGORITHM: String = "AES-GMAC"

const val BCRYPT_AES_CMAC_ALGORITHM: String = "AES-CMAC"

const val BCRYPT_ECDSA_P256_ALGORITHM: String = "ECDSA_P256"

const val BCRYPT_ECDSA_P384_ALGORITHM: String = "ECDSA_P384"

const val BCRYPT_ECDSA_P521_ALGORITHM: String = "ECDSA_P521"

const val BCRYPT_ECDH_P256_ALGORITHM: String = "ECDH_P256"

const val BCRYPT_ECDH_P384_ALGORITHM: String = "ECDH_P384"

const val BCRYPT_ECDH_P521_ALGORITHM: String = "ECDH_P521"

const val BCRYPT_RNG_ALGORITHM: String = "RNG"

const val BCRYPT_RNG_FIPS186_DSA_ALGORITHM: String = "FIPS186DSARNG"

const val BCRYPT_RNG_DUAL_EC_ALGORITHM: String = "DUALECRNG"

const val BCRYPT_SP800108_CTR_HMAC_ALGORITHM: String = "SP800_108_CTR_HMAC"

const val BCRYPT_SP80056A_CONCAT_ALGORITHM: String = "SP800_56A_CONCAT"

const val BCRYPT_PBKDF2_ALGORITHM: String = "PBKDF2"

const val BCRYPT_CAPI_KDF_ALGORITHM: String = "CAPI_KDF"

const val BCRYPT_TLS1_1_KDF_ALGORITHM: String = "TLS1_1_KDF"

const val BCRYPT_TLS1_2_KDF_ALGORITHM: String = "TLS1_2_KDF"

const val BCRYPT_ECDSA_ALGORITHM: String = "ECDSA"

const val BCRYPT_ECDH_ALGORITHM: String = "ECDH"

const val BCRYPT_XTS_AES_ALGORITHM: String = "XTS-AES"

const val BCRYPT_HKDF_ALGORITHM: String = "HKDF"

const val BCRYPT_CHACHA20_POLY1305_ALGORITHM: String = "CHACHA20_POLY1305"

const val BCRYPT_SHA3_256_ALGORITHM: String = "SHA3-256"

const val BCRYPT_SHA3_384_ALGORITHM: String = "SHA3-384"

const val BCRYPT_SHA3_512_ALGORITHM: String = "SHA3-512"

const val BCRYPT_CSHAKE128_ALGORITHM: String = "CSHAKE128"

const val BCRYPT_CSHAKE256_ALGORITHM: String = "CSHAKE256"

const val BCRYPT_KMAC128_ALGORITHM: String = "KMAC128"

const val BCRYPT_KMAC256_ALGORITHM: String = "KMAC256"

const val BCRYPT_SHAKE128_ALGORITHM: String = "SHAKE128"

const val BCRYPT_SHAKE256_ALGORITHM: String = "SHAKE256"

const val BCRYPT_MLDSA_ALGORITHM: String = "ML-DSA"

const val BCRYPT_SLHDSA_ALGORITHM: String = "SLH-DSA"

const val BCRYPT_LMS_ALGORITHM: String = "LMS"

const val BCRYPT_XMSS_ALGORITHM: String = "XMSS"

const val BCRYPT_MLKEM_ALGORITHM: String = "ML-KEM"

const val BCRYPT_COMPOSITE_MLDSA_ALGORITHM: String = "Composite-ML-DSA"

const val BCRYPT_COMPOSITE_MLKEM_ALGORITHM: String = "Composite-ML-KEM"

const val BCRYPT_KEY_DERIVATION_INTERFACE: UInt = 0x7u

const val BCRYPT_KEY_ENCAPSULATION_INTERFACE: UInt = 0x8u

val BCRYPT_MD2_ALG_HANDLE: COpaquePointer? get() = (1L).toCPointer()

val BCRYPT_MD4_ALG_HANDLE: COpaquePointer? get() = (17L).toCPointer()

val BCRYPT_MD5_ALG_HANDLE: COpaquePointer? get() = (33L).toCPointer()

val BCRYPT_SHA1_ALG_HANDLE: COpaquePointer? get() = (49L).toCPointer()

val BCRYPT_SHA256_ALG_HANDLE: COpaquePointer? get() = (65L).toCPointer()

val BCRYPT_SHA384_ALG_HANDLE: COpaquePointer? get() = (81L).toCPointer()

val BCRYPT_SHA512_ALG_HANDLE: COpaquePointer? get() = (97L).toCPointer()

val BCRYPT_RC4_ALG_HANDLE: COpaquePointer? get() = (113L).toCPointer()

val BCRYPT_RNG_ALG_HANDLE: COpaquePointer? get() = (129L).toCPointer()

val BCRYPT_HMAC_MD5_ALG_HANDLE: COpaquePointer? get() = (145L).toCPointer()

val BCRYPT_HMAC_SHA1_ALG_HANDLE: COpaquePointer? get() = (161L).toCPointer()

val BCRYPT_HMAC_SHA256_ALG_HANDLE: COpaquePointer? get() = (177L).toCPointer()

val BCRYPT_HMAC_SHA384_ALG_HANDLE: COpaquePointer? get() = (193L).toCPointer()

val BCRYPT_HMAC_SHA512_ALG_HANDLE: COpaquePointer? get() = (209L).toCPointer()

val BCRYPT_RSA_ALG_HANDLE: COpaquePointer? get() = (225L).toCPointer()

val BCRYPT_ECDSA_ALG_HANDLE: COpaquePointer? get() = (241L).toCPointer()

val BCRYPT_AES_CMAC_ALG_HANDLE: COpaquePointer? get() = (257L).toCPointer()

val BCRYPT_AES_GMAC_ALG_HANDLE: COpaquePointer? get() = (273L).toCPointer()

val BCRYPT_HMAC_MD2_ALG_HANDLE: COpaquePointer? get() = (289L).toCPointer()

val BCRYPT_HMAC_MD4_ALG_HANDLE: COpaquePointer? get() = (305L).toCPointer()

val BCRYPT_3DES_CBC_ALG_HANDLE: COpaquePointer? get() = (321L).toCPointer()

val BCRYPT_3DES_ECB_ALG_HANDLE: COpaquePointer? get() = (337L).toCPointer()

val BCRYPT_3DES_CFB_ALG_HANDLE: COpaquePointer? get() = (353L).toCPointer()

val BCRYPT_3DES_112_CBC_ALG_HANDLE: COpaquePointer? get() = (369L).toCPointer()

val BCRYPT_3DES_112_ECB_ALG_HANDLE: COpaquePointer? get() = (385L).toCPointer()

val BCRYPT_3DES_112_CFB_ALG_HANDLE: COpaquePointer? get() = (401L).toCPointer()

val BCRYPT_AES_CBC_ALG_HANDLE: COpaquePointer? get() = (417L).toCPointer()

val BCRYPT_AES_ECB_ALG_HANDLE: COpaquePointer? get() = (433L).toCPointer()

val BCRYPT_AES_CFB_ALG_HANDLE: COpaquePointer? get() = (449L).toCPointer()

val BCRYPT_AES_CCM_ALG_HANDLE: COpaquePointer? get() = (465L).toCPointer()

val BCRYPT_AES_GCM_ALG_HANDLE: COpaquePointer? get() = (481L).toCPointer()

val BCRYPT_DES_CBC_ALG_HANDLE: COpaquePointer? get() = (497L).toCPointer()

val BCRYPT_DES_ECB_ALG_HANDLE: COpaquePointer? get() = (513L).toCPointer()

val BCRYPT_DES_CFB_ALG_HANDLE: COpaquePointer? get() = (529L).toCPointer()

val BCRYPT_DESX_CBC_ALG_HANDLE: COpaquePointer? get() = (545L).toCPointer()

val BCRYPT_DESX_ECB_ALG_HANDLE: COpaquePointer? get() = (561L).toCPointer()

val BCRYPT_DESX_CFB_ALG_HANDLE: COpaquePointer? get() = (577L).toCPointer()

val BCRYPT_RC2_CBC_ALG_HANDLE: COpaquePointer? get() = (593L).toCPointer()

val BCRYPT_RC2_ECB_ALG_HANDLE: COpaquePointer? get() = (609L).toCPointer()

val BCRYPT_RC2_CFB_ALG_HANDLE: COpaquePointer? get() = (625L).toCPointer()

val BCRYPT_DH_ALG_HANDLE: COpaquePointer? get() = (641L).toCPointer()

val BCRYPT_ECDH_ALG_HANDLE: COpaquePointer? get() = (657L).toCPointer()

val BCRYPT_ECDH_P256_ALG_HANDLE: COpaquePointer? get() = (673L).toCPointer()

val BCRYPT_ECDH_P384_ALG_HANDLE: COpaquePointer? get() = (689L).toCPointer()

val BCRYPT_ECDH_P521_ALG_HANDLE: COpaquePointer? get() = (705L).toCPointer()

val BCRYPT_DSA_ALG_HANDLE: COpaquePointer? get() = (721L).toCPointer()

val BCRYPT_ECDSA_P256_ALG_HANDLE: COpaquePointer? get() = (737L).toCPointer()

val BCRYPT_ECDSA_P384_ALG_HANDLE: COpaquePointer? get() = (753L).toCPointer()

val BCRYPT_ECDSA_P521_ALG_HANDLE: COpaquePointer? get() = (769L).toCPointer()

val BCRYPT_RSA_SIGN_ALG_HANDLE: COpaquePointer? get() = (785L).toCPointer()

val BCRYPT_CAPI_KDF_ALG_HANDLE: COpaquePointer? get() = (801L).toCPointer()

val BCRYPT_PBKDF2_ALG_HANDLE: COpaquePointer? get() = (817L).toCPointer()

val BCRYPT_SP800108_CTR_HMAC_ALG_HANDLE: COpaquePointer? get() = (833L).toCPointer()

val BCRYPT_SP80056A_CONCAT_ALG_HANDLE: COpaquePointer? get() = (849L).toCPointer()

val BCRYPT_TLS1_1_KDF_ALG_HANDLE: COpaquePointer? get() = (865L).toCPointer()

val BCRYPT_TLS1_2_KDF_ALG_HANDLE: COpaquePointer? get() = (881L).toCPointer()

val BCRYPT_XTS_AES_ALG_HANDLE: COpaquePointer? get() = (897L).toCPointer()

val BCRYPT_HKDF_ALG_HANDLE: COpaquePointer? get() = (913L).toCPointer()

val BCRYPT_CHACHA20_POLY1305_ALG_HANDLE: COpaquePointer? get() = (929L).toCPointer()

val BCRYPT_SHA3_256_ALG_HANDLE: COpaquePointer? get() = (945L).toCPointer()

val BCRYPT_SHA3_384_ALG_HANDLE: COpaquePointer? get() = (961L).toCPointer()

val BCRYPT_SHA3_512_ALG_HANDLE: COpaquePointer? get() = (977L).toCPointer()

val BCRYPT_HMAC_SHA3_256_ALG_HANDLE: COpaquePointer? get() = (993L).toCPointer()

val BCRYPT_HMAC_SHA3_384_ALG_HANDLE: COpaquePointer? get() = (1009L).toCPointer()

val BCRYPT_HMAC_SHA3_512_ALG_HANDLE: COpaquePointer? get() = (1025L).toCPointer()

val BCRYPT_CSHAKE128_ALG_HANDLE: COpaquePointer? get() = (1041L).toCPointer()

val BCRYPT_CSHAKE256_ALG_HANDLE: COpaquePointer? get() = (1057L).toCPointer()

val BCRYPT_KMAC128_ALG_HANDLE: COpaquePointer? get() = (1073L).toCPointer()

val BCRYPT_KMAC256_ALG_HANDLE: COpaquePointer? get() = (1089L).toCPointer()

val BCRYPT_SHAKE128_ALG_HANDLE: COpaquePointer? get() = (1105L).toCPointer()

val BCRYPT_SHAKE256_ALG_HANDLE: COpaquePointer? get() = (1121L).toCPointer()

val BCRYPT_MLDSA_ALG_HANDLE: COpaquePointer? get() = (1137L).toCPointer()

val BCRYPT_MLKEM_ALG_HANDLE: COpaquePointer? get() = (1153L).toCPointer()

val BCRYPT_COMPOSITE_MLDSA_ALG_HANDLE: COpaquePointer? get() = (1169L).toCPointer()

val BCRYPT_COMPOSITE_MLKEM_ALG_HANDLE: COpaquePointer? get() = (1185L).toCPointer()

const val BCRYPT_CAPI_AES_FLAG: UInt = 0x10u

const val BCRYPT_MULTI_FLAG: UInt = 0x40u

const val BCRYPT_HASH_DONT_RESET_FLAG: UInt = 0x1u

const val BCRYPT_TLS_CBC_HMAC_VERIFY_FLAG: UInt = 0x4u

const val BCRYPT_BUFFERS_LOCKED_FLAG: UInt = 0x40u

const val BCRYPT_EXTENDED_KEYSIZE: UInt = 0x80u

const val BCRYPT_ENABLE_INCOMPATIBLE_FIPS_CHECKS: UInt = 0x100u

const val BCRYPT_KEY_DERIVATION_OPERATION: UInt = 0x40u

const val BCRYPT_KEY_ENCAPSULATION_OPERATION: UInt = 0x80u

const val BCRYPT_PUBLIC_KEY_FLAG: UInt = 0x1u

const val BCRYPT_PRIVATE_KEY_FLAG: UInt = 0x2u

const val BCRYPT_NO_KEY_VALIDATION: UInt = 0x8u

const val BCRYPT_KEY_VALIDATION_RANGE: UInt = 0x10u

const val BCRYPT_KEY_VALIDATION_RANGE_AND_ORDER: UInt = 0x18u

const val BCRYPT_KEY_VALIDATION_REGENERATE: UInt = 0x20u

const val BCRYPT_HASH_INTERFACE_MAJORVERSION_2: UInt = 0x2u

const val CRYPT_OVERWRITE: UInt = 0x1u

const val CRYPT_PRIORITY_TOP: UInt = 0x0u

const val CRYPT_PRIORITY_BOTTOM: UInt = 0xffffffffu

const val CRYPT_DEFAULT_CONTEXT: String = "Default"

const val wszXMLNS_DIGSIG: String = "http://www.w3.org/2000/09/xmldsig#"

const val wszXMLNS_DIGSIG_SignatureProperties: String = "http://www.w3.org/2000/09/xmldsig#SignatureProperties"

const val wszXMLNS_DIGSIG_Id: String = "Id"

const val wszURI_XMLNS_DIGSIG_BASE64: String = "http://www.w3.org/2000/09/xmldsig#base64"

const val wszURI_XMLNS_DIGSIG_SHA1: String = "http://www.w3.org/2000/09/xmldsig#sha1"

const val wszURI_XMLNS_DIGSIG_SHA256: String = "http://www.w3.org/2001/04/xmlenc#sha256"

const val wszURI_XMLNS_DIGSIG_SHA384: String = "http://www.w3.org/2001/04/xmldsig-more#sha384"

const val wszURI_XMLNS_DIGSIG_SHA512: String = "http://www.w3.org/2001/04/xmlenc#sha512"

const val wszURI_XMLNS_DIGSIG_RSA_SHA1: String = "http://www.w3.org/2000/09/xmldsig#rsa-sha1"

const val wszURI_XMLNS_DIGSIG_DSA_SHA1: String = "http://www.w3.org/2000/09/xmldsig#dsa-sha1"

const val wszURI_XMLNS_DIGSIG_RSA_SHA256: String = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256"

const val wszURI_XMLNS_DIGSIG_RSA_SHA384: String = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384"

const val wszURI_XMLNS_DIGSIG_RSA_SHA512: String = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512"

const val wszURI_XMLNS_DIGSIG_ECDSA_SHA1: String = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1"

const val wszURI_XMLNS_DIGSIG_ECDSA_SHA256: String = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256"

const val wszURI_XMLNS_DIGSIG_ECDSA_SHA384: String = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384"

const val wszURI_XMLNS_DIGSIG_ECDSA_SHA512: String = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512"

const val wszURI_XMLNS_DIGSIG_HMAC_SHA1: String = "http://www.w3.org/2000/09/xmldsig#hmac-sha1"

const val wszURI_XMLNS_DIGSIG_HMAC_SHA256: String = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256"

const val wszURI_XMLNS_DIGSIG_HMAC_SHA384: String = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384"

const val wszURI_XMLNS_DIGSIG_HMAC_SHA512: String = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512"

const val wszURI_CANONICALIZATION_C14N: String = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315"

const val wszURI_CANONICALIZATION_C14NC: String = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments"

const val wszURI_CANONICALIZATION_EXSLUSIVE_C14N: String = "http://www.w3.org/2001/10/xml-exc-c14n#"

const val wszURI_CANONICALIZATION_EXSLUSIVE_C14NC: String = "http://www.w3.org/2001/10/xml-exc-c14n#WithComments"

const val wszURI_TRANSFORM_XPATH: String = "http://www.w3.org/TR/1999/REC-xpath-19991116"

const val wszURI_XMLNS_TRANSFORM_BASE64: String = "http://www.w3.org/2000/09/xmldsig#base64"

const val wszURI_XMLNS_TRANSFORM_ENVELOPED: String = "http://www.w3.org/2000/09/xmldsig#enveloped-signature"

const val CRYPT_XML_BLOB_MAX: UInt = 0x7ffffff8u

const val CRYPT_XML_ID_MAX: UInt = 0x100u

const val CRYPT_XML_SIGNATURES_MAX: UInt = 0x10u

const val CRYPT_XML_TRANSFORM_MAX: UInt = 0x10u

const val CRYPT_XML_SIGNATURE_VALUE_MAX: UInt = 0x800u

const val CRYPT_XML_DIGEST_VALUE_MAX: UInt = 0x80u

const val CRYPT_XML_OBJECTS_MAX: UInt = 0x100u

const val CRYPT_XML_REFERENCES_MAX: UInt = 0x7ff8u

const val CRYPT_XML_E_BASE: Int = -2146885376

const val CRYPT_XML_E_LARGE: Int = -2146885375

const val CRYPT_XML_E_TOO_MANY_TRANSFORMS: Int = -2146885374

const val CRYPT_XML_E_ENCODING: Int = -2146885373

const val CRYPT_XML_E_ALGORITHM: Int = -2146885372

const val CRYPT_XML_E_TRANSFORM: Int = -2146885371

const val CRYPT_XML_E_HANDLE: Int = -2146885370

const val CRYPT_XML_E_OPERATION: Int = -2146885369

const val CRYPT_XML_E_UNRESOLVED_REFERENCE: Int = -2146885368

const val CRYPT_XML_E_INVALID_DIGEST: Int = -2146885367

const val CRYPT_XML_E_INVALID_SIGNATURE: Int = -2146885366

const val CRYPT_XML_E_HASH_FAILED: Int = -2146885365

const val CRYPT_XML_E_SIGN_FAILED: Int = -2146885364

const val CRYPT_XML_E_VERIFY_FAILED: Int = -2146885363

const val CRYPT_XML_E_TOO_MANY_SIGNATURES: Int = -2146885362

const val CRYPT_XML_E_INVALID_KEYVALUE: Int = -2146885361

const val CRYPT_XML_E_UNEXPECTED_XML: Int = -2146885360

const val CRYPT_XML_E_SIGNER: Int = -2146885359

const val CRYPT_XML_E_NON_UNIQUE_ID: Int = -2146885358

const val CRYPT_XML_E_LAST: Int = -2146885358

const val CRYPT_XML_FLAG_ALWAYS_RETURN_ENCODED_OBJECT: UInt = 0x40000000u

const val CRYPT_XML_FLAG_ENFORCE_ID_NCNAME_FORMAT: UInt = 0x20000000u

const val CRYPT_XML_FLAG_ENFORCE_ID_NAME_FORMAT: UInt = 0x8000000u

const val CRYPT_XML_FLAG_ECDSA_DSIG11: UInt = 0x4000000u

const val CRYPT_XML_STATUS_NO_ERROR: UInt = 0x0u

const val CRYPT_XML_FLAG_ADD_OBJECT_CREATE_COPY: UInt = 0x1u

const val CRYPT_XML_FLAG_CREATE_REFERENCE_AS_OBJECT: UInt = 0x1u

const val CRYPT_XML_DIGEST_REFERENCE_DATA_TRANSFORMED: UInt = 0x1u

const val CRYPT_XML_ALGORITHM_INFO_FIND_BY_URI: UInt = 0x1u

const val CRYPT_XML_ALGORITHM_INFO_FIND_BY_NAME: UInt = 0x2u

const val CRYPT_XML_ALGORITHM_INFO_FIND_BY_CNG_ALGID: UInt = 0x3u

const val CRYPT_XML_ALGORITHM_INFO_FIND_BY_CNG_SIGN_ALGID: UInt = 0x4u

const val szFORCE_KEY_PROTECTION: String = "ForceKeyProtection"

const val dwFORCE_KEY_PROTECTION_DISABLED: UInt = 0x0u

const val dwFORCE_KEY_PROTECTION_USER_SELECT: UInt = 0x1u

const val dwFORCE_KEY_PROTECTION_HIGH: UInt = 0x2u

val CRYPTPROTECT_DEFAULT_PROVIDER: CValue<GUID> get() = guidOf(0xdf9d8cd0u, 0x1501u, 0x11d1u, 0x8c7a00c04fc297ebuL)

const val CRYPTPROTECT_PROMPT_ON_UNPROTECT: UInt = 0x1u

const val CRYPTPROTECT_PROMPT_ON_PROTECT: UInt = 0x2u

const val CRYPTPROTECT_PROMPT_RESERVED: UInt = 0x4u

const val CRYPTPROTECT_PROMPT_STRONG: UInt = 0x8u

const val CRYPTPROTECT_PROMPT_REQUIRE_STRONG: UInt = 0x10u

const val CRYPTPROTECT_UI_FORBIDDEN: UInt = 0x1u

const val CRYPTPROTECT_LOCAL_MACHINE: UInt = 0x4u

const val CRYPTPROTECT_CRED_SYNC: UInt = 0x8u

const val CRYPTPROTECT_AUDIT: UInt = 0x10u

const val CRYPTPROTECT_NO_RECOVERY: UInt = 0x20u

const val CRYPTPROTECT_VERIFY_PROTECTION: UInt = 0x40u

const val CRYPTPROTECT_CRED_REGENERATE: UInt = 0x80u

const val CRYPTPROTECT_FIRST_RESERVED_FLAGVAL: UInt = 0xfffffffu

const val CRYPTPROTECT_LAST_RESERVED_FLAGVAL: UInt = 0xffffffffu

const val CRYPTPROTECTMEMORY_BLOCK_SIZE: UInt = 0x10u

const val CRYPTPROTECTMEMORY_SAME_PROCESS: UInt = 0x0u

const val CRYPTPROTECTMEMORY_CROSS_PROCESS: UInt = 0x1u

const val CRYPTPROTECTMEMORY_SAME_LOGON: UInt = 0x2u

const val NCRYPT_MAX_KEY_NAME_LENGTH: UInt = 0x200u

const val NCRYPT_MAX_ALG_ID_LENGTH: UInt = 0x200u

const val MS_KEY_STORAGE_PROVIDER: String = "Microsoft Software Key Storage Provider"

const val MS_SMART_CARD_KEY_STORAGE_PROVIDER: String = "Microsoft Smart Card Key Storage Provider"

const val MS_PLATFORM_KEY_STORAGE_PROVIDER: String = "Microsoft Platform Crypto Provider"

const val MS_NGC_KEY_STORAGE_PROVIDER: String = "Microsoft Passport Key Storage Provider"

const val MS_PLUTON_CRYPTO_PROVIDER: String = "Microsoft Pluton Cryptographic Provider"

const val TPM_RSA_SRK_SEAL_KEY: String = "MICROSOFT_PCP_KSP_RSA_SEAL_KEY_3BD1C4BF-004E-4E2F-8A4D-0BF633DCB074"

const val NCRYPT_RSA_ALGORITHM: String = "RSA"

const val NCRYPT_RSA_SIGN_ALGORITHM: String = "RSA_SIGN"

const val NCRYPT_DH_ALGORITHM: String = "DH"

const val NCRYPT_DSA_ALGORITHM: String = "DSA"

const val NCRYPT_MD2_ALGORITHM: String = "MD2"

const val NCRYPT_MD4_ALGORITHM: String = "MD4"

const val NCRYPT_MD5_ALGORITHM: String = "MD5"

const val NCRYPT_SHA1_ALGORITHM: String = "SHA1"

const val NCRYPT_SHA256_ALGORITHM: String = "SHA256"

const val NCRYPT_SHA384_ALGORITHM: String = "SHA384"

const val NCRYPT_SHA512_ALGORITHM: String = "SHA512"

const val NCRYPT_ECDSA_P256_ALGORITHM: String = "ECDSA_P256"

const val NCRYPT_ECDSA_P384_ALGORITHM: String = "ECDSA_P384"

const val NCRYPT_ECDSA_P521_ALGORITHM: String = "ECDSA_P521"

const val NCRYPT_ECDH_P256_ALGORITHM: String = "ECDH_P256"

const val NCRYPT_ECDH_P384_ALGORITHM: String = "ECDH_P384"

const val NCRYPT_ECDH_P521_ALGORITHM: String = "ECDH_P521"

const val NCRYPT_AES_ALGORITHM: String = "AES"

const val NCRYPT_RC2_ALGORITHM: String = "RC2"

const val NCRYPT_3DES_ALGORITHM: String = "3DES"

const val NCRYPT_DES_ALGORITHM: String = "DES"

const val NCRYPT_DESX_ALGORITHM: String = "DESX"

const val NCRYPT_3DES_112_ALGORITHM: String = "3DES_112"

const val NCRYPT_SP800108_CTR_HMAC_ALGORITHM: String = "SP800_108_CTR_HMAC"

const val NCRYPT_SP80056A_CONCAT_ALGORITHM: String = "SP800_56A_CONCAT"

const val NCRYPT_PBKDF2_ALGORITHM: String = "PBKDF2"

const val NCRYPT_CAPI_KDF_ALGORITHM: String = "CAPI_KDF"

const val NCRYPT_ECDSA_ALGORITHM: String = "ECDSA"

const val NCRYPT_ECDH_ALGORITHM: String = "ECDH"

const val NCRYPT_KEY_STORAGE_ALGORITHM: String = "KEY_STORAGE"

const val NCRYPT_HMAC_SHA256_ALGORITHM: String = "HMAC-SHA256"

const val NCRYPT_MLKEM_ALGORITHM: String = "ML-KEM"

const val NCRYPT_MLDSA_ALGORITHM: String = "ML-DSA"

const val NCRYPT_SLHDSA_ALGORITHM: String = "SLH-DSA"

const val NCRYPT_LMS_ALGORITHM: String = "LMS"

const val NCRYPT_XMSS_ALGORITHM: String = "XMSS"

const val NCRYPT_COMPOSITE_MLDSA_ALGORITHM: String = "Composite-ML-DSA"

const val NCRYPT_COMPOSITE_MLKEM_ALGORITHM: String = "Composite-ML-KEM"

const val NCRYPT_KEY_DERIVATION_INTERFACE: UInt = 0x7u

const val NCRYPT_KEY_ENCAPSULATION_INTERFACE: UInt = 0x8u

const val NCRYPT_KEY_PROTECTION_INTERFACE: UInt = 0x10004u

const val NCRYPT_RSA_ALGORITHM_GROUP: String = "RSA"

const val NCRYPT_DH_ALGORITHM_GROUP: String = "DH"

const val NCRYPT_DSA_ALGORITHM_GROUP: String = "DSA"

const val NCRYPT_ECDSA_ALGORITHM_GROUP: String = "ECDSA"

const val NCRYPT_ECDH_ALGORITHM_GROUP: String = "ECDH"

const val NCRYPT_AES_ALGORITHM_GROUP: String = "AES"

const val NCRYPT_RC2_ALGORITHM_GROUP: String = "RC2"

const val NCRYPT_DES_ALGORITHM_GROUP: String = "DES"

const val NCRYPT_KEY_DERIVATION_GROUP: String = "KEY_DERIVATION"

const val NCRYPT_MLKEM_ALGORITHM_GROUP: String = "MLKEM"

const val NCRYPT_MLDSA_ALGORITHM_GROUP: String = "MLDSA"

const val NCRYPT_SLHDSA_ALGORITHM_GROUP: String = "SLHDSA"

const val NCRYPT_LMS_ALGORITHM_GROUP: String = "LMS"

const val NCRYPT_XMSS_ALGORITHM_GROUP: String = "XMSS"

const val NCRYPT_COMPOSITE_MLDSA_ALGORITHM_GROUP: String = "CompositeMLDSA"

const val NCRYPT_COMPOSITE_MLKEM_ALGORITHM_GROUP: String = "CompositeMLKEM"

const val NCRYPTBUFFER_VERSION: UInt = 0x0u

const val NCRYPTBUFFER_EMPTY: UInt = 0x0u

const val NCRYPTBUFFER_DATA: UInt = 0x1u

const val NCRYPTBUFFER_PROTECTION_DESCRIPTOR_STRING: UInt = 0x3u

const val NCRYPTBUFFER_PROTECTION_FLAGS: UInt = 0x4u

const val NCRYPTBUFFER_SSL_CLIENT_RANDOM: UInt = 0x14u

const val NCRYPTBUFFER_SSL_SERVER_RANDOM: UInt = 0x15u

const val NCRYPTBUFFER_SSL_HIGHEST_VERSION: UInt = 0x16u

const val NCRYPTBUFFER_SSL_CLEAR_KEY: UInt = 0x17u

const val NCRYPTBUFFER_SSL_KEY_ARG_DATA: UInt = 0x18u

const val NCRYPTBUFFER_SSL_SESSION_HASH: UInt = 0x19u

const val NCRYPTBUFFER_PKCS_OID: UInt = 0x28u

const val NCRYPTBUFFER_PKCS_ALG_OID: UInt = 0x29u

const val NCRYPTBUFFER_PKCS_ALG_PARAM: UInt = 0x2au

const val NCRYPTBUFFER_PKCS_ALG_ID: UInt = 0x2bu

const val NCRYPTBUFFER_PKCS_ATTRS: UInt = 0x2cu

const val NCRYPTBUFFER_PKCS_KEY_NAME: UInt = 0x2du

const val NCRYPTBUFFER_PKCS_SECRET: UInt = 0x2eu

const val NCRYPTBUFFER_CERT_BLOB: UInt = 0x2fu

const val NCRYPTBUFFER_CLAIM_IDBINDING_NONCE: UInt = 0x30u

const val NCRYPTBUFFER_CLAIM_KEYATTESTATION_NONCE: UInt = 0x31u

const val NCRYPTBUFFER_KEY_PROPERTY_FLAGS: UInt = 0x32u

const val NCRYPTBUFFER_ATTESTATIONSTATEMENT_BLOB: UInt = 0x33u

const val NCRYPTBUFFER_ATTESTATION_CLAIM_TYPE: UInt = 0x34u

const val NCRYPTBUFFER_ATTESTATION_CLAIM_CHALLENGE_REQUIRED: UInt = 0x35u

const val NCRYPTBUFFER_ECC_CURVE_NAME: UInt = 0x3cu

const val NCRYPTBUFFER_ECC_PARAMETERS: UInt = 0x3du

const val NCRYPTBUFFER_TPM_SEAL_PASSWORD: UInt = 0x46u

const val NCRYPTBUFFER_TPM_SEAL_POLICYINFO: UInt = 0x47u

const val NCRYPTBUFFER_TPM_SEAL_TICKET: UInt = 0x48u

const val NCRYPTBUFFER_TPM_SEAL_NO_DA_PROTECTION: UInt = 0x49u

const val NCRYPTBUFFER_TPM_PLATFORM_CLAIM_PCR_MASK: UInt = 0x50u

const val NCRYPTBUFFER_TPM_PLATFORM_CLAIM_NONCE: UInt = 0x51u

const val NCRYPTBUFFER_TPM_PLATFORM_CLAIM_STATIC_CREATE: UInt = 0x52u

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_SIGNATURE_HASH: UInt = 0x5au

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_SIGNATURE_PADDING_SCHEME: UInt = 0x5bu

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_SIGNATURE_PADDING_ALGO: UInt = 0x5cu

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_SIGNATURE_PADDING_SALT_SIZE: UInt = 0x5du

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_SIGNATURE_PADDING_SALT: UInt = 0x5du

const val NCRYPTBUFFER_ATTESTATION_STATEMENT_NONCE: UInt = 0x31u

const val NCRYPTBUFFER_VBS_ATTESTATION_STATEMENT_ROOT_DETAILS: UInt = 0x5eu

const val NCRYPTBUFFER_VBS_ATTESTATION_STATEMENT_IDENTITY_DETAILS: UInt = 0x5fu

const val NCRYPTBUFFER_PKCS_AES_KEY_BITS: UInt = 0x60u

const val NCRYPTBUFFER_PKCS_PADDING_ALGO: UInt = 0x61u

const val NCRYPTBUFFER_PKCS_PADDING_LABEL: UInt = 0x62u

const val NCRYPT_CIPHER_NO_PADDING_FLAG: UInt = 0x0u

const val NCRYPT_CIPHER_BLOCK_PADDING_FLAG: UInt = 0x1u

const val NCRYPT_CIPHER_OTHER_PADDING_FLAG: UInt = 0x2u

const val NCRYPT_PLATFORM_ATTEST_MAGIC: UInt = 0x44504150u

const val NCRYPT_KEY_ATTEST_MAGIC: UInt = 0x4450414bu

const val NCRYPT_CLAIM_AUTHORITY_ONLY: UInt = 0x1u

const val NCRYPT_CLAIM_SUBJECT_ONLY: UInt = 0x2u

const val NCRYPT_CLAIM_AUTHORITY_AND_SUBJECT: UInt = 0x3u

const val NCRYPT_CLAIM_VBS_KEY_ATTESTATION_STATEMENT: UInt = 0x4u

const val NCRYPT_CLAIM_VBS_ROOT: UInt = 0x5u

const val NCRYPT_CLAIM_VBS_IDENTITY: UInt = 0x6u

const val NCRYPT_CLAIM_WEB_AUTH_SUBJECT_ONLY: UInt = 0x102u

const val NCRYPT_CLAIM_UNKNOWN: UInt = 0x1000u

const val NCRYPT_CLAIM_PLATFORM: UInt = 0x10000u

const val NCRYPT_CLAIM_WEB_AUTH_SUBJECT_ONLY_V2: UInt = 0x103u

const val NCRYPT_ISOLATED_KEY_FLAG_CREATED_IN_ISOLATION: UInt = 0x1u

const val NCRYPT_ISOLATED_KEY_FLAG_IMPORT_ONLY: UInt = 0x2u

const val NCRYPT_ISOLATED_KEY_FLAG_PER_BOOT_KEY: UInt = 0x4u

const val NCRYPT_VBS_KEY_FLAG_CREATED_IN_ISOLATION: UInt = 0x1u

const val NCRYPT_VBS_KEY_FLAG_IMPORT_ONLY: UInt = 0x2u

const val NCRYPT_VBS_KEY_FLAG_PER_BOOT_KEY: UInt = 0x4u

const val NCRYPT_VBS_KEY_FLAG_IMPORT_EPHEMERAL_ONLY: UInt = 0x8u

const val NCRYPT_ISOLATED_KEY_ATTESTED_ATTRIBUTES_V0: UInt = 0x0u

const val NCRYPT_ISOLATED_KEY_ATTESTED_ATTRIBUTES_CURRENT_VERSION: UInt = 0x0u

const val NCRYPT_VBS_KEY_ATTESTED_ATTRIBUTES_CURRENT_VERSION: UInt = 0x0u

const val NCRYPT_EXPORTED_ISOLATED_KEY_HEADER_V0: UInt = 0x0u

const val NCRYPT_EXPORTED_ISOLATED_KEY_HEADER_CURRENT_VERSION: UInt = 0x0u

const val NCRYPT_VBS_ROOT_ATTESTATION_HEADER_V0: UInt = 0x0u

const val NCRYPT_VBS_ROOT_ATTESTATION_HEADER_CURRENT_VERSION: UInt = 0x0u

const val VBS_ROOT_ATTESTATION_HEADER_MAGIC: UInt = 0x48435256u

const val NCRYPT_VBS_IDENTITY_ATTESTATION_PADDING_V0: UInt = 0x0u

const val NCRYPT_VBS_IDENTITY_ATTESTATION_PADDING_CURRENT_VERSION: UInt = 0x0u

const val NCRYPT_VBS_IDENTITY_ATTESTATION_HEADER_V0: UInt = 0x0u

const val NCRYPT_VBS_IDENTITY_ATTESTATION_HEADER_CURRENT_VERSION: UInt = 0x0u

const val VBS_IDENTITY_ATTESTATION_HEADER_MAGIC: UInt = 0x48434956u

const val NCRYPT_VBS_KEY_ATTESTATION_STATEMENT_V1: UInt = 0x1u

const val NCRYPT_VBS_KEY_ATTESTATION_STATEMENT_V2: UInt = 0x2u

const val NCRYPT_VBS_KEY_ATTESTATION_STATEMENT_CURRENT_VERSION: UInt = 0x2u

const val VBS_KEY_ATTESTATION_STATEMENT_MAGIC: UInt = 0x53414b56u

const val NCRYPT_TPM_PLATFORM_ATTESTATION_STATEMENT_V0: UInt = 0x0u

const val NCRYPT_TPM_PLATFORM_ATTESTATION_STATEMENT_CURRENT_VERSION: UInt = 0x0u

const val NCRYPT_PAD_CIPHER_FLAG: UInt = 0x10u

const val NCRYPT_PAD_PQDSA_FLAG: UInt = 0x20u

const val NCRYPT_MLDSA_EXTERNAL_MU_FLAG: UInt = 0x80u

const val NCRYPT_ATTESTATION_FLAG: UInt = 0x20u

const val NCRYPT_SEALING_FLAG: UInt = 0x100u

const val NCRYPT_DO_NOT_FINALIZE_FLAG: UInt = 0x400u

const val NCRYPT_EXPORT_LEGACY_FLAG: UInt = 0x800u

const val NCRYPT_IGNORE_DEVICE_STATE_FLAG: UInt = 0x1000u

const val NCRYPT_TREAT_NIST_AS_GENERIC_ECC_FLAG: UInt = 0x2000u

const val NCRYPT_NO_CACHED_PASSWORD: UInt = 0x4000u

const val NCRYPT_PROTECT_TO_LOCAL_SYSTEM: UInt = 0x8000u

const val NCRYPT_USE_RECOVERY_LDAP_PORT: UInt = 0x10000u

const val NCRYPT_REQUIRE_KDS_LRPC_BIND_FLAG: UInt = 0x20000000u

const val NCRYPT_PREFER_VIRTUAL_ISOLATION_FLAG: UInt = 0x10000u

const val NCRYPT_USE_VIRTUAL_ISOLATION_FLAG: UInt = 0x20000u

const val NCRYPT_USE_PER_BOOT_KEY_FLAG: UInt = 0x40000u

const val NCRYPT_PREFER_VBS_FLAG: UInt = 0x10000u

const val NCRYPT_REQUIRE_VBS_FLAG: UInt = 0x20000u

const val NCRYPT_USE_VBS_PER_BOOT_KEY_FLAG: UInt = 0x40000u

const val NCRYPT_VBS_RETURN_CLAIM_DETAILS_FLAG: UInt = 0x100000u

const val NCRYPT_KEY_DERIVATION_OPERATION: UInt = 0x40u

const val NCRYPT_KEY_ENCAPSULATION_OPERATION: UInt = 0x80u

const val NCRYPT_PCP_SDDIDK_OPERATION: UInt = 0x10000000u

const val NCRYPT_AUTHORITY_KEY_FLAG: UInt = 0x100u

const val NCRYPT_EXTENDED_ERRORS_FLAG: UInt = 0x10000000u

const val NCRYPT_NAME_PROPERTY: String = "Name"

const val NCRYPT_EPHEMERAL_NAME_PROPERTY: String = "Ephemeral Name"

const val NCRYPT_UNIQUE_NAME_PROPERTY: String = "Unique Name"

const val NCRYPT_ALGORITHM_PROPERTY: String = "Algorithm Name"

const val NCRYPT_LENGTH_PROPERTY: String = "Length"

const val NCRYPT_LENGTHS_PROPERTY: String = "Lengths"

const val NCRYPT_BLOCK_LENGTH_PROPERTY: String = "Block Length"

const val NCRYPT_PUBLIC_LENGTH_PROPERTY: String = "PublicKeyLength"

const val NCRYPT_SIGNATURE_LENGTH_PROPERTY: String = "SignatureLength"

const val NCRYPT_CHAINING_MODE_PROPERTY: String = "Chaining Mode"

const val NCRYPT_AUTH_TAG_LENGTH: String = "AuthTagLength"

const val NCRYPT_UI_POLICY_PROPERTY: String = "UI Policy"

const val NCRYPT_EXPORT_POLICY_PROPERTY: String = "Export Policy"

const val NCRYPT_WINDOW_HANDLE_PROPERTY: String = "HWND Handle"

const val NCRYPT_USE_CONTEXT_PROPERTY: String = "Use Context"

const val NCRYPT_IMPL_TYPE_PROPERTY: String = "Impl Type"

const val NCRYPT_KEY_USAGE_PROPERTY: String = "Key Usage"

const val NCRYPT_KEY_TYPE_PROPERTY: String = "Key Type"

const val NCRYPT_VERSION_PROPERTY: String = "Version"

const val NCRYPT_SECURITY_DESCR_SUPPORT_PROPERTY: String = "Security Descr Support"

const val NCRYPT_SECURITY_DESCR_PROPERTY: String = "Security Descr"

const val NCRYPT_USE_COUNT_ENABLED_PROPERTY: String = "Enabled Use Count"

const val NCRYPT_USE_COUNT_PROPERTY: String = "Use Count"

const val NCRYPT_LAST_MODIFIED_PROPERTY: String = "Modified"

const val NCRYPT_MAX_NAME_LENGTH_PROPERTY: String = "Max Name Length"

const val NCRYPT_ALGORITHM_GROUP_PROPERTY: String = "Algorithm Group"

const val NCRYPT_DH_PARAMETERS_PROPERTY: String = "DHParameters"

const val NCRYPT_ECC_PARAMETERS_PROPERTY: String = "ECCParameters"

const val NCRYPT_ECC_CURVE_NAME_PROPERTY: String = "ECCCurveName"

const val NCRYPT_ECC_CURVE_NAME_LIST_PROPERTY: String = "ECCCurveNameList"

const val NCRYPT_USE_VIRTUAL_ISOLATION_PROPERTY: String = "Virtual Iso"

const val NCRYPT_USE_PER_BOOT_KEY_PROPERTY: String = "Per Boot Key"

const val NCRYPT_PROVIDER_HANDLE_PROPERTY: String = "Provider Handle"

const val NCRYPT_PIN_PROPERTY: String = "SmartCardPin"

const val NCRYPT_READER_PROPERTY: String = "SmartCardReader"

const val NCRYPT_SMARTCARD_GUID_PROPERTY: String = "SmartCardGuid"

const val NCRYPT_CERTIFICATE_PROPERTY: String = "SmartCardKeyCertificate"

const val NCRYPT_PIN_PROMPT_PROPERTY: String = "SmartCardPinPrompt"

const val NCRYPT_USER_CERTSTORE_PROPERTY: String = "SmartCardUserCertStore"

const val NCRYPT_ROOT_CERTSTORE_PROPERTY: String = "SmartcardRootCertStore"

const val NCRYPT_SECURE_PIN_PROPERTY: String = "SmartCardSecurePin"

const val NCRYPT_ASSOCIATED_ECDH_KEY: String = "SmartCardAssociatedECDHKey"

const val NCRYPT_SCARD_PIN_ID: String = "SmartCardPinId"

const val NCRYPT_SCARD_PIN_INFO: String = "SmartCardPinInfo"

const val NCRYPT_READER_ICON_PROPERTY: String = "SmartCardReaderIcon"

const val NCRYPT_KDF_SECRET_VALUE: String = "KDFKeySecret"

const val NCRYPT_DISMISS_UI_TIMEOUT_SEC_PROPERTY: String = "SmartCardDismissUITimeoutSeconds"

const val NCRYPT_VBS_ROOT_PUB_PROPERTY: String = "VBS_ROOT_PUB"

const val NCRYPT_CERTIFICATE_FROM_NVRAM_PROPERTY: String = "KeyCertificateFromTpmNvram"

const val NCRYPT_PARAMETER_SET_NAME_PROPERTY: String = "ParameterSetName"

const val NCRYPT_KEM_SHARED_SECRET_LENGTH_PROPERTY: String = "KEMSharedSecretLength"

const val NCRYPT_KEM_CIPHERTEXT_LENGTH_PROPERTY: String = "KEMCiphertextLength"

const val NCRYPT_PCP_PLATFORM_TYPE_PROPERTY: String = "PCP_PLATFORM_TYPE"

const val NCRYPT_PCP_PROVIDER_VERSION_PROPERTY: String = "PCP_PROVIDER_VERSION"

const val NCRYPT_PCP_EKPUB_PROPERTY: String = "PCP_EKPUB"

const val NCRYPT_PCP_EKCERT_PROPERTY: String = "PCP_EKCERT"

const val NCRYPT_PCP_EKNVCERT_PROPERTY: String = "PCP_EKNVCERT"

const val NCRYPT_PCP_RSA_EKPUB_PROPERTY: String = "PCP_RSA_EKPUB"

const val NCRYPT_PCP_RSA_EKCERT_PROPERTY: String = "PCP_RSA_EKCERT"

const val NCRYPT_PCP_RSA_EKNVCERT_PROPERTY: String = "PCP_RSA_EKNVCERT"

const val NCRYPT_PCP_ECC_EKPUB_PROPERTY: String = "PCP_ECC_EKPUB"

const val NCRYPT_PCP_ECC_EKCERT_PROPERTY: String = "PCP_ECC_EKCERT"

const val NCRYPT_PCP_ECC_EKNVCERT_PROPERTY: String = "PCP_ECC_EKNVCERT"

const val NCRYPT_PCP_SRKPUB_PROPERTY: String = "PCP_SRKPUB"

const val NCRYPT_PCP_PCRTABLE_PROPERTY: String = "PCP_PCRTABLE"

const val NCRYPT_PCP_CHANGEPASSWORD_PROPERTY: String = "PCP_CHANGEPASSWORD"

const val NCRYPT_PCP_PASSWORD_REQUIRED_PROPERTY: String = "PCP_PASSWORD_REQUIRED"

const val NCRYPT_PCP_USAGEAUTH_PROPERTY: String = "PCP_USAGEAUTH"

const val NCRYPT_PCP_MIGRATIONPASSWORD_PROPERTY: String = "PCP_MIGRATIONPASSWORD"

const val NCRYPT_PCP_EXPORT_ALLOWED_PROPERTY: String = "PCP_EXPORT_ALLOWED"

const val NCRYPT_PCP_STORAGEPARENT_PROPERTY: String = "PCP_STORAGEPARENT"

const val NCRYPT_PCP_PROVIDERHANDLE_PROPERTY: String = "PCP_PROVIDERMHANDLE"

const val NCRYPT_PCP_PLATFORMHANDLE_PROPERTY: String = "PCP_PLATFORMHANDLE"

const val NCRYPT_PCP_PLATFORM_BINDING_PCRMASK_PROPERTY: String = "PCP_PLATFORM_BINDING_PCRMASK"

const val NCRYPT_PCP_PLATFORM_BINDING_PCRDIGESTLIST_PROPERTY: String = "PCP_PLATFORM_BINDING_PCRDIGESTLIST"

const val NCRYPT_PCP_PLATFORM_BINDING_PCRDIGEST_PROPERTY: String = "PCP_PLATFORM_BINDING_PCRDIGEST"

const val NCRYPT_PCP_KEY_USAGE_POLICY_PROPERTY: String = "PCP_KEY_USAGE_POLICY"

const val NCRYPT_PCP_RSA_SCHEME_PROPERTY: String = "PCP_RSA_SCHEME"

const val NCRYPT_PCP_TPM12_IDBINDING_PROPERTY: String = "PCP_TPM12_IDBINDING"

const val NCRYPT_PCP_TPM12_IDBINDING_DYNAMIC_PROPERTY: String = "PCP_TPM12_IDBINDING_DYNAMIC"

const val NCRYPT_PCP_TPM12_IDACTIVATION_PROPERTY: String = "PCP_TPM12_IDACTIVATION"

const val NCRYPT_PCP_KEYATTESTATION_PROPERTY: String = "PCP_TPM12_KEYATTESTATION"

const val NCRYPT_PCP_ALTERNATE_KEY_STORAGE_LOCATION_PROPERTY: String = "PCP_ALTERNATE_KEY_STORAGE_LOCATION"

const val NCRYPT_PCP_PLATFORM_BINDING_PCRALGID_PROPERTY: String = "PCP_PLATFORM_BINDING_PCRALGID"

const val NCRYPT_PCP_HMAC_AUTH_POLICYREF: String = "PCP_HMAC_AUTH_POLICYREF"

const val NCRYPT_PCP_HMAC_AUTH_POLICYINFO: String = "PCP_HMAC_AUTH_POLICYINFO"

const val NCRYPT_PCP_HMAC_AUTH_NONCE: String = "PCP_HMAC_AUTH_NONCE"

const val NCRYPT_PCP_HMAC_AUTH_SIGNATURE: String = "PCP_HMAC_AUTH_SIGNATURE"

const val NCRYPT_PCP_HMAC_AUTH_TICKET: String = "PCP_HMAC_AUTH_TICKET"

const val NCRYPT_PCP_NO_DA_PROTECTION_PROPERTY: String = "PCP_NO_DA_PROTECTION"

const val NCRYPT_PCP_TPM_MANUFACTURER_ID_PROPERTY: String = "PCP_TPM_MANUFACTURER_ID"

const val NCRYPT_PCP_TPM_FW_VERSION_PROPERTY: String = "PCP_TPM_FW_VERSION"

const val NCRYPT_PCP_TPM2BNAME_PROPERTY: String = "PCP_TPM2BNAME"

const val NCRYPT_PCP_TPM_VERSION_PROPERTY: String = "PCP_TPM_VERSION"

const val NCRYPT_PCP_RAW_POLICYDIGEST_PROPERTY: String = "PCP_RAW_POLICYDIGEST"

const val NCRYPT_PCP_KEY_CREATIONHASH_PROPERTY: String = "PCP_KEY_CREATIONHASH"

const val NCRYPT_PCP_KEY_CREATIONTICKET_PROPERTY: String = "PCP_KEY_CREATIONTICKET"

const val NCRYPT_PCP_RSA_SCHEME_HASH_ALG_PROPERTY: String = "PCP_RSA_SCHEME_HASH_ALG"

const val NCRYPT_PCP_TPM_IFX_RSA_KEYGEN_PROHIBITED_PROPERTY: String = "PCP_TPM_IFX_RSA_KEYGEN_PROHIBITED"

const val NCRYPT_PCP_TPM_IFX_RSA_KEYGEN_VULNERABILITY_PROPERTY: String = "PCP_TPM_IFX_RSA_KEYGEN_VULNERABILITY"

const val IFX_RSA_KEYGEN_VUL_NOT_AFFECTED: UInt = 0x0u

const val IFX_RSA_KEYGEN_VUL_AFFECTED_LEVEL_1: UInt = 0x1u

const val IFX_RSA_KEYGEN_VUL_AFFECTED_LEVEL_2: UInt = 0x2u

const val NCRYPT_PCP_SESSIONID_PROPERTY: String = "PCP_SESSIONID"

const val NCRYPT_PCP_PSS_SALT_SIZE_PROPERTY: String = "PSS Salt Size"

const val NCRYPT_TPM_PSS_SALT_SIZE_UNKNOWN: UInt = 0x0u

const val NCRYPT_TPM_PSS_SALT_SIZE_MAXIMUM: UInt = 0x1u

const val NCRYPT_TPM_PSS_SALT_SIZE_HASHSIZE: UInt = 0x2u

const val NCRYPT_PCP_INTERMEDIATE_CA_EKCERT_PROPERTY: String = "PCP_INTERMEDIATE_CA_EKCERT"

const val NCRYPT_PCP_PCRTABLE_ALGORITHM_PROPERTY: String = "PCP_PCRTABLE_ALGORITHM"

const val NCRYPT_PCP_SYMMETRIC_KEYBITS_PROPERTY: String = "PCP_SYMMETRIC_KEYBITS"

const val NCRYPT_PCP_AIKSTORE_PROPERTY: String = "PCP_AIKSTORE"

const val NCRYPT_PCP_EKSTORE_PROPERTY: String = "PCP_EKSTORE"

const val NCRYPT_PCP_SDDIDK_CONTEXT_PROPERTY: String = "PCP_SDDIDK_CONTEXT"

const val NCRYPT_TPM_PAD_PSS_IGNORE_SALT: UInt = 0x20u

const val NCRYPT_TPM12_PROVIDER: UInt = 0x10000u

const val NCRYPT_PCP_SIGNATURE_KEY: UInt = 0x1u

const val NCRYPT_PCP_ENCRYPTION_KEY: UInt = 0x2u

const val NCRYPT_PCP_STORAGE_KEY: UInt = 0x4u

const val NCRYPT_PCP_IDENTITY_KEY: UInt = 0x8u

const val NCRYPT_PCP_HMACVERIFICATION_KEY: UInt = 0x10u

const val NCRYPT_PCP_SDDIDK_KEY: UInt = 0x20u

const val NCRYPT_SCARD_NGC_KEY_NAME: String = "SmartCardNgcKeyName"

const val NCRYPT_PLUTON_EKCERT_PROPERTY: String = "PLUTON_EKCERT"

const val NCRYPT_PLUTON_EKPUB_PROPERTY: String = "PLUTON_EKPUB"

const val NCRYPT_PLUTON_RSA_EKCERT_PROPERTY: String = "PLUTON_RSA_EKCERT"

const val NCRYPT_PLUTON_RSA_EKPUB_PROPERTY: String = "PLUTON_RSA_EKPUB"

const val NCRYPT_PLUTON_ECC_EKCERT_PROPERTY: String = "PLUTON_ECC_EKCERT"

const val NCRYPT_PLUTON_ECC_EKPUB_PROPERTY: String = "PLUTON_ECC_EKPUB"

const val NCRYPT_PLUTON_SESSION_ID_PROPERTY: String = "PLUTON_SESSION_ID"

const val NCRYPT_PLUTON_KDF_PARENT_KEY_UNIQUE_NAME_PROPERTY: String = "PlutonKdfParentKeyUniqueName"

const val NCRYPT_PLUTON_KDF_PARAMS_BUFFER_DESC_PROPERTY: String = "PlutonKdfParamsBufferDesc"

const val NCRYPT_INITIALIZATION_VECTOR: String = "IV"

const val NCRYPT_CHANGEPASSWORD_PROPERTY: String = "PCP_CHANGEPASSWORD"

const val NCRYPT_ALTERNATE_KEY_STORAGE_LOCATION_PROPERTY: String = "PCP_ALTERNATE_KEY_STORAGE_LOCATION"

const val NCRYPT_KEY_ACCESS_POLICY_PROPERTY: String = "Key Access Policy"

const val NCRYPT_MAX_PROPERTY_NAME: UInt = 0x40u

const val NCRYPT_MAX_PROPERTY_DATA: UInt = 0x100000u

const val NCRYPT_ALLOW_EXPORT_FLAG: UInt = 0x1u

const val NCRYPT_ALLOW_PLAINTEXT_EXPORT_FLAG: UInt = 0x2u

const val NCRYPT_ALLOW_ARCHIVING_FLAG: UInt = 0x4u

const val NCRYPT_ALLOW_PLAINTEXT_ARCHIVING_FLAG: UInt = 0x8u

const val NCRYPT_ALLOW_PKCS11_RSA_AES_EXPORT_FLAG: UInt = 0x10u

const val NCRYPT_IMPL_HARDWARE_FLAG: UInt = 0x1u

const val NCRYPT_IMPL_SOFTWARE_FLAG: UInt = 0x2u

const val NCRYPT_IMPL_REMOVABLE_FLAG: UInt = 0x8u

const val NCRYPT_IMPL_HARDWARE_RNG_FLAG: UInt = 0x10u

const val NCRYPT_IMPL_VIRTUAL_ISOLATION_FLAG: UInt = 0x20u

const val NCRYPT_ALLOW_DECRYPT_FLAG: UInt = 0x1u

const val NCRYPT_ALLOW_SIGNING_FLAG: UInt = 0x2u

const val NCRYPT_ALLOW_KEY_AGREEMENT_FLAG: UInt = 0x4u

const val NCRYPT_ALLOW_KEY_ENVELOPE_FLAG: UInt = 0x8u

const val NCRYPT_ALLOW_KEY_IMPORT_FLAG: UInt = 0x8u

const val NCRYPT_ALLOW_KEY_ATTESTATION_FLAG: UInt = 0x10u

const val NCRYPT_ALLOW_KEY_IMPORT_EPHEMERAL_FLAG: UInt = 0x20u

const val NCRYPT_ALLOW_ALL_USAGES: UInt = 0xffffffu

const val NCRYPT_UI_PROTECT_KEY_FLAG: UInt = 0x1u

const val NCRYPT_UI_FORCE_HIGH_PROTECTION_FLAG: UInt = 0x2u

const val NCRYPT_UI_FINGERPRINT_PROTECTION_FLAG: UInt = 0x4u

const val NCRYPT_UI_APPCONTAINER_ACCESS_MEDIUM_FLAG: UInt = 0x8u

const val NCRYPT_PIN_CACHE_FREE_APPLICATION_TICKET_PROPERTY: String = "PinCacheFreeApplicationTicket"

const val NCRYPT_PIN_CACHE_FLAGS_PROPERTY: String = "PinCacheFlags"

const val NCRYPT_PIN_CACHE_DISABLE_DPL_FLAG: UInt = 0x1u

const val NCRYPT_PIN_CACHE_APPLICATION_TICKET_PROPERTY: String = "PinCacheApplicationTicket"

const val NCRYPT_PIN_CACHE_APPLICATION_IMAGE_PROPERTY: String = "PinCacheApplicationImage"

const val NCRYPT_PIN_CACHE_APPLICATION_STATUS_PROPERTY: String = "PinCacheApplicationStatus"

const val NCRYPT_PIN_CACHE_PIN_PROPERTY: String = "PinCachePin"

const val NCRYPT_PIN_CACHE_IS_GESTURE_REQUIRED_PROPERTY: String = "PinCacheIsGestureRequired"

const val NCRYPT_PIN_CACHE_REQUIRE_GESTURE_FLAG: UInt = 0x1u

const val NCRYPT_PIN_CACHE_APPLICATION_TICKET_BYTE_LENGTH: UInt = 0x5au

const val NCRYPT_PIN_CACHE_CLEAR_PROPERTY: String = "PinCacheClear"

const val NCRYPT_PIN_CACHE_CLEAR_FOR_CALLING_PROCESS_OPTION: UInt = 0x1u

const val NCRYPT_KEY_ACCESS_POLICY_VERSION: UInt = 0x1u

const val NCRYPT_ALLOW_SILENT_KEY_ACCESS: UInt = 0x1u

const val NCRYPT_CIPHER_KEY_BLOB_MAGIC: UInt = 0x52485043u

const val NCRYPT_KDF_KEY_BLOB_MAGIC: UInt = 0x3146444bu

const val NCRYPT_PROTECTED_KEY_BLOB_MAGIC: UInt = 0x4b545250u

const val NCRYPT_CIPHER_KEY_BLOB: String = "CipherKeyBlob"

const val NCRYPT_KDF_KEY_BLOB: String = "KDFKeyBlob"

const val NCRYPT_PROTECTED_KEY_BLOB: String = "ProtectedKeyBlob"

const val NCRYPT_TPM_LOADABLE_KEY_BLOB: String = "PcpTpmProtectedKeyBlob"

const val NCRYPT_TPM_LOADABLE_KEY_BLOB_MAGIC: UInt = 0x4d54504bu

const val NCRYPT_TPM_PERSISTENT_KEY_BLOB: String = "PcpTpmPersistentKeyBlob"

const val NCRYPT_TPM_PERSISTENT_KEY_BLOB_MAGIC: UInt = 0x4d54504bu

const val NCRYPT_PKCS7_ENVELOPE_BLOB: String = "PKCS7_ENVELOPE"

const val NCRYPT_PKCS8_PRIVATE_KEY_BLOB: String = "PKCS8_PRIVATEKEY"

const val NCRYPT_OPAQUETRANSPORT_BLOB: String = "OpaqueTransport"

const val NCRYPT_ISOLATED_KEY_ENVELOPE_BLOB: String = "ISOLATED_KEY_ENVELOPE"

const val NCRYPT_PQ_PRIVATE_BLOB_MAGIC: UInt = 0x52505150u

const val NCRYPT_PQ_PRIVATE_KEY_BLOB: String = "PQPrivateKeyBlob"

const val NCRYPT_PQ_PUBLIC_KEY_BLOB: String = "PUBLICBLOB"

const val NCRYPT_DESCR_DELIMITER_OR: String = "OR"

const val NCRYPT_DESCR_DELIMITER_AND: String = "AND"

const val NCRYPT_DESCR_EQUAL: String = "="

const val MS_KEY_PROTECTION_PROVIDER: String = "Microsoft Key Protection Provider"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_SID: String = "SID"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_LOCAL: String = "LOCAL"

const val NCRYPT_KEY_PROTECTION_LOCAL_LOGON: String = "logon"

const val NCRYPT_KEY_PROTECTION_LOCAL_USER: String = "user"

const val NCRYPT_KEY_PROTECTION_LOCAL_MACHINE: String = "machine"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_SDDL: String = "SDDL"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_WEBCREDENTIALS: String = "WEBCREDENTIALS"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_LOCKEDCREDENTIALS: String = "LOCKEDCREDENTIALS"

const val NCRYPT_KEY_PROTECTION_ALGORITHM_CERTIFICATE: String = "CERTIFICATE"

const val NCRYPT_KEY_PROTECTION_CERT_HASHID: String = "HashId"

const val NCRYPT_KEY_PROTECTION_CERT_CERTBLOB: String = "CertBlob"

const val NCRYPT_NAMED_DESCRIPTOR_FLAG: UInt = 0x1u

const val NCRYPT_PROTECTION_INFO_TYPE_DESCRIPTOR_STRING: UInt = 0x1u

const val ALG_CLASS_ANY: UInt = 0x0u

const val ALG_CLASS_SIGNATURE: UInt = 0x2000u

const val ALG_CLASS_MSG_ENCRYPT: UInt = 0x4000u

const val ALG_CLASS_DATA_ENCRYPT: UInt = 0x6000u

const val ALG_CLASS_HASH: UInt = 0x8000u

const val ALG_CLASS_KEY_EXCHANGE: UInt = 0xa000u

const val ALG_CLASS_ALL: UInt = 0xe000u

const val ALG_TYPE_ANY: UInt = 0x0u

const val ALG_TYPE_DSS: UInt = 0x200u

const val ALG_TYPE_RSA: UInt = 0x400u

const val ALG_TYPE_BLOCK: UInt = 0x600u

const val ALG_TYPE_STREAM: UInt = 0x800u

const val ALG_TYPE_DH: UInt = 0xa00u

const val ALG_TYPE_SECURECHANNEL: UInt = 0xc00u

const val ALG_TYPE_ECDH: UInt = 0xe00u

const val ALG_TYPE_THIRDPARTY: UInt = 0x1000u

const val ALG_SID_ANY: UInt = 0x0u

const val ALG_SID_THIRDPARTY_ANY: UInt = 0x0u

const val ALG_SID_RSA_ANY: UInt = 0x0u

const val ALG_SID_RSA_PKCS: UInt = 0x1u

const val ALG_SID_RSA_MSATWORK: UInt = 0x2u

const val ALG_SID_RSA_ENTRUST: UInt = 0x3u

const val ALG_SID_RSA_PGP: UInt = 0x4u

const val ALG_SID_DSS_ANY: UInt = 0x0u

const val ALG_SID_DSS_PKCS: UInt = 0x1u

const val ALG_SID_DSS_DMS: UInt = 0x2u

const val ALG_SID_ECDSA: UInt = 0x3u

const val ALG_SID_DES: UInt = 0x1u

const val ALG_SID_3DES: UInt = 0x3u

const val ALG_SID_DESX: UInt = 0x4u

const val ALG_SID_IDEA: UInt = 0x5u

const val ALG_SID_CAST: UInt = 0x6u

const val ALG_SID_SAFERSK64: UInt = 0x7u

const val ALG_SID_SAFERSK128: UInt = 0x8u

const val ALG_SID_3DES_112: UInt = 0x9u

const val ALG_SID_CYLINK_MEK: UInt = 0xcu

const val ALG_SID_RC5: UInt = 0xdu

const val ALG_SID_AES_128: UInt = 0xeu

const val ALG_SID_AES_192: UInt = 0xfu

const val ALG_SID_AES_256: UInt = 0x10u

const val ALG_SID_AES: UInt = 0x11u

const val ALG_SID_SKIPJACK: UInt = 0xau

const val ALG_SID_TEK: UInt = 0xbu

const val CRYPT_MODE_CBCI: UInt = 0x6u

const val CRYPT_MODE_CFBP: UInt = 0x7u

const val CRYPT_MODE_OFBP: UInt = 0x8u

const val CRYPT_MODE_CBCOFM: UInt = 0x9u

const val CRYPT_MODE_CBCOFMI: UInt = 0xau

const val ALG_SID_RC2: UInt = 0x2u

const val ALG_SID_RC4: UInt = 0x1u

const val ALG_SID_SEAL: UInt = 0x2u

const val ALG_SID_DH_SANDF: UInt = 0x1u

const val ALG_SID_DH_EPHEM: UInt = 0x2u

const val ALG_SID_AGREED_KEY_ANY: UInt = 0x3u

const val ALG_SID_KEA: UInt = 0x4u

const val ALG_SID_ECDH: UInt = 0x5u

const val ALG_SID_ECDH_EPHEM: UInt = 0x6u

const val ALG_SID_MD2: UInt = 0x1u

const val ALG_SID_MD4: UInt = 0x2u

const val ALG_SID_MD5: UInt = 0x3u

const val ALG_SID_SHA: UInt = 0x4u

const val ALG_SID_SHA1: UInt = 0x4u

const val ALG_SID_MAC: UInt = 0x5u

const val ALG_SID_RIPEMD: UInt = 0x6u

const val ALG_SID_RIPEMD160: UInt = 0x7u

const val ALG_SID_SSL3SHAMD5: UInt = 0x8u

const val ALG_SID_HMAC: UInt = 0x9u

const val ALG_SID_TLS1PRF: UInt = 0xau

const val ALG_SID_HASH_REPLACE_OWF: UInt = 0xbu

const val ALG_SID_SHA_256: UInt = 0xcu

const val ALG_SID_SHA_384: UInt = 0xdu

const val ALG_SID_SHA_512: UInt = 0xeu

const val ALG_SID_SSL3_MASTER: UInt = 0x1u

const val ALG_SID_SCHANNEL_MASTER_HASH: UInt = 0x2u

const val ALG_SID_SCHANNEL_MAC_KEY: UInt = 0x3u

const val ALG_SID_PCT1_MASTER: UInt = 0x4u

const val ALG_SID_SSL2_MASTER: UInt = 0x5u

const val ALG_SID_TLS1_MASTER: UInt = 0x6u

const val ALG_SID_SCHANNEL_ENC_KEY: UInt = 0x7u

const val ALG_SID_ECMQV: UInt = 0x1u

const val ALG_SID_EXAMPLE: UInt = 0x50u

const val SIGNATURE_RESOURCE_NUMBER: UInt = 0x29au

const val CRYPT_VERIFYCONTEXT: UInt = 0xf0000000u

const val CRYPT_NEWKEYSET: UInt = 0x8u

const val CRYPT_DELETEKEYSET: UInt = 0x10u

const val CRYPT_SILENT: UInt = 0x40u

const val CRYPT_DEFAULT_CONTAINER_OPTIONAL: UInt = 0x80u

const val CRYPT_UPDATE_KEY: UInt = 0x8u

const val CRYPT_USER_PROTECTED_STRONG: UInt = 0x100000u

const val RSA1024BIT_KEY: UInt = 0x4000000u

const val CRYPT_SERVER: UInt = 0x400u

const val KEY_LENGTH_MASK: UInt = 0xffff0000u

const val CRYPT_DECRYPT_RSA_NO_PADDING_CHECK: UInt = 0x20u

const val CRYPT_SECRETDIGEST: UInt = 0x1u

const val CRYPT_OWF_REPL_LM_HASH: UInt = 0x1u

const val CRYPT_LITTLE_ENDIAN: UInt = 0x1u

const val CRYPT_NOHASHOID: UInt = 0x1u

const val CRYPT_TYPE2_FORMAT: UInt = 0x2u

const val CRYPT_X931_FORMAT: UInt = 0x4u

const val CRYPT_MACHINE_DEFAULT: UInt = 0x1u

const val CRYPT_USER_DEFAULT: UInt = 0x2u

const val CRYPT_DELETE_DEFAULT: UInt = 0x4u

const val SIMPLEBLOB: UInt = 0x1u

const val PUBLICKEYBLOB: UInt = 0x6u

const val PRIVATEKEYBLOB: UInt = 0x7u

const val PLAINTEXTKEYBLOB: UInt = 0x8u

const val OPAQUEKEYBLOB: UInt = 0x9u

const val PUBLICKEYBLOBEX: UInt = 0xau

const val SYMMETRICWRAPKEYBLOB: UInt = 0xbu

const val KEYSTATEBLOB: UInt = 0xcu

const val CRYPT_USERDATA: UInt = 0x1u

const val KP_IV: UInt = 0x1u

const val KP_PADDING: UInt = 0x3u

const val KP_MODE: UInt = 0x4u

const val KP_MODE_BITS: UInt = 0x5u

const val KP_P: UInt = 0xbu

const val KP_G: UInt = 0xcu

const val KP_Q: UInt = 0xdu

const val KP_X: UInt = 0xeu

const val KP_Y: UInt = 0xfu

const val KP_RA: UInt = 0x10u

const val KP_RB: UInt = 0x11u

const val KP_INFO: UInt = 0x12u

const val KP_EFFECTIVE_KEYLEN: UInt = 0x13u

const val KP_SCHANNEL_ALG: UInt = 0x14u

const val KP_CLIENT_RANDOM: UInt = 0x15u

const val KP_SERVER_RANDOM: UInt = 0x16u

const val KP_RP: UInt = 0x17u

const val KP_PRECOMP_MD5: UInt = 0x18u

const val KP_PRECOMP_SHA: UInt = 0x19u

const val KP_CLEAR_KEY: UInt = 0x1bu

const val KP_PUB_EX_LEN: UInt = 0x1cu

const val KP_PUB_EX_VAL: UInt = 0x1du

const val KP_KEYVAL: UInt = 0x1eu

const val KP_ADMIN_PIN: UInt = 0x1fu

const val KP_KEYEXCHANGE_PIN: UInt = 0x20u

const val KP_SIGNATURE_PIN: UInt = 0x21u

const val KP_PREHASH: UInt = 0x22u

const val KP_ROUNDS: UInt = 0x23u

const val KP_OAEP_PARAMS: UInt = 0x24u

const val KP_CMS_KEY_INFO: UInt = 0x25u

const val KP_CMS_DH_KEY_INFO: UInt = 0x26u

const val KP_PUB_PARAMS: UInt = 0x27u

const val KP_VERIFY_PARAMS: UInt = 0x28u

const val KP_HIGHEST_VERSION: UInt = 0x29u

const val KP_PIN_ID: UInt = 0x2bu

const val KP_PIN_INFO: UInt = 0x2cu

const val PKCS5_PADDING: UInt = 0x1u

const val RANDOM_PADDING: UInt = 0x2u

const val ZERO_PADDING: UInt = 0x3u

const val CRYPT_MODE_CBC: UInt = 0x1u

const val CRYPT_MODE_ECB: UInt = 0x2u

const val CRYPT_MODE_OFB: UInt = 0x3u

const val CRYPT_MODE_CFB: UInt = 0x4u

const val CRYPT_MODE_CTS: UInt = 0x5u

const val CRYPT_ENCRYPT: UInt = 0x1u

const val CRYPT_DECRYPT: UInt = 0x2u

const val CRYPT_EXPORT: UInt = 0x4u

const val CRYPT_READ: UInt = 0x8u

const val CRYPT_WRITE: UInt = 0x10u

const val CRYPT_MAC: UInt = 0x20u

const val CRYPT_EXPORT_KEY: UInt = 0x40u

const val CRYPT_IMPORT_KEY: UInt = 0x80u

const val CRYPT_ARCHIVE: UInt = 0x100u

const val HP_ALGID: UInt = 0x1u

const val HP_HASHSIZE: UInt = 0x4u

const val HP_TLS1PRF_LABEL: UInt = 0x6u

const val HP_TLS1PRF_SEED: UInt = 0x7u

const val CRYPT_FAILED: UInt = 0x0u

const val CRYPT_SUCCEED: UInt = 0x1u

const val PP_ENUMALGS: UInt = 0x1u

const val PP_ENUMCONTAINERS: UInt = 0x2u

const val PP_IMPTYPE: UInt = 0x3u

const val PP_NAME: UInt = 0x4u

const val PP_VERSION: UInt = 0x5u

const val PP_CONTAINER: UInt = 0x6u

const val PP_CHANGE_PASSWORD: UInt = 0x7u

const val PP_CERTCHAIN: UInt = 0x9u

const val PP_KEY_TYPE_SUBTYPE: UInt = 0xau

const val PP_PROVTYPE: UInt = 0x10u

const val PP_KEYSTORAGE: UInt = 0x11u

const val PP_APPLI_CERT: UInt = 0x12u

const val PP_SYM_KEYSIZE: UInt = 0x13u

const val PP_SESSION_KEYSIZE: UInt = 0x14u

const val PP_ENUMALGS_EX: UInt = 0x16u

const val PP_ENUMMANDROOTS: UInt = 0x19u

const val PP_ENUMELECTROOTS: UInt = 0x1au

const val PP_KEYSET_TYPE: UInt = 0x1bu

const val PP_ADMIN_PIN: UInt = 0x1fu

const val PP_SIG_KEYSIZE_INC: UInt = 0x22u

const val PP_KEYX_KEYSIZE_INC: UInt = 0x23u

const val PP_UNIQUE_CONTAINER: UInt = 0x24u

const val PP_SGC_INFO: UInt = 0x25u

const val PP_KEYSPEC: UInt = 0x27u

const val PP_ENUMEX_SIGNING_PROT: UInt = 0x28u

const val PP_CRYPT_COUNT_KEY_USE: UInt = 0x29u

const val PP_SMARTCARD_GUID: UInt = 0x2du

const val PP_SMARTCARD_READER_ICON: UInt = 0x2fu

const val CRYPT_FIRST: UInt = 0x1u

const val CRYPT_NEXT: UInt = 0x2u

const val CRYPT_SGC_ENUM: UInt = 0x4u

const val CRYPT_IMPL_HARDWARE: UInt = 0x1u

const val CRYPT_IMPL_SOFTWARE: UInt = 0x2u

const val CRYPT_IMPL_MIXED: UInt = 0x3u

const val CRYPT_IMPL_UNKNOWN: UInt = 0x4u

const val CRYPT_IMPL_REMOVABLE: UInt = 0x8u

const val CRYPT_SEC_DESCR: UInt = 0x1u

const val CRYPT_PSTORE: UInt = 0x2u

const val CRYPT_UI_PROMPT: UInt = 0x4u

const val CRYPT_FLAG_PCT1: UInt = 0x1u

const val CRYPT_FLAG_SSL2: UInt = 0x2u

const val CRYPT_FLAG_SSL3: UInt = 0x4u

const val CRYPT_FLAG_TLS1: UInt = 0x8u

const val CRYPT_FLAG_IPSEC: UInt = 0x10u

const val CRYPT_FLAG_SIGNING: UInt = 0x20u

const val CRYPT_SGC: UInt = 0x1u

const val CRYPT_FASTSGC: UInt = 0x2u

const val PP_CONTEXT_INFO: UInt = 0xbu

const val PP_DISMISS_PIN_UI_SEC: UInt = 0x31u

const val PP_IS_PFX_EPHEMERAL: UInt = 0x32u

const val PROV_RSA_FULL: UInt = 0x1u

const val PROV_RSA_SIG: UInt = 0x2u

const val PROV_DSS: UInt = 0x3u

const val PROV_FORTEZZA: UInt = 0x4u

const val PROV_MS_EXCHANGE: UInt = 0x5u

const val PROV_SSL: UInt = 0x6u

const val PROV_RSA_SCHANNEL: UInt = 0xcu

const val PROV_DSS_DH: UInt = 0xdu

const val PROV_EC_ECDSA_SIG: UInt = 0xeu

const val PROV_EC_ECNRA_SIG: UInt = 0xfu

const val PROV_EC_ECDSA_FULL: UInt = 0x10u

const val PROV_EC_ECNRA_FULL: UInt = 0x11u

const val PROV_DH_SCHANNEL: UInt = 0x12u

const val PROV_SPYRUS_LYNKS: UInt = 0x14u

const val PROV_RNG: UInt = 0x15u

const val PROV_INTEL_SEC: UInt = 0x16u

const val PROV_REPLACE_OWF: UInt = 0x17u

const val PROV_RSA_AES: UInt = 0x18u

const val PROV_STT_MER: UInt = 0x7u

const val PROV_STT_ACQ: UInt = 0x8u

const val PROV_STT_BRND: UInt = 0x9u

const val PROV_STT_ROOT: UInt = 0xau

const val PROV_STT_ISS: UInt = 0xbu

const val MS_DEF_PROV_A: String = "Microsoft Base Cryptographic Provider v1.0"

const val MS_DEF_PROV_W: String = "Microsoft Base Cryptographic Provider v1.0"

const val MS_DEF_PROV: String = "Microsoft Base Cryptographic Provider v1.0"

const val MS_ENHANCED_PROV_A: String = "Microsoft Enhanced Cryptographic Provider v1.0"

const val MS_ENHANCED_PROV_W: String = "Microsoft Enhanced Cryptographic Provider v1.0"

const val MS_ENHANCED_PROV: String = "Microsoft Enhanced Cryptographic Provider v1.0"

const val MS_STRONG_PROV_A: String = "Microsoft Strong Cryptographic Provider"

const val MS_STRONG_PROV_W: String = "Microsoft Strong Cryptographic Provider"

const val MS_STRONG_PROV: String = "Microsoft Strong Cryptographic Provider"

const val MS_DEF_RSA_SIG_PROV_A: String = "Microsoft RSA Signature Cryptographic Provider"

const val MS_DEF_RSA_SIG_PROV_W: String = "Microsoft RSA Signature Cryptographic Provider"

const val MS_DEF_RSA_SIG_PROV: String = "Microsoft RSA Signature Cryptographic Provider"

const val MS_DEF_RSA_SCHANNEL_PROV_A: String = "Microsoft RSA SChannel Cryptographic Provider"

const val MS_DEF_RSA_SCHANNEL_PROV_W: String = "Microsoft RSA SChannel Cryptographic Provider"

const val MS_DEF_RSA_SCHANNEL_PROV: String = "Microsoft RSA SChannel Cryptographic Provider"

const val MS_DEF_DSS_PROV_A: String = "Microsoft Base DSS Cryptographic Provider"

const val MS_DEF_DSS_PROV_W: String = "Microsoft Base DSS Cryptographic Provider"

const val MS_DEF_DSS_PROV: String = "Microsoft Base DSS Cryptographic Provider"

const val MS_DEF_DSS_DH_PROV_A: String = "Microsoft Base DSS and Diffie-Hellman Cryptographic Provider"

const val MS_DEF_DSS_DH_PROV_W: String = "Microsoft Base DSS and Diffie-Hellman Cryptographic Provider"

const val MS_DEF_DSS_DH_PROV: String = "Microsoft Base DSS and Diffie-Hellman Cryptographic Provider"

const val MS_ENH_DSS_DH_PROV_A: String = "Microsoft Enhanced DSS and Diffie-Hellman Cryptographic Provider"

const val MS_ENH_DSS_DH_PROV_W: String = "Microsoft Enhanced DSS and Diffie-Hellman Cryptographic Provider"

const val MS_ENH_DSS_DH_PROV: String = "Microsoft Enhanced DSS and Diffie-Hellman Cryptographic Provider"

const val MS_DEF_DH_SCHANNEL_PROV_A: String = "Microsoft DH SChannel Cryptographic Provider"

const val MS_DEF_DH_SCHANNEL_PROV_W: String = "Microsoft DH SChannel Cryptographic Provider"

const val MS_DEF_DH_SCHANNEL_PROV: String = "Microsoft DH SChannel Cryptographic Provider"

const val MS_SCARD_PROV_A: String = "Microsoft Base Smart Card Crypto Provider"

const val MS_SCARD_PROV_W: String = "Microsoft Base Smart Card Crypto Provider"

const val MS_SCARD_PROV: String = "Microsoft Base Smart Card Crypto Provider"

const val MS_ENH_RSA_AES_PROV_A: String = "Microsoft Enhanced RSA and AES Cryptographic Provider"

const val MS_ENH_RSA_AES_PROV_W: String = "Microsoft Enhanced RSA and AES Cryptographic Provider"

const val MS_ENH_RSA_AES_PROV_XP_A: String = "Microsoft Enhanced RSA and AES Cryptographic Provider (Prototype)"

const val MS_ENH_RSA_AES_PROV_XP_W: String = "Microsoft Enhanced RSA and AES Cryptographic Provider (Prototype)"

const val MS_ENH_RSA_AES_PROV_XP: String = "Microsoft Enhanced RSA and AES Cryptographic Provider (Prototype)"

const val MS_ENH_RSA_AES_PROV: String = "Microsoft Enhanced RSA and AES Cryptographic Provider"

const val MAXUIDLEN: UInt = 0x40u

const val EXPO_OFFLOAD_REG_VALUE: String = "ExpoOffload"

const val EXPO_OFFLOAD_FUNC_NAME: String = "OffloadModExpo"

const val szKEY_CRYPTOAPI_PRIVATE_KEY_OPTIONS: String = "Software\\Policies\\Microsoft\\Cryptography"

const val szKEY_CACHE_ENABLED: String = "CachePrivateKeys"

const val szKEY_CACHE_SECONDS: String = "PrivateKeyLifetimeSeconds"

const val szPRIV_KEY_CACHE_MAX_ITEMS: String = "PrivKeyCacheMaxItems"

const val cPRIV_KEY_CACHE_MAX_ITEMS_DEFAULT: UInt = 0x14u

const val szPRIV_KEY_CACHE_PURGE_INTERVAL_SECONDS: String = "PrivKeyCachePurgeIntervalSeconds"

const val cPRIV_KEY_CACHE_PURGE_INTERVAL_SECONDS_DEFAULT: UInt = 0x15180u

const val CUR_BLOB_VERSION: UInt = 0x2u

const val SCHANNEL_MAC_KEY: UInt = 0x0u

const val SCHANNEL_ENC_KEY: UInt = 0x1u

const val INTERNATIONAL_USAGE: UInt = 0x1u

const val szOID_RSA: String = "1.2.840.113549"

const val szOID_PKCS: String = "1.2.840.113549.1"

const val szOID_RSA_HASH: String = "1.2.840.113549.2"

const val szOID_RSA_ENCRYPT: String = "1.2.840.113549.3"

const val szOID_PKCS_1: String = "1.2.840.113549.1.1"

const val szOID_PKCS_2: String = "1.2.840.113549.1.2"

const val szOID_PKCS_3: String = "1.2.840.113549.1.3"

const val szOID_PKCS_4: String = "1.2.840.113549.1.4"

const val szOID_PKCS_5: String = "1.2.840.113549.1.5"

const val szOID_PKCS_6: String = "1.2.840.113549.1.6"

const val szOID_PKCS_7: String = "1.2.840.113549.1.7"

const val szOID_PKCS_8: String = "1.2.840.113549.1.8"

const val szOID_PKCS_9: String = "1.2.840.113549.1.9"

const val szOID_PKCS_10: String = "1.2.840.113549.1.10"

const val szOID_PKCS_12: String = "1.2.840.113549.1.12"

const val szOID_RSA_RSA: String = "1.2.840.113549.1.1.1"

const val szOID_RSA_MD2RSA: String = "1.2.840.113549.1.1.2"

const val szOID_RSA_MD4RSA: String = "1.2.840.113549.1.1.3"

const val szOID_RSA_MD5RSA: String = "1.2.840.113549.1.1.4"

const val szOID_RSA_SHA1RSA: String = "1.2.840.113549.1.1.5"

const val szOID_RSA_SETOAEP_RSA: String = "1.2.840.113549.1.1.6"

const val szOID_RSAES_OAEP: String = "1.2.840.113549.1.1.7"

const val szOID_RSA_MGF1: String = "1.2.840.113549.1.1.8"

const val szOID_RSA_PSPECIFIED: String = "1.2.840.113549.1.1.9"

const val szOID_RSA_SSA_PSS: String = "1.2.840.113549.1.1.10"

const val szOID_RSA_SHA256RSA: String = "1.2.840.113549.1.1.11"

const val szOID_RSA_SHA384RSA: String = "1.2.840.113549.1.1.12"

const val szOID_RSA_SHA512RSA: String = "1.2.840.113549.1.1.13"

const val szOID_RSA_DH: String = "1.2.840.113549.1.3.1"

const val szOID_RSA_data: String = "1.2.840.113549.1.7.1"

const val szOID_RSA_signedData: String = "1.2.840.113549.1.7.2"

const val szOID_RSA_envelopedData: String = "1.2.840.113549.1.7.3"

const val szOID_RSA_signEnvData: String = "1.2.840.113549.1.7.4"

const val szOID_RSA_digestedData: String = "1.2.840.113549.1.7.5"

const val szOID_RSA_hashedData: String = "1.2.840.113549.1.7.5"

const val szOID_RSA_encryptedData: String = "1.2.840.113549.1.7.6"

const val szOID_RSA_emailAddr: String = "1.2.840.113549.1.9.1"

const val szOID_RSA_unstructName: String = "1.2.840.113549.1.9.2"

const val szOID_RSA_contentType: String = "1.2.840.113549.1.9.3"

const val szOID_RSA_messageDigest: String = "1.2.840.113549.1.9.4"

const val szOID_RSA_signingTime: String = "1.2.840.113549.1.9.5"

const val szOID_RSA_counterSign: String = "1.2.840.113549.1.9.6"

const val szOID_RSA_challengePwd: String = "1.2.840.113549.1.9.7"

const val szOID_RSA_unstructAddr: String = "1.2.840.113549.1.9.8"

const val szOID_RSA_extCertAttrs: String = "1.2.840.113549.1.9.9"

const val szOID_RSA_certExtensions: String = "1.2.840.113549.1.9.14"

const val szOID_RSA_SMIMECapabilities: String = "1.2.840.113549.1.9.15"

const val szOID_RSA_preferSignedData: String = "1.2.840.113549.1.9.15.1"

const val szOID_TIMESTAMP_TOKEN: String = "1.2.840.113549.1.9.16.1.4"

const val szOID_RFC3161_counterSign: String = "1.3.6.1.4.1.311.3.3.1"

const val szOID_RFC3161v21_counterSign: String = "1.3.6.1.4.1.311.3.3.2"

const val szOID_RFC3161v21_thumbprints: String = "1.3.6.1.4.1.311.3.3.3"

const val szOID_RSA_SMIMEalg: String = "1.2.840.113549.1.9.16.3"

const val szOID_RSA_SMIMEalgESDH: String = "1.2.840.113549.1.9.16.3.5"

const val szOID_RSA_SMIMEalgCMS3DESwrap: String = "1.2.840.113549.1.9.16.3.6"

const val szOID_RSA_SMIMEalgCMSRC2wrap: String = "1.2.840.113549.1.9.16.3.7"

const val szOID_RSA_MD2: String = "1.2.840.113549.2.2"

const val szOID_RSA_MD4: String = "1.2.840.113549.2.4"

const val szOID_RSA_MD5: String = "1.2.840.113549.2.5"

const val szOID_RSA_RC2CBC: String = "1.2.840.113549.3.2"

const val szOID_RSA_RC4: String = "1.2.840.113549.3.4"

const val szOID_RSA_DES_EDE3_CBC: String = "1.2.840.113549.3.7"

const val szOID_RSA_RC5_CBCPad: String = "1.2.840.113549.3.9"

const val szOID_ANSI_X942: String = "1.2.840.10046"

const val szOID_ANSI_X942_DH: String = "1.2.840.10046.2.1"

const val szOID_X957: String = "1.2.840.10040"

const val szOID_X957_DSA: String = "1.2.840.10040.4.1"

const val szOID_X957_SHA1DSA: String = "1.2.840.10040.4.3"

const val szOID_ECC_PUBLIC_KEY: String = "1.2.840.10045.2.1"

const val szOID_ECC_CURVE_P256: String = "1.2.840.10045.3.1.7"

const val szOID_ECC_CURVE_P384: String = "1.3.132.0.34"

const val szOID_ECC_CURVE_P521: String = "1.3.132.0.35"

const val szOID_ECC_CURVE_BRAINPOOLP160R1: String = "1.3.36.3.3.2.8.1.1.1"

const val szOID_ECC_CURVE_BRAINPOOLP160T1: String = "1.3.36.3.3.2.8.1.1.2"

const val szOID_ECC_CURVE_BRAINPOOLP192R1: String = "1.3.36.3.3.2.8.1.1.3"

const val szOID_ECC_CURVE_BRAINPOOLP192T1: String = "1.3.36.3.3.2.8.1.1.4"

const val szOID_ECC_CURVE_BRAINPOOLP224R1: String = "1.3.36.3.3.2.8.1.1.5"

const val szOID_ECC_CURVE_BRAINPOOLP224T1: String = "1.3.36.3.3.2.8.1.1.6"

const val szOID_ECC_CURVE_BRAINPOOLP256R1: String = "1.3.36.3.3.2.8.1.1.7"

const val szOID_ECC_CURVE_BRAINPOOLP256T1: String = "1.3.36.3.3.2.8.1.1.8"

const val szOID_ECC_CURVE_BRAINPOOLP320R1: String = "1.3.36.3.3.2.8.1.1.9"

const val szOID_ECC_CURVE_BRAINPOOLP320T1: String = "1.3.36.3.3.2.8.1.1.10"

const val szOID_ECC_CURVE_BRAINPOOLP384R1: String = "1.3.36.3.3.2.8.1.1.11"

const val szOID_ECC_CURVE_BRAINPOOLP384T1: String = "1.3.36.3.3.2.8.1.1.12"

const val szOID_ECC_CURVE_BRAINPOOLP512R1: String = "1.3.36.3.3.2.8.1.1.13"

const val szOID_ECC_CURVE_BRAINPOOLP512T1: String = "1.3.36.3.3.2.8.1.1.14"

const val szOID_ECC_CURVE_EC192WAPI: String = "1.2.156.11235.1.1.2.1"

const val szOID_CN_ECDSA_SHA256: String = "1.2.156.11235.1.1.1"

const val szOID_ECC_CURVE_NISTP192: String = "1.2.840.10045.3.1.1"

const val szOID_ECC_CURVE_NISTP224: String = "1.3.132.0.33"

const val szOID_ECC_CURVE_NISTP256: String = "1.2.840.10045.3.1.7"

const val szOID_ECC_CURVE_NISTP384: String = "1.3.132.0.34"

const val szOID_ECC_CURVE_NISTP521: String = "1.3.132.0.35"

const val szOID_ECC_CURVE_SECP160K1: String = "1.3.132.0.9"

const val szOID_ECC_CURVE_SECP160R1: String = "1.3.132.0.8"

const val szOID_ECC_CURVE_SECP160R2: String = "1.3.132.0.30"

const val szOID_ECC_CURVE_SECP192K1: String = "1.3.132.0.31"

const val szOID_ECC_CURVE_SECP192R1: String = "1.2.840.10045.3.1.1"

const val szOID_ECC_CURVE_SECP224K1: String = "1.3.132.0.32"

const val szOID_ECC_CURVE_SECP224R1: String = "1.3.132.0.33"

const val szOID_ECC_CURVE_SECP256K1: String = "1.3.132.0.10"

const val szOID_ECC_CURVE_SECP256R1: String = "1.2.840.10045.3.1.7"

const val szOID_ECC_CURVE_SECP384R1: String = "1.3.132.0.34"

const val szOID_ECC_CURVE_SECP521R1: String = "1.3.132.0.35"

const val szOID_ECC_CURVE_WTLS7: String = "1.3.132.0.30"

const val szOID_ECC_CURVE_WTLS9: String = "2.23.43.1.4.9"

const val szOID_ECC_CURVE_WTLS12: String = "1.3.132.0.33"

const val szOID_ECC_CURVE_X962P192V1: String = "1.2.840.10045.3.1.1"

const val szOID_ECC_CURVE_X962P192V2: String = "1.2.840.10045.3.1.2"

const val szOID_ECC_CURVE_X962P192V3: String = "1.2.840.10045.3.1.3"

const val szOID_ECC_CURVE_X962P239V1: String = "1.2.840.10045.3.1.4"

const val szOID_ECC_CURVE_X962P239V2: String = "1.2.840.10045.3.1.5"

const val szOID_ECC_CURVE_X962P239V3: String = "1.2.840.10045.3.1.6"

const val szOID_ECC_CURVE_X962P256V1: String = "1.2.840.10045.3.1.7"

const val szOID_ECDSA_SHA1: String = "1.2.840.10045.4.1"

const val szOID_ECDSA_SPECIFIED: String = "1.2.840.10045.4.3"

const val szOID_ECDSA_SHA256: String = "1.2.840.10045.4.3.2"

const val szOID_ECDSA_SHA384: String = "1.2.840.10045.4.3.3"

const val szOID_ECDSA_SHA512: String = "1.2.840.10045.4.3.4"

const val szOID_NIST_AES128_CBC: String = "2.16.840.1.101.3.4.1.2"

const val szOID_NIST_AES192_CBC: String = "2.16.840.1.101.3.4.1.22"

const val szOID_NIST_AES256_CBC: String = "2.16.840.1.101.3.4.1.42"

const val szOID_NIST_AES128_WRAP: String = "2.16.840.1.101.3.4.1.5"

const val szOID_NIST_AES192_WRAP: String = "2.16.840.1.101.3.4.1.25"

const val szOID_NIST_AES256_WRAP: String = "2.16.840.1.101.3.4.1.45"

const val szOID_DH_SINGLE_PASS_STDDH_SHA1_KDF: String = "1.3.133.16.840.63.0.2"

const val szOID_DH_SINGLE_PASS_STDDH_SHA256_KDF: String = "1.3.132.1.11.1"

const val szOID_DH_SINGLE_PASS_STDDH_SHA384_KDF: String = "1.3.132.1.11.2"

const val szOID_DS: String = "2.5"

const val szOID_DSALG: String = "2.5.8"

const val szOID_DSALG_CRPT: String = "2.5.8.1"

const val szOID_DSALG_HASH: String = "2.5.8.2"

const val szOID_DSALG_SIGN: String = "2.5.8.3"

const val szOID_DSALG_RSA: String = "2.5.8.1.1"

const val szOID_OIW: String = "1.3.14"

const val szOID_OIWSEC: String = "1.3.14.3.2"

const val szOID_OIWSEC_md4RSA: String = "1.3.14.3.2.2"

const val szOID_OIWSEC_md5RSA: String = "1.3.14.3.2.3"

const val szOID_OIWSEC_md4RSA2: String = "1.3.14.3.2.4"

const val szOID_OIWSEC_desECB: String = "1.3.14.3.2.6"

const val szOID_OIWSEC_desCBC: String = "1.3.14.3.2.7"

const val szOID_OIWSEC_desOFB: String = "1.3.14.3.2.8"

const val szOID_OIWSEC_desCFB: String = "1.3.14.3.2.9"

const val szOID_OIWSEC_desMAC: String = "1.3.14.3.2.10"

const val szOID_OIWSEC_rsaSign: String = "1.3.14.3.2.11"

const val szOID_OIWSEC_dsa: String = "1.3.14.3.2.12"

const val szOID_OIWSEC_shaDSA: String = "1.3.14.3.2.13"

const val szOID_OIWSEC_mdc2RSA: String = "1.3.14.3.2.14"

const val szOID_OIWSEC_shaRSA: String = "1.3.14.3.2.15"

const val szOID_OIWSEC_dhCommMod: String = "1.3.14.3.2.16"

const val szOID_OIWSEC_desEDE: String = "1.3.14.3.2.17"

const val szOID_OIWSEC_sha: String = "1.3.14.3.2.18"

const val szOID_OIWSEC_mdc2: String = "1.3.14.3.2.19"

const val szOID_OIWSEC_dsaComm: String = "1.3.14.3.2.20"

const val szOID_OIWSEC_dsaCommSHA: String = "1.3.14.3.2.21"

const val szOID_OIWSEC_rsaXchg: String = "1.3.14.3.2.22"

const val szOID_OIWSEC_keyHashSeal: String = "1.3.14.3.2.23"

const val szOID_OIWSEC_md2RSASign: String = "1.3.14.3.2.24"

const val szOID_OIWSEC_md5RSASign: String = "1.3.14.3.2.25"

const val szOID_OIWSEC_sha1: String = "1.3.14.3.2.26"

const val szOID_OIWSEC_dsaSHA1: String = "1.3.14.3.2.27"

const val szOID_OIWSEC_dsaCommSHA1: String = "1.3.14.3.2.28"

const val szOID_OIWSEC_sha1RSASign: String = "1.3.14.3.2.29"

const val szOID_OIWDIR: String = "1.3.14.7.2"

const val szOID_OIWDIR_CRPT: String = "1.3.14.7.2.1"

const val szOID_OIWDIR_HASH: String = "1.3.14.7.2.2"

const val szOID_OIWDIR_SIGN: String = "1.3.14.7.2.3"

const val szOID_OIWDIR_md2: String = "1.3.14.7.2.2.1"

const val szOID_OIWDIR_md2RSA: String = "1.3.14.7.2.3.1"

const val szOID_INFOSEC: String = "2.16.840.1.101.2.1"

const val szOID_INFOSEC_sdnsSignature: String = "2.16.840.1.101.2.1.1.1"

const val szOID_INFOSEC_mosaicSignature: String = "2.16.840.1.101.2.1.1.2"

const val szOID_INFOSEC_sdnsConfidentiality: String = "2.16.840.1.101.2.1.1.3"

const val szOID_INFOSEC_mosaicConfidentiality: String = "2.16.840.1.101.2.1.1.4"

const val szOID_INFOSEC_sdnsIntegrity: String = "2.16.840.1.101.2.1.1.5"

const val szOID_INFOSEC_mosaicIntegrity: String = "2.16.840.1.101.2.1.1.6"

const val szOID_INFOSEC_sdnsTokenProtection: String = "2.16.840.1.101.2.1.1.7"

const val szOID_INFOSEC_mosaicTokenProtection: String = "2.16.840.1.101.2.1.1.8"

const val szOID_INFOSEC_sdnsKeyManagement: String = "2.16.840.1.101.2.1.1.9"

const val szOID_INFOSEC_mosaicKeyManagement: String = "2.16.840.1.101.2.1.1.10"

const val szOID_INFOSEC_sdnsKMandSig: String = "2.16.840.1.101.2.1.1.11"

const val szOID_INFOSEC_mosaicKMandSig: String = "2.16.840.1.101.2.1.1.12"

const val szOID_INFOSEC_SuiteASignature: String = "2.16.840.1.101.2.1.1.13"

const val szOID_INFOSEC_SuiteAConfidentiality: String = "2.16.840.1.101.2.1.1.14"

const val szOID_INFOSEC_SuiteAIntegrity: String = "2.16.840.1.101.2.1.1.15"

const val szOID_INFOSEC_SuiteATokenProtection: String = "2.16.840.1.101.2.1.1.16"

const val szOID_INFOSEC_SuiteAKeyManagement: String = "2.16.840.1.101.2.1.1.17"

const val szOID_INFOSEC_SuiteAKMandSig: String = "2.16.840.1.101.2.1.1.18"

const val szOID_INFOSEC_mosaicUpdatedSig: String = "2.16.840.1.101.2.1.1.19"

const val szOID_INFOSEC_mosaicKMandUpdSig: String = "2.16.840.1.101.2.1.1.20"

const val szOID_INFOSEC_mosaicUpdatedInteg: String = "2.16.840.1.101.2.1.1.21"

const val szOID_NIST_sha256: String = "2.16.840.1.101.3.4.2.1"

const val szOID_NIST_sha384: String = "2.16.840.1.101.3.4.2.2"

const val szOID_NIST_sha512: String = "2.16.840.1.101.3.4.2.3"

const val szOID_NIST_shake128: String = "2.16.840.1.101.3.4.2.11"

const val szOID_NIST_shake256: String = "2.16.840.1.101.3.4.2.12"

const val szOID_NIST_ml_dsa_44: String = "2.16.840.1.101.3.4.3.17"

const val szOID_NIST_ml_dsa_65: String = "2.16.840.1.101.3.4.3.18"

const val szOID_NIST_ml_dsa_87: String = "2.16.840.1.101.3.4.3.19"

const val szOID_NIST_hash_ml_dsa_44_with_sha512: String = "2.16.840.1.101.3.4.3.32"

const val szOID_NIST_hash_ml_dsa_65_with_sha512: String = "2.16.840.1.101.3.4.3.33"

const val szOID_NIST_hash_ml_dsa_87_with_sha512: String = "2.16.840.1.101.3.4.3.34"

const val szOID_NIST_ml_kem_512: String = "2.16.840.1.101.3.4.4.1"

const val szOID_NIST_ml_kem_768: String = "2.16.840.1.101.3.4.4.2"

const val szOID_NIST_ml_kem_1024: String = "2.16.840.1.101.3.4.4.3"

const val szOID_NIST_slh_dsa_sha2_128s: String = "2.16.840.1.101.3.4.3.20"

const val szOID_NIST_slh_dsa_sha2_128f: String = "2.16.840.1.101.3.4.3.21"

const val szOID_NIST_slh_dsa_sha2_192s: String = "2.16.840.1.101.3.4.3.22"

const val szOID_NIST_slh_dsa_sha2_192f: String = "2.16.840.1.101.3.4.3.23"

const val szOID_NIST_slh_dsa_sha2_256s: String = "2.16.840.1.101.3.4.3.24"

const val szOID_NIST_slh_dsa_sha2_256f: String = "2.16.840.1.101.3.4.3.25"

const val szOID_NIST_slh_dsa_shake_128s: String = "2.16.840.1.101.3.4.3.26"

const val szOID_NIST_slh_dsa_shake_128f: String = "2.16.840.1.101.3.4.3.27"

const val szOID_NIST_slh_dsa_shake_192s: String = "2.16.840.1.101.3.4.3.28"

const val szOID_NIST_slh_dsa_shake_192f: String = "2.16.840.1.101.3.4.3.29"

const val szOID_NIST_slh_dsa_shake_256s: String = "2.16.840.1.101.3.4.3.30"

const val szOID_NIST_slh_dsa_shake_256f: String = "2.16.840.1.101.3.4.3.31"

const val szOID_NIST_hash_slh_dsa_sha2_128s_with_sha256: String = "2.16.840.1.101.3.4.3.35"

const val szOID_NIST_hash_slh_dsa_sha2_128f_with_sha256: String = "2.16.840.1.101.3.4.3.36"

const val szOID_NIST_hash_slh_dsa_sha2_192s_with_sha512: String = "2.16.840.1.101.3.4.3.37"

const val szOID_NIST_hash_slh_dsa_sha2_192f_with_sha512: String = "2.16.840.1.101.3.4.3.38"

const val szOID_NIST_hash_slh_dsa_sha2_256s_with_sha512: String = "2.16.840.1.101.3.4.3.39"

const val szOID_NIST_hash_slh_dsa_sha2_256f_with_sha512: String = "2.16.840.1.101.3.4.3.40"

const val szOID_NIST_hash_slh_dsa_shake_128s_with_shake128: String = "2.16.840.1.101.3.4.3.41"

const val szOID_NIST_hash_slh_dsa_shake_128f_with_shake128: String = "2.16.840.1.101.3.4.3.42"

const val szOID_NIST_hash_slh_dsa_shake_192s_with_shake256: String = "2.16.840.1.101.3.4.3.43"

const val szOID_NIST_hash_slh_dsa_shake_192f_with_shake256: String = "2.16.840.1.101.3.4.3.44"

const val szOID_NIST_hash_slh_dsa_shake_256s_with_shake256: String = "2.16.840.1.101.3.4.3.45"

const val szOID_NIST_hash_slh_dsa_shake_256f_with_shake256: String = "2.16.840.1.101.3.4.3.46"

const val szOID_COMMON_NAME: String = "2.5.4.3"

const val szOID_SUR_NAME: String = "2.5.4.4"

const val szOID_DEVICE_SERIAL_NUMBER: String = "2.5.4.5"

const val szOID_COUNTRY_NAME: String = "2.5.4.6"

const val szOID_LOCALITY_NAME: String = "2.5.4.7"

const val szOID_STATE_OR_PROVINCE_NAME: String = "2.5.4.8"

const val szOID_STREET_ADDRESS: String = "2.5.4.9"

const val szOID_ORGANIZATION_NAME: String = "2.5.4.10"

const val szOID_ORGANIZATIONAL_UNIT_NAME: String = "2.5.4.11"

const val szOID_TITLE: String = "2.5.4.12"

const val szOID_DESCRIPTION: String = "2.5.4.13"

const val szOID_SEARCH_GUIDE: String = "2.5.4.14"

const val szOID_BUSINESS_CATEGORY: String = "2.5.4.15"

const val szOID_POSTAL_ADDRESS: String = "2.5.4.16"

const val szOID_POSTAL_CODE: String = "2.5.4.17"

const val szOID_POST_OFFICE_BOX: String = "2.5.4.18"

const val szOID_PHYSICAL_DELIVERY_OFFICE_NAME: String = "2.5.4.19"

const val szOID_TELEPHONE_NUMBER: String = "2.5.4.20"

const val szOID_TELEX_NUMBER: String = "2.5.4.21"

const val szOID_TELETEXT_TERMINAL_IDENTIFIER: String = "2.5.4.22"

const val szOID_FACSIMILE_TELEPHONE_NUMBER: String = "2.5.4.23"

const val szOID_X21_ADDRESS: String = "2.5.4.24"

const val szOID_INTERNATIONAL_ISDN_NUMBER: String = "2.5.4.25"

const val szOID_REGISTERED_ADDRESS: String = "2.5.4.26"

const val szOID_DESTINATION_INDICATOR: String = "2.5.4.27"

const val szOID_PREFERRED_DELIVERY_METHOD: String = "2.5.4.28"

const val szOID_PRESENTATION_ADDRESS: String = "2.5.4.29"

const val szOID_SUPPORTED_APPLICATION_CONTEXT: String = "2.5.4.30"

const val szOID_MEMBER: String = "2.5.4.31"

const val szOID_OWNER: String = "2.5.4.32"

const val szOID_ROLE_OCCUPANT: String = "2.5.4.33"

const val szOID_SEE_ALSO: String = "2.5.4.34"

const val szOID_USER_PASSWORD: String = "2.5.4.35"

const val szOID_USER_CERTIFICATE: String = "2.5.4.36"

const val szOID_CA_CERTIFICATE: String = "2.5.4.37"

const val szOID_AUTHORITY_REVOCATION_LIST: String = "2.5.4.38"

const val szOID_CERTIFICATE_REVOCATION_LIST: String = "2.5.4.39"

const val szOID_CROSS_CERTIFICATE_PAIR: String = "2.5.4.40"

const val szOID_GIVEN_NAME: String = "2.5.4.42"

const val szOID_INITIALS: String = "2.5.4.43"

const val szOID_DN_QUALIFIER: String = "2.5.4.46"

const val szOID_DOMAIN_COMPONENT: String = "0.9.2342.19200300.100.1.25"

const val szOID_PKCS_12_FRIENDLY_NAME_ATTR: String = "1.2.840.113549.1.9.20"

const val szOID_PKCS_12_LOCAL_KEY_ID: String = "1.2.840.113549.1.9.21"

const val szOID_PKCS_12_KEY_PROVIDER_NAME_ATTR: String = "1.3.6.1.4.1.311.17.1"

const val szOID_LOCAL_MACHINE_KEYSET: String = "1.3.6.1.4.1.311.17.2"

const val szOID_PKCS_12_EXTENDED_ATTRIBUTES: String = "1.3.6.1.4.1.311.17.3"

const val szOID_PKCS_12_PROTECTED_PASSWORD_SECRET_BAG_TYPE_ID: String = "1.3.6.1.4.1.311.17.4"

const val szOID_KEYID_RDN: String = "1.3.6.1.4.1.311.10.7.1"

const val szOID_EV_RDN_LOCALE: String = "1.3.6.1.4.1.311.60.2.1.1"

const val szOID_EV_RDN_STATE_OR_PROVINCE: String = "1.3.6.1.4.1.311.60.2.1.2"

const val szOID_EV_RDN_COUNTRY: String = "1.3.6.1.4.1.311.60.2.1.3"

const val CERT_RDN_TYPE_MASK: UInt = 0xffu

const val CERT_RDN_FLAGS_MASK: UInt = 0xff000000u

const val CERT_RDN_ENABLE_T61_UNICODE_FLAG: UInt = 0x80000000u

const val CERT_RDN_ENABLE_UTF8_UNICODE_FLAG: UInt = 0x20000000u

const val CERT_RDN_FORCE_UTF8_UNICODE_FLAG: UInt = 0x10000000u

const val CERT_RDN_DISABLE_CHECK_TYPE_FLAG: UInt = 0x40000000u

const val CERT_RDN_DISABLE_IE4_UTF8_FLAG: UInt = 0x1000000u

const val CERT_RDN_ENABLE_PUNYCODE_FLAG: UInt = 0x2000000u

const val CERT_RSA_PUBLIC_KEY_OBJID: String = "1.2.840.113549.1.1.1"

const val CERT_DEFAULT_OID_PUBLIC_KEY_SIGN: String = "1.2.840.113549.1.1.1"

const val CERT_DEFAULT_OID_PUBLIC_KEY_XCHG: String = "1.2.840.113549.1.1.1"

const val CRYPT_ECC_PRIVATE_KEY_INFO_v1: UInt = 0x1u

const val CERT_V1: UInt = 0x0u

const val CERT_V2: UInt = 0x1u

const val CERT_V3: UInt = 0x2u

const val CERT_INFO_VERSION_FLAG: UInt = 0x1u

const val CERT_INFO_SERIAL_NUMBER_FLAG: UInt = 0x2u

const val CERT_INFO_SIGNATURE_ALGORITHM_FLAG: UInt = 0x3u

const val CERT_INFO_ISSUER_FLAG: UInt = 0x4u

const val CERT_INFO_NOT_BEFORE_FLAG: UInt = 0x5u

const val CERT_INFO_NOT_AFTER_FLAG: UInt = 0x6u

const val CERT_INFO_SUBJECT_FLAG: UInt = 0x7u

const val CERT_INFO_SUBJECT_PUBLIC_KEY_INFO_FLAG: UInt = 0x8u

const val CERT_INFO_ISSUER_UNIQUE_ID_FLAG: UInt = 0x9u

const val CERT_INFO_SUBJECT_UNIQUE_ID_FLAG: UInt = 0xau

const val CERT_INFO_EXTENSION_FLAG: UInt = 0xbu

const val CRL_V1: UInt = 0x0u

const val CRL_V2: UInt = 0x1u

const val CERT_BUNDLE_CERTIFICATE: UInt = 0x0u

const val CERT_BUNDLE_CRL: UInt = 0x1u

const val CERT_REQUEST_V1: UInt = 0x0u

const val CERT_KEYGEN_REQUEST_V1: UInt = 0x0u

const val CTL_V1: UInt = 0x0u

const val CERT_ENCODING_TYPE_MASK: UInt = 0xffffu

const val CMSG_ENCODING_TYPE_MASK: UInt = 0xffff0000u

const val CRYPT_ASN_ENCODING: UInt = 0x1u

const val CRYPT_NDR_ENCODING: UInt = 0x2u

const val X509_NDR_ENCODING: UInt = 0x2u

const val PKCS_7_NDR_ENCODING: UInt = 0x20000u

const val CRYPT_FORMAT_STR_MULTI_LINE: UInt = 0x1u

const val CRYPT_FORMAT_STR_NO_HEX: UInt = 0x10u

const val CRYPT_FORMAT_SIMPLE: UInt = 0x1u

const val CRYPT_FORMAT_X509: UInt = 0x2u

const val CRYPT_FORMAT_OID: UInt = 0x4u

const val CRYPT_FORMAT_RDN_SEMICOLON: UInt = 0x100u

const val CRYPT_FORMAT_RDN_CRLF: UInt = 0x200u

const val CRYPT_FORMAT_RDN_UNQUOTE: UInt = 0x400u

const val CRYPT_FORMAT_RDN_REVERSE: UInt = 0x800u

const val CRYPT_FORMAT_COMMA: UInt = 0x1000u

const val CRYPT_FORMAT_SEMICOLON: UInt = 0x100u

const val CRYPT_FORMAT_CRLF: UInt = 0x200u

const val CRYPT_ENCODE_NO_SIGNATURE_BYTE_REVERSAL_FLAG: UInt = 0x8u

const val CRYPT_UNICODE_NAME_ENCODE_FORCE_UTF8_UNICODE_FLAG: UInt = 0x10000000u

const val CRYPT_SORTED_CTL_ENCODE_HASHED_SUBJECT_IDENTIFIER_FLAG: UInt = 0x10000u

const val CRYPT_ENCODE_ENABLE_UTF8PERCENT_FLAG: UInt = 0x40000u

const val CRYPT_DECODE_NOCOPY_FLAG: UInt = 0x1u

const val CRYPT_DECODE_TO_BE_SIGNED_FLAG: UInt = 0x2u

const val CRYPT_DECODE_SHARE_OID_STRING_FLAG: UInt = 0x4u

const val CRYPT_DECODE_NO_SIGNATURE_BYTE_REVERSAL_FLAG: UInt = 0x8u

const val CRYPT_DECODE_ALLOC_FLAG: UInt = 0x8000u

const val CRYPT_UNICODE_NAME_DECODE_DISABLE_IE4_UTF8_FLAG: UInt = 0x1000000u

const val CRYPT_DECODE_ENABLE_PUNYCODE_FLAG: UInt = 0x2000000u

const val CRYPT_DECODE_ENABLE_UTF8PERCENT_FLAG: UInt = 0x4000000u

const val CRYPT_ENCODE_DECODE_NONE: UInt = 0x0u

val X509_CERT: COpaquePointer? get() = (1L).toCPointer()

val X509_CERT_TO_BE_SIGNED: COpaquePointer? get() = (2L).toCPointer()

val X509_CERT_CRL_TO_BE_SIGNED: COpaquePointer? get() = (3L).toCPointer()

val X509_CERT_REQUEST_TO_BE_SIGNED: COpaquePointer? get() = (4L).toCPointer()

val X509_NAME_VALUE: COpaquePointer? get() = (6L).toCPointer()

val X509_PUBLIC_KEY_INFO: COpaquePointer? get() = (8L).toCPointer()

val X509_EXTENSIONS: COpaquePointer? get() = (5L).toCPointer()

val X509_NAME: COpaquePointer? get() = (7L).toCPointer()

val WINCRYPT_X509_EXTENSIONS: COpaquePointer? get() = (5L).toCPointer()

val WINCRYPT_X509_NAME: COpaquePointer? get() = (7L).toCPointer()

val X509_AUTHORITY_KEY_ID: COpaquePointer? get() = (9L).toCPointer()

val X509_KEY_ATTRIBUTES: COpaquePointer? get() = (10L).toCPointer()

val X509_KEY_USAGE_RESTRICTION: COpaquePointer? get() = (11L).toCPointer()

val X509_ALTERNATE_NAME: COpaquePointer? get() = (12L).toCPointer()

val X509_BASIC_CONSTRAINTS: COpaquePointer? get() = (13L).toCPointer()

val X509_KEY_USAGE: COpaquePointer? get() = (14L).toCPointer()

val X509_BASIC_CONSTRAINTS2: COpaquePointer? get() = (15L).toCPointer()

val X509_CERT_POLICIES: COpaquePointer? get() = (16L).toCPointer()

val PKCS_UTC_TIME: COpaquePointer? get() = (17L).toCPointer()

val PKCS_TIME_REQUEST: COpaquePointer? get() = (18L).toCPointer()

val RSA_CSP_PUBLICKEYBLOB: COpaquePointer? get() = (19L).toCPointer()

val X509_UNICODE_NAME: COpaquePointer? get() = (20L).toCPointer()

val X509_KEYGEN_REQUEST_TO_BE_SIGNED: COpaquePointer? get() = (21L).toCPointer()

val PKCS_ATTRIBUTE: COpaquePointer? get() = (22L).toCPointer()

val PKCS_CONTENT_INFO_SEQUENCE_OF_ANY: COpaquePointer? get() = (23L).toCPointer()

val X509_UNICODE_NAME_VALUE: COpaquePointer? get() = (24L).toCPointer()

const val X509_ANY_STRING: Int = 6

const val X509_UNICODE_ANY_STRING: Int = 24

val X509_OCTET_STRING: COpaquePointer? get() = (25L).toCPointer()

val X509_BITS: COpaquePointer? get() = (26L).toCPointer()

val X509_INTEGER: COpaquePointer? get() = (27L).toCPointer()

val X509_MULTI_BYTE_INTEGER: COpaquePointer? get() = (28L).toCPointer()

val X509_ENUMERATED: COpaquePointer? get() = (29L).toCPointer()

val X509_CHOICE_OF_TIME: COpaquePointer? get() = (30L).toCPointer()

val X509_AUTHORITY_KEY_ID2: COpaquePointer? get() = (31L).toCPointer()

val X509_AUTHORITY_INFO_ACCESS: COpaquePointer? get() = (32L).toCPointer()

const val X509_SUBJECT_INFO_ACCESS: Int = 32

const val X509_CRL_REASON_CODE: Int = 29

val PKCS_CONTENT_INFO: COpaquePointer? get() = (33L).toCPointer()

val X509_SEQUENCE_OF_ANY: COpaquePointer? get() = (34L).toCPointer()

val X509_CRL_DIST_POINTS: COpaquePointer? get() = (35L).toCPointer()

val X509_ENHANCED_KEY_USAGE: COpaquePointer? get() = (36L).toCPointer()

val PKCS_CTL: COpaquePointer? get() = (37L).toCPointer()

val X509_MULTI_BYTE_UINT: COpaquePointer? get() = (38L).toCPointer()

const val X509_DSS_PUBLICKEY: Int = 38

val X509_DSS_PARAMETERS: COpaquePointer? get() = (39L).toCPointer()

val X509_DSS_SIGNATURE: COpaquePointer? get() = (40L).toCPointer()

val PKCS_RC2_CBC_PARAMETERS: COpaquePointer? get() = (41L).toCPointer()

val PKCS_SMIME_CAPABILITIES: COpaquePointer? get() = (42L).toCPointer()

val X509_QC_STATEMENTS_EXT: COpaquePointer? get() = (42L).toCPointer()

val PKCS_RSA_PRIVATE_KEY: COpaquePointer? get() = (43L).toCPointer()

val PKCS_PRIVATE_KEY_INFO: COpaquePointer? get() = (44L).toCPointer()

val PKCS_ENCRYPTED_PRIVATE_KEY_INFO: COpaquePointer? get() = (45L).toCPointer()

val X509_PKIX_POLICY_QUALIFIER_USERNOTICE: COpaquePointer? get() = (46L).toCPointer()

const val X509_DH_PUBLICKEY: Int = 38

val X509_DH_PARAMETERS: COpaquePointer? get() = (47L).toCPointer()

val PKCS_ATTRIBUTES: COpaquePointer? get() = (48L).toCPointer()

val PKCS_SORTED_CTL: COpaquePointer? get() = (49L).toCPointer()

val X509_ECC_SIGNATURE: COpaquePointer? get() = (47L).toCPointer()

val X942_DH_PARAMETERS: COpaquePointer? get() = (50L).toCPointer()

val X509_BITS_WITHOUT_TRAILING_ZEROES: COpaquePointer? get() = (51L).toCPointer()

val X942_OTHER_INFO: COpaquePointer? get() = (52L).toCPointer()

val X509_CERT_PAIR: COpaquePointer? get() = (53L).toCPointer()

val X509_ISSUING_DIST_POINT: COpaquePointer? get() = (54L).toCPointer()

val X509_NAME_CONSTRAINTS: COpaquePointer? get() = (55L).toCPointer()

val X509_POLICY_MAPPINGS: COpaquePointer? get() = (56L).toCPointer()

val X509_POLICY_CONSTRAINTS: COpaquePointer? get() = (57L).toCPointer()

val X509_CROSS_CERT_DIST_POINTS: COpaquePointer? get() = (58L).toCPointer()

val CMC_DATA: COpaquePointer? get() = (59L).toCPointer()

val CMC_RESPONSE: COpaquePointer? get() = (60L).toCPointer()

val CMC_STATUS: COpaquePointer? get() = (61L).toCPointer()

val CMC_ADD_EXTENSIONS: COpaquePointer? get() = (62L).toCPointer()

val CMC_ADD_ATTRIBUTES: COpaquePointer? get() = (63L).toCPointer()

val X509_CERTIFICATE_TEMPLATE: COpaquePointer? get() = (64L).toCPointer()

val OCSP_SIGNED_REQUEST: COpaquePointer? get() = (65L).toCPointer()

val OCSP_BASIC_SIGNED_RESPONSE: COpaquePointer? get() = (68L).toCPointer()

val OCSP_BASIC_RESPONSE: COpaquePointer? get() = (69L).toCPointer()

val OCSP_REQUEST: COpaquePointer? get() = (66L).toCPointer()

val OCSP_RESPONSE: COpaquePointer? get() = (67L).toCPointer()

val WINCRYPT_OCSP_REQUEST: COpaquePointer? get() = (66L).toCPointer()

val WINCRYPT_OCSP_RESPONSE: COpaquePointer? get() = (67L).toCPointer()

val X509_LOGOTYPE_EXT: COpaquePointer? get() = (70L).toCPointer()

val X509_BIOMETRIC_EXT: COpaquePointer? get() = (71L).toCPointer()

val CNG_RSA_PUBLIC_KEY_BLOB: COpaquePointer? get() = (72L).toCPointer()

val X509_OBJECT_IDENTIFIER: COpaquePointer? get() = (73L).toCPointer()

val X509_ALGORITHM_IDENTIFIER: COpaquePointer? get() = (74L).toCPointer()

val PKCS_RSA_SSA_PSS_PARAMETERS: COpaquePointer? get() = (75L).toCPointer()

val PKCS_RSAES_OAEP_PARAMETERS: COpaquePointer? get() = (76L).toCPointer()

val ECC_CMS_SHARED_INFO: COpaquePointer? get() = (77L).toCPointer()

val TIMESTAMP_REQUEST: COpaquePointer? get() = (78L).toCPointer()

val TIMESTAMP_RESPONSE: COpaquePointer? get() = (79L).toCPointer()

val TIMESTAMP_INFO: COpaquePointer? get() = (80L).toCPointer()

val X509_CERT_BUNDLE: COpaquePointer? get() = (81L).toCPointer()

val X509_ECC_PRIVATE_KEY: COpaquePointer? get() = (82L).toCPointer()

val CNG_RSA_PRIVATE_KEY_BLOB: COpaquePointer? get() = (83L).toCPointer()

val X509_SUBJECT_DIR_ATTRS: COpaquePointer? get() = (84L).toCPointer()

val X509_ECC_PARAMETERS: COpaquePointer? get() = (85L).toCPointer()

val PKCS7_SIGNER_INFO: COpaquePointer? get() = (500L).toCPointer()

val WINCRYPT_PKCS7_SIGNER_INFO: COpaquePointer? get() = (500L).toCPointer()

val CMS_SIGNER_INFO: COpaquePointer? get() = (501L).toCPointer()

const val szOID_AUTHORITY_KEY_IDENTIFIER: String = "2.5.29.1"

const val szOID_KEY_ATTRIBUTES: String = "2.5.29.2"

const val szOID_CERT_POLICIES_95: String = "2.5.29.3"

const val szOID_KEY_USAGE_RESTRICTION: String = "2.5.29.4"

const val szOID_SUBJECT_ALT_NAME: String = "2.5.29.7"

const val szOID_ISSUER_ALT_NAME: String = "2.5.29.8"

const val szOID_BASIC_CONSTRAINTS: String = "2.5.29.10"

const val szOID_KEY_USAGE: String = "2.5.29.15"

const val szOID_PRIVATEKEY_USAGE_PERIOD: String = "2.5.29.16"

const val szOID_BASIC_CONSTRAINTS2: String = "2.5.29.19"

const val szOID_CERT_POLICIES: String = "2.5.29.32"

const val szOID_ANY_CERT_POLICY: String = "2.5.29.32.0"

const val szOID_INHIBIT_ANY_POLICY: String = "2.5.29.54"

const val szOID_AUTHORITY_KEY_IDENTIFIER2: String = "2.5.29.35"

const val szOID_SUBJECT_KEY_IDENTIFIER: String = "2.5.29.14"

const val szOID_SUBJECT_ALT_NAME2: String = "2.5.29.17"

const val szOID_ISSUER_ALT_NAME2: String = "2.5.29.18"

const val szOID_CRL_REASON_CODE: String = "2.5.29.21"

const val szOID_REASON_CODE_HOLD: String = "2.5.29.23"

const val szOID_CRL_DIST_POINTS: String = "2.5.29.31"

const val szOID_ENHANCED_KEY_USAGE: String = "2.5.29.37"

const val szOID_ANY_ENHANCED_KEY_USAGE: String = "2.5.29.37.0"

const val szOID_CRL_NUMBER: String = "2.5.29.20"

const val szOID_DELTA_CRL_INDICATOR: String = "2.5.29.27"

const val szOID_ISSUING_DIST_POINT: String = "2.5.29.28"

const val szOID_FRESHEST_CRL: String = "2.5.29.46"

const val szOID_NAME_CONSTRAINTS: String = "2.5.29.30"

const val szOID_POLICY_MAPPINGS: String = "2.5.29.33"

const val szOID_LEGACY_POLICY_MAPPINGS: String = "2.5.29.5"

const val szOID_POLICY_CONSTRAINTS: String = "2.5.29.36"

const val szOID_RENEWAL_CERTIFICATE: String = "1.3.6.1.4.1.311.13.1"

const val szOID_ENROLLMENT_NAME_VALUE_PAIR: String = "1.3.6.1.4.1.311.13.2.1"

const val szOID_ENROLLMENT_CSP_PROVIDER: String = "1.3.6.1.4.1.311.13.2.2"

const val szOID_OS_VERSION: String = "1.3.6.1.4.1.311.13.2.3"

const val szOID_ENROLLMENT_AGENT: String = "1.3.6.1.4.1.311.20.2.1"

const val szOID_PKIX: String = "1.3.6.1.5.5.7"

const val szOID_PKIX_PE: String = "1.3.6.1.5.5.7.1"

const val szOID_AUTHORITY_INFO_ACCESS: String = "1.3.6.1.5.5.7.1.1"

const val szOID_SUBJECT_INFO_ACCESS: String = "1.3.6.1.5.5.7.1.11"

const val szOID_BIOMETRIC_EXT: String = "1.3.6.1.5.5.7.1.2"

const val szOID_QC_STATEMENTS_EXT: String = "1.3.6.1.5.5.7.1.3"

const val szOID_LOGOTYPE_EXT: String = "1.3.6.1.5.5.7.1.12"

const val szOID_TLS_FEATURES_EXT: String = "1.3.6.1.5.5.7.1.24"

const val szOID_CERT_EXTENSIONS: String = "1.3.6.1.4.1.311.2.1.14"

const val szOID_NEXT_UPDATE_LOCATION: String = "1.3.6.1.4.1.311.10.2"

const val szOID_REMOVE_CERTIFICATE: String = "1.3.6.1.4.1.311.10.8.1"

const val szOID_CROSS_CERT_DIST_POINTS: String = "1.3.6.1.4.1.311.10.9.1"

const val szOID_CTL: String = "1.3.6.1.4.1.311.10.1"

const val szOID_SORTED_CTL: String = "1.3.6.1.4.1.311.10.1.1"

const val szOID_SERIALIZED: String = "1.3.6.1.4.1.311.10.3.3.1"

const val szOID_NT_PRINCIPAL_NAME: String = "1.3.6.1.4.1.311.20.2.3"

const val szOID_INTERNATIONALIZED_EMAIL_ADDRESS: String = "1.3.6.1.4.1.311.20.2.4"

const val szOID_PRODUCT_UPDATE: String = "1.3.6.1.4.1.311.31.1"

const val szOID_ANY_APPLICATION_POLICY: String = "1.3.6.1.4.1.311.10.12.1"

const val szOID_AUTO_ENROLL_CTL_USAGE: String = "1.3.6.1.4.1.311.20.1"

const val szOID_ENROLL_CERTTYPE_EXTENSION: String = "1.3.6.1.4.1.311.20.2"

const val szOID_CERT_MANIFOLD: String = "1.3.6.1.4.1.311.20.3"

const val szOID_CERTSRV_CA_VERSION: String = "1.3.6.1.4.1.311.21.1"

const val szOID_CERTSRV_PREVIOUS_CERT_HASH: String = "1.3.6.1.4.1.311.21.2"

const val szOID_CRL_VIRTUAL_BASE: String = "1.3.6.1.4.1.311.21.3"

const val szOID_CRL_NEXT_PUBLISH: String = "1.3.6.1.4.1.311.21.4"

const val szOID_KP_CA_EXCHANGE: String = "1.3.6.1.4.1.311.21.5"

const val szOID_KP_PRIVACY_CA: String = "1.3.6.1.4.1.311.21.36"

const val szOID_KP_KEY_RECOVERY_AGENT: String = "1.3.6.1.4.1.311.21.6"

const val szOID_CERTIFICATE_TEMPLATE: String = "1.3.6.1.4.1.311.21.7"

const val szOID_ENTERPRISE_OID_ROOT: String = "1.3.6.1.4.1.311.21.8"

const val szOID_RDN_DUMMY_SIGNER: String = "1.3.6.1.4.1.311.21.9"

const val szOID_APPLICATION_CERT_POLICIES: String = "1.3.6.1.4.1.311.21.10"

const val szOID_APPLICATION_POLICY_MAPPINGS: String = "1.3.6.1.4.1.311.21.11"

const val szOID_APPLICATION_POLICY_CONSTRAINTS: String = "1.3.6.1.4.1.311.21.12"

const val szOID_ARCHIVED_KEY_ATTR: String = "1.3.6.1.4.1.311.21.13"

const val szOID_CRL_SELF_CDP: String = "1.3.6.1.4.1.311.21.14"

const val szOID_REQUIRE_CERT_CHAIN_POLICY: String = "1.3.6.1.4.1.311.21.15"

const val szOID_ARCHIVED_KEY_CERT_HASH: String = "1.3.6.1.4.1.311.21.16"

const val szOID_ISSUED_CERT_HASH: String = "1.3.6.1.4.1.311.21.17"

const val szOID_DS_EMAIL_REPLICATION: String = "1.3.6.1.4.1.311.21.19"

const val szOID_REQUEST_CLIENT_INFO: String = "1.3.6.1.4.1.311.21.20"

const val szOID_ENCRYPTED_KEY_HASH: String = "1.3.6.1.4.1.311.21.21"

const val szOID_CERTSRV_CROSSCA_VERSION: String = "1.3.6.1.4.1.311.21.22"

const val szOID_NTDS_REPLICATION: String = "1.3.6.1.4.1.311.25.1"

const val szOID_NTDS_CA_SECURITY_EXT: String = "1.3.6.1.4.1.311.25.2"

const val szOID_NTDS_OBJECTSID: String = "1.3.6.1.4.1.311.25.2.1"

const val wszURI_NTDS_OBJECTSID_PREFIX: String = "tag:microsoft.com,2022-09-14:sid:"

const val szOID_SUBJECT_DIR_ATTRS: String = "2.5.29.9"

const val szOID_PKIX_KP: String = "1.3.6.1.5.5.7.3"

const val szOID_PKIX_KP_SERVER_AUTH: String = "1.3.6.1.5.5.7.3.1"

const val szOID_PKIX_KP_CLIENT_AUTH: String = "1.3.6.1.5.5.7.3.2"

const val szOID_PKIX_KP_CODE_SIGNING: String = "1.3.6.1.5.5.7.3.3"

const val szOID_PKIX_KP_EMAIL_PROTECTION: String = "1.3.6.1.5.5.7.3.4"

const val szOID_PKIX_KP_IPSEC_END_SYSTEM: String = "1.3.6.1.5.5.7.3.5"

const val szOID_PKIX_KP_IPSEC_TUNNEL: String = "1.3.6.1.5.5.7.3.6"

const val szOID_PKIX_KP_IPSEC_USER: String = "1.3.6.1.5.5.7.3.7"

const val szOID_PKIX_KP_TIMESTAMP_SIGNING: String = "1.3.6.1.5.5.7.3.8"

const val szOID_PKIX_KP_OCSP_SIGNING: String = "1.3.6.1.5.5.7.3.9"

const val szOID_PKIX_OCSP_NOCHECK: String = "1.3.6.1.5.5.7.48.1.5"

const val szOID_PKIX_OCSP_NONCE: String = "1.3.6.1.5.5.7.48.1.2"

const val szOID_IPSEC_KP_IKE_INTERMEDIATE: String = "1.3.6.1.5.5.8.2.2"

const val szOID_PKINIT_KP_KDC: String = "1.3.6.1.5.2.3.5"

const val szOID_KP_CTL_USAGE_SIGNING: String = "1.3.6.1.4.1.311.10.3.1"

const val szOID_KP_TIME_STAMP_SIGNING: String = "1.3.6.1.4.1.311.10.3.2"

const val szOID_SERVER_GATED_CRYPTO: String = "1.3.6.1.4.1.311.10.3.3"

const val szOID_SGC_NETSCAPE: String = "2.16.840.1.113730.4.1"

const val szOID_KP_EFS: String = "1.3.6.1.4.1.311.10.3.4"

const val szOID_EFS_RECOVERY: String = "1.3.6.1.4.1.311.10.3.4.1"

const val szOID_WHQL_CRYPTO: String = "1.3.6.1.4.1.311.10.3.5"

const val szOID_ATTEST_WHQL_CRYPTO: String = "1.3.6.1.4.1.311.10.3.5.1"

const val szOID_NT5_CRYPTO: String = "1.3.6.1.4.1.311.10.3.6"

const val szOID_OEM_WHQL_CRYPTO: String = "1.3.6.1.4.1.311.10.3.7"

const val szOID_EMBEDDED_NT_CRYPTO: String = "1.3.6.1.4.1.311.10.3.8"

const val szOID_ROOT_LIST_SIGNER: String = "1.3.6.1.4.1.311.10.3.9"

const val szOID_KP_QUALIFIED_SUBORDINATION: String = "1.3.6.1.4.1.311.10.3.10"

const val szOID_KP_KEY_RECOVERY: String = "1.3.6.1.4.1.311.10.3.11"

const val szOID_KP_DOCUMENT_SIGNING: String = "1.3.6.1.4.1.311.10.3.12"

const val szOID_KP_LIFETIME_SIGNING: String = "1.3.6.1.4.1.311.10.3.13"

const val szOID_KP_MOBILE_DEVICE_SOFTWARE: String = "1.3.6.1.4.1.311.10.3.14"

const val szOID_KP_SMART_DISPLAY: String = "1.3.6.1.4.1.311.10.3.15"

const val szOID_KP_CSP_SIGNATURE: String = "1.3.6.1.4.1.311.10.3.16"

const val szOID_KP_FLIGHT_SIGNING: String = "1.3.6.1.4.1.311.10.3.27"

const val szOID_PLATFORM_MANIFEST_BINARY_ID: String = "1.3.6.1.4.1.311.10.3.28"

const val szOID_DRM: String = "1.3.6.1.4.1.311.10.5.1"

const val szOID_DRM_INDIVIDUALIZATION: String = "1.3.6.1.4.1.311.10.5.2"

const val szOID_LICENSES: String = "1.3.6.1.4.1.311.10.6.1"

const val szOID_LICENSE_SERVER: String = "1.3.6.1.4.1.311.10.6.2"

const val szOID_KP_SMARTCARD_LOGON: String = "1.3.6.1.4.1.311.20.2.2"

const val szOID_KP_KERNEL_MODE_CODE_SIGNING: String = "1.3.6.1.4.1.311.61.1.1"

const val szOID_KP_KERNEL_MODE_TRUSTED_BOOT_SIGNING: String = "1.3.6.1.4.1.311.61.4.1"

const val szOID_REVOKED_LIST_SIGNER: String = "1.3.6.1.4.1.311.10.3.19"

const val szOID_WINDOWS_KITS_SIGNER: String = "1.3.6.1.4.1.311.10.3.20"

const val szOID_WINDOWS_RT_SIGNER: String = "1.3.6.1.4.1.311.10.3.21"

const val szOID_PROTECTED_PROCESS_LIGHT_SIGNER: String = "1.3.6.1.4.1.311.10.3.22"

const val szOID_WINDOWS_TCB_SIGNER: String = "1.3.6.1.4.1.311.10.3.23"

const val szOID_PROTECTED_PROCESS_SIGNER: String = "1.3.6.1.4.1.311.10.3.24"

const val szOID_WINDOWS_THIRD_PARTY_COMPONENT_SIGNER: String = "1.3.6.1.4.1.311.10.3.25"

const val szOID_WINDOWS_SOFTWARE_EXTENSION_SIGNER: String = "1.3.6.1.4.1.311.10.3.26"

const val szOID_DISALLOWED_LIST: String = "1.3.6.1.4.1.311.10.3.30"

const val szOID_PIN_RULES_SIGNER: String = "1.3.6.1.4.1.311.10.3.31"

const val szOID_PIN_RULES_CTL: String = "1.3.6.1.4.1.311.10.3.32"

const val szOID_PIN_RULES_EXT: String = "1.3.6.1.4.1.311.10.3.33"

const val szOID_PIN_RULES_DOMAIN_NAME: String = "1.3.6.1.4.1.311.10.3.34"

const val szOID_PIN_RULES_LOG_END_DATE_EXT: String = "1.3.6.1.4.1.311.10.3.35"

const val szOID_IUM_SIGNING: String = "1.3.6.1.4.1.311.10.3.37"

const val szOID_EV_WHQL_CRYPTO: String = "1.3.6.1.4.1.311.10.3.39"

const val szOID_BIOMETRIC_SIGNING: String = "1.3.6.1.4.1.311.10.3.41"

const val szOID_ENCLAVE_SIGNING: String = "1.3.6.1.4.1.311.10.3.42"

const val szOID_SYNC_ROOT_CTL_EXT: String = "1.3.6.1.4.1.311.10.3.50"

const val szOID_FLIGHT_CTL_EXT: String = "1.3.6.1.4.1.311.10.3.51"

const val szOID_CERT_LOG_LIST_EXT: String = "1.3.6.1.4.1.311.10.3.52"

const val szOID_HPKP_DOMAIN_NAME_CTL: String = "1.3.6.1.4.1.311.10.3.60"

const val szOID_HPKP_HEADER_VALUE_CTL: String = "1.3.6.1.4.1.311.10.3.61"

const val szOID_KP_KERNEL_MODE_HAL_EXTENSION_SIGNING: String = "1.3.6.1.4.1.311.61.5.1"

const val szOID_WINDOWS_STORE_SIGNER: String = "1.3.6.1.4.1.311.76.3.1"

const val szOID_DYNAMIC_CODE_GEN_SIGNER: String = "1.3.6.1.4.1.311.76.5.1"

const val szOID_MICROSOFT_PUBLISHER_SIGNER: String = "1.3.6.1.4.1.311.76.8.1"

const val szOID_YESNO_TRUST_ATTR: String = "1.3.6.1.4.1.311.10.4.1"

const val szOID_SITE_PIN_RULES_INDEX_ATTR: String = "1.3.6.1.4.1.311.10.4.2"

const val szOID_SITE_PIN_RULES_FLAGS_ATTR: String = "1.3.6.1.4.1.311.10.4.3"

const val SITE_PIN_RULES_ALL_SUBDOMAINS_FLAG: UInt = 0x1u

const val szOID_PKIX_POLICY_QUALIFIER_CPS: String = "1.3.6.1.5.5.7.2.1"

const val szOID_PKIX_POLICY_QUALIFIER_USERNOTICE: String = "1.3.6.1.5.5.7.2.2"

const val szOID_ROOT_PROGRAM_FLAGS: String = "1.3.6.1.4.1.311.60.1.1"

const val CERT_ROOT_PROGRAM_FLAG_OU: UInt = 0x10u

const val CERT_ROOT_PROGRAM_FLAG_ADDRESS: UInt = 0x8u

const val szOID_CERT_POLICIES_95_QUALIFIER1: String = "2.16.840.1.113733.1.7.1.1"

const val szOID_RDN_TPM_MANUFACTURER: String = "2.23.133.2.1"

const val szOID_RDN_TPM_MODEL: String = "2.23.133.2.2"

const val szOID_RDN_TPM_VERSION: String = "2.23.133.2.3"

const val szOID_RDN_TCG_PLATFORM_MANUFACTURER: String = "2.23.133.2.4"

const val szOID_RDN_TCG_PLATFORM_MODEL: String = "2.23.133.2.5"

const val szOID_RDN_TCG_PLATFORM_VERSION: String = "2.23.133.2.6"

const val szOID_CT_CERT_SCTLIST: String = "1.3.6.1.4.1.11129.2.4.2"

const val szOID_ENROLL_EK_INFO: String = "1.3.6.1.4.1.311.21.23"

const val szOID_ENROLL_AIK_INFO: String = "1.3.6.1.4.1.311.21.39"

const val szOID_ENROLL_ATTESTATION_STATEMENT: String = "1.3.6.1.4.1.311.21.24"

const val szOID_ENROLL_KSP_NAME: String = "1.3.6.1.4.1.311.21.25"

const val szOID_ENROLL_EKPUB_CHALLENGE: String = "1.3.6.1.4.1.311.21.26"

const val szOID_ENROLL_CAXCHGCERT_HASH: String = "1.3.6.1.4.1.311.21.27"

const val szOID_ENROLL_ATTESTATION_CHALLENGE: String = "1.3.6.1.4.1.311.21.28"

const val szOID_ENROLL_ENCRYPTION_ALGORITHM: String = "1.3.6.1.4.1.311.21.29"

const val szOID_KP_TPM_EK_CERTIFICATE: String = "2.23.133.8.1"

const val szOID_KP_TPM_PLATFORM_CERTIFICATE: String = "2.23.133.8.2"

const val szOID_KP_TPM_AIK_CERTIFICATE: String = "2.23.133.8.3"

const val szOID_ENROLL_EKVERIFYKEY: String = "1.3.6.1.4.1.311.21.30"

const val szOID_ENROLL_EKVERIFYCERT: String = "1.3.6.1.4.1.311.21.31"

const val szOID_ENROLL_EKVERIFYCREDS: String = "1.3.6.1.4.1.311.21.32"

const val szOID_ENROLL_SCEP_ERROR: String = "1.3.6.1.4.1.311.21.33"

const val szOID_ENROLL_SCEP_SERVER_STATE: String = "1.3.6.1.4.1.311.21.34"

const val szOID_ENROLL_SCEP_CHALLENGE_ANSWER: String = "1.3.6.1.4.1.311.21.35"

const val szOID_ENROLL_SCEP_CLIENT_REQUEST: String = "1.3.6.1.4.1.311.21.37"

const val szOID_ENROLL_SCEP_SERVER_MESSAGE: String = "1.3.6.1.4.1.311.21.38"

const val szOID_ENROLL_SCEP_SERVER_SECRET: String = "1.3.6.1.4.1.311.21.40"

const val szOID_ENROLL_KEY_AFFINITY: String = "1.3.6.1.4.1.311.21.41"

const val szOID_ENROLL_SCEP_SIGNER_HASH: String = "1.3.6.1.4.1.311.21.42"

const val szOID_ENROLL_EK_CA_KEYID: String = "1.3.6.1.4.1.311.21.43"

const val szOID_ENROLL_V2_CONTAINER_NAME: String = "1.3.6.1.4.1.311.21.44"

const val szOID_ENROLL_V2_EK_ALGORITHM: String = "1.3.6.1.4.1.311.21.45"

const val szOID_ENROLL_V2_EK_PARAMETER: String = "1.3.6.1.4.1.311.21.46"

const val szOID_ENROLL_V2_AIK_INFO: String = "1.3.6.1.4.1.311.21.47"

const val szOID_ENROLL_V2_ATTESTATION_STATEMENT: String = "1.3.6.1.4.1.311.21.48"

const val szOID_CERTSRV_V2_ATTESTATION_VERIFIED: String = "1.3.6.1.4.1.311.21.49"

const val szOID_ATTR_SUPPORTED_ALGORITHMS: String = "2.5.4.52"

const val szOID_ATTR_TPM_SPECIFICATION: String = "2.23.133.2.16"

const val szOID_ATTR_PLATFORM_SPECIFICATION: String = "2.23.133.2.17"

const val szOID_ATTR_TPM_SECURITY_ASSERTIONS: String = "2.23.133.2.18"

const val CERT_UNICODE_RDN_ERR_INDEX_MASK: UInt = 0x3ffu

const val CERT_UNICODE_RDN_ERR_INDEX_SHIFT: UInt = 0x16u

const val CERT_UNICODE_ATTR_ERR_INDEX_MASK: UInt = 0x3fu

const val CERT_UNICODE_ATTR_ERR_INDEX_SHIFT: UInt = 0x10u

const val CERT_UNICODE_VALUE_ERR_INDEX_MASK: UInt = 0xffffu

const val CERT_UNICODE_VALUE_ERR_INDEX_SHIFT: UInt = 0x0u

const val CERT_DIGITAL_SIGNATURE_KEY_USAGE: UInt = 0x80u

const val CERT_NON_REPUDIATION_KEY_USAGE: UInt = 0x40u

const val CERT_KEY_ENCIPHERMENT_KEY_USAGE: UInt = 0x20u

const val CERT_DATA_ENCIPHERMENT_KEY_USAGE: UInt = 0x10u

const val CERT_KEY_AGREEMENT_KEY_USAGE: UInt = 0x8u

const val CERT_KEY_CERT_SIGN_KEY_USAGE: UInt = 0x4u

const val CERT_OFFLINE_CRL_SIGN_KEY_USAGE: UInt = 0x2u

const val CERT_CRL_SIGN_KEY_USAGE: UInt = 0x2u

const val CERT_ENCIPHER_ONLY_KEY_USAGE: UInt = 0x1u

const val CERT_DECIPHER_ONLY_KEY_USAGE: UInt = 0x80u

const val CERT_ALT_NAME_X400_ADDRESS: UInt = 0x4u

const val CERT_ALT_NAME_EDI_PARTY_NAME: UInt = 0x6u

const val CERT_ALT_NAME_ENTRY_ERR_INDEX_MASK: UInt = 0xffu

const val CERT_ALT_NAME_ENTRY_ERR_INDEX_SHIFT: UInt = 0x10u

const val CERT_ALT_NAME_VALUE_ERR_INDEX_MASK: UInt = 0xffffu

const val CERT_ALT_NAME_VALUE_ERR_INDEX_SHIFT: UInt = 0x0u

const val CERT_CA_SUBJECT_FLAG: UInt = 0x80u

const val CERT_END_ENTITY_SUBJECT_FLAG: UInt = 0x40u

const val szOID_PKIX_ACC_DESCR: String = "1.3.6.1.5.5.7.48"

const val szOID_PKIX_OCSP: String = "1.3.6.1.5.5.7.48.1"

const val szOID_PKIX_CA_ISSUERS: String = "1.3.6.1.5.5.7.48.2"

const val szOID_PKIX_TIME_STAMPING: String = "1.3.6.1.5.5.7.48.3"

const val szOID_PKIX_CA_REPOSITORY: String = "1.3.6.1.5.5.7.48.5"

const val CRL_REASON_PRIVILEGE_WITHDRAWN: UInt = 0x9u

const val CRL_REASON_AA_COMPROMISE: UInt = 0xau

const val CRL_DIST_POINT_NO_NAME: UInt = 0x0u

const val CRL_DIST_POINT_FULL_NAME: UInt = 0x1u

const val CRL_DIST_POINT_ISSUER_RDN_NAME: UInt = 0x2u

const val CRL_REASON_UNUSED_FLAG: UInt = 0x80u

const val CRL_REASON_KEY_COMPROMISE_FLAG: UInt = 0x40u

const val CRL_REASON_CA_COMPROMISE_FLAG: UInt = 0x20u

const val CRL_REASON_AFFILIATION_CHANGED_FLAG: UInt = 0x10u

const val CRL_REASON_SUPERSEDED_FLAG: UInt = 0x8u

const val CRL_REASON_CESSATION_OF_OPERATION_FLAG: UInt = 0x4u

const val CRL_REASON_CERTIFICATE_HOLD_FLAG: UInt = 0x2u

const val CRL_REASON_PRIVILEGE_WITHDRAWN_FLAG: UInt = 0x1u

const val CRL_REASON_AA_COMPROMISE_FLAG: UInt = 0x80u

const val CRL_DIST_POINT_ERR_INDEX_MASK: UInt = 0x7fu

const val CRL_DIST_POINT_ERR_INDEX_SHIFT: UInt = 0x18u

const val CRL_DIST_POINT_ERR_CRL_ISSUER_BIT: Int = -2147483648

const val CROSS_CERT_DIST_POINT_ERR_INDEX_MASK: UInt = 0xffu

const val CROSS_CERT_DIST_POINT_ERR_INDEX_SHIFT: UInt = 0x18u

const val CERT_EXCLUDED_SUBTREE_BIT: Int = -2147483648

const val SORTED_CTL_EXT_HASHED_SUBJECT_IDENTIFIER_FLAG: UInt = 0x1u

const val CERT_DSS_R_LEN: UInt = 0x14u

const val CERT_DSS_S_LEN: UInt = 0x14u

const val CRYPT_X942_COUNTER_BYTE_LENGTH: UInt = 0x4u

const val CRYPT_X942_KEY_LENGTH_BYTE_LENGTH: UInt = 0x4u

const val CRYPT_ECC_CMS_SHARED_INFO_SUPPPUBINFO_BYTE_LENGTH: UInt = 0x4u

const val CRYPT_RC2_40BIT_VERSION: UInt = 0xa0u

const val CRYPT_RC2_56BIT_VERSION: UInt = 0x34u

const val CRYPT_RC2_64BIT_VERSION: UInt = 0x78u

const val CRYPT_RC2_128BIT_VERSION: UInt = 0x3au

const val szOID_QC_EU_COMPLIANCE: String = "0.4.0.1862.1.1"

const val szOID_QC_SSCD: String = "0.4.0.1862.1.4"

const val PKCS_RSA_SSA_PSS_TRAILER_FIELD_BC: UInt = 0x1u

const val szOID_VERISIGN_PRIVATE_6_9: String = "2.16.840.1.113733.1.6.9"

const val szOID_VERISIGN_ONSITE_JURISDICTION_HASH: String = "2.16.840.1.113733.1.6.11"

const val szOID_VERISIGN_BITSTRING_6_13: String = "2.16.840.1.113733.1.6.13"

const val szOID_VERISIGN_ISS_STRONG_CRYPTO: String = "2.16.840.1.113733.1.8.1"

const val szOIDVerisign_MessageType: String = "2.16.840.1.113733.1.9.2"

const val szOIDVerisign_PkiStatus: String = "2.16.840.1.113733.1.9.3"

const val szOIDVerisign_FailInfo: String = "2.16.840.1.113733.1.9.4"

const val szOIDVerisign_SenderNonce: String = "2.16.840.1.113733.1.9.5"

const val szOIDVerisign_RecipientNonce: String = "2.16.840.1.113733.1.9.6"

const val szOIDVerisign_TransactionID: String = "2.16.840.1.113733.1.9.7"

const val szOID_NETSCAPE: String = "2.16.840.1.113730"

const val szOID_NETSCAPE_CERT_EXTENSION: String = "2.16.840.1.113730.1"

const val szOID_NETSCAPE_CERT_TYPE: String = "2.16.840.1.113730.1.1"

const val szOID_NETSCAPE_BASE_URL: String = "2.16.840.1.113730.1.2"

const val szOID_NETSCAPE_REVOCATION_URL: String = "2.16.840.1.113730.1.3"

const val szOID_NETSCAPE_CA_REVOCATION_URL: String = "2.16.840.1.113730.1.4"

const val szOID_NETSCAPE_CERT_RENEWAL_URL: String = "2.16.840.1.113730.1.7"

const val szOID_NETSCAPE_CA_POLICY_URL: String = "2.16.840.1.113730.1.8"

const val szOID_NETSCAPE_SSL_SERVER_NAME: String = "2.16.840.1.113730.1.12"

const val szOID_NETSCAPE_COMMENT: String = "2.16.840.1.113730.1.13"

const val szOID_NETSCAPE_DATA_TYPE: String = "2.16.840.1.113730.2"

const val szOID_NETSCAPE_CERT_SEQUENCE: String = "2.16.840.1.113730.2.5"

const val NETSCAPE_SSL_CLIENT_AUTH_CERT_TYPE: UInt = 0x80u

const val NETSCAPE_SSL_SERVER_AUTH_CERT_TYPE: UInt = 0x40u

const val NETSCAPE_SMIME_CERT_TYPE: UInt = 0x20u

const val NETSCAPE_SIGN_CERT_TYPE: UInt = 0x10u

const val NETSCAPE_SSL_CA_CERT_TYPE: UInt = 0x4u

const val NETSCAPE_SMIME_CA_CERT_TYPE: UInt = 0x2u

const val NETSCAPE_SIGN_CA_CERT_TYPE: UInt = 0x1u

const val szOID_CT_PKI_DATA: String = "1.3.6.1.5.5.7.12.2"

const val szOID_CT_PKI_RESPONSE: String = "1.3.6.1.5.5.7.12.3"

const val szOID_PKIX_NO_SIGNATURE: String = "1.3.6.1.5.5.7.6.2"

const val szOID_CMC: String = "1.3.6.1.5.5.7.7"

const val szOID_CMC_STATUS_INFO: String = "1.3.6.1.5.5.7.7.1"

const val szOID_CMC_IDENTIFICATION: String = "1.3.6.1.5.5.7.7.2"

const val szOID_CMC_IDENTITY_PROOF: String = "1.3.6.1.5.5.7.7.3"

const val szOID_CMC_DATA_RETURN: String = "1.3.6.1.5.5.7.7.4"

const val szOID_CMC_TRANSACTION_ID: String = "1.3.6.1.5.5.7.7.5"

const val szOID_CMC_SENDER_NONCE: String = "1.3.6.1.5.5.7.7.6"

const val szOID_CMC_RECIPIENT_NONCE: String = "1.3.6.1.5.5.7.7.7"

const val szOID_CMC_ADD_EXTENSIONS: String = "1.3.6.1.5.5.7.7.8"

const val szOID_CMC_ENCRYPTED_POP: String = "1.3.6.1.5.5.7.7.9"

const val szOID_CMC_DECRYPTED_POP: String = "1.3.6.1.5.5.7.7.10"

const val szOID_CMC_LRA_POP_WITNESS: String = "1.3.6.1.5.5.7.7.11"

const val szOID_CMC_GET_CERT: String = "1.3.6.1.5.5.7.7.15"

const val szOID_CMC_GET_CRL: String = "1.3.6.1.5.5.7.7.16"

const val szOID_CMC_REVOKE_REQUEST: String = "1.3.6.1.5.5.7.7.17"

const val szOID_CMC_REG_INFO: String = "1.3.6.1.5.5.7.7.18"

const val szOID_CMC_RESPONSE_INFO: String = "1.3.6.1.5.5.7.7.19"

const val szOID_CMC_QUERY_PENDING: String = "1.3.6.1.5.5.7.7.21"

const val szOID_CMC_ID_POP_LINK_RANDOM: String = "1.3.6.1.5.5.7.7.22"

const val szOID_CMC_ID_POP_LINK_WITNESS: String = "1.3.6.1.5.5.7.7.23"

const val szOID_CMC_ID_CONFIRM_CERT_ACCEPTANCE: String = "1.3.6.1.5.5.7.7.24"

const val szOID_CMC_ADD_ATTRIBUTES: String = "1.3.6.1.4.1.311.10.10.1"

const val CMC_TAGGED_CERT_REQUEST_CHOICE: UInt = 0x1u

const val CMC_OTHER_INFO_NO_CHOICE: UInt = 0x0u

const val CMC_OTHER_INFO_FAIL_CHOICE: UInt = 0x1u

const val CMC_OTHER_INFO_PEND_CHOICE: UInt = 0x2u

const val CMC_STATUS_SUCCESS: UInt = 0x0u

const val CMC_STATUS_FAILED: UInt = 0x2u

const val CMC_STATUS_PENDING: UInt = 0x3u

const val CMC_STATUS_NO_SUPPORT: UInt = 0x4u

const val CMC_STATUS_CONFIRM_REQUIRED: UInt = 0x5u

const val CMC_FAIL_BAD_ALG: UInt = 0x0u

const val CMC_FAIL_BAD_MESSAGE_CHECK: UInt = 0x1u

const val CMC_FAIL_BAD_REQUEST: UInt = 0x2u

const val CMC_FAIL_BAD_TIME: UInt = 0x3u

const val CMC_FAIL_BAD_CERT_ID: UInt = 0x4u

const val CMC_FAIL_UNSUPORTED_EXT: UInt = 0x5u

const val CMC_FAIL_MUST_ARCHIVE_KEYS: UInt = 0x6u

const val CMC_FAIL_BAD_IDENTITY: UInt = 0x7u

const val CMC_FAIL_POP_REQUIRED: UInt = 0x8u

const val CMC_FAIL_POP_FAILED: UInt = 0x9u

const val CMC_FAIL_NO_KEY_REUSE: UInt = 0xau

const val CMC_FAIL_INTERNAL_CA_ERROR: UInt = 0xbu

const val CMC_FAIL_TRY_LATER: UInt = 0xcu

const val szOID_LOYALTY_OTHER_LOGOTYPE: String = "1.3.6.1.5.5.7.20.1"

const val szOID_BACKGROUND_OTHER_LOGOTYPE: String = "1.3.6.1.5.5.7.20.2"

const val CERT_BIOMETRIC_PICTURE_TYPE: UInt = 0x0u

const val CERT_BIOMETRIC_SIGNATURE_TYPE: UInt = 0x1u

const val OCSP_REQUEST_V1: UInt = 0x0u

const val OCSP_SUCCESSFUL_RESPONSE: UInt = 0x0u

const val OCSP_MALFORMED_REQUEST_RESPONSE: UInt = 0x1u

const val OCSP_INTERNAL_ERROR_RESPONSE: UInt = 0x2u

const val OCSP_TRY_LATER_RESPONSE: UInt = 0x3u

const val OCSP_SIG_REQUIRED_RESPONSE: UInt = 0x5u

const val OCSP_UNAUTHORIZED_RESPONSE: UInt = 0x6u

const val szOID_PKIX_OCSP_BASIC_SIGNED_RESPONSE: String = "1.3.6.1.5.5.7.48.1.1"

const val OCSP_BASIC_GOOD_CERT_STATUS: UInt = 0x0u

const val OCSP_BASIC_REVOKED_CERT_STATUS: UInt = 0x1u

const val OCSP_BASIC_UNKNOWN_CERT_STATUS: UInt = 0x2u

const val OCSP_BASIC_RESPONSE_V1: UInt = 0x0u

const val OCSP_BASIC_BY_NAME_RESPONDER_ID: UInt = 0x1u

const val OCSP_BASIC_BY_KEY_RESPONDER_ID: UInt = 0x2u

const val CRYPT_OID_ENCODE_OBJECT_FUNC: String = "CryptDllEncodeObject"

const val CRYPT_OID_DECODE_OBJECT_FUNC: String = "CryptDllDecodeObject"

const val CRYPT_OID_ENCODE_OBJECT_EX_FUNC: String = "CryptDllEncodeObjectEx"

const val CRYPT_OID_DECODE_OBJECT_EX_FUNC: String = "CryptDllDecodeObjectEx"

const val CRYPT_OID_CREATE_COM_OBJECT_FUNC: String = "CryptDllCreateCOMObject"

const val CRYPT_OID_VERIFY_REVOCATION_FUNC: String = "CertDllVerifyRevocation"

const val CRYPT_OID_VERIFY_CTL_USAGE_FUNC: String = "CertDllVerifyCTLUsage"

const val CRYPT_OID_FORMAT_OBJECT_FUNC: String = "CryptDllFormatObject"

const val CRYPT_OID_FIND_OID_INFO_FUNC: String = "CryptDllFindOIDInfo"

const val CRYPT_OID_FIND_LOCALIZED_NAME_FUNC: String = "CryptDllFindLocalizedName"

const val CRYPT_OID_REGPATH: String = "Software\\Microsoft\\Cryptography\\OID"

const val CRYPT_OID_REG_ENCODING_TYPE_PREFIX: String = "EncodingType "

const val CRYPT_OID_REG_DLL_VALUE_NAME: String = "Dll"

const val CRYPT_OID_REG_FUNC_NAME_VALUE_NAME: String = "FuncName"

const val CRYPT_OID_REG_FUNC_NAME_VALUE_NAME_A: String = "FuncName"

const val CRYPT_OID_REG_FLAGS_VALUE_NAME: String = "CryptFlags"

const val CRYPT_DEFAULT_OID: String = "DEFAULT"

const val CRYPT_INSTALL_OID_FUNC_BEFORE_FLAG: UInt = 0x1u

const val CRYPT_GET_INSTALLED_OID_FUNC_FLAG: UInt = 0x1u

const val CRYPT_REGISTER_FIRST_INDEX: UInt = 0x0u

const val CRYPT_REGISTER_LAST_INDEX: UInt = 0xffffffffu

const val CRYPT_MATCH_ANY_ENCODING_TYPE: UInt = 0xffffffffu

const val CALG_OID_INFO_CNG_ONLY: UInt = 0xffffffffu

const val CALG_OID_INFO_PARAMETERS: UInt = 0xfffffffeu

const val CALG_OID_INFO_PQ: UInt = 0xfffffffdu

const val CRYPT_OID_INFO_HASH_PARAMETERS_ALGORITHM: String = "CryptOIDInfoHashParameters"

const val CRYPT_OID_INFO_ECC_PARAMETERS_ALGORITHM: String = "CryptOIDInfoECCParameters"

const val CRYPT_OID_INFO_MGF1_PARAMETERS_ALGORITHM: String = "CryptOIDInfoMgf1Parameters"

const val CRYPT_OID_INFO_NO_SIGN_ALGORITHM: String = "CryptOIDInfoNoSign"

const val CRYPT_OID_INFO_OAEP_PARAMETERS_ALGORITHM: String = "CryptOIDInfoOAEPParameters"

const val CRYPT_OID_INFO_ECC_WRAP_PARAMETERS_ALGORITHM: String = "CryptOIDInfoECCWrapParameters"

const val CRYPT_OID_INFO_NO_PARAMETERS_ALGORITHM: String = "CryptOIDInfoNoParameters"

const val CRYPT_OID_INFO_NO_HASH_ALGORITHM: String = "NoHash"

const val CRYPT_OID_INFO_PREHASH_ALGORITHM: String = "PreHash"

const val CRYPT_HASH_ALG_OID_GROUP_ID: UInt = 0x1u

const val CRYPT_ENCRYPT_ALG_OID_GROUP_ID: UInt = 0x2u

const val CRYPT_PUBKEY_ALG_OID_GROUP_ID: UInt = 0x3u

const val CRYPT_SIGN_ALG_OID_GROUP_ID: UInt = 0x4u

const val CRYPT_RDN_ATTR_OID_GROUP_ID: UInt = 0x5u

const val CRYPT_EXT_OR_ATTR_OID_GROUP_ID: UInt = 0x6u

const val CRYPT_ENHKEY_USAGE_OID_GROUP_ID: UInt = 0x7u

const val CRYPT_POLICY_OID_GROUP_ID: UInt = 0x8u

const val CRYPT_TEMPLATE_OID_GROUP_ID: UInt = 0x9u

const val CRYPT_KDF_OID_GROUP_ID: UInt = 0xau

const val CRYPT_LAST_OID_GROUP_ID: UInt = 0xau

const val CRYPT_FIRST_ALG_OID_GROUP_ID: UInt = 0x1u

const val CRYPT_LAST_ALG_OID_GROUP_ID: UInt = 0x4u

const val CRYPT_OID_PQ_EXTRA_INFO_FLAGS_INDEX: UInt = 0x0u

const val CRYPT_OID_PQ_EXTRA_INFO_PUBLIC_MAGIC_INDEX: UInt = 0x1u

const val CRYPT_OID_PQ_EXTRA_INFO_PRIVATE_MAGIC_INDEX: UInt = 0x2u

const val CRYPT_OID_PQ_EXTRA_INFO_PUBLIC_KEY_LENGTH_INDEX: UInt = 0x3u

const val CRYPT_OID_PQ_EXTRA_INFO_PRIVATE_KEY_LENGTH_INDEX: UInt = 0x4u

const val CRYPT_OID_PQ_EXTRA_INFO_SIGNATURE_LENGTH_INDEX: UInt = 0x5u

const val CRYPT_OID_PQ_EXTRA_INFO_MAX_LENGTH: UInt = 0x6u

const val CRYPT_OID_INHIBIT_SIGNATURE_FORMAT_FLAG: UInt = 0x1u

const val CRYPT_OID_USE_PUBKEY_PARA_FOR_PKCS7_FLAG: UInt = 0x2u

const val CRYPT_OID_NO_NULL_ALGORITHM_PARA_FLAG: UInt = 0x4u

const val CRYPT_OID_PUBKEY_SIGN_ONLY_FLAG: UInt = 0x80000000u

const val CRYPT_OID_PUBKEY_ENCRYPT_ONLY_FLAG: UInt = 0x40000000u

const val CRYPT_OID_USE_CURVE_NAME_FOR_ENCODE_FLAG: UInt = 0x20000000u

const val CRYPT_OID_USE_CURVE_PARAMETERS_FOR_ENCODE_FLAG: UInt = 0x10000000u

const val CRYPT_OID_PUBKEY_PURE_ONLY_FLAG: UInt = 0x8000000u

const val CRYPT_OID_PUBKEY_PREHASH_ONLY_FLAG: UInt = 0x4000000u

const val CRYPT_OID_INFO_OID_KEY: UInt = 0x1u

const val CRYPT_OID_INFO_NAME_KEY: UInt = 0x2u

const val CRYPT_OID_INFO_ALGID_KEY: UInt = 0x3u

const val CRYPT_OID_INFO_SIGN_KEY: UInt = 0x4u

const val CRYPT_OID_INFO_CNG_ALGID_KEY: UInt = 0x5u

const val CRYPT_OID_INFO_CNG_SIGN_KEY: UInt = 0x6u

const val CRYPT_OID_INFO_OID_KEY_FLAGS_MASK: UInt = 0xffff0000u

const val CRYPT_OID_INFO_PUBKEY_PURE_KEY_FLAG: UInt = 0x8000000u

const val CRYPT_OID_INFO_PUBKEY_PREHASH_KEY_FLAG: UInt = 0x4000000u

const val CRYPT_OID_DISABLE_SEARCH_DS_FLAG: UInt = 0x80000000u

const val CRYPT_OID_PREFER_CNG_ALGID_FLAG: UInt = 0x40000000u

const val CRYPT_OID_INFO_OID_GROUP_BIT_LEN_MASK: UInt = 0xfff0000u

const val CRYPT_OID_INFO_OID_GROUP_BIT_LEN_SHIFT: UInt = 0x10u

const val CRYPT_INSTALL_OID_INFO_BEFORE_FLAG: UInt = 0x1u

const val CRYPT_LOCALIZED_NAME_ENCODING_TYPE: UInt = 0x0u

const val CRYPT_LOCALIZED_NAME_OID: String = "LocalizedNames"

const val CERT_STRONG_SIGN_ECDSA_ALGORITHM: String = "ECDSA"

const val CERT_STRONG_SIGN_SERIALIZED_INFO_CHOICE: UInt = 0x1u

const val CERT_STRONG_SIGN_OID_INFO_CHOICE: UInt = 0x2u

const val szOID_CERT_STRONG_SIGN_OS_PREFIX: String = "1.3.6.1.4.1.311.72.1."

const val szOID_CERT_STRONG_SIGN_OS_1: String = "1.3.6.1.4.1.311.72.1.1"

const val szOID_CERT_STRONG_SIGN_OS_CURRENT: String = "1.3.6.1.4.1.311.72.1.1"

const val szOID_CERT_STRONG_KEY_OS_PREFIX: String = "1.3.6.1.4.1.311.72.2."

const val szOID_CERT_STRONG_KEY_OS_1: String = "1.3.6.1.4.1.311.72.2.1"

const val szOID_CERT_STRONG_KEY_OS_CURRENT: String = "1.3.6.1.4.1.311.72.2.1"

const val szOID_NO_HASH: String = "1.3.6.1.4.1.311.73.1"

const val szOID_PKCS_7_DATA: String = "1.2.840.113549.1.7.1"

const val szOID_PKCS_7_SIGNED: String = "1.2.840.113549.1.7.2"

const val szOID_PKCS_7_ENVELOPED: String = "1.2.840.113549.1.7.3"

const val szOID_PKCS_7_SIGNEDANDENVELOPED: String = "1.2.840.113549.1.7.4"

const val szOID_PKCS_7_DIGESTED: String = "1.2.840.113549.1.7.5"

const val szOID_PKCS_7_ENCRYPTED: String = "1.2.840.113549.1.7.6"

const val szOID_PKCS_9_CONTENT_TYPE: String = "1.2.840.113549.1.9.3"

const val szOID_PKCS_9_MESSAGE_DIGEST: String = "1.2.840.113549.1.9.4"

const val CMSG_ENCRYPTED: UInt = 0x6u

const val CMSG_MAIL_LIST_HANDLE_KEY_CHOICE: UInt = 0x1u

const val CMSG_KEY_TRANS_RECIPIENT: UInt = 0x1u

const val CMSG_KEY_AGREE_RECIPIENT: UInt = 0x2u

const val CMSG_MAIL_LIST_RECIPIENT: UInt = 0x3u

const val CMSG_SP3_COMPATIBLE_ENCRYPT_FLAG: UInt = 0x80000000u

const val CMSG_RC4_NO_SALT_FLAG: UInt = 0x40000000u

const val CMSG_INDEFINITE_LENGTH: UInt = 0xffffffffu

const val CMSG_BARE_CONTENT_FLAG: UInt = 0x1u

const val CMSG_LENGTH_ONLY_FLAG: UInt = 0x2u

const val CMSG_DETACHED_FLAG: UInt = 0x4u

const val CMSG_AUTHENTICATED_ATTRIBUTES_FLAG: UInt = 0x8u

const val CMSG_CONTENTS_OCTETS_FLAG: UInt = 0x10u

const val CMSG_MAX_LENGTH_FLAG: UInt = 0x20u

const val CMSG_CMS_ENCAPSULATED_CONTENT_FLAG: UInt = 0x40u

const val CMSG_SIGNED_DATA_NO_SIGN_FLAG: UInt = 0x80u

const val CMSG_CRYPT_RELEASE_CONTEXT_FLAG: UInt = 0x8000u

const val CMSG_TYPE_PARAM: UInt = 0x1u

const val CMSG_CONTENT_PARAM: UInt = 0x2u

const val CMSG_BARE_CONTENT_PARAM: UInt = 0x3u

const val CMSG_INNER_CONTENT_TYPE_PARAM: UInt = 0x4u

const val CMSG_SIGNER_COUNT_PARAM: UInt = 0x5u

const val CMSG_SIGNER_INFO_PARAM: UInt = 0x6u

const val CMSG_SIGNER_CERT_INFO_PARAM: UInt = 0x7u

const val CMSG_SIGNER_HASH_ALGORITHM_PARAM: UInt = 0x8u

const val CMSG_SIGNER_AUTH_ATTR_PARAM: UInt = 0x9u

const val CMSG_SIGNER_UNAUTH_ATTR_PARAM: UInt = 0xau

const val CMSG_CERT_COUNT_PARAM: UInt = 0xbu

const val CMSG_CERT_PARAM: UInt = 0xcu

const val CMSG_CRL_COUNT_PARAM: UInt = 0xdu

const val CMSG_CRL_PARAM: UInt = 0xeu

const val CMSG_ENVELOPE_ALGORITHM_PARAM: UInt = 0xfu

const val CMSG_RECIPIENT_COUNT_PARAM: UInt = 0x11u

const val CMSG_RECIPIENT_INDEX_PARAM: UInt = 0x12u

const val CMSG_RECIPIENT_INFO_PARAM: UInt = 0x13u

const val CMSG_HASH_ALGORITHM_PARAM: UInt = 0x14u

const val CMSG_HASH_DATA_PARAM: UInt = 0x15u

const val CMSG_COMPUTED_HASH_PARAM: UInt = 0x16u

const val CMSG_ENCRYPT_PARAM: UInt = 0x1au

const val CMSG_ENCRYPTED_DIGEST: UInt = 0x1bu

const val CMSG_ENCODED_SIGNER: UInt = 0x1cu

const val CMSG_ENCODED_MESSAGE: UInt = 0x1du

const val CMSG_VERSION_PARAM: UInt = 0x1eu

const val CMSG_ATTR_CERT_COUNT_PARAM: UInt = 0x1fu

const val CMSG_ATTR_CERT_PARAM: UInt = 0x20u

const val CMSG_CMS_RECIPIENT_COUNT_PARAM: UInt = 0x21u

const val CMSG_CMS_RECIPIENT_INDEX_PARAM: UInt = 0x22u

const val CMSG_CMS_RECIPIENT_ENCRYPTED_KEY_INDEX_PARAM: UInt = 0x23u

const val CMSG_CMS_RECIPIENT_INFO_PARAM: UInt = 0x24u

const val CMSG_UNPROTECTED_ATTR_PARAM: UInt = 0x25u

const val CMSG_SIGNER_CERT_ID_PARAM: UInt = 0x26u

const val CMSG_CMS_SIGNER_INFO_PARAM: UInt = 0x27u

const val CMSG_SIGNED_DATA_V1: UInt = 0x1u

const val CMSG_SIGNED_DATA_V3: UInt = 0x3u

const val CMSG_SIGNED_DATA_PKCS_1_5_VERSION: UInt = 0x1u

const val CMSG_SIGNED_DATA_CMS_VERSION: UInt = 0x3u

const val CMSG_SIGNER_INFO_V1: UInt = 0x1u

const val CMSG_SIGNER_INFO_V3: UInt = 0x3u

const val CMSG_SIGNER_INFO_PKCS_1_5_VERSION: UInt = 0x1u

const val CMSG_SIGNER_INFO_CMS_VERSION: UInt = 0x3u

const val CMSG_HASHED_DATA_V0: UInt = 0x0u

const val CMSG_HASHED_DATA_V2: UInt = 0x2u

const val CMSG_HASHED_DATA_PKCS_1_5_VERSION: UInt = 0x0u

const val CMSG_HASHED_DATA_CMS_VERSION: UInt = 0x2u

const val CMSG_ENVELOPED_DATA_V0: UInt = 0x0u

const val CMSG_ENVELOPED_DATA_V2: UInt = 0x2u

const val CMSG_ENVELOPED_DATA_PKCS_1_5_VERSION: UInt = 0x0u

const val CMSG_ENVELOPED_DATA_CMS_VERSION: UInt = 0x2u

const val CMSG_ENVELOPED_RECIPIENT_V0: UInt = 0x0u

const val CMSG_ENVELOPED_RECIPIENT_V2: UInt = 0x2u

const val CMSG_ENVELOPED_RECIPIENT_V3: UInt = 0x3u

const val CMSG_ENVELOPED_RECIPIENT_V4: UInt = 0x4u

const val CMSG_KEY_TRANS_PKCS_1_5_VERSION: UInt = 0x0u

const val CMSG_KEY_TRANS_CMS_VERSION: UInt = 0x2u

const val CMSG_KEY_AGREE_VERSION: UInt = 0x3u

const val CMSG_MAIL_LIST_VERSION: UInt = 0x4u

const val CMSG_CTRL_VERIFY_SIGNATURE: UInt = 0x1u

const val CMSG_CTRL_DECRYPT: UInt = 0x2u

const val CMSG_CTRL_VERIFY_HASH: UInt = 0x5u

const val CMSG_CTRL_ADD_SIGNER: UInt = 0x6u

const val CMSG_CTRL_DEL_SIGNER: UInt = 0x7u

const val CMSG_CTRL_ADD_SIGNER_UNAUTH_ATTR: UInt = 0x8u

const val CMSG_CTRL_DEL_SIGNER_UNAUTH_ATTR: UInt = 0x9u

const val CMSG_CTRL_ADD_CERT: UInt = 0xau

const val CMSG_CTRL_DEL_CERT: UInt = 0xbu

const val CMSG_CTRL_ADD_CRL: UInt = 0xcu

const val CMSG_CTRL_DEL_CRL: UInt = 0xdu

const val CMSG_CTRL_ADD_ATTR_CERT: UInt = 0xeu

const val CMSG_CTRL_DEL_ATTR_CERT: UInt = 0xfu

const val CMSG_CTRL_KEY_TRANS_DECRYPT: UInt = 0x10u

const val CMSG_CTRL_KEY_AGREE_DECRYPT: UInt = 0x11u

const val CMSG_CTRL_MAIL_LIST_DECRYPT: UInt = 0x12u

const val CMSG_CTRL_VERIFY_SIGNATURE_EX: UInt = 0x13u

const val CMSG_CTRL_ADD_CMS_SIGNER_INFO: UInt = 0x14u

const val CMSG_CTRL_ENABLE_STRONG_SIGNATURE: UInt = 0x15u

const val CMSG_VERIFY_SIGNER_PUBKEY: UInt = 0x1u

const val CMSG_VERIFY_SIGNER_CERT: UInt = 0x2u

const val CMSG_VERIFY_SIGNER_CHAIN: UInt = 0x3u

const val CMSG_VERIFY_SIGNER_NULL: UInt = 0x4u

const val CMSG_VERIFY_COUNTER_SIGN_ENABLE_STRONG_FLAG: UInt = 0x1u

const val CMSG_OID_GEN_ENCRYPT_KEY_FUNC: String = "CryptMsgDllGenEncryptKey"

const val CMSG_OID_EXPORT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllExportEncryptKey"

const val CMSG_OID_IMPORT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllImportEncryptKey"

val CMSG_DEFAULT_INSTALLABLE_FUNC_OID: COpaquePointer? get() = (1L).toCPointer()

const val CMSG_CONTENT_ENCRYPT_PAD_ENCODED_LEN_FLAG: UInt = 0x1u

const val CMSG_CONTENT_ENCRYPT_FREE_PARA_FLAG: UInt = 0x1u

const val CMSG_CONTENT_ENCRYPT_FREE_OBJID_FLAG: UInt = 0x2u

const val CMSG_CONTENT_ENCRYPT_RELEASE_CONTEXT_FLAG: UInt = 0x8000u

const val CMSG_OID_GEN_CONTENT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllGenContentEncryptKey"

const val CMSG_OID_CAPI1_GEN_CONTENT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllGenContentEncryptKey"

const val CMSG_OID_CNG_GEN_CONTENT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllCNGGenContentEncryptKey"

const val CMSG_KEY_TRANS_ENCRYPT_FREE_PARA_FLAG: UInt = 0x1u

const val CMSG_KEY_TRANS_ENCRYPT_FREE_OBJID_FLAG: UInt = 0x2u

const val CMSG_OID_EXPORT_KEY_TRANS_FUNC: String = "CryptMsgDllExportKeyTrans"

const val CMSG_OID_CAPI1_EXPORT_KEY_TRANS_FUNC: String = "CryptMsgDllExportKeyTrans"

const val CMSG_OID_CNG_EXPORT_KEY_TRANS_FUNC: String = "CryptMsgDllCNGExportKeyTrans"

const val CMSG_KEY_AGREE_ENCRYPT_FREE_PARA_FLAG: UInt = 0x1u

const val CMSG_KEY_AGREE_ENCRYPT_FREE_MATERIAL_FLAG: UInt = 0x2u

const val CMSG_KEY_AGREE_ENCRYPT_FREE_PUBKEY_ALG_FLAG: UInt = 0x4u

const val CMSG_KEY_AGREE_ENCRYPT_FREE_PUBKEY_PARA_FLAG: UInt = 0x8u

const val CMSG_KEY_AGREE_ENCRYPT_FREE_PUBKEY_BITS_FLAG: UInt = 0x10u

const val CMSG_KEY_AGREE_ENCRYPT_FREE_OBJID_FLAG: UInt = 0x20u

const val CMSG_OID_EXPORT_KEY_AGREE_FUNC: String = "CryptMsgDllExportKeyAgree"

const val CMSG_OID_CAPI1_EXPORT_KEY_AGREE_FUNC: String = "CryptMsgDllExportKeyAgree"

const val CMSG_OID_CNG_EXPORT_KEY_AGREE_FUNC: String = "CryptMsgDllCNGExportKeyAgree"

const val CMSG_MAIL_LIST_ENCRYPT_FREE_PARA_FLAG: UInt = 0x1u

const val CMSG_MAIL_LIST_ENCRYPT_FREE_OBJID_FLAG: UInt = 0x2u

const val CMSG_OID_EXPORT_MAIL_LIST_FUNC: String = "CryptMsgDllExportMailList"

const val CMSG_OID_CAPI1_EXPORT_MAIL_LIST_FUNC: String = "CryptMsgDllExportMailList"

const val CMSG_OID_IMPORT_KEY_TRANS_FUNC: String = "CryptMsgDllImportKeyTrans"

const val CMSG_OID_CAPI1_IMPORT_KEY_TRANS_FUNC: String = "CryptMsgDllImportKeyTrans"

const val CMSG_OID_IMPORT_KEY_AGREE_FUNC: String = "CryptMsgDllImportKeyAgree"

const val CMSG_OID_CAPI1_IMPORT_KEY_AGREE_FUNC: String = "CryptMsgDllImportKeyAgree"

const val CMSG_OID_IMPORT_MAIL_LIST_FUNC: String = "CryptMsgDllImportMailList"

const val CMSG_OID_CAPI1_IMPORT_MAIL_LIST_FUNC: String = "CryptMsgDllImportMailList"

const val CMSG_OID_CNG_IMPORT_KEY_TRANS_FUNC: String = "CryptMsgDllCNGImportKeyTrans"

const val CMSG_OID_CNG_IMPORT_KEY_AGREE_FUNC: String = "CryptMsgDllCNGImportKeyAgree"

const val CMSG_OID_CNG_IMPORT_CONTENT_ENCRYPT_KEY_FUNC: String = "CryptMsgDllCNGImportContentEncryptKey"

const val CERT_KEY_PROV_HANDLE_PROP_ID: UInt = 0x1u

const val CERT_KEY_PROV_INFO_PROP_ID: UInt = 0x2u

const val CERT_SHA1_HASH_PROP_ID: UInt = 0x3u

const val CERT_MD5_HASH_PROP_ID: UInt = 0x4u

const val CERT_HASH_PROP_ID: UInt = 0x3u

const val CERT_KEY_CONTEXT_PROP_ID: UInt = 0x5u

const val CERT_KEY_SPEC_PROP_ID: UInt = 0x6u

const val CERT_IE30_RESERVED_PROP_ID: UInt = 0x7u

const val CERT_PUBKEY_HASH_RESERVED_PROP_ID: UInt = 0x8u

const val CERT_ENHKEY_USAGE_PROP_ID: UInt = 0x9u

const val CERT_CTL_USAGE_PROP_ID: UInt = 0x9u

const val CERT_NEXT_UPDATE_LOCATION_PROP_ID: UInt = 0xau

const val CERT_FRIENDLY_NAME_PROP_ID: UInt = 0xbu

const val CERT_PVK_FILE_PROP_ID: UInt = 0xcu

const val CERT_DESCRIPTION_PROP_ID: UInt = 0xdu

const val CERT_ACCESS_STATE_PROP_ID: UInt = 0xeu

const val CERT_SIGNATURE_HASH_PROP_ID: UInt = 0xfu

const val CERT_SMART_CARD_DATA_PROP_ID: UInt = 0x10u

const val CERT_EFS_PROP_ID: UInt = 0x11u

const val CERT_FORTEZZA_DATA_PROP_ID: UInt = 0x12u

const val CERT_ARCHIVED_PROP_ID: UInt = 0x13u

const val CERT_KEY_IDENTIFIER_PROP_ID: UInt = 0x14u

const val CERT_AUTO_ENROLL_PROP_ID: UInt = 0x15u

const val CERT_PUBKEY_ALG_PARA_PROP_ID: UInt = 0x16u

const val CERT_CROSS_CERT_DIST_POINTS_PROP_ID: UInt = 0x17u

const val CERT_ISSUER_PUBLIC_KEY_MD5_HASH_PROP_ID: UInt = 0x18u

const val CERT_SUBJECT_PUBLIC_KEY_MD5_HASH_PROP_ID: UInt = 0x19u

const val CERT_ENROLLMENT_PROP_ID: UInt = 0x1au

const val CERT_DATE_STAMP_PROP_ID: UInt = 0x1bu

const val CERT_ISSUER_SERIAL_NUMBER_MD5_HASH_PROP_ID: UInt = 0x1cu

const val CERT_SUBJECT_NAME_MD5_HASH_PROP_ID: UInt = 0x1du

const val CERT_EXTENDED_ERROR_INFO_PROP_ID: UInt = 0x1eu

const val CERT_RENEWAL_PROP_ID: UInt = 0x40u

const val CERT_ARCHIVED_KEY_HASH_PROP_ID: UInt = 0x41u

const val CERT_AUTO_ENROLL_RETRY_PROP_ID: UInt = 0x42u

const val CERT_AIA_URL_RETRIEVED_PROP_ID: UInt = 0x43u

const val CERT_AUTHORITY_INFO_ACCESS_PROP_ID: UInt = 0x44u

const val CERT_BACKED_UP_PROP_ID: UInt = 0x45u

const val CERT_OCSP_RESPONSE_PROP_ID: UInt = 0x46u

const val CERT_REQUEST_ORIGINATOR_PROP_ID: UInt = 0x47u

const val CERT_SOURCE_LOCATION_PROP_ID: UInt = 0x48u

const val CERT_SOURCE_URL_PROP_ID: UInt = 0x49u

const val CERT_NEW_KEY_PROP_ID: UInt = 0x4au

const val CERT_OCSP_CACHE_PREFIX_PROP_ID: UInt = 0x4bu

const val CERT_SMART_CARD_ROOT_INFO_PROP_ID: UInt = 0x4cu

const val CERT_NO_AUTO_EXPIRE_CHECK_PROP_ID: UInt = 0x4du

const val CERT_NCRYPT_KEY_HANDLE_PROP_ID: UInt = 0x4eu

const val CERT_HCRYPTPROV_OR_NCRYPT_KEY_HANDLE_PROP_ID: UInt = 0x4fu

const val CERT_SUBJECT_INFO_ACCESS_PROP_ID: UInt = 0x50u

const val CERT_CA_OCSP_AUTHORITY_INFO_ACCESS_PROP_ID: UInt = 0x51u

const val CERT_CA_DISABLE_CRL_PROP_ID: UInt = 0x52u

const val CERT_ROOT_PROGRAM_CERT_POLICIES_PROP_ID: UInt = 0x53u

const val CERT_ROOT_PROGRAM_NAME_CONSTRAINTS_PROP_ID: UInt = 0x54u

const val CERT_SUBJECT_OCSP_AUTHORITY_INFO_ACCESS_PROP_ID: UInt = 0x55u

const val CERT_SUBJECT_DISABLE_CRL_PROP_ID: UInt = 0x56u

const val CERT_CEP_PROP_ID: UInt = 0x57u

const val CERT_SIGN_HASH_CNG_ALG_PROP_ID: UInt = 0x59u

const val CERT_SCARD_PIN_ID_PROP_ID: UInt = 0x5au

const val CERT_SCARD_PIN_INFO_PROP_ID: UInt = 0x5bu

const val CERT_SUBJECT_PUB_KEY_BIT_LENGTH_PROP_ID: UInt = 0x5cu

const val CERT_PUB_KEY_CNG_ALG_BIT_LENGTH_PROP_ID: UInt = 0x5du

const val CERT_ISSUER_PUB_KEY_BIT_LENGTH_PROP_ID: UInt = 0x5eu

const val CERT_ISSUER_CHAIN_SIGN_HASH_CNG_ALG_PROP_ID: UInt = 0x5fu

const val CERT_ISSUER_CHAIN_PUB_KEY_CNG_ALG_BIT_LENGTH_PROP_ID: UInt = 0x60u

const val CERT_NO_EXPIRE_NOTIFICATION_PROP_ID: UInt = 0x61u

const val CERT_AUTH_ROOT_SHA256_HASH_PROP_ID: UInt = 0x62u

const val CERT_NCRYPT_KEY_HANDLE_TRANSFER_PROP_ID: UInt = 0x63u

const val CERT_HCRYPTPROV_TRANSFER_PROP_ID: UInt = 0x64u

const val CERT_SMART_CARD_READER_PROP_ID: UInt = 0x65u

const val CERT_SEND_AS_TRUSTED_ISSUER_PROP_ID: UInt = 0x66u

const val CERT_KEY_REPAIR_ATTEMPTED_PROP_ID: UInt = 0x67u

const val CERT_DISALLOWED_FILETIME_PROP_ID: UInt = 0x68u

const val CERT_ROOT_PROGRAM_CHAIN_POLICIES_PROP_ID: UInt = 0x69u

const val CERT_SMART_CARD_READER_NON_REMOVABLE_PROP_ID: UInt = 0x6au

const val CERT_SHA256_HASH_PROP_ID: UInt = 0x6bu

const val CERT_SCEP_SERVER_CERTS_PROP_ID: UInt = 0x6cu

const val CERT_SCEP_RA_SIGNATURE_CERT_PROP_ID: UInt = 0x6du

const val CERT_SCEP_RA_ENCRYPTION_CERT_PROP_ID: UInt = 0x6eu

const val CERT_SCEP_CA_CERT_PROP_ID: UInt = 0x6fu

const val CERT_SCEP_SIGNER_CERT_PROP_ID: UInt = 0x70u

const val CERT_SCEP_NONCE_PROP_ID: UInt = 0x71u

const val CERT_SCEP_ENCRYPT_HASH_CNG_ALG_PROP_ID: UInt = 0x72u

const val CERT_SCEP_FLAGS_PROP_ID: UInt = 0x73u

const val CERT_SCEP_GUID_PROP_ID: UInt = 0x74u

const val CERT_SERIALIZABLE_KEY_CONTEXT_PROP_ID: UInt = 0x75u

const val CERT_ISOLATED_KEY_PROP_ID: UInt = 0x76u

const val CERT_SERIAL_CHAIN_PROP_ID: UInt = 0x77u

const val CERT_KEY_CLASSIFICATION_PROP_ID: UInt = 0x78u

const val CERT_OCSP_MUST_STAPLE_PROP_ID: UInt = 0x79u

const val CERT_DISALLOWED_ENHKEY_USAGE_PROP_ID: UInt = 0x7au

const val CERT_NONCOMPLIANT_ROOT_URL_PROP_ID: UInt = 0x7bu

const val CERT_PIN_SHA256_HASH_PROP_ID: UInt = 0x7cu

const val CERT_CLR_DELETE_KEY_PROP_ID: UInt = 0x7du

const val CERT_NOT_BEFORE_FILETIME_PROP_ID: UInt = 0x7eu

const val CERT_NOT_BEFORE_ENHKEY_USAGE_PROP_ID: UInt = 0x7fu

const val CERT_DISALLOWED_CA_FILETIME_PROP_ID: UInt = 0x80u

const val CERT_SHA1_SHA256_HASH_PROP_ID: UInt = 0x81u

const val CERT_FIRST_RESERVED_PROP_ID: UInt = 0x82u

const val CERT_LAST_RESERVED_PROP_ID: UInt = 0x7fffu

const val CERT_FIRST_USER_PROP_ID: UInt = 0x8000u

const val CERT_LAST_USER_PROP_ID: UInt = 0xffffu

const val szOID_CERT_PROP_ID_PREFIX: String = "1.3.6.1.4.1.311.10.11."

const val szOID_CERT_KEY_IDENTIFIER_PROP_ID: String = "1.3.6.1.4.1.311.10.11.20"

const val szOID_CERT_ISSUER_SERIAL_NUMBER_MD5_HASH_PROP_ID: String = "1.3.6.1.4.1.311.10.11.28"

const val szOID_CERT_SUBJECT_NAME_MD5_HASH_PROP_ID: String = "1.3.6.1.4.1.311.10.11.29"

const val szOID_CERT_MD5_HASH_PROP_ID: String = "1.3.6.1.4.1.311.10.11.4"

const val szOID_CERT_SHA256_HASH_PROP_ID: String = "1.3.6.1.4.1.311.10.11.107"

const val szOID_CERT_SIGNATURE_HASH_PROP_ID: String = "1.3.6.1.4.1.311.10.11.15"

const val szOID_DISALLOWED_HASH: String = "1.3.6.1.4.1.311.10.11.15"

const val szOID_CERT_DISALLOWED_FILETIME_PROP_ID: String = "1.3.6.1.4.1.311.10.11.104"

const val szOID_CERT_DISALLOWED_CA_FILETIME_PROP_ID: String = "1.3.6.1.4.1.311.10.11.128"

const val CERT_ACCESS_STATE_WRITE_PERSIST_FLAG: UInt = 0x1u

const val CERT_ACCESS_STATE_SYSTEM_STORE_FLAG: UInt = 0x2u

const val CERT_ACCESS_STATE_LM_SYSTEM_STORE_FLAG: UInt = 0x4u

const val CERT_ACCESS_STATE_GP_SYSTEM_STORE_FLAG: UInt = 0x8u

const val CERT_ACCESS_STATE_SHARED_USER_FLAG: UInt = 0x10u

const val szOID_ROOT_PROGRAM_AUTO_UPDATE_CA_REVOCATION: String = "1.3.6.1.4.1.311.60.3.1"

const val szOID_ROOT_PROGRAM_AUTO_UPDATE_END_REVOCATION: String = "1.3.6.1.4.1.311.60.3.2"

const val szOID_ROOT_PROGRAM_NO_OCSP_FAILOVER_TO_CRL: String = "1.3.6.1.4.1.311.60.3.3"

val CERT_STORE_PROV_MSG: COpaquePointer? get() = (1L).toCPointer()

val CERT_STORE_PROV_MEMORY: COpaquePointer? get() = (2L).toCPointer()

val CERT_STORE_PROV_FILE: COpaquePointer? get() = (3L).toCPointer()

val CERT_STORE_PROV_REG: COpaquePointer? get() = (4L).toCPointer()

val CERT_STORE_PROV_PKCS7: COpaquePointer? get() = (5L).toCPointer()

val CERT_STORE_PROV_SERIALIZED: COpaquePointer? get() = (6L).toCPointer()

val CERT_STORE_PROV_FILENAME_A: COpaquePointer? get() = (7L).toCPointer()

val CERT_STORE_PROV_FILENAME_W: COpaquePointer? get() = (8L).toCPointer()

const val CERT_STORE_PROV_FILENAME: Int = 8

val CERT_STORE_PROV_SYSTEM_A: COpaquePointer? get() = (9L).toCPointer()

val CERT_STORE_PROV_SYSTEM_W: COpaquePointer? get() = (10L).toCPointer()

const val CERT_STORE_PROV_SYSTEM: Int = 10

val CERT_STORE_PROV_COLLECTION: COpaquePointer? get() = (11L).toCPointer()

val CERT_STORE_PROV_SYSTEM_REGISTRY_A: COpaquePointer? get() = (12L).toCPointer()

val CERT_STORE_PROV_SYSTEM_REGISTRY_W: COpaquePointer? get() = (13L).toCPointer()

const val CERT_STORE_PROV_SYSTEM_REGISTRY: Int = 13

val CERT_STORE_PROV_PHYSICAL_W: COpaquePointer? get() = (14L).toCPointer()

const val CERT_STORE_PROV_PHYSICAL: Int = 14

val CERT_STORE_PROV_SMART_CARD_W: COpaquePointer? get() = (15L).toCPointer()

const val CERT_STORE_PROV_SMART_CARD: Int = 15

val CERT_STORE_PROV_LDAP_W: COpaquePointer? get() = (16L).toCPointer()

const val CERT_STORE_PROV_LDAP: Int = 16

val CERT_STORE_PROV_PKCS12: COpaquePointer? get() = (17L).toCPointer()

const val sz_CERT_STORE_PROV_MEMORY: String = "Memory"

const val sz_CERT_STORE_PROV_FILENAME_W: String = "File"

const val sz_CERT_STORE_PROV_FILENAME: String = "File"

const val sz_CERT_STORE_PROV_SYSTEM_W: String = "System"

const val sz_CERT_STORE_PROV_SYSTEM: String = "System"

const val sz_CERT_STORE_PROV_PKCS7: String = "PKCS7"

const val sz_CERT_STORE_PROV_PKCS12: String = "PKCS12"

const val sz_CERT_STORE_PROV_SERIALIZED: String = "Serialized"

const val sz_CERT_STORE_PROV_COLLECTION: String = "Collection"

const val sz_CERT_STORE_PROV_SYSTEM_REGISTRY_W: String = "SystemRegistry"

const val sz_CERT_STORE_PROV_SYSTEM_REGISTRY: String = "SystemRegistry"

const val sz_CERT_STORE_PROV_PHYSICAL_W: String = "Physical"

const val sz_CERT_STORE_PROV_PHYSICAL: String = "Physical"

const val sz_CERT_STORE_PROV_SMART_CARD_W: String = "SmartCard"

const val sz_CERT_STORE_PROV_SMART_CARD: String = "SmartCard"

const val sz_CERT_STORE_PROV_LDAP_W: String = "Ldap"

const val sz_CERT_STORE_PROV_LDAP: String = "Ldap"

const val CERT_STORE_SIGNATURE_FLAG: UInt = 0x1u

const val CERT_STORE_TIME_VALIDITY_FLAG: UInt = 0x2u

const val CERT_STORE_REVOCATION_FLAG: UInt = 0x4u

const val CERT_STORE_NO_CRL_FLAG: UInt = 0x10000u

const val CERT_STORE_NO_ISSUER_FLAG: UInt = 0x20000u

const val CERT_STORE_BASE_CRL_FLAG: UInt = 0x100u

const val CERT_STORE_DELTA_CRL_FLAG: UInt = 0x200u

const val CERT_STORE_UNSAFE_PHYSICAL_FLAG: UInt = 0x20u

const val CERT_STORE_SHARE_STORE_FLAG: UInt = 0x40u

const val CERT_STORE_MANIFOLD_FLAG: UInt = 0x100u

const val CERT_SYSTEM_STORE_MASK: UInt = 0xffff0000u

const val CERT_SYSTEM_STORE_UNPROTECTED_FLAG: UInt = 0x40000000u

const val CERT_SYSTEM_STORE_DEFER_READ_FLAG: UInt = 0x20000000u

const val CERT_SYSTEM_STORE_LOCATION_SHIFT: UInt = 0x10u

const val CERT_SYSTEM_STORE_CURRENT_USER_ID: UInt = 0x1u

const val CERT_SYSTEM_STORE_LOCAL_MACHINE_ID: UInt = 0x2u

const val CERT_SYSTEM_STORE_CURRENT_SERVICE_ID: UInt = 0x4u

const val CERT_SYSTEM_STORE_SERVICES_ID: UInt = 0x5u

const val CERT_SYSTEM_STORE_USERS_ID: UInt = 0x6u

const val CERT_SYSTEM_STORE_CURRENT_USER_GROUP_POLICY_ID: UInt = 0x7u

const val CERT_SYSTEM_STORE_LOCAL_MACHINE_GROUP_POLICY_ID: UInt = 0x8u

const val CERT_SYSTEM_STORE_LOCAL_MACHINE_ENTERPRISE_ID: UInt = 0x9u

const val CERT_SYSTEM_STORE_LOCAL_MACHINE_WCOS_ID: UInt = 0xau

const val CERT_GROUP_POLICY_SYSTEM_STORE_REGPATH: String = "Software\\Policies\\Microsoft\\SystemCertificates"

const val CERT_EFSBLOB_VALUE_NAME: String = "EFSBlob"

const val CERT_PROT_ROOT_FLAGS_VALUE_NAME: String = "Flags"

const val CERT_PROT_ROOT_DISABLE_CURRENT_USER_FLAG: UInt = 0x1u

const val CERT_PROT_ROOT_INHIBIT_ADD_AT_INIT_FLAG: UInt = 0x2u

const val CERT_PROT_ROOT_INHIBIT_PURGE_LM_FLAG: UInt = 0x4u

const val CERT_PROT_ROOT_DISABLE_LM_AUTH_FLAG: UInt = 0x8u

const val CERT_PROT_ROOT_ONLY_LM_GPT_FLAG: UInt = 0x8u

const val CERT_PROT_ROOT_DISABLE_NT_AUTH_REQUIRED_FLAG: UInt = 0x10u

const val CERT_PROT_ROOT_DISABLE_NOT_DEFINED_NAME_CONSTRAINT_FLAG: UInt = 0x20u

const val CERT_PROT_ROOT_DISABLE_PEER_TRUST: UInt = 0x10000u

const val CERT_PROT_ROOT_PEER_USAGES_VALUE_NAME: String = "PeerUsages"

const val CERT_PROT_ROOT_PEER_USAGES_VALUE_NAME_A: String = "PeerUsages"

const val CERT_LOCAL_MACHINE_SYSTEM_STORE_REGPATH: String = "Software\\Microsoft\\SystemCertificates"

const val CERT_TRUST_PUB_AUTHENTICODE_FLAGS_VALUE_NAME: String = "AuthenticodeFlags"

const val CERT_TRUST_PUB_ALLOW_TRUST_MASK: UInt = 0x3u

const val CERT_TRUST_PUB_ALLOW_END_USER_TRUST: UInt = 0x0u

const val CERT_TRUST_PUB_ALLOW_MACHINE_ADMIN_TRUST: UInt = 0x1u

const val CERT_TRUST_PUB_ALLOW_ENTERPRISE_ADMIN_TRUST: UInt = 0x2u

const val CERT_TRUST_PUB_CHECK_PUBLISHER_REV_FLAG: UInt = 0x100u

const val CERT_TRUST_PUB_CHECK_TIMESTAMP_REV_FLAG: UInt = 0x200u

const val CERT_OCM_SUBCOMPONENTS_LOCAL_MACHINE_REGPATH: String = "SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Setup\\OC Manager\\Subcomponents"

const val CERT_OCM_SUBCOMPONENTS_ROOT_AUTO_UPDATE_VALUE_NAME: String = "RootAutoUpdate"

const val CERT_DISABLE_ROOT_AUTO_UPDATE_VALUE_NAME: String = "DisableRootAutoUpdate"

const val CERT_ENABLE_DISALLOWED_CERT_AUTO_UPDATE_VALUE_NAME: String = "EnableDisallowedCertAutoUpdate"

const val CERT_DISABLE_PIN_RULES_AUTO_UPDATE_VALUE_NAME: String = "DisablePinRulesAutoUpdate"

const val CERT_AUTO_UPDATE_ROOT_DIR_URL_VALUE_NAME: String = "RootDirUrl"

const val CERT_AUTO_UPDATE_SYNC_FROM_DIR_URL_VALUE_NAME: String = "SyncFromDirUrl"

const val CERT_AUTH_ROOT_AUTO_UPDATE_ROOT_DIR_URL_VALUE_NAME: String = "RootDirUrl"

const val CERT_AUTH_ROOT_AUTO_UPDATE_SYNC_DELTA_TIME_VALUE_NAME: String = "SyncDeltaTime"

const val CERT_AUTH_ROOT_AUTO_UPDATE_FLAGS_VALUE_NAME: String = "Flags"

const val CERT_AUTH_ROOT_AUTO_UPDATE_DISABLE_UNTRUSTED_ROOT_LOGGING_FLAG: UInt = 0x1u

const val CERT_AUTH_ROOT_AUTO_UPDATE_DISABLE_PARTIAL_CHAIN_LOGGING_FLAG: UInt = 0x2u

const val CERT_AUTO_UPDATE_DISABLE_RANDOM_QUERY_STRING_FLAG: UInt = 0x4u

const val CERT_AUTH_ROOT_AUTO_UPDATE_LAST_SYNC_TIME_VALUE_NAME: String = "LastSyncTime"

const val CERT_AUTH_ROOT_AUTO_UPDATE_ENCODED_CTL_VALUE_NAME: String = "EncodedCtl"

const val CERT_AUTH_ROOT_CTL_FILENAME: String = "authroot.stl"

const val CERT_AUTH_ROOT_CTL_FILENAME_A: String = "authroot.stl"

const val CERT_AUTH_ROOT_CAB_FILENAME: String = "authrootstl.cab"

const val CERT_AUTH_ROOT_SEQ_FILENAME: String = "authrootseq.txt"

const val CERT_AUTH_ROOT_CERT_EXT: String = ".crt"

const val CERT_DISALLOWED_CERT_AUTO_UPDATE_SYNC_DELTA_TIME_VALUE_NAME: String = "DisallowedCertSyncDeltaTime"

const val CERT_DISALLOWED_CERT_AUTO_UPDATE_LAST_SYNC_TIME_VALUE_NAME: String = "DisallowedCertLastSyncTime"

const val CERT_DISALLOWED_CERT_AUTO_UPDATE_ENCODED_CTL_VALUE_NAME: String = "DisallowedCertEncodedCtl"

const val CERT_DISALLOWED_CERT_CTL_FILENAME: String = "disallowedcert.stl"

const val CERT_DISALLOWED_CERT_CTL_FILENAME_A: String = "disallowedcert.stl"

const val CERT_DISALLOWED_CERT_CAB_FILENAME: String = "disallowedcertstl.cab"

const val CERT_DISALLOWED_CERT_AUTO_UPDATE_LIST_IDENTIFIER: String = "DisallowedCert_AutoUpdate_1"

const val CERT_PIN_RULES_AUTO_UPDATE_SYNC_DELTA_TIME_VALUE_NAME: String = "PinRulesSyncDeltaTime"

const val CERT_PIN_RULES_AUTO_UPDATE_LAST_SYNC_TIME_VALUE_NAME: String = "PinRulesLastSyncTime"

const val CERT_PIN_RULES_AUTO_UPDATE_ENCODED_CTL_VALUE_NAME: String = "PinRulesEncodedCtl"

const val CERT_PIN_RULES_CTL_FILENAME: String = "pinrules.stl"

const val CERT_PIN_RULES_CTL_FILENAME_A: String = "pinrules.stl"

const val CERT_PIN_RULES_CAB_FILENAME: String = "pinrulesstl.cab"

const val CERT_PIN_RULES_AUTO_UPDATE_LIST_IDENTIFIER: String = "PinRules_AutoUpdate_1"

const val CERT_REGISTRY_STORE_REMOTE_FLAG: UInt = 0x10000u

const val CERT_REGISTRY_STORE_SERIALIZED_FLAG: UInt = 0x20000u

const val CERT_REGISTRY_STORE_CLIENT_GPT_FLAG: UInt = 0x80000000u

const val CERT_REGISTRY_STORE_LM_GPT_FLAG: UInt = 0x1000000u

const val CERT_REGISTRY_STORE_ROAMING_FLAG: UInt = 0x40000u

const val CERT_REGISTRY_STORE_MY_IE_DIRTY_FLAG: UInt = 0x80000u

const val CERT_REGISTRY_STORE_EXTERNAL_FLAG: UInt = 0x100000u

const val CERT_IE_DIRTY_FLAGS_REGPATH: String = "Software\\Microsoft\\Cryptography\\IEDirtyFlags"

const val CERT_FILE_STORE_COMMIT_ENABLE_FLAG: UInt = 0x10000u

const val CERT_LDAP_STORE_SIGN_FLAG: UInt = 0x10000u

const val CERT_LDAP_STORE_AREC_EXCLUSIVE_FLAG: UInt = 0x20000u

const val CERT_LDAP_STORE_OPENED_FLAG: UInt = 0x40000u

const val CERT_LDAP_STORE_UNBIND_FLAG: UInt = 0x80000u

const val CRYPT_OID_OPEN_STORE_PROV_FUNC: String = "CertDllOpenStoreProv"

const val CERT_STORE_PROV_GP_SYSTEM_STORE_FLAG: UInt = 0x20u

const val CERT_STORE_PROV_SHARED_USER_FLAG: UInt = 0x40u

const val CERT_STORE_PROV_CLOSE_FUNC: UInt = 0x0u

const val CERT_STORE_PROV_READ_CERT_FUNC: UInt = 0x1u

const val CERT_STORE_PROV_WRITE_CERT_FUNC: UInt = 0x2u

const val CERT_STORE_PROV_DELETE_CERT_FUNC: UInt = 0x3u

const val CERT_STORE_PROV_SET_CERT_PROPERTY_FUNC: UInt = 0x4u

const val CERT_STORE_PROV_READ_CRL_FUNC: UInt = 0x5u

const val CERT_STORE_PROV_WRITE_CRL_FUNC: UInt = 0x6u

const val CERT_STORE_PROV_DELETE_CRL_FUNC: UInt = 0x7u

const val CERT_STORE_PROV_SET_CRL_PROPERTY_FUNC: UInt = 0x8u

const val CERT_STORE_PROV_READ_CTL_FUNC: UInt = 0x9u

const val CERT_STORE_PROV_WRITE_CTL_FUNC: UInt = 0xau

const val CERT_STORE_PROV_DELETE_CTL_FUNC: UInt = 0xbu

const val CERT_STORE_PROV_SET_CTL_PROPERTY_FUNC: UInt = 0xcu

const val CERT_STORE_PROV_CONTROL_FUNC: UInt = 0xdu

const val CERT_STORE_PROV_FIND_CERT_FUNC: UInt = 0xeu

const val CERT_STORE_PROV_FREE_FIND_CERT_FUNC: UInt = 0xfu

const val CERT_STORE_PROV_GET_CERT_PROPERTY_FUNC: UInt = 0x10u

const val CERT_STORE_PROV_FIND_CRL_FUNC: UInt = 0x11u

const val CERT_STORE_PROV_FREE_FIND_CRL_FUNC: UInt = 0x12u

const val CERT_STORE_PROV_GET_CRL_PROPERTY_FUNC: UInt = 0x13u

const val CERT_STORE_PROV_FIND_CTL_FUNC: UInt = 0x14u

const val CERT_STORE_PROV_FREE_FIND_CTL_FUNC: UInt = 0x15u

const val CERT_STORE_PROV_GET_CTL_PROPERTY_FUNC: UInt = 0x16u

const val CERT_STORE_PROV_WRITE_ADD_FLAG: UInt = 0x1u

const val CERT_STORE_SAVE_AS_PKCS12: UInt = 0x3u

const val CERT_CLOSE_STORE_FORCE_FLAG: UInt = 0x1u

const val CERT_CLOSE_STORE_CHECK_FLAG: UInt = 0x2u

const val CERT_COMPARE_MASK: UInt = 0xffffu

const val CERT_COMPARE_ANY: UInt = 0x0u

const val CERT_COMPARE_SHA1_HASH: UInt = 0x1u

const val CERT_COMPARE_NAME: UInt = 0x2u

const val CERT_COMPARE_ATTR: UInt = 0x3u

const val CERT_COMPARE_MD5_HASH: UInt = 0x4u

const val CERT_COMPARE_PROPERTY: UInt = 0x5u

const val CERT_COMPARE_PUBLIC_KEY: UInt = 0x6u

const val CERT_COMPARE_HASH: UInt = 0x1u

const val CERT_COMPARE_NAME_STR_A: UInt = 0x7u

const val CERT_COMPARE_NAME_STR_W: UInt = 0x8u

const val CERT_COMPARE_KEY_SPEC: UInt = 0x9u

const val CERT_COMPARE_ENHKEY_USAGE: UInt = 0xau

const val CERT_COMPARE_CTL_USAGE: UInt = 0xau

const val CERT_COMPARE_SUBJECT_CERT: UInt = 0xbu

const val CERT_COMPARE_ISSUER_OF: UInt = 0xcu

const val CERT_COMPARE_EXISTING: UInt = 0xdu

const val CERT_COMPARE_SIGNATURE_HASH: UInt = 0xeu

const val CERT_COMPARE_KEY_IDENTIFIER: UInt = 0xfu

const val CERT_COMPARE_CERT_ID: UInt = 0x10u

const val CERT_COMPARE_CROSS_CERT_DIST_POINTS: UInt = 0x11u

const val CERT_COMPARE_PUBKEY_MD5_HASH: UInt = 0x12u

const val CERT_COMPARE_SUBJECT_INFO_ACCESS: UInt = 0x13u

const val CERT_COMPARE_HASH_STR: UInt = 0x14u

const val CERT_COMPARE_HAS_PRIVATE_KEY: UInt = 0x15u

const val CERT_COMPARE_SHA256_HASH: UInt = 0x16u

const val CERT_COMPARE_SHA1_SHA256_HASH: UInt = 0x17u

const val CERT_SET_PROPERTY_IGNORE_PERSIST_ERROR_FLAG: UInt = 0x80000000u

const val CERT_SET_PROPERTY_INHIBIT_PERSIST_FLAG: UInt = 0x40000000u

const val CTL_ENTRY_FROM_PROP_CHAIN_FLAG: UInt = 0x1u

const val CRL_FIND_ANY: UInt = 0x0u

const val CRL_FIND_ISSUED_BY: UInt = 0x1u

const val CRL_FIND_EXISTING: UInt = 0x2u

const val CRL_FIND_ISSUED_FOR: UInt = 0x3u

const val CRL_FIND_ISSUED_BY_AKI_FLAG: UInt = 0x1u

const val CRL_FIND_ISSUED_BY_SIGNATURE_FLAG: UInt = 0x2u

const val CRL_FIND_ISSUED_BY_DELTA_FLAG: UInt = 0x4u

const val CRL_FIND_ISSUED_BY_BASE_FLAG: UInt = 0x8u

const val CRL_FIND_ISSUED_FOR_SET_STRONG_PROPERTIES_FLAG: UInt = 0x10u

const val CERT_STORE_ADD_NEW: UInt = 0x1u

const val CERT_STORE_ADD_USE_EXISTING: UInt = 0x2u

const val CERT_STORE_ADD_REPLACE_EXISTING: UInt = 0x3u

const val CERT_STORE_ADD_ALWAYS: UInt = 0x4u

const val CERT_STORE_ADD_REPLACE_EXISTING_INHERIT_PROPERTIES: UInt = 0x5u

const val CERT_STORE_ADD_NEWER: UInt = 0x6u

const val CERT_STORE_ADD_NEWER_INHERIT_PROPERTIES: UInt = 0x7u

const val CERT_STORE_CERTIFICATE_CONTEXT: UInt = 0x1u

const val CERT_STORE_CRL_CONTEXT: UInt = 0x2u

const val CERT_STORE_CTL_CONTEXT: UInt = 0x3u

const val CTL_ANY_SUBJECT_TYPE: UInt = 0x1u

const val CTL_CERT_SUBJECT_TYPE: UInt = 0x2u

const val CTL_FIND_NO_LIST_ID_CBDATA: UInt = 0xffffffffu

const val CERT_STORE_CTRL_RESYNC: UInt = 0x1u

const val CERT_STORE_CTRL_NOTIFY_CHANGE: UInt = 0x2u

const val CERT_STORE_CTRL_COMMIT: UInt = 0x3u

const val CERT_STORE_CTRL_AUTO_RESYNC: UInt = 0x4u

const val CERT_STORE_CTRL_CANCEL_NOTIFY: UInt = 0x5u

const val CERT_STORE_LOCALIZED_NAME_PROP_ID: UInt = 0x1000u

const val CERT_CREATE_CONTEXT_NOCOPY_FLAG: UInt = 0x1u

const val CERT_CREATE_CONTEXT_SORTED_FLAG: UInt = 0x2u

const val CERT_CREATE_CONTEXT_NO_HCRYPTMSG_FLAG: UInt = 0x4u

const val CERT_CREATE_CONTEXT_NO_ENTRY_FLAG: UInt = 0x8u

const val CERT_PHYSICAL_STORE_ADD_ENABLE_FLAG: UInt = 0x1u

const val CERT_PHYSICAL_STORE_OPEN_DISABLE_FLAG: UInt = 0x2u

const val CERT_PHYSICAL_STORE_REMOTE_OPEN_DISABLE_FLAG: UInt = 0x4u

const val CERT_PHYSICAL_STORE_INSERT_COMPUTER_NAME_ENABLE_FLAG: UInt = 0x8u

const val CERT_PHYSICAL_STORE_PREDEFINED_ENUM_FLAG: UInt = 0x1u

const val CERT_PHYSICAL_STORE_DEFAULT_NAME: String = ".Default"

const val CERT_PHYSICAL_STORE_GROUP_POLICY_NAME: String = ".GroupPolicy"

const val CERT_PHYSICAL_STORE_LOCAL_MACHINE_NAME: String = ".LocalMachine"

const val CERT_PHYSICAL_STORE_DS_USER_CERTIFICATE_NAME: String = ".UserCertificate"

const val CERT_PHYSICAL_STORE_LOCAL_MACHINE_GROUP_POLICY_NAME: String = ".LocalMachineGroupPolicy"

const val CERT_PHYSICAL_STORE_ENTERPRISE_NAME: String = ".Enterprise"

const val CERT_PHYSICAL_STORE_AUTH_ROOT_NAME: String = ".AuthRoot"

const val CERT_PHYSICAL_STORE_SMART_CARD_NAME: String = ".SmartCard"

const val CRYPT_OID_OPEN_SYSTEM_STORE_PROV_FUNC: String = "CertDllOpenSystemStoreProv"

const val CRYPT_OID_REGISTER_SYSTEM_STORE_FUNC: String = "CertDllRegisterSystemStore"

const val CRYPT_OID_UNREGISTER_SYSTEM_STORE_FUNC: String = "CertDllUnregisterSystemStore"

const val CRYPT_OID_ENUM_SYSTEM_STORE_FUNC: String = "CertDllEnumSystemStore"

const val CRYPT_OID_REGISTER_PHYSICAL_STORE_FUNC: String = "CertDllRegisterPhysicalStore"

const val CRYPT_OID_UNREGISTER_PHYSICAL_STORE_FUNC: String = "CertDllUnregisterPhysicalStore"

const val CRYPT_OID_ENUM_PHYSICAL_STORE_FUNC: String = "CertDllEnumPhysicalStore"

const val CRYPT_OID_SYSTEM_STORE_LOCATION_VALUE_NAME: String = "SystemStoreLocation"

const val CMSG_TRUSTED_SIGNER_FLAG: UInt = 0x1u

const val CMSG_SIGNER_ONLY_FLAG: UInt = 0x2u

const val CMSG_USE_SIGNER_INDEX_FLAG: UInt = 0x4u

const val CMSG_CMS_ENCAPSULATED_CTL_FLAG: UInt = 0x8000u

const val CMSG_ENCODE_SORTED_CTL_FLAG: UInt = 0x1u

const val CMSG_ENCODE_HASHED_SUBJECT_IDENTIFIER_FLAG: UInt = 0x2u

const val CERT_VERIFY_INHIBIT_CTL_UPDATE_FLAG: UInt = 0x1u

const val CERT_VERIFY_TRUSTED_SIGNERS_FLAG: UInt = 0x2u

const val CERT_VERIFY_NO_TIME_CHECK_FLAG: UInt = 0x4u

const val CERT_VERIFY_ALLOW_MORE_USAGE_FLAG: UInt = 0x8u

const val CERT_VERIFY_UPDATED_CTL_FLAG: UInt = 0x1u

const val CERT_CONTEXT_REVOCATION_TYPE: UInt = 0x1u

const val CERT_VERIFY_REV_CHAIN_FLAG: UInt = 0x1u

const val CERT_VERIFY_CACHE_ONLY_BASED_REVOCATION: UInt = 0x2u

const val CERT_VERIFY_REV_ACCUMULATIVE_TIMEOUT_FLAG: UInt = 0x4u

const val CERT_VERIFY_REV_SERVER_OCSP_FLAG: UInt = 0x8u

const val CERT_VERIFY_REV_NO_OCSP_FAILOVER_TO_CRL_FLAG: UInt = 0x10u

const val CERT_VERIFY_REV_SERVER_OCSP_WIRE_ONLY_FLAG: UInt = 0x20u

const val CERT_UNICODE_IS_RDN_ATTRS_FLAG: UInt = 0x1u

const val CERT_CASE_INSENSITIVE_IS_RDN_ATTRS_FLAG: UInt = 0x2u

const val CRYPT_VERIFY_CERT_SIGN_SUBJECT_BLOB: UInt = 0x1u

const val CRYPT_VERIFY_CERT_SIGN_SUBJECT_CERT: UInt = 0x2u

const val CRYPT_VERIFY_CERT_SIGN_SUBJECT_CRL: UInt = 0x3u

const val CRYPT_VERIFY_CERT_SIGN_SUBJECT_OCSP_BASIC_SIGNED_RESPONSE: UInt = 0x4u

const val CRYPT_VERIFY_CERT_SIGN_ISSUER_PUBKEY: UInt = 0x1u

const val CRYPT_VERIFY_CERT_SIGN_ISSUER_CERT: UInt = 0x2u

const val CRYPT_VERIFY_CERT_SIGN_ISSUER_CHAIN: UInt = 0x3u

const val CRYPT_VERIFY_CERT_SIGN_ISSUER_NULL: UInt = 0x4u

const val CRYPT_VERIFY_CERT_SIGN_CHECK_WEAK_HASH_FLAG: UInt = 0x8u

const val CRYPT_OID_EXTRACT_ENCODED_SIGNATURE_PARAMETERS_FUNC: String = "CryptDllExtractEncodedSignatureParameters"

const val CRYPT_OID_SIGN_AND_ENCODE_HASH_FUNC: String = "CryptDllSignAndEncodeHash"

const val CRYPT_OID_VERIFY_ENCODED_SIGNATURE_FUNC: String = "CryptDllVerifyEncodedSignature"

const val CRYPT_OID_EXPORT_PUBLIC_KEY_INFO_FUNC: String = "CryptDllExportPublicKeyInfoEx"

const val CRYPT_OID_EXPORT_PUBLIC_KEY_INFO_EX2_FUNC: String = "CryptDllExportPublicKeyInfoEx2"

const val CRYPT_OID_EXPORT_PUBLIC_KEY_INFO_FROM_BCRYPT_HANDLE_FUNC: String = "CryptDllExportPublicKeyInfoFromBCryptKeyHandle"

const val CRYPT_OID_IMPORT_PUBLIC_KEY_INFO_FUNC: String = "CryptDllImportPublicKeyInfoEx"

const val CRYPT_OID_IMPORT_PUBLIC_KEY_INFO_EX2_FUNC: String = "CryptDllImportPublicKeyInfoEx2"

const val CRYPT_OID_IMPORT_PRIVATE_KEY_INFO_FUNC: String = "CryptDllImportPrivateKeyInfoEx"

const val CRYPT_OID_EXPORT_PRIVATE_KEY_INFO_FUNC: String = "CryptDllExportPrivateKeyInfoEx"

const val CRYPT_DELETE_KEYSET: UInt = 0x10u

const val CERT_XML_NAME_STR: UInt = 0x4u

const val CERT_NAME_STR_SEMICOLON_FLAG: UInt = 0x40000000u

const val CERT_NAME_STR_NO_PLUS_FLAG: UInt = 0x20000000u

const val CERT_NAME_STR_NO_QUOTING_FLAG: UInt = 0x10000000u

const val CERT_NAME_STR_CRLF_FLAG: UInt = 0x8000000u

const val CERT_NAME_STR_COMMA_FLAG: UInt = 0x4000000u

const val CERT_NAME_STR_REVERSE_FLAG: UInt = 0x2000000u

const val CERT_NAME_STR_FORWARD_FLAG: UInt = 0x1000000u

const val CERT_NAME_STR_DISABLE_IE4_UTF8_FLAG: UInt = 0x10000u

const val CERT_NAME_STR_ENABLE_T61_UNICODE_FLAG: UInt = 0x20000u

const val CERT_NAME_STR_ENABLE_UTF8_UNICODE_FLAG: UInt = 0x40000u

const val CERT_NAME_STR_FORCE_UTF8_DIR_STR_FLAG: UInt = 0x80000u

const val CERT_NAME_STR_DISABLE_UTF8_DIR_STR_FLAG: UInt = 0x100000u

const val CERT_NAME_STR_ENABLE_PUNYCODE_FLAG: UInt = 0x200000u

const val CERT_NAME_EMAIL_TYPE: UInt = 0x1u

const val CERT_NAME_RDN_TYPE: UInt = 0x2u

const val CERT_NAME_ATTR_TYPE: UInt = 0x3u

const val CERT_NAME_SIMPLE_DISPLAY_TYPE: UInt = 0x4u

const val CERT_NAME_FRIENDLY_DISPLAY_TYPE: UInt = 0x5u

const val CERT_NAME_DNS_TYPE: UInt = 0x6u

const val CERT_NAME_URL_TYPE: UInt = 0x7u

const val CERT_NAME_UPN_TYPE: UInt = 0x8u

const val CERT_NAME_ISSUER_FLAG: UInt = 0x1u

const val CERT_NAME_DISABLE_IE4_UTF8_FLAG: UInt = 0x10000u

const val CERT_NAME_SEARCH_ALL_NAMES_FLAG: UInt = 0x2u

const val CRYPT_MESSAGE_BARE_CONTENT_OUT_FLAG: UInt = 0x1u

const val CRYPT_MESSAGE_ENCAPSULATED_CONTENT_OUT_FLAG: UInt = 0x2u

const val CRYPT_MESSAGE_KEYID_SIGNER_FLAG: UInt = 0x4u

const val CRYPT_MESSAGE_SILENT_KEYSET_FLAG: UInt = 0x40u

const val CRYPT_MESSAGE_KEYID_RECIPIENT_FLAG: UInt = 0x4u

val CREDENTIAL_OID_PASSWORD_CREDENTIALS_A: COpaquePointer? get() = (1L).toCPointer()

val CREDENTIAL_OID_PASSWORD_CREDENTIALS_W: COpaquePointer? get() = (2L).toCPointer()

const val CREDENTIAL_OID_PASSWORD_CREDENTIALS: Int = 2

const val SCHEME_OID_RETRIEVE_ENCODED_OBJECT_FUNC: String = "SchemeDllRetrieveEncodedObject"

const val SCHEME_OID_RETRIEVE_ENCODED_OBJECTW_FUNC: String = "SchemeDllRetrieveEncodedObjectW"

const val CONTEXT_OID_CREATE_OBJECT_CONTEXT_FUNC: String = "ContextDllCreateObjectContext"

val CONTEXT_OID_CERTIFICATE: COpaquePointer? get() = (1L).toCPointer()

val CONTEXT_OID_CRL: COpaquePointer? get() = (2L).toCPointer()

val CONTEXT_OID_CTL: COpaquePointer? get() = (3L).toCPointer()

val CONTEXT_OID_PKCS7: COpaquePointer? get() = (4L).toCPointer()

val CONTEXT_OID_CAPI2_ANY: COpaquePointer? get() = (5L).toCPointer()

val CONTEXT_OID_OCSP_RESP: COpaquePointer? get() = (6L).toCPointer()

const val CRYPT_RETRIEVE_MULTIPLE_OBJECTS: UInt = 0x1u

const val CRYPT_CACHE_ONLY_RETRIEVAL: UInt = 0x2u

const val CRYPT_WIRE_ONLY_RETRIEVAL: UInt = 0x4u

const val CRYPT_DONT_CACHE_RESULT: UInt = 0x8u

const val CRYPT_ASYNC_RETRIEVAL: UInt = 0x10u

const val CRYPT_STICKY_CACHE_RETRIEVAL: UInt = 0x1000u

const val CRYPT_LDAP_SCOPE_BASE_ONLY_RETRIEVAL: UInt = 0x2000u

const val CRYPT_OFFLINE_CHECK_RETRIEVAL: UInt = 0x4000u

const val CRYPT_LDAP_INSERT_ENTRY_ATTRIBUTE: UInt = 0x8000u

const val CRYPT_LDAP_SIGN_RETRIEVAL: UInt = 0x10000u

const val CRYPT_NO_AUTH_RETRIEVAL: UInt = 0x20000u

const val CRYPT_LDAP_AREC_EXCLUSIVE_RETRIEVAL: UInt = 0x40000u

const val CRYPT_AIA_RETRIEVAL: UInt = 0x80000u

const val CRYPT_HTTP_POST_RETRIEVAL: UInt = 0x100000u

const val CRYPT_PROXY_CACHE_RETRIEVAL: UInt = 0x200000u

const val CRYPT_NOT_MODIFIED_RETRIEVAL: UInt = 0x400000u

const val CRYPT_ENABLE_SSL_REVOCATION_RETRIEVAL: UInt = 0x800000u

const val CRYPT_RANDOM_QUERY_STRING_RETRIEVAL: UInt = 0x4000000u

const val CRYPT_ENABLE_FILE_RETRIEVAL: UInt = 0x8000000u

const val CRYPT_CREATE_NEW_FLUSH_ENTRY: UInt = 0x10000000u

const val CRYPT_VERIFY_CONTEXT_SIGNATURE: UInt = 0x20u

const val CRYPT_VERIFY_DATA_HASH: UInt = 0x40u

const val CRYPT_KEEP_TIME_VALID: UInt = 0x80u

const val CRYPT_DONT_VERIFY_SIGNATURE: UInt = 0x100u

const val CRYPT_DONT_CHECK_TIME_VALIDITY: UInt = 0x200u

const val CRYPT_CHECK_FRESHNESS_TIME_VALIDITY: UInt = 0x400u

const val CRYPT_ACCUMULATIVE_TIMEOUT: UInt = 0x800u

const val CRYPT_OCSP_ONLY_RETRIEVAL: UInt = 0x1000000u

const val CRYPT_NO_OCSP_FAILOVER_TO_CRL_RETRIEVAL: UInt = 0x2000000u

const val CRYPTNET_URL_CACHE_PRE_FETCH_NONE: UInt = 0x0u

const val CRYPTNET_URL_CACHE_PRE_FETCH_BLOB: UInt = 0x1u

const val CRYPTNET_URL_CACHE_PRE_FETCH_CRL: UInt = 0x2u

const val CRYPTNET_URL_CACHE_PRE_FETCH_OCSP: UInt = 0x3u

const val CRYPTNET_URL_CACHE_PRE_FETCH_AUTOROOT_CAB: UInt = 0x5u

const val CRYPTNET_URL_CACHE_PRE_FETCH_DISALLOWED_CERT_CAB: UInt = 0x6u

const val CRYPTNET_URL_CACHE_PRE_FETCH_PIN_RULES_CAB: UInt = 0x7u

const val CRYPTNET_URL_CACHE_DEFAULT_FLUSH: UInt = 0x0u

const val CRYPTNET_URL_CACHE_DISABLE_FLUSH: UInt = 0xffffffffu

const val CRYPTNET_URL_CACHE_RESPONSE_NONE: UInt = 0x0u

const val CRYPTNET_URL_CACHE_RESPONSE_HTTP: UInt = 0x1u

const val CRYPTNET_URL_CACHE_RESPONSE_VALIDATED: UInt = 0x8000u

const val CRYPT_RETRIEVE_MAX_ERROR_CONTENT_LENGTH: UInt = 0x1000u

val CRYPT_PARAM_ASYNC_RETRIEVAL_COMPLETION: COpaquePointer? get() = (1L).toCPointer()

val CRYPT_PARAM_CANCEL_ASYNC_RETRIEVAL: COpaquePointer? get() = (2L).toCPointer()

const val URL_OID_GET_OBJECT_URL_FUNC: String = "UrlDllGetObjectUrl"

val URL_OID_CERTIFICATE_ISSUER: COpaquePointer? get() = (1L).toCPointer()

val URL_OID_CERTIFICATE_CRL_DIST_POINT: COpaquePointer? get() = (2L).toCPointer()

val URL_OID_CTL_ISSUER: COpaquePointer? get() = (3L).toCPointer()

val URL_OID_CTL_NEXT_UPDATE: COpaquePointer? get() = (4L).toCPointer()

val URL_OID_CRL_ISSUER: COpaquePointer? get() = (5L).toCPointer()

val URL_OID_CERTIFICATE_FRESHEST_CRL: COpaquePointer? get() = (6L).toCPointer()

val URL_OID_CRL_FRESHEST_CRL: COpaquePointer? get() = (7L).toCPointer()

val URL_OID_CROSS_CERT_DIST_POINT: COpaquePointer? get() = (8L).toCPointer()

val URL_OID_CERTIFICATE_OCSP: COpaquePointer? get() = (9L).toCPointer()

val URL_OID_CERTIFICATE_OCSP_AND_CRL_DIST_POINT: COpaquePointer? get() = (10L).toCPointer()

val URL_OID_CERTIFICATE_CRL_DIST_POINT_AND_OCSP: COpaquePointer? get() = (11L).toCPointer()

val URL_OID_CROSS_CERT_SUBJECT_INFO_ACCESS: COpaquePointer? get() = (12L).toCPointer()

val URL_OID_CERTIFICATE_ONLY_OCSP: COpaquePointer? get() = (13L).toCPointer()

const val TIME_VALID_OID_GET_OBJECT_FUNC: String = "TimeValidDllGetObject"

val TIME_VALID_OID_GET_CTL: COpaquePointer? get() = (1L).toCPointer()

val TIME_VALID_OID_GET_CRL: COpaquePointer? get() = (2L).toCPointer()

val TIME_VALID_OID_GET_CRL_FROM_CERT: COpaquePointer? get() = (3L).toCPointer()

val TIME_VALID_OID_GET_FRESHEST_CRL_FROM_CERT: COpaquePointer? get() = (4L).toCPointer()

val TIME_VALID_OID_GET_FRESHEST_CRL_FROM_CRL: COpaquePointer? get() = (5L).toCPointer()

const val TIME_VALID_OID_FLUSH_OBJECT_FUNC: String = "TimeValidDllFlushObject"

val TIME_VALID_OID_FLUSH_CTL: COpaquePointer? get() = (1L).toCPointer()

val TIME_VALID_OID_FLUSH_CRL: COpaquePointer? get() = (2L).toCPointer()

val TIME_VALID_OID_FLUSH_CRL_FROM_CERT: COpaquePointer? get() = (3L).toCPointer()

val TIME_VALID_OID_FLUSH_FRESHEST_CRL_FROM_CERT: COpaquePointer? get() = (4L).toCPointer()

val TIME_VALID_OID_FLUSH_FRESHEST_CRL_FROM_CRL: COpaquePointer? get() = (5L).toCPointer()

const val CRYPT_KEYID_MACHINE_FLAG: UInt = 0x20u

const val CRYPT_KEYID_ALLOC_FLAG: UInt = 0x8000u

const val CRYPT_KEYID_DELETE_FLAG: UInt = 0x10u

const val CRYPT_KEYID_SET_NEW_FLAG: UInt = 0x2000u

const val CERT_CHAIN_CONFIG_REGPATH: String = "Software\\Microsoft\\Cryptography\\OID\\EncodingType 0\\CertDllCreateCertificateChainEngine\\Config"

const val CERT_CHAIN_MAX_URL_RETRIEVAL_BYTE_COUNT_VALUE_NAME: String = "MaxUrlRetrievalByteCount"

const val CERT_CHAIN_CACHE_RESYNC_FILETIME_VALUE_NAME: String = "ChainCacheResyncFiletime"

const val CERT_CHAIN_DISABLE_MANDATORY_BASIC_CONSTRAINTS_VALUE_NAME: String = "DisableMandatoryBasicConstraints"

const val CERT_CHAIN_DISABLE_CA_NAME_CONSTRAINTS_VALUE_NAME: String = "DisableCANameConstraints"

const val CERT_CHAIN_DISABLE_UNSUPPORTED_CRITICAL_EXTENSIONS_VALUE_NAME: String = "DisableUnsupportedCriticalExtensions"

const val CERT_CHAIN_MAX_AIA_URL_COUNT_IN_CERT_VALUE_NAME: String = "MaxAIAUrlCountInCert"

const val CERT_CHAIN_MAX_AIA_URL_COUNT_IN_CERT_DEFAULT: UInt = 0x5u

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_COUNT_PER_CHAIN_VALUE_NAME: String = "MaxAIAUrlRetrievalCountPerChain"

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_COUNT_PER_CHAIN_DEFAULT: UInt = 0x3u

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_BYTE_COUNT_VALUE_NAME: String = "MaxAIAUrlRetrievalByteCount"

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_BYTE_COUNT_DEFAULT: UInt = 0x186a0u

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_CERT_COUNT_VALUE_NAME: String = "MaxAIAUrlRetrievalCertCount"

const val CERT_CHAIN_MAX_AIA_URL_RETRIEVAL_CERT_COUNT_DEFAULT: UInt = 0xau

const val CERT_CHAIN_OCSP_VALIDITY_SECONDS_VALUE_NAME: String = "OcspValiditySeconds"

const val CERT_CHAIN_DISABLE_SERIAL_CHAIN_VALUE_NAME: String = "DisableSerialChain"

const val CERT_CHAIN_SERIAL_CHAIN_LOG_FILE_NAME_VALUE_NAME: String = "SerialChainLogFileName"

const val CERT_CHAIN_DISABLE_SYNC_WITH_SSL_TIME_VALUE_NAME: String = "DisableSyncWithSslTime"

const val CERT_CHAIN_MAX_SSL_TIME_UPDATED_EVENT_COUNT_VALUE_NAME: String = "MaxSslTimeUpdatedEventCount"

const val CERT_CHAIN_MAX_SSL_TIME_UPDATED_EVENT_COUNT_DEFAULT: UInt = 0x5u

const val CERT_CHAIN_MAX_SSL_TIME_UPDATED_EVENT_COUNT_DISABLE: UInt = 0xffffffffu

const val CERT_CHAIN_SSL_HANDSHAKE_LOG_FILE_NAME_VALUE_NAME: String = "SslHandshakeLogFileName"

const val CERT_CHAIN_ENABLE_WEAK_SIGNATURE_FLAGS_VALUE_NAME: String = "EnableWeakSignatureFlags"

const val CERT_CHAIN_ENABLE_MD2_MD4_FLAG: UInt = 0x1u

const val CERT_CHAIN_ENABLE_WEAK_RSA_ROOT_FLAG: UInt = 0x2u

const val CERT_CHAIN_ENABLE_WEAK_LOGGING_FLAG: UInt = 0x4u

const val CERT_CHAIN_ENABLE_ONLY_WEAK_LOGGING_FLAG: UInt = 0x8u

const val CERT_CHAIN_MIN_RSA_PUB_KEY_BIT_LENGTH_VALUE_NAME: String = "MinRsaPubKeyBitLength"

const val CERT_CHAIN_MIN_RSA_PUB_KEY_BIT_LENGTH_DEFAULT: UInt = 0x3ffu

const val CERT_CHAIN_MIN_RSA_PUB_KEY_BIT_LENGTH_DISABLE: UInt = 0xffffffffu

const val CERT_CHAIN_MIN_WEAK_RSA_PUB_KEY_BIT_LENGTH_VALUE_NAME: String = "MinWeakRsaPubKeyBitLength"

const val CERT_CHAIN_MIN_WEAK_RSA_PUB_KEY_BIT_LENGTH_DEFAULT: UInt = 0x7ffu

const val CERT_CHAIN_MIN_WEAK_RSA_PUB_KEY_BIT_LENGTH_DISABLE: UInt = 0xffffffffu

const val CERT_CHAIN_MIN_TELEMETRY_RSA_PUB_KEY_BIT_LENGTH_VALUE_NAME: String = "MinTelemetryRsaPubKeyBitLength"

const val CERT_CHAIN_MIN_TELEMETRY_RSA_PUB_KEY_BIT_LENGTH_DEFAULT: UInt = 0x7ffu

const val CERT_CHAIN_MIN_TELEMETRY_RSA_PUB_KEY_BIT_LENGTH_DISABLE: UInt = 0xffffffffu

const val CERT_CHAIN_WEAK_RSA_PUB_KEY_TIME_VALUE_NAME: String = "WeakRsaPubKeyTime"

const val CERT_CHAIN_WEAK_SIGNATURE_LOG_DIR_VALUE_NAME: String = "WeakSignatureLogDir"

const val CERT_CHAIN_DEFAULT_CONFIG_SUBDIR: String = "Default"

const val CERT_CHAIN_WEAK_PREFIX_NAME: String = "Weak"

const val CERT_CHAIN_WEAK_THIRD_PARTY_CONFIG_NAME: String = "ThirdParty"

const val CERT_CHAIN_WEAK_ALL_CONFIG_NAME: String = "All"

const val CERT_CHAIN_WEAK_FLAGS_NAME: String = "Flags"

const val CERT_CHAIN_WEAK_HYGIENE_NAME: String = "Hygiene"

const val CERT_CHAIN_WEAK_AFTER_TIME_NAME: String = "AfterTime"

const val CERT_CHAIN_WEAK_FILE_HASH_AFTER_TIME_NAME: String = "FileHashAfterTime"

const val CERT_CHAIN_WEAK_TIMESTAMP_HASH_AFTER_TIME_NAME: String = "TimestampHashAfterTime"

const val CERT_CHAIN_WEAK_MIN_BIT_LENGTH_NAME: String = "MinBitLength"

const val CERT_CHAIN_WEAK_SHA256_ALLOW_NAME: String = "Sha256Allow"

const val CERT_CHAIN_MIN_PUB_KEY_BIT_LENGTH_DISABLE: UInt = 0xffffffffu

const val CERT_CHAIN_ENABLE_WEAK_SETTINGS_FLAG: UInt = 0x80000000u

const val CERT_CHAIN_DISABLE_ECC_PARA_FLAG: UInt = 0x10u

const val CERT_CHAIN_DISABLE_ALL_EKU_WEAK_FLAG: UInt = 0x10000u

const val CERT_CHAIN_ENABLE_ALL_EKU_HYGIENE_FLAG: UInt = 0x20000u

const val CERT_CHAIN_DISABLE_OPT_IN_SERVER_AUTH_WEAK_FLAG: UInt = 0x40000u

const val CERT_CHAIN_DISABLE_SERVER_AUTH_WEAK_FLAG: UInt = 0x100000u

const val CERT_CHAIN_ENABLE_SERVER_AUTH_HYGIENE_FLAG: UInt = 0x200000u

const val CERT_CHAIN_DISABLE_CODE_SIGNING_WEAK_FLAG: UInt = 0x400000u

const val CERT_CHAIN_DISABLE_MOTW_CODE_SIGNING_WEAK_FLAG: UInt = 0x800000u

const val CERT_CHAIN_ENABLE_CODE_SIGNING_HYGIENE_FLAG: UInt = 0x1000000u

const val CERT_CHAIN_ENABLE_MOTW_CODE_SIGNING_HYGIENE_FLAG: UInt = 0x2000000u

const val CERT_CHAIN_DISABLE_TIMESTAMP_WEAK_FLAG: UInt = 0x4000000u

const val CERT_CHAIN_DISABLE_MOTW_TIMESTAMP_WEAK_FLAG: UInt = 0x8000000u

const val CERT_CHAIN_ENABLE_TIMESTAMP_HYGIENE_FLAG: UInt = 0x10000000u

const val CERT_CHAIN_ENABLE_MOTW_TIMESTAMP_HYGIENE_FLAG: UInt = 0x20000000u

const val CERT_CHAIN_MOTW_IGNORE_AFTER_TIME_WEAK_FLAG: UInt = 0x40000000u

const val CERT_CHAIN_DISABLE_FILE_HASH_WEAK_FLAG: UInt = 0x1000u

const val CERT_CHAIN_DISABLE_MOTW_FILE_HASH_WEAK_FLAG: UInt = 0x2000u

const val CERT_CHAIN_DISABLE_TIMESTAMP_HASH_WEAK_FLAG: UInt = 0x4000u

const val CERT_CHAIN_DISABLE_MOTW_TIMESTAMP_HASH_WEAK_FLAG: UInt = 0x8000u

const val CERT_CHAIN_OPT_IN_WEAK_FLAGS: UInt = 0x40000u

const val CERT_CHAIN_AUTO_CURRENT_USER: UInt = 0x1u

const val CERT_CHAIN_AUTO_LOCAL_MACHINE: UInt = 0x2u

const val CERT_CHAIN_AUTO_IMPERSONATED: UInt = 0x3u

const val CERT_CHAIN_AUTO_PROCESS_INFO: UInt = 0x4u

const val CERT_CHAIN_AUTO_PINRULE_INFO: UInt = 0x5u

const val CERT_CHAIN_AUTO_NETWORK_INFO: UInt = 0x6u

const val CERT_CHAIN_AUTO_SERIAL_LOCAL_MACHINE: UInt = 0x7u

const val CERT_CHAIN_AUTO_HPKP_RULE_INFO: UInt = 0x8u

const val CERT_CHAIN_AUTO_FLAGS_VALUE_NAME: String = "AutoFlags"

const val CERT_CHAIN_AUTO_FLUSH_DISABLE_FLAG: UInt = 0x1u

const val CERT_CHAIN_AUTO_LOG_CREATE_FLAG: UInt = 0x2u

const val CERT_CHAIN_AUTO_LOG_FREE_FLAG: UInt = 0x4u

const val CERT_CHAIN_AUTO_LOG_FLUSH_FLAG: UInt = 0x8u

const val CERT_CHAIN_AUTO_FLUSH_FIRST_DELTA_SECONDS_VALUE_NAME: String = "AutoFlushFirstDeltaSeconds"

const val CERT_CHAIN_AUTO_FLUSH_NEXT_DELTA_SECONDS_VALUE_NAME: String = "AutoFlushNextDeltaSeconds"

const val CERT_CHAIN_AUTO_LOG_FILE_NAME_VALUE_NAME: String = "AutoLogFileName"

const val CERT_CHAIN_DISABLE_AUTO_FLUSH_PROCESS_NAME_LIST_VALUE_NAME: String = "DisableAutoFlushProcessNameList"

const val CERT_SRV_OCSP_RESP_MIN_VALIDITY_SECONDS_VALUE_NAME: String = "SrvOcspRespMinValiditySeconds"

const val CERT_SRV_OCSP_RESP_URL_RETRIEVAL_TIMEOUT_MILLISECONDS_VALUE_NAME: String = "SrvOcspRespUrlRetrievalTimeoutMilliseconds"

const val CERT_SRV_OCSP_RESP_MAX_BEFORE_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "SrvOcspRespMaxBeforeNextUpdateSeconds"

const val CERT_SRV_OCSP_RESP_MIN_BEFORE_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "SrvOcspRespMinBeforeNextUpdateSeconds"

const val CERT_SRV_OCSP_RESP_MIN_AFTER_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "SrvOcspRespMinAfterNextUpdateSeconds"

const val CERT_SRV_OCSP_RESP_MIN_SYNC_CERT_FILE_SECONDS_VALUE_NAME: String = "SrvOcspRespMinSyncCertFileSeconds"

const val CERT_SRV_OCSP_RESP_MIN_SYNC_CERT_FILE_SECONDS_DEFAULT: UInt = 0x5u

const val CERT_SRV_OCSP_RESP_MAX_SYNC_CERT_FILE_SECONDS_VALUE_NAME: String = "SrvOcspRespMaxSyncCertFileSeconds"

const val CRYPTNET_MAX_CACHED_OCSP_PER_CRL_COUNT_VALUE_NAME: String = "CryptnetMaxCachedOcspPerCrlCount"

const val CRYPTNET_MAX_CACHED_OCSP_PER_CRL_COUNT_DEFAULT: UInt = 0x1f4u

const val CRYPTNET_OCSP_AFTER_CRL_DISABLE: UInt = 0xffffffffu

const val CRYPTNET_URL_CACHE_DEFAULT_FLUSH_EXEMPT_SECONDS_VALUE_NAME: String = "CryptnetDefaultFlushExemptSeconds"

const val CRYPTNET_PRE_FETCH_MIN_MAX_AGE_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMinMaxAgeSeconds"

const val CRYPTNET_PRE_FETCH_MAX_MAX_AGE_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMaxMaxAgeSeconds"

const val CRYPTNET_PRE_FETCH_MIN_OCSP_VALIDITY_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMinOcspValidityPeriodSeconds"

const val CRYPTNET_PRE_FETCH_AFTER_PUBLISH_PRE_FETCH_DIVISOR_VALUE_NAME: String = "CryptnetPreFetchAfterPublishPreFetchDivisor"

const val CRYPTNET_PRE_FETCH_AFTER_PUBLISH_PRE_FETCH_DIVISOR_DEFAULT: UInt = 0xau

const val CRYPTNET_PRE_FETCH_BEFORE_NEXT_UPDATE_PRE_FETCH_DIVISOR_VALUE_NAME: String = "CryptnetPreFetchBeforeNextUpdatePreFetchDivisor"

const val CRYPTNET_PRE_FETCH_BEFORE_NEXT_UPDATE_PRE_FETCH_DIVISOR_DEFAULT: UInt = 0x14u

const val CRYPTNET_PRE_FETCH_MIN_BEFORE_NEXT_UPDATE_PRE_FETCH_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMinBeforeNextUpdatePreFetchSeconds"

const val CRYPTNET_PRE_FETCH_VALIDITY_PERIOD_AFTER_NEXT_UPDATE_PRE_FETCH_DIVISOR_VALUE_NAME: String = "CryptnetPreFetchValidityPeriodAfterNextUpdatePreFetchDivisor"

const val CRYPTNET_PRE_FETCH_VALIDITY_PERIOD_AFTER_NEXT_UPDATE_PRE_FETCH_DIVISOR_DEFAULT: UInt = 0xau

const val CRYPTNET_PRE_FETCH_MAX_AFTER_NEXT_UPDATE_PRE_FETCH_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMaxAfterNextUpdatePreFetchPeriodSeconds"

const val CRYPTNET_PRE_FETCH_MIN_AFTER_NEXT_UPDATE_PRE_FETCH_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchMinAfterNextUpdatePreFetchPeriodSeconds"

const val CRYPTNET_PRE_FETCH_AFTER_CURRENT_TIME_PRE_FETCH_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchAfterCurrentTimePreFetchPeriodSeconds"

const val CRYPTNET_PRE_FETCH_TRIGGER_PERIOD_SECONDS_VALUE_NAME: String = "CryptnetPreFetchTriggerPeriodSeconds"

const val CRYPTNET_PRE_FETCH_TRIGGER_DISABLE: UInt = 0xffffffffu

const val CRYPTNET_PRE_FETCH_SCAN_AFTER_TRIGGER_DELAY_SECONDS_VALUE_NAME: String = "CryptnetPreFetchScanAfterTriggerDelaySeconds"

const val CRYPTNET_PRE_FETCH_SCAN_AFTER_TRIGGER_DELAY_SECONDS_DEFAULT: UInt = 0x3cu

const val CRYPTNET_PRE_FETCH_RETRIEVAL_TIMEOUT_SECONDS_VALUE_NAME: String = "CryptnetPreFetchRetrievalTimeoutSeconds"

const val CRYPTNET_CRL_PRE_FETCH_PROCESS_NAME_LIST_VALUE_NAME: String = "ProcessNameList"

const val CRYPTNET_CRL_PRE_FETCH_URL_LIST_VALUE_NAME: String = "PreFetchUrlList"

const val CRYPTNET_CRL_PRE_FETCH_DISABLE_INFORMATION_EVENTS_VALUE_NAME: String = "DisableInformationEvents"

const val CRYPTNET_CRL_PRE_FETCH_LOG_FILE_NAME_VALUE_NAME: String = "LogFileName"

const val CRYPTNET_CRL_PRE_FETCH_TIMEOUT_SECONDS_VALUE_NAME: String = "TimeoutSeconds"

const val CRYPTNET_CRL_PRE_FETCH_MAX_AGE_SECONDS_VALUE_NAME: String = "MaxAgeSeconds"

const val CRYPTNET_CRL_PRE_FETCH_PUBLISH_BEFORE_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "PublishBeforeNextUpdateSeconds"

const val CRYPTNET_CRL_PRE_FETCH_PUBLISH_RANDOM_INTERVAL_SECONDS_VALUE_NAME: String = "PublishRandomIntervalSeconds"

const val CRYPTNET_CRL_PRE_FETCH_MIN_BEFORE_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "MinBeforeNextUpdateSeconds"

const val CRYPTNET_CRL_PRE_FETCH_MIN_AFTER_NEXT_UPDATE_SECONDS_VALUE_NAME: String = "MinAfterNextUpdateSeconds"

const val CERT_CHAIN_URL_RETRIEVAL_TIMEOUT_MILLISECONDS_VALUE_NAME: String = "ChainUrlRetrievalTimeoutMilliseconds"

const val CERT_CHAIN_REV_ACCUMULATIVE_URL_RETRIEVAL_TIMEOUT_MILLISECONDS_VALUE_NAME: String = "ChainRevAccumulativeUrlRetrievalTimeoutMilliseconds"

const val CERT_RETR_BEHAVIOR_INET_AUTH_VALUE_NAME: String = "EnableInetUnknownAuth"

const val CERT_RETR_BEHAVIOR_INET_STATUS_VALUE_NAME: String = "EnableInetLocal"

const val CERT_RETR_BEHAVIOR_FILE_VALUE_NAME: String = "AllowFileUrlScheme"

const val CERT_RETR_BEHAVIOR_LDAP_VALUE_NAME: String = "DisableLDAPSignAndEncrypt"

const val CRYPTNET_CACHED_OCSP_SWITCH_TO_CRL_COUNT_VALUE_NAME: String = "CryptnetCachedOcspSwitchToCrlCount"

const val CRYPTNET_CACHED_OCSP_SWITCH_TO_CRL_COUNT_DEFAULT: UInt = 0x32u

const val CRYPTNET_CRL_BEFORE_OCSP_ENABLE: UInt = 0xffffffffu

const val CERT_CHAIN_DISABLE_AIA_URL_RETRIEVAL_VALUE_NAME: String = "DisableAIAUrlRetrieval"

const val CERT_CHAIN_OPTIONS_VALUE_NAME: String = "Options"

const val CERT_CHAIN_OPTION_DISABLE_AIA_URL_RETRIEVAL: UInt = 0x2u

const val CERT_CHAIN_OPTION_ENABLE_SIA_URL_RETRIEVAL: UInt = 0x4u

const val CERT_CHAIN_CROSS_CERT_DOWNLOAD_INTERVAL_HOURS_VALUE_NAME: String = "CrossCertDownloadIntervalHours"

const val CERT_CHAIN_CRL_VALIDITY_EXT_PERIOD_HOURS_VALUE_NAME: String = "CRLValidityExtensionPeriod"

const val CERT_CHAIN_CRL_VALIDITY_EXT_PERIOD_HOURS_DEFAULT: UInt = 0xcu

const val CERT_CHAIN_CACHE_END_CERT: UInt = 0x1u

const val CERT_CHAIN_THREAD_STORE_SYNC: UInt = 0x2u

const val CERT_CHAIN_CACHE_ONLY_URL_RETRIEVAL: UInt = 0x4u

const val CERT_CHAIN_USE_LOCAL_MACHINE_STORE: UInt = 0x8u

const val CERT_CHAIN_ENABLE_CACHE_AUTO_UPDATE: UInt = 0x10u

const val CERT_CHAIN_ENABLE_SHARE_STORE: UInt = 0x20u

const val CERT_CHAIN_EXCLUSIVE_ENABLE_CA_FLAG: UInt = 0x1u

const val CERT_TRUST_NO_ERROR: UInt = 0x0u

const val CERT_TRUST_IS_NOT_TIME_VALID: UInt = 0x1u

const val CERT_TRUST_IS_NOT_TIME_NESTED: UInt = 0x2u

const val CERT_TRUST_IS_REVOKED: UInt = 0x4u

const val CERT_TRUST_IS_NOT_SIGNATURE_VALID: UInt = 0x8u

const val CERT_TRUST_IS_NOT_VALID_FOR_USAGE: UInt = 0x10u

const val CERT_TRUST_IS_UNTRUSTED_ROOT: UInt = 0x20u

const val CERT_TRUST_REVOCATION_STATUS_UNKNOWN: UInt = 0x40u

const val CERT_TRUST_IS_CYCLIC: UInt = 0x80u

const val CERT_TRUST_INVALID_EXTENSION: UInt = 0x100u

const val CERT_TRUST_INVALID_POLICY_CONSTRAINTS: UInt = 0x200u

const val CERT_TRUST_INVALID_BASIC_CONSTRAINTS: UInt = 0x400u

const val CERT_TRUST_INVALID_NAME_CONSTRAINTS: UInt = 0x800u

const val CERT_TRUST_HAS_NOT_SUPPORTED_NAME_CONSTRAINT: UInt = 0x1000u

const val CERT_TRUST_HAS_NOT_DEFINED_NAME_CONSTRAINT: UInt = 0x2000u

const val CERT_TRUST_HAS_NOT_PERMITTED_NAME_CONSTRAINT: UInt = 0x4000u

const val CERT_TRUST_HAS_EXCLUDED_NAME_CONSTRAINT: UInt = 0x8000u

const val CERT_TRUST_IS_OFFLINE_REVOCATION: UInt = 0x1000000u

const val CERT_TRUST_NO_ISSUANCE_CHAIN_POLICY: UInt = 0x2000000u

const val CERT_TRUST_IS_EXPLICIT_DISTRUST: UInt = 0x4000000u

const val CERT_TRUST_HAS_NOT_SUPPORTED_CRITICAL_EXT: UInt = 0x8000000u

const val CERT_TRUST_HAS_WEAK_SIGNATURE: UInt = 0x100000u

const val CERT_TRUST_HAS_WEAK_HYGIENE: UInt = 0x200000u

const val CERT_TRUST_HAS_MIN_TELEMETRY_RSA: UInt = 0x400000u

const val CERT_TRUST_HAS_MIN_WEAK_RSA: UInt = 0x800000u

const val CERT_TRUST_IS_PARTIAL_CHAIN: UInt = 0x10000u

const val CERT_TRUST_CTL_IS_NOT_TIME_VALID: UInt = 0x20000u

const val CERT_TRUST_CTL_IS_NOT_SIGNATURE_VALID: UInt = 0x40000u

const val CERT_TRUST_CTL_IS_NOT_VALID_FOR_USAGE: UInt = 0x80000u

const val CERT_TRUST_HAS_EXACT_MATCH_ISSUER: UInt = 0x1u

const val CERT_TRUST_HAS_KEY_MATCH_ISSUER: UInt = 0x2u

const val CERT_TRUST_HAS_NAME_MATCH_ISSUER: UInt = 0x4u

const val CERT_TRUST_IS_SELF_SIGNED: UInt = 0x8u

const val CERT_TRUST_AUTO_UPDATE_CA_REVOCATION: UInt = 0x10u

const val CERT_TRUST_AUTO_UPDATE_END_REVOCATION: UInt = 0x20u

const val CERT_TRUST_NO_OCSP_FAILOVER_TO_CRL: UInt = 0x40u

const val CERT_TRUST_IS_KEY_ROLLOVER: UInt = 0x80u

const val CERT_TRUST_SSL_HANDSHAKE_OCSP: UInt = 0x40000u

const val CERT_TRUST_SSL_TIME_VALID_OCSP: UInt = 0x80000u

const val CERT_TRUST_SSL_RECONNECT_OCSP: UInt = 0x100000u

const val CERT_TRUST_HAS_PREFERRED_ISSUER: UInt = 0x100u

const val CERT_TRUST_HAS_ISSUANCE_CHAIN_POLICY: UInt = 0x200u

const val CERT_TRUST_HAS_VALID_NAME_CONSTRAINTS: UInt = 0x400u

const val CERT_TRUST_IS_PEER_TRUSTED: UInt = 0x800u

const val CERT_TRUST_HAS_CRL_VALIDITY_EXTENDED: UInt = 0x1000u

const val CERT_TRUST_IS_FROM_EXCLUSIVE_TRUST_STORE: UInt = 0x2000u

const val CERT_TRUST_IS_CA_TRUSTED: UInt = 0x4000u

const val CERT_TRUST_HAS_AUTO_UPDATE_WEAK_SIGNATURE: UInt = 0x8000u

const val CERT_TRUST_HAS_ALLOW_WEAK_SIGNATURE: UInt = 0x20000u

const val CERT_TRUST_BEFORE_DISALLOWED_CA_FILETIME: UInt = 0x200000u

const val CERT_TRUST_IS_COMPLEX_CHAIN: UInt = 0x10000u

const val CERT_TRUST_SSL_TIME_VALID: UInt = 0x1000000u

const val CERT_TRUST_NO_TIME_CHECK: UInt = 0x2000000u

const val USAGE_MATCH_TYPE_AND: UInt = 0x0u

const val USAGE_MATCH_TYPE_OR: UInt = 0x1u

const val CERT_CHAIN_STRONG_SIGN_DISABLE_END_CHECK_FLAG: UInt = 0x1u

const val CERT_CHAIN_REVOCATION_CHECK_END_CERT: UInt = 0x10000000u

const val CERT_CHAIN_REVOCATION_CHECK_CHAIN: UInt = 0x20000000u

const val CERT_CHAIN_REVOCATION_CHECK_CHAIN_EXCLUDE_ROOT: UInt = 0x40000000u

const val CERT_CHAIN_REVOCATION_CHECK_CACHE_ONLY: UInt = 0x80000000u

const val CERT_CHAIN_REVOCATION_ACCUMULATIVE_TIMEOUT: UInt = 0x8000000u

const val CERT_CHAIN_REVOCATION_CHECK_OCSP_CERT: UInt = 0x4000000u

const val CERT_CHAIN_DISABLE_PASS1_QUALITY_FILTERING: UInt = 0x40u

const val CERT_CHAIN_RETURN_LOWER_QUALITY_CONTEXTS: UInt = 0x80u

const val CERT_CHAIN_DISABLE_AUTH_ROOT_AUTO_UPDATE: UInt = 0x100u

const val CERT_CHAIN_TIMESTAMP_TIME: UInt = 0x200u

const val CERT_CHAIN_ENABLE_PEER_TRUST: UInt = 0x400u

const val CERT_CHAIN_DISABLE_MY_PEER_TRUST: UInt = 0x800u

const val CERT_CHAIN_DISABLE_MD2_MD4: UInt = 0x1000u

const val CERT_CHAIN_DISABLE_AIA: UInt = 0x2000u

const val CERT_CHAIN_HAS_MOTW: UInt = 0x4000u

const val CERT_CHAIN_ONLY_ADDITIONAL_AND_AUTH_ROOT: UInt = 0x8000u

const val CERT_CHAIN_OPT_IN_WEAK_SIGNATURE: UInt = 0x10000u

const val CERT_CHAIN_ENABLE_DISALLOWED_CA: UInt = 0x20000u

val REVOCATION_OID_CRL_REVOCATION: COpaquePointer? get() = (1L).toCPointer()

const val CERT_CHAIN_FIND_BY_ISSUER: UInt = 0x1u

const val CRYPT_OID_VERIFY_CERTIFICATE_CHAIN_POLICY_FUNC: String = "CertDllVerifyCertificateChainPolicy"

val CERT_CHAIN_POLICY_BASE: COpaquePointer? get() = (1L).toCPointer()

val CERT_CHAIN_POLICY_AUTHENTICODE: COpaquePointer? get() = (2L).toCPointer()

val CERT_CHAIN_POLICY_AUTHENTICODE_TS: COpaquePointer? get() = (3L).toCPointer()

val CERT_CHAIN_POLICY_SSL: COpaquePointer? get() = (4L).toCPointer()

val CERT_CHAIN_POLICY_BASIC_CONSTRAINTS: COpaquePointer? get() = (5L).toCPointer()

val CERT_CHAIN_POLICY_NT_AUTH: COpaquePointer? get() = (6L).toCPointer()

val CERT_CHAIN_POLICY_MICROSOFT_ROOT: COpaquePointer? get() = (7L).toCPointer()

val CERT_CHAIN_POLICY_EV: COpaquePointer? get() = (8L).toCPointer()

val CERT_CHAIN_POLICY_SSL_F12: COpaquePointer? get() = (9L).toCPointer()

val CERT_CHAIN_POLICY_SSL_HPKP_HEADER: COpaquePointer? get() = (10L).toCPointer()

val CERT_CHAIN_POLICY_THIRD_PARTY_ROOT: COpaquePointer? get() = (11L).toCPointer()

val CERT_CHAIN_POLICY_SSL_KEY_PIN: COpaquePointer? get() = (12L).toCPointer()

val CERT_CHAIN_POLICY_CT: COpaquePointer? get() = (13L).toCPointer()

const val SSL_F12_ERROR_TEXT_LENGTH: UInt = 0x100u

const val CERT_CHAIN_POLICY_SSL_F12_SUCCESS_LEVEL: UInt = 0x0u

const val CERT_CHAIN_POLICY_SSL_F12_WARNING_LEVEL: UInt = 0x1u

const val CERT_CHAIN_POLICY_SSL_F12_ERROR_LEVEL: UInt = 0x2u

const val CERT_CHAIN_POLICY_SSL_F12_NONE_CATEGORY: UInt = 0x0u

const val CERT_CHAIN_POLICY_SSL_F12_WEAK_CRYPTO_CATEGORY: UInt = 0x1u

const val CERT_CHAIN_POLICY_SSL_F12_ROOT_PROGRAM_CATEGORY: UInt = 0x2u

const val SSL_HPKP_PKP_HEADER_INDEX: UInt = 0x0u

const val SSL_HPKP_PKP_RO_HEADER_INDEX: UInt = 0x1u

const val SSL_HPKP_HEADER_COUNT: UInt = 0x2u

const val SSL_KEY_PIN_ERROR_TEXT_LENGTH: UInt = 0x200u

const val CERT_CHAIN_POLICY_SSL_KEY_PIN_MISMATCH_ERROR: Int = -2

const val CERT_CHAIN_POLICY_SSL_KEY_PIN_MITM_ERROR: Int = -1

const val CERT_CHAIN_POLICY_SSL_KEY_PIN_SUCCESS: UInt = 0x0u

const val CERT_CHAIN_POLICY_SSL_KEY_PIN_MITM_WARNING: UInt = 0x1u

const val CERT_CHAIN_POLICY_SSL_KEY_PIN_MISMATCH_WARNING: UInt = 0x2u

const val CERT_CHAIN_POLICY_CT_ERROR_UNDECODABLE_SCT_EXTENSION: Int = -112

const val CERT_CHAIN_POLICY_CT_ERROR_UNRETRIEVABLE_SCT_EXTENSION: Int = -111

const val CERT_CHAIN_POLICY_CT_ERROR_MISSING_SCT_EXTENSION: Int = -110

const val CERT_CHAIN_POLICY_CT_ERROR_INVALID_ISSUER_CERT: Int = -101

const val CERT_CHAIN_POLICY_CT_ERROR_INVALID_SUBJECT_CERT: Int = -100

const val CERT_CHAIN_POLICY_CT_ERROR_CANNOT_VALIDATE_SCT: Int = -50

const val CERT_CHAIN_POLICY_CT_ERROR_SCT_VALIDATION_STATUS_INSUFFICIENT: Int = -4

const val CERT_CHAIN_POLICY_CT_ERROR_SCT_VALIDATION_STATUS_UNKNOWN_VERSION: Int = -3

const val CERT_CHAIN_POLICY_CT_ERROR_SCT_VALIDATION_STATUS_UNKNOWN_LOG: Int = -2

const val CERT_CHAIN_POLICY_CT_ERROR_SCT_VALIDATION_STATUS_INVALID: Int = -1

const val CERT_CHAIN_POLICY_CT_SUCCESS_SCT_VALIDIDATION_STATUS_VALID: UInt = 0x0u

const val CERT_CHAIN_POLICY_CT_WARNING_OUT_OF_MEMORY: UInt = 0x1u

const val CERT_CHAIN_POLICY_CT_WARNING_BEFORE_CODE_SIGNING_CT_LOGGING: UInt = 0x2u

const val CERT_CHAIN_POLICY_CT_WARNING_NOT_THIRD_PARTY_CERT: UInt = 0x3u

const val CERT_CHAIN_POLICY_CT_WARNING_EXPIRED_ROOT_CTL: UInt = 0x4u

const val CERT_CHAIN_POLICY_CT_WARNING_INVALID_CHAIN_CONTEXT: UInt = 0x32u

const val CERT_CHAIN_POLICY_CT_WARNING_NOT_SUPPORTED_CA: UInt = 0x33u

const val CERT_CHAIN_POLICY_CT_WARNING_MISSING_ROOT_CTL: UInt = 0x34u

const val CERT_CHAIN_POLICY_CT_WARNING_MISSING_CT_EXT: UInt = 0x3cu

const val CERT_CHAIN_POLICY_CT_WARNING_INVALID_CT_EXT: UInt = 0x3du

const val CERT_CHAIN_POLICY_CT_WARNING_UNABLE_TO_DECODE_EXT: UInt = 0x3eu

const val CERT_CHAIN_POLICY_CT_WARNING_UNABLE_TO_DECODE_PARAMETERS: UInt = 0x46u

const val CERT_CHAIN_POLICY_CT_WARNING_INVALID_TEMP_FILE: UInt = 0x50u

const val CERT_CHAIN_POLICY_CT_WARNING_CANNOT_CREATE_TEMP_FILE: UInt = 0x51u

const val CERT_CHAIN_POLICY_CT_WARNING_CANNOT_WRITE_TEMP_FILE: UInt = 0x52u

const val CERT_CHAIN_POLICY_CT_WARNING_CANNOT_LOAD_CTLOG_STORE_FILE: UInt = 0x53u

const val CERT_CHAIN_POLICY_CT_WARNING_FAILED_INIT: UInt = 0x5au

const val CERT_CHAIN_POLICY_CT_WARNING_HASHING_ERROR: UInt = 0xc8u

const val CERT_CHAIN_POLICY_CT_WARNING_INVALID_STR: UInt = 0xc9u

const val CERT_CHAIN_POLICY_CT_WARNING_CANNOT_CREATE_POLICY: UInt = 0x12cu

const val CRYPT_STRING_BASE64URI: UInt = 0xdu

const val CRYPT_STRING_ENCODEMASK: UInt = 0xffu

const val CRYPT_STRING_RESERVED100: UInt = 0x100u

const val CRYPT_STRING_RESERVED200: UInt = 0x200u

const val CRYPT_STRING_PERCENTESCAPE: UInt = 0x8000000u

const val CRYPT_STRING_HASHDATA: UInt = 0x10000000u

const val CRYPT_STRING_NOCRLF: UInt = 0x40000000u

const val CRYPT_STRING_NOCR: UInt = 0x80000000u

const val szOID_PKCS_12_PbeIds: String = "1.2.840.113549.1.12.1"

const val szOID_PKCS_12_pbeWithSHA1And128BitRC4: String = "1.2.840.113549.1.12.1.1"

const val szOID_PKCS_12_pbeWithSHA1And40BitRC4: String = "1.2.840.113549.1.12.1.2"

const val szOID_PKCS_12_pbeWithSHA1And3KeyTripleDES: String = "1.2.840.113549.1.12.1.3"

const val szOID_PKCS_12_pbeWithSHA1And2KeyTripleDES: String = "1.2.840.113549.1.12.1.4"

const val szOID_PKCS_12_pbeWithSHA1And128BitRC2: String = "1.2.840.113549.1.12.1.5"

const val szOID_PKCS_12_pbeWithSHA1And40BitRC2: String = "1.2.840.113549.1.12.1.6"

const val szOID_PKCS_5_PBKDF2: String = "1.2.840.113549.1.5.12"

const val szOID_PKCS_5_PBES2: String = "1.2.840.113549.1.5.13"

const val PKCS12_IMPORT_SILENT: UInt = 0x40u

const val PKCS12_ONLY_CERTIFICATES: UInt = 0x400u

const val PKCS12_ONLY_NOT_ENCRYPTED_CERTIFICATES: UInt = 0x800u

const val PKCS12_VIRTUAL_ISOLATION_KEY: UInt = 0x10000u

const val PKCS12_IMPORT_RESERVED_MASK: UInt = 0xffff0000u

const val PKCS12_NAMED_NO_PERSIST_KEY: UInt = 0x20000u

const val PKCS12_ONLY_CERTIFICATES_PROVIDER_TYPE: UInt = 0x0u

const val PKCS12_ONLY_CERTIFICATES_PROVIDER_NAME: String = "PfxProvider"

const val PKCS12_ONLY_CERTIFICATES_CONTAINER_NAME: String = "PfxContainer"

const val REPORT_NO_PRIVATE_KEY: UInt = 0x1u

const val REPORT_NOT_ABLE_TO_EXPORT_PRIVATE_KEY: UInt = 0x2u

const val EXPORT_PRIVATE_KEYS: UInt = 0x4u

const val PKCS12_PROTECT_TO_DOMAIN_SIDS: UInt = 0x20u

const val PKCS12_EXPORT_SILENT: UInt = 0x40u

const val PKCS12_EXPORT_PBES2_PARAMS: UInt = 0x80u

const val PKCS12_DISABLE_ENCRYPT_CERTIFICATES: UInt = 0x100u

const val PKCS12_ENCRYPT_CERTIFICATES: UInt = 0x200u

const val PKCS12_EXPORT_ECC_CURVE_PARAMETERS: UInt = 0x1000u

const val PKCS12_EXPORT_ECC_CURVE_OID: UInt = 0x2000u

const val PKCS12_EXPORT_RESERVED_MASK: UInt = 0xffff0000u

const val PKCS12_PBKDF2_ID_HMAC_SHA1: String = "1.2.840.113549.2.7"

const val PKCS12_PBKDF2_ID_HMAC_SHA256: String = "1.2.840.113549.2.9"

const val PKCS12_PBKDF2_ID_HMAC_SHA384: String = "1.2.840.113549.2.10"

const val PKCS12_PBKDF2_ID_HMAC_SHA512: String = "1.2.840.113549.2.11"

const val PKCS12_PBES2_ALG_AES256_SHA256: String = "AES256-SHA256"

const val PKCS12_CONFIG_REGPATH: String = "Software\\Microsoft\\Windows\\CurrentVersion\\PFX"

const val PKCS12_ENCRYPT_CERTIFICATES_VALUE_NAME: String = "EncryptCertificates"

const val CERT_SERVER_OCSP_RESPONSE_OPEN_PARA_READ_FLAG: UInt = 0x1u

const val CERT_SERVER_OCSP_RESPONSE_OPEN_PARA_WRITE_FLAG: UInt = 0x2u

const val CERT_SERVER_OCSP_RESPONSE_ASYNC_FLAG: UInt = 0x1u

val CERT_RETRIEVE_ISSUER_LOGO: COpaquePointer? get() = (1L).toCPointer()

val CERT_RETRIEVE_SUBJECT_LOGO: COpaquePointer? get() = (2L).toCPointer()

val CERT_RETRIEVE_COMMUNITY_LOGO: COpaquePointer? get() = (3L).toCPointer()

val CERT_RETRIEVE_BIOMETRIC_PREDEFINED_BASE_TYPE: COpaquePointer? get() = (1000L).toCPointer()

const val CERT_SELECT_MAX_PARA: UInt = 0x1f4u

const val CERT_SELECT_BY_ISSUER_DISPLAYNAME: UInt = 0xcu

const val CERT_SELECT_BY_FRIENDLYNAME: UInt = 0xdu

const val CERT_SELECT_BY_THUMBPRINT: UInt = 0xeu

const val CERT_SELECT_ALLOW_EXPIRED: UInt = 0x1u

const val CERT_SELECT_TRUSTED_ROOT: UInt = 0x2u

const val CERT_SELECT_DISALLOW_SELFSIGNED: UInt = 0x4u

const val CERT_SELECT_HAS_PRIVATE_KEY: UInt = 0x8u

const val CERT_SELECT_HAS_KEY_FOR_SIGNATURE: UInt = 0x10u

const val CERT_SELECT_HAS_KEY_FOR_KEY_EXCHANGE: UInt = 0x20u

const val CERT_SELECT_HARDWARE_ONLY: UInt = 0x40u

const val CERT_SELECT_ALLOW_DUPLICATES: UInt = 0x80u

const val CERT_SELECT_IGNORE_AUTOSELECT: UInt = 0x100u

const val TIMESTAMP_FAILURE_BAD_ALG: UInt = 0x0u

const val TIMESTAMP_FAILURE_BAD_REQUEST: UInt = 0x2u

const val TIMESTAMP_FAILURE_BAD_FORMAT: UInt = 0x5u

const val TIMESTAMP_FAILURE_TIME_NOT_AVAILABLE: UInt = 0xeu

const val TIMESTAMP_FAILURE_POLICY_NOT_SUPPORTED: UInt = 0xfu

const val TIMESTAMP_FAILURE_EXTENSION_NOT_SUPPORTED: UInt = 0x10u

const val TIMESTAMP_FAILURE_INFO_NOT_AVAILABLE: UInt = 0x11u

const val TIMESTAMP_FAILURE_SYSTEM_FAILURE: UInt = 0x19u

const val TIMESTAMP_DONT_HASH_DATA: UInt = 0x1u

const val TIMESTAMP_VERIFY_CONTEXT_SIGNATURE: UInt = 0x20u

const val TIMESTAMP_NO_AUTH_RETRIEVAL: UInt = 0x20000u

const val CRYPT_OBJECT_LOCATOR_SPN_NAME_TYPE: UInt = 0x1u

const val CRYPT_OBJECT_LOCATOR_LAST_RESERVED_NAME_TYPE: UInt = 0x20u

const val CRYPT_OBJECT_LOCATOR_FIRST_RESERVED_USER_NAME_TYPE: UInt = 0x21u

const val CRYPT_OBJECT_LOCATOR_LAST_RESERVED_USER_NAME_TYPE: UInt = 0xffffu

const val SSL_OBJECT_LOCATOR_PFX_FUNC: String = "SslObjectLocatorInitializePfx"

const val SSL_OBJECT_LOCATOR_ISSUER_LIST_FUNC: String = "SslObjectLocatorInitializeIssuerList"

const val SSL_OBJECT_LOCATOR_CERT_VALIDATION_CONFIG_FUNC: String = "SslObjectLocatorInitializeCertValidationConfig"

const val CERT_FILE_HASH_USE_TYPE: UInt = 0x1u

const val CERT_TIMESTAMP_HASH_USE_TYPE: UInt = 0x2u

const val RECIPIENTPOLICYV1: UInt = 0x1u

const val RECIPIENTPOLICYV2: UInt = 0x2u

const val E_ICARD_COMMUNICATION: Int = -1073413888

const val E_ICARD_DATA_ACCESS: Int = -1073413887

const val E_ICARD_EXPORT: Int = -1073413886

const val E_ICARD_IDENTITY: Int = -1073413885

const val E_ICARD_IMPORT: Int = -1073413884

const val E_ICARD_ARGUMENT: Int = -1073413883

const val E_ICARD_REQUEST: Int = -1073413882

const val E_ICARD_INFORMATIONCARD: Int = -1073413881

const val E_ICARD_STOREKEY: Int = -1073413880

const val E_ICARD_LOGOVALIDATION: Int = -1073413879

const val E_ICARD_PASSWORDVALIDATION: Int = -1073413878

const val E_ICARD_POLICY: Int = -1073413877

const val E_ICARD_PROCESSDIED: Int = -1073413876

const val E_ICARD_SERVICEBUSY: Int = -1073413875

const val E_ICARD_SERVICE: Int = -1073413874

const val E_ICARD_SHUTTINGDOWN: Int = -1073413873

const val E_ICARD_TOKENCREATION: Int = -1073413872

const val E_ICARD_TRUSTEXCHANGE: Int = -1073413871

const val E_ICARD_UNTRUSTED: Int = -1073413870

const val E_ICARD_USERCANCELLED: Int = -1073413869

const val E_ICARD_STORE_IMPORT: Int = -1073413868

const val E_ICARD_FAIL: Int = -1073413867

const val E_ICARD_UI_INITIALIZATION: Int = -1073413862

const val E_ICARD_REFRESH_REQUIRED: Int = -1073413760

const val E_ICARD_MISSING_APPLIESTO: Int = -1073413759

const val E_ICARD_INVALID_PROOF_KEY: Int = -1073413758

const val E_ICARD_UNKNOWN_REFERENCE: Int = -1073413757

const val E_ICARD_FAILED_REQUIRED_CLAIMS: Int = -1073413756

const val AUDIT_CARD_WRITTEN: Int = 1074070016

const val AUDIT_CARD_DELETE: Int = 1074070017

const val AUDIT_CARD_IMPORT: Int = 1074070018

const val AUDIT_STORE_IMPORT: Int = 1074070019

const val AUDIT_STORE_EXPORT: Int = 1074070020

const val AUDIT_STORE_DELETE: Int = 1074070021

const val AUDIT_SERVICE_IDLE_STOP: Int = 1074070022

const val BCRYPT_ECC_PARAMETER_HEADER_V1: UInt = 0x1u

const val BCRYPT_COPY_AFTER_PADDING_CHECK_FAILURE_FLAG: UInt = 0x100u

const val MS_SCHANNEL_PROVIDER: String = "Microsoft SSL Protocol Provider"

const val NCRYPT_SSL_CLIENT_FLAG: UInt = 0x1u

const val NCRYPT_SSL_SERVER_FLAG: UInt = 0x2u

const val SSL2_PROTOCOL_VERSION: UInt = 0x2u

const val SSL3_PROTOCOL_VERSION: UInt = 0x300u

const val TLS1_PROTOCOL_VERSION: UInt = 0x301u

const val TLS1_0_PROTOCOL_VERSION: UInt = 0x301u

const val TLS1_1_PROTOCOL_VERSION: UInt = 0x302u

const val TLS1_2_PROTOCOL_VERSION: UInt = 0x303u

const val TLS1_3_PROTOCOL_VERSION: UInt = 0x304u

const val DTLS1_0_PROTOCOL_VERSION: UInt = 0xfeffu

const val DTLS1_2_PROTOCOL_VERSION: UInt = 0xfefdu

const val TLS_RSA_WITH_NULL_MD5: UInt = 0x1u

const val TLS_RSA_WITH_NULL_SHA: UInt = 0x2u

const val TLS_RSA_EXPORT_WITH_RC4_40_MD5: UInt = 0x3u

const val TLS_RSA_WITH_RC4_128_MD5: UInt = 0x4u

const val TLS_RSA_WITH_RC4_128_SHA: UInt = 0x5u

const val TLS_RSA_WITH_DES_CBC_SHA: UInt = 0x9u

const val TLS_RSA_WITH_3DES_EDE_CBC_SHA: UInt = 0xau

const val TLS_DHE_DSS_WITH_DES_CBC_SHA: UInt = 0x12u

const val TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA: UInt = 0x13u

const val TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA: UInt = 0x16u

const val TLS_RSA_WITH_AES_128_CBC_SHA: UInt = 0x2fu

const val TLS_DHE_DSS_WITH_AES_128_CBC_SHA: UInt = 0x32u

const val TLS_DHE_RSA_WITH_AES_128_CBC_SHA: UInt = 0x33u

const val TLS_RSA_WITH_AES_256_CBC_SHA: UInt = 0x35u

const val TLS_DHE_DSS_WITH_AES_256_CBC_SHA: UInt = 0x38u

const val TLS_DHE_RSA_WITH_AES_256_CBC_SHA: UInt = 0x39u

const val TLS_RSA_EXPORT1024_WITH_DES_CBC_SHA: UInt = 0x62u

const val TLS_DHE_DSS_EXPORT1024_WITH_DES_CBC_SHA: UInt = 0x63u

const val TLS_RSA_EXPORT1024_WITH_RC4_56_SHA: UInt = 0x64u

const val TLS_RSA_WITH_NULL_SHA256: UInt = 0x3bu

const val TLS_RSA_WITH_AES_128_CBC_SHA256: UInt = 0x3cu

const val TLS_RSA_WITH_AES_256_CBC_SHA256: UInt = 0x3du

const val TLS_DHE_DSS_WITH_AES_128_CBC_SHA256: UInt = 0x40u

const val TLS_DHE_DSS_WITH_AES_256_CBC_SHA256: UInt = 0x6au

const val TLS_RSA_WITH_AES_128_GCM_SHA256: UInt = 0x9cu

const val TLS_RSA_WITH_AES_256_GCM_SHA384: UInt = 0x9du

const val TLS_DHE_RSA_WITH_AES_128_GCM_SHA256: UInt = 0x9eu

const val TLS_DHE_RSA_WITH_AES_256_GCM_SHA384: UInt = 0x9fu

const val TLS_PSK_WITH_AES_128_GCM_SHA256: UInt = 0xa8u

const val TLS_PSK_WITH_AES_256_GCM_SHA384: UInt = 0xa9u

const val TLS_PSK_WITH_AES_128_CBC_SHA256: UInt = 0xaeu

const val TLS_PSK_WITH_AES_256_CBC_SHA384: UInt = 0xafu

const val TLS_PSK_WITH_NULL_SHA256: UInt = 0xb0u

const val TLS_PSK_WITH_NULL_SHA384: UInt = 0xb1u

const val TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA: UInt = 0xc009u

const val TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA: UInt = 0xc013u

const val TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA: UInt = 0xc00au

const val TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA: UInt = 0xc014u

const val TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256: UInt = 0xc023u

const val TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384: UInt = 0xc024u

const val TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256: UInt = 0xc02bu

const val TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384: UInt = 0xc02cu

const val TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256: UInt = 0xc027u

const val TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384: UInt = 0xc028u

const val TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256: UInt = 0xc02fu

const val TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384: UInt = 0xc030u

const val TLS_AES_128_GCM_SHA256: UInt = 0x1301u

const val TLS_AES_256_GCM_SHA384: UInt = 0x1302u

const val SSL_CK_RC4_128_WITH_MD5: UInt = 0x10080u

const val SSL_CK_RC4_128_EXPORT40_WITH_MD5: UInt = 0x20080u

const val SSL_CK_RC2_128_CBC_WITH_MD5: UInt = 0x30080u

const val SSL_CK_RC2_128_CBC_EXPORT40_WITH_MD5: UInt = 0x40080u

const val SSL_CK_IDEA_128_CBC_WITH_MD5: UInt = 0x50080u

const val SSL_CK_DES_64_CBC_WITH_MD5: UInt = 0x60040u

const val SSL_CK_DES_192_EDE3_CBC_WITH_MD5: UInt = 0x700c0u

const val TLS_ECC_P256_CURVE_KEY_TYPE: UInt = 0x17u

const val TLS_ECC_P384_CURVE_KEY_TYPE: UInt = 0x18u

const val TLS_ECC_P521_CURVE_KEY_TYPE: UInt = 0x19u

const val SSL_ECDSA_ALGORITHM: String = "ECDSA"

const val TLS_PSK_EXCHANGE: String = "PSK"

const val TLS_RSA_PSK_EXCHANGE: String = "RSA_PSK"

const val NCRYPT_SSL_MAX_NAME_SIZE: UInt = 0x40u

const val NCRYPT_SSL_CIPHER_SUITE_EX_VERSION: UInt = 0x1u

const val NCRYPT_SSL_CIPHER_LENGTHS_BLOCK_PADDING: UInt = 0x1u

const val MSCRYPT_ECC_MAX_OID_LENGTH: UInt = 0xffu

const val MSCRYPT_ECC_MAX_CURVE_NAME_LENGTH: UInt = 0xffu

const val NCRYPT_SSL_EAP_PRF_FIELD: UInt = 0xffu

const val NCRYPT_SSL_EAP_ID: UInt = 0x0u

const val NCRYPT_SSL_EAP_TTLSV0_ID: UInt = 0x1u

const val NCRYPT_SSL_EAP_TTLSV0_CHLNG_ID: UInt = 0x2u

const val NCRYPT_SSL_EAP_FAST_ID: UInt = 0x3u

const val SSL_KEY_TYPE_PROPERTY: String = "KEYTYPE"

const val NCRYPT_SSL_SIGN_INCLUDE_HASHOID: UInt = 0x1u

const val NCRYPT_SSL_SIGN_USE_PSS_PADDING: UInt = 0x2u

const val NCRYPT_SSL_EXTERNAL_PSK_FLAG: UInt = 0x1u

const val NCRYPT_SSL_RESUMPTION_PSK_FLAG: UInt = 0x2u

const val CRYPT_PROVIDER_IOCTL__GET_SCHANNEL_INTERFACE: UInt = 0x3f401cu

const val CRYPT_PROVSTRUC_VERSION_V3: UInt = 0x3u

const val CRYPT_MAX_PROVIDER_ID: UInt = 0x3e7u

const val CRYPT_SIG_RESOURCE_VERSION: UInt = 0x100u

const val CRYPT_EXTERNAL_SIGNATURE_LENGTH: UInt = 0x88u

const val CRYPT_SIG_RESOURCE_NUMBER: UInt = 0x29au

const val CRYPT_SIG_RESOURCE: String = "#666"

const val CRYPT_MAC_RESOURCE_NUMBER: UInt = 0x29bu

const val CRYPT_MAC_RESOURCE: String = "#667"

const val CUR_OFFLOAD_VERSION: UInt = 0x1u

const val ROLE_PIN_ALWAYS: UInt = 0x3u

const val ROLE_PUK: UInt = 0x4u

const val CP_PIV_CARD_CAPABILITY_CONTAINER: String = "PIV CCC"

const val CP_PIV_CARD_HOLDER_UNIQUE_IDENTIFIER: String = "PIV CHUID"

const val CP_PIV_CARD_HOLDER_UNSIGNED_UNIQUE_IDENTIFIER: String = "PIV UCHUID"

const val CP_PIV_FINGERPRINT: String = "PIV Fingerprint"

const val CP_PIV_SECURITY_OBJECT: String = "PIV Security Object"

const val CP_PIV_FACIAL_IMAGE: String = "PIV Facial Image"

const val CP_PIV_PRINTED_INFORMATION: String = "PIV Printed Information"

const val CP_PIV_GENERATE_KEY: String = "PIV Generate Key"

const val CP_CARD_PIV: String = "PIV Card"

const val CP_PIV_CERTIFICATE: String = "PIV Certificate"

const val CP_PIV_PUBLIC_KEY: String = "PIV Public Key"

const val CP_PIV_KEY_HISTORY_OBJECT: String = "PIV Key History Object"

const val CLMD_PIV_CERT_DATA_CURRENT_VERSION: UInt = 0x0u

const val CLMD_PIV_GENERATE_ASYMMETRIC_KEY_CURRENT_VERSION: UInt = 0x0u

const val CLMD_PIV_PUBLIC_KEY_DATA_CURRENT_VERSION: UInt = 0x0u

const val CLMD_FILE_TAG_PIV_AUTH_CERT: UInt = 0x5fc105u

const val CLMD_FILE_TAG_SIG_CERT: UInt = 0x5fc10au

const val CLMD_FILE_TAG_KEY_MGMT_CERT: UInt = 0x5fc10bu

const val CLMD_FILE_TAG_CARD_AUTH_CERT: UInt = 0x5fc101u

const val CLMD_FILE_TAG_CHUID: UInt = 0x5fc102u

const val CLMD_FILE_TAG_CARD_CAPABILITY_CONTAINER: UInt = 0x5fc107u

const val CLMD_FILE_TAG_UNSIGNED_CHUID: UInt = 0x5fc104u

const val CLMD_FILE_TAG_FINGERPRINT: UInt = 0x5fc103u

const val CLMD_FILE_TAG_SECURITY_OBJECT: UInt = 0x5fc106u

const val CLMD_FILE_TAG_FACIAL_IMAGE: UInt = 0x5fc108u

const val CLMD_FILE_TAG_PRINTED_INFORMATION: UInt = 0x5fc109u

const val CLMD_FILE_TAG_KEY_HISTORY: UInt = 0x5fc10cu

const val CLMD_FILE_TAG_FIRST_RETIRED_KEY_MGMT_KEY: UInt = 0x5fc10du

const val CLMD_FILE_TAG_LAST_RETIRED_KEY_MGMT_KEY: UInt = 0x5fc120u

const val SCARD_PROVIDER_CARD_MODULE: UInt = 0x80000001u

const val CARD_DATA_VALUE_UNKNOWN: UInt = 0xffffffffu

const val szBASE_CSP_DIR: String = "mscp"

const val szINTERMEDIATE_CERTS_DIR: String = "mscerts"

const val szCACHE_FILE: String = "cardcf"

const val szCARD_IDENTIFIER_FILE: String = "cardid"

const val szCONTAINER_MAP_FILE: String = "cmapfile"

const val szROOT_STORE_FILE: String = "msroots"

const val szUSER_SIGNATURE_CERT_PREFIX: String = "ksc"

const val szUSER_KEYEXCHANGE_CERT_PREFIX: String = "kxc"

const val szUSER_SIGNATURE_PRIVATE_KEY_PREFIX: String = "kss"

const val szUSER_SIGNATURE_PUBLIC_KEY_PREFIX: String = "ksp"

const val szUSER_KEYEXCHANGE_PRIVATE_KEY_PREFIX: String = "kxs"

const val szUSER_KEYEXCHANGE_PUBLIC_KEY_PREFIX: String = "kxp"

const val wszCARD_USER_EVERYONE: String = "anonymous"

const val wszCARD_USER_USER: String = "user"

const val wszCARD_USER_ADMIN: String = "admin"

const val AT_ECDSA_P256: UInt = 0x3u

const val AT_ECDSA_P384: UInt = 0x4u

const val AT_ECDSA_P521: UInt = 0x5u

const val AT_ECDHE_P256: UInt = 0x6u

const val AT_ECDHE_P384: UInt = 0x7u

const val AT_ECDHE_P521: UInt = 0x8u

const val CARD_CACHE_FILE_CURRENT_VERSION: UInt = 0x1u

const val MAX_CONTAINER_NAME_LEN: UInt = 0x27u

const val CONTAINER_MAP_VALID_CONTAINER: UInt = 0x1u

const val CONTAINER_MAP_DEFAULT_CONTAINER: UInt = 0x2u

const val CARD_CAPABILITIES_CURRENT_VERSION: UInt = 0x1u

const val MAX_PINS: UInt = 0x8u

const val ROLE_EVERYONE: UInt = 0x0u

const val ROLE_USER: UInt = 0x1u

const val ROLE_ADMIN: UInt = 0x2u

const val PIN_SET_NONE: UInt = 0x0u

const val PIN_SET_ALL_ROLES: UInt = 0xffu

const val PIN_CHANGE_FLAG_UNBLOCK: UInt = 0x1u

const val PIN_CHANGE_FLAG_CHANGEPIN: UInt = 0x2u

const val CP_CACHE_MODE_GLOBAL_CACHE: UInt = 0x1u

const val CP_CACHE_MODE_SESSION_ONLY: UInt = 0x2u

const val CP_CACHE_MODE_NO_CACHE: UInt = 0x3u

const val CARD_AUTHENTICATE_GENERATE_SESSION_PIN: UInt = 0x10000000u

const val CARD_AUTHENTICATE_SESSION_PIN: UInt = 0x20000000u

const val CARD_PIN_STRENGTH_PLAINTEXT: UInt = 0x1u

const val CARD_PIN_STRENGTH_SESSION_PIN: UInt = 0x2u

const val CARD_PIN_SILENT_CONTEXT: UInt = 0x40u

const val PIN_CACHE_POLICY_CURRENT_VERSION: UInt = 0x6u

const val PIN_INFO_CURRENT_VERSION: UInt = 0x6u

const val PIN_INFO_REQUIRE_SECURE_ENTRY: UInt = 0x1u

const val CARD_CREATE_CONTAINER_KEY_GEN: UInt = 0x1u

const val CARD_CREATE_CONTAINER_KEY_IMPORT: UInt = 0x2u

const val CONTAINER_INFO_CURRENT_VERSION: UInt = 0x1u

const val CARD_AUTHENTICATE_PIN_CHALLENGE_RESPONSE: UInt = 0x1u

const val CARD_AUTHENTICATE_PIN_PIN: UInt = 0x2u

const val CARD_FILE_INFO_CURRENT_VERSION: UInt = 0x1u

const val CARD_FREE_SPACE_INFO_CURRENT_VERSION: UInt = 0x1u

const val CARD_KEY_SIZES_CURRENT_VERSION: UInt = 0x1u

const val CARD_RSA_KEY_DECRYPT_INFO_VERSION_ONE: UInt = 0x1u

const val CARD_RSA_KEY_DECRYPT_INFO_VERSION_TWO: UInt = 0x2u

const val CARD_RSA_KEY_DECRYPT_INFO_CURRENT_VERSION: UInt = 0x2u

const val CARD_PADDING_INFO_PRESENT: UInt = 0x40000000u

const val CARD_BUFFER_SIZE_ONLY: UInt = 0x20000000u

const val CARD_PADDING_NONE: UInt = 0x1u

const val CARD_PADDING_PKCS1: UInt = 0x2u

const val CARD_PADDING_PSS: UInt = 0x4u

const val CARD_PADDING_OAEP: UInt = 0x8u

const val CARD_SIGNING_INFO_BASIC_VERSION: UInt = 0x1u

const val CARD_SIGNING_INFO_CURRENT_VERSION: UInt = 0x2u

const val CARD_DH_AGREEMENT_INFO_VERSION: UInt = 0x2u

const val CARD_DERIVE_KEY_VERSION: UInt = 0x1u

const val CARD_DERIVE_KEY_VERSION_TWO: UInt = 0x2u

const val CARD_DERIVE_KEY_CURRENT_VERSION: UInt = 0x2u

const val CARD_RETURN_KEY_HANDLE: UInt = 0x1000000u

const val CCP_CONTAINER_INFO: String = "Container Info"

const val CCP_PIN_IDENTIFIER: String = "PIN Identifier"

const val CCP_ASSOCIATED_ECDH_KEY: String = "Associated ECDH Key"

const val CP_CARD_FREE_SPACE: String = "Free Space"

const val CP_CARD_CAPABILITIES: String = "Capabilities"

const val CP_CARD_KEYSIZES: String = "Key Sizes"

const val CP_CARD_READ_ONLY: String = "Read Only Mode"

const val CP_CARD_CACHE_MODE: String = "Cache Mode"

const val CP_SUPPORTS_WIN_X509_ENROLLMENT: String = "Supports Windows x.509 Enrollment"

const val CP_CARD_GUID: String = "Card Identifier"

const val CP_CARD_SERIAL_NO: String = "Card Serial Number"

const val CP_CARD_PIN_INFO: String = "PIN Information"

const val CP_CARD_LIST_PINS: String = "PIN List"

const val CP_CARD_AUTHENTICATED_STATE: String = "Authenticated State"

const val CP_CARD_PIN_STRENGTH_VERIFY: String = "PIN Strength Verify"

const val CP_CARD_PIN_STRENGTH_CHANGE: String = "PIN Strength Change"

const val CP_CARD_PIN_STRENGTH_UNBLOCK: String = "PIN Strength Unblock"

const val CP_PARENT_WINDOW: String = "Parent Window"

const val CP_PIN_CONTEXT_STRING: String = "PIN Context String"

const val CARD_SECURE_KEY_INJECTION_NO_CARD_MODE: UInt = 0x1u

const val CARD_KEY_IMPORT_PLAIN_TEXT: UInt = 0x1u

const val CARD_KEY_IMPORT_RSA_KEYEST: UInt = 0x2u

const val CARD_KEY_IMPORT_ECC_KEYEST: UInt = 0x4u

const val CARD_KEY_IMPORT_SHARED_SYMMETRIC: UInt = 0x8u

const val CARD_CIPHER_OPERATION: UInt = 0x1u

const val CARD_ASYMMETRIC_OPERATION: UInt = 0x2u

const val CARD_3DES_112_ALGORITHM: String = "3DES_112"

const val CARD_3DES_ALGORITHM: String = "3DES"

const val CARD_AES_ALGORITHM: String = "AES"

const val CARD_CHAIN_MODE_CBC: String = "ChainingModeCBC"

const val CARD_IMPORT_KEYPAIR_VERSION_SEVEN: UInt = 0x7u

const val CARD_IMPORT_KEYPAIR_CURRENT_VERSION: UInt = 0x7u

const val CARD_CHANGE_AUTHENTICATOR_VERSION_SEVEN: UInt = 0x7u

const val CARD_CHANGE_AUTHENTICATOR_CURRENT_VERSION: UInt = 0x7u

const val CARD_CHANGE_AUTHENTICATOR_RESPONSE_VERSION_SEVEN: UInt = 0x7u

const val CARD_CHANGE_AUTHENTICATOR_RESPONSE_CURRENT_VERSION: UInt = 0x7u

const val CARD_AUTHENTICATE_VERSION_SEVEN: UInt = 0x7u

const val CARD_AUTHENTICATE_CURRENT_VERSION: UInt = 0x7u

const val CARD_AUTHENTICATE_RESPONSE_VERSION_SEVEN: UInt = 0x7u

const val CARD_AUTHENTICATE_RESPONSE_CURRENT_VERSION: UInt = 0x7u

const val CP_KEY_IMPORT_SUPPORT: String = "Key Import Support"

const val CP_ENUM_ALGORITHMS: String = "Algorithms"

const val CP_PADDING_SCHEMES: String = "Padding Schemes"

const val CP_CHAINING_MODES: String = "Chaining Modes"

const val CSF_IMPORT_KEYPAIR: String = "Import Key Pair"

const val CSF_CHANGE_AUTHENTICATOR: String = "Change Authenticator"

const val CSF_AUTHENTICATE: String = "Authenticate"

const val CKP_CHAINING_MODE: String = "ChainingMode"

const val CKP_INITIALIZATION_VECTOR: String = "IV"

const val CKP_BLOCK_LENGTH: String = "BlockLength"

const val CARD_DATA_VERSION_SEVEN: UInt = 0x7u

const val CARD_DATA_VERSION_SIX: UInt = 0x6u

const val CARD_DATA_VERSION_FIVE: UInt = 0x5u

const val CARD_DATA_VERSION_FOUR: UInt = 0x4u

const val CARD_DATA_CURRENT_VERSION: UInt = 0x7u

fun SystemPrng(pbRandomData: CPointer<*>?, cbRandomData: ULong): Int = proc(procs, 0, "BCryptPrimitives.dll", "SystemPrng").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pbRandomData), cbRandomData.toLong())

fun SystemPrng(pbRandomData: CValuesRef<*>?, cbRandomData: ULong): Int = memScoped { SystemPrng(pbRandomData?.getPointer(this), cbRandomData) }

fun ProcessPrng(pbData: CPointer<*>?, cbData: ULong): Int = proc(procs, 1, "BCryptPrimitives.dll", "ProcessPrng").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pbData), cbData.toLong())

fun ProcessPrng(pbData: CValuesRef<*>?, cbData: ULong): Int = memScoped { ProcessPrng(pbData?.getPointer(this), cbData) }

fun CryptAcquireContextA(phProv: CPointer<*>?, szContainer: CPointer<*>?, szProvider: CPointer<*>?, dwProvType: UInt, dwFlags: UInt): Int = proc(procs, 2, "ADVAPI32.dll", "CryptAcquireContextA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(phProv), address(szContainer), address(szProvider), dwProvType.toInt(), dwFlags.toInt())

fun CryptAcquireContextA(phProv: CValuesRef<*>?, szContainer: CValuesRef<*>?, szProvider: CValuesRef<*>?, dwProvType: UInt, dwFlags: UInt): Int = memScoped { CryptAcquireContextA(phProv?.getPointer(this), szContainer?.getPointer(this), szProvider?.getPointer(this), dwProvType, dwFlags) }

fun CryptAcquireContextW(phProv: CPointer<*>?, szContainer: CPointer<*>?, szProvider: CPointer<*>?, dwProvType: UInt, dwFlags: UInt): Int = proc(procs, 3, "ADVAPI32.dll", "CryptAcquireContextW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(phProv), address(szContainer), address(szProvider), dwProvType.toInt(), dwFlags.toInt())

fun CryptAcquireContextW(phProv: CValuesRef<*>?, szContainer: CValuesRef<*>?, szProvider: CValuesRef<*>?, dwProvType: UInt, dwFlags: UInt): Int = memScoped { CryptAcquireContextW(phProv?.getPointer(this), szContainer?.getPointer(this), szProvider?.getPointer(this), dwProvType, dwFlags) }

fun CryptReleaseContext(hProv: ULong, dwFlags: UInt): Int = proc(procs, 4, "ADVAPI32.dll", "CryptReleaseContext").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hProv.toLong(), dwFlags.toInt())

fun CryptGenKey(hProv: ULong, Algid: UInt, dwFlags: UInt, phKey: CPointer<*>?): Int = proc(procs, 5, "ADVAPI32.dll", "CryptGenKey").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(hProv.toLong(), Algid.toInt(), dwFlags.toInt(), address(phKey))

fun CryptGenKey(hProv: ULong, Algid: UInt, dwFlags: UInt, phKey: CValuesRef<*>?): Int = memScoped { CryptGenKey(hProv, Algid, dwFlags, phKey?.getPointer(this)) }

fun CryptDeriveKey(hProv: ULong, Algid: UInt, hBaseData: ULong, dwFlags: UInt, phKey: CPointer<*>?): Int = proc(procs, 6, "ADVAPI32.dll", "CryptDeriveKey").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hProv.toLong(), Algid.toInt(), hBaseData.toLong(), dwFlags.toInt(), address(phKey))

fun CryptDeriveKey(hProv: ULong, Algid: UInt, hBaseData: ULong, dwFlags: UInt, phKey: CValuesRef<*>?): Int = memScoped { CryptDeriveKey(hProv, Algid, hBaseData, dwFlags, phKey?.getPointer(this)) }

fun CryptDestroyKey(hKey: ULong): Int = proc(procs, 7, "ADVAPI32.dll", "CryptDestroyKey").toCPointer<CFunction<(Long) -> Int>>()!!(hKey.toLong())

fun CryptSetKeyParam(hKey: ULong, dwParam: UInt, pbData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 8, "ADVAPI32.dll", "CryptSetKeyParam").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), dwParam.toInt(), address(pbData), dwFlags.toInt())

fun CryptSetKeyParam(hKey: ULong, dwParam: UInt, pbData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptSetKeyParam(hKey, dwParam, pbData?.getPointer(this), dwFlags) }

fun CryptGetKeyParam(hKey: ULong, dwParam: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 9, "ADVAPI32.dll", "CryptGetKeyParam").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(hKey.toLong(), dwParam.toInt(), address(pbData), address(pdwDataLen), dwFlags.toInt())

fun CryptGetKeyParam(hKey: ULong, dwParam: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptGetKeyParam(hKey, dwParam, pbData?.getPointer(this), pdwDataLen?.getPointer(this), dwFlags) }

fun CryptSetHashParam(hHash: ULong, dwParam: UInt, pbData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 10, "ADVAPI32.dll", "CryptSetHashParam").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hHash.toLong(), dwParam.toInt(), address(pbData), dwFlags.toInt())

fun CryptSetHashParam(hHash: ULong, dwParam: UInt, pbData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptSetHashParam(hHash, dwParam, pbData?.getPointer(this), dwFlags) }

fun CryptGetHashParam(hHash: ULong, dwParam: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 11, "ADVAPI32.dll", "CryptGetHashParam").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(hHash.toLong(), dwParam.toInt(), address(pbData), address(pdwDataLen), dwFlags.toInt())

fun CryptGetHashParam(hHash: ULong, dwParam: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptGetHashParam(hHash, dwParam, pbData?.getPointer(this), pdwDataLen?.getPointer(this), dwFlags) }

fun CryptSetProvParam(hProv: ULong, dwParam: UInt, pbData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 12, "ADVAPI32.dll", "CryptSetProvParam").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hProv.toLong(), dwParam.toInt(), address(pbData), dwFlags.toInt())

fun CryptSetProvParam(hProv: ULong, dwParam: UInt, pbData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptSetProvParam(hProv, dwParam, pbData?.getPointer(this), dwFlags) }

fun CryptGetProvParam(hProv: ULong, dwParam: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 13, "ADVAPI32.dll", "CryptGetProvParam").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(hProv.toLong(), dwParam.toInt(), address(pbData), address(pdwDataLen), dwFlags.toInt())

fun CryptGetProvParam(hProv: ULong, dwParam: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptGetProvParam(hProv, dwParam, pbData?.getPointer(this), pdwDataLen?.getPointer(this), dwFlags) }

fun CryptGenRandom(hProv: ULong, dwLen: UInt, pbBuffer: CPointer<*>?): Int = proc(procs, 14, "ADVAPI32.dll", "CryptGenRandom").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hProv.toLong(), dwLen.toInt(), address(pbBuffer))

fun CryptGenRandom(hProv: ULong, dwLen: UInt, pbBuffer: CValuesRef<*>?): Int = memScoped { CryptGenRandom(hProv, dwLen, pbBuffer?.getPointer(this)) }

fun CryptGetUserKey(hProv: ULong, dwKeySpec: UInt, phUserKey: CPointer<*>?): Int = proc(procs, 15, "ADVAPI32.dll", "CryptGetUserKey").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hProv.toLong(), dwKeySpec.toInt(), address(phUserKey))

fun CryptGetUserKey(hProv: ULong, dwKeySpec: UInt, phUserKey: CValuesRef<*>?): Int = memScoped { CryptGetUserKey(hProv, dwKeySpec, phUserKey?.getPointer(this)) }

fun CryptExportKey(hKey: ULong, hExpKey: ULong, dwBlobType: UInt, dwFlags: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?): Int = proc(procs, 16, "ADVAPI32.dll", "CryptExportKey").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hKey.toLong(), hExpKey.toLong(), dwBlobType.toInt(), dwFlags.toInt(), address(pbData), address(pdwDataLen))

fun CryptExportKey(hKey: ULong, hExpKey: ULong, dwBlobType: UInt, dwFlags: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?): Int = memScoped { CryptExportKey(hKey, hExpKey, dwBlobType, dwFlags, pbData?.getPointer(this), pdwDataLen?.getPointer(this)) }

fun CryptImportKey(hProv: ULong, pbData: CPointer<*>?, dwDataLen: UInt, hPubKey: ULong, dwFlags: UInt, phKey: CPointer<*>?): Int = proc(procs, 17, "ADVAPI32.dll", "CryptImportKey").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(hProv.toLong(), address(pbData), dwDataLen.toInt(), hPubKey.toLong(), dwFlags.toInt(), address(phKey))

fun CryptImportKey(hProv: ULong, pbData: CValuesRef<*>?, dwDataLen: UInt, hPubKey: ULong, dwFlags: UInt, phKey: CValuesRef<*>?): Int = memScoped { CryptImportKey(hProv, pbData?.getPointer(this), dwDataLen, hPubKey, dwFlags, phKey?.getPointer(this)) }

fun CryptEncrypt(hKey: ULong, hHash: ULong, Final: Int, dwFlags: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?, dwBufLen: UInt): Int = proc(procs, 18, "ADVAPI32.dll", "CryptEncrypt").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int) -> Int>>()!!(hKey.toLong(), hHash.toLong(), Final, dwFlags.toInt(), address(pbData), address(pdwDataLen), dwBufLen.toInt())

fun CryptEncrypt(hKey: ULong, hHash: ULong, Final: Int, dwFlags: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?, dwBufLen: UInt): Int = memScoped { CryptEncrypt(hKey, hHash, Final, dwFlags, pbData?.getPointer(this), pdwDataLen?.getPointer(this), dwBufLen) }

fun CryptDecrypt(hKey: ULong, hHash: ULong, Final: Int, dwFlags: UInt, pbData: CPointer<*>?, pdwDataLen: CPointer<*>?): Int = proc(procs, 19, "ADVAPI32.dll", "CryptDecrypt").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hKey.toLong(), hHash.toLong(), Final, dwFlags.toInt(), address(pbData), address(pdwDataLen))

fun CryptDecrypt(hKey: ULong, hHash: ULong, Final: Int, dwFlags: UInt, pbData: CValuesRef<*>?, pdwDataLen: CValuesRef<*>?): Int = memScoped { CryptDecrypt(hKey, hHash, Final, dwFlags, pbData?.getPointer(this), pdwDataLen?.getPointer(this)) }

fun CryptCreateHash(hProv: ULong, Algid: UInt, hKey: ULong, dwFlags: UInt, phHash: CPointer<*>?): Int = proc(procs, 20, "ADVAPI32.dll", "CryptCreateHash").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hProv.toLong(), Algid.toInt(), hKey.toLong(), dwFlags.toInt(), address(phHash))

fun CryptCreateHash(hProv: ULong, Algid: UInt, hKey: ULong, dwFlags: UInt, phHash: CValuesRef<*>?): Int = memScoped { CryptCreateHash(hProv, Algid, hKey, dwFlags, phHash?.getPointer(this)) }

fun CryptHashData(hHash: ULong, pbData: CPointer<*>?, dwDataLen: UInt, dwFlags: UInt): Int = proc(procs, 21, "ADVAPI32.dll", "CryptHashData").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(hHash.toLong(), address(pbData), dwDataLen.toInt(), dwFlags.toInt())

fun CryptHashData(hHash: ULong, pbData: CValuesRef<*>?, dwDataLen: UInt, dwFlags: UInt): Int = memScoped { CryptHashData(hHash, pbData?.getPointer(this), dwDataLen, dwFlags) }

fun CryptHashSessionKey(hHash: ULong, hKey: ULong, dwFlags: UInt): Int = proc(procs, 22, "ADVAPI32.dll", "CryptHashSessionKey").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hHash.toLong(), hKey.toLong(), dwFlags.toInt())

fun CryptDestroyHash(hHash: ULong): Int = proc(procs, 23, "ADVAPI32.dll", "CryptDestroyHash").toCPointer<CFunction<(Long) -> Int>>()!!(hHash.toLong())

fun CryptSignHashA(hHash: ULong, dwKeySpec: UInt, szDescription: CPointer<*>?, dwFlags: UInt, pbSignature: CPointer<*>?, pdwSigLen: CPointer<*>?): Int = proc(procs, 24, "ADVAPI32.dll", "CryptSignHashA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(hHash.toLong(), dwKeySpec.toInt(), address(szDescription), dwFlags.toInt(), address(pbSignature), address(pdwSigLen))

fun CryptSignHashA(hHash: ULong, dwKeySpec: UInt, szDescription: CValuesRef<*>?, dwFlags: UInt, pbSignature: CValuesRef<*>?, pdwSigLen: CValuesRef<*>?): Int = memScoped { CryptSignHashA(hHash, dwKeySpec, szDescription?.getPointer(this), dwFlags, pbSignature?.getPointer(this), pdwSigLen?.getPointer(this)) }

fun CryptSignHashW(hHash: ULong, dwKeySpec: UInt, szDescription: CPointer<*>?, dwFlags: UInt, pbSignature: CPointer<*>?, pdwSigLen: CPointer<*>?): Int = proc(procs, 25, "ADVAPI32.dll", "CryptSignHashW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(hHash.toLong(), dwKeySpec.toInt(), address(szDescription), dwFlags.toInt(), address(pbSignature), address(pdwSigLen))

fun CryptSignHashW(hHash: ULong, dwKeySpec: UInt, szDescription: CValuesRef<*>?, dwFlags: UInt, pbSignature: CValuesRef<*>?, pdwSigLen: CValuesRef<*>?): Int = memScoped { CryptSignHashW(hHash, dwKeySpec, szDescription?.getPointer(this), dwFlags, pbSignature?.getPointer(this), pdwSigLen?.getPointer(this)) }

fun CryptVerifySignatureA(hHash: ULong, pbSignature: CPointer<*>?, dwSigLen: UInt, hPubKey: ULong, szDescription: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 26, "ADVAPI32.dll", "CryptVerifySignatureA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(hHash.toLong(), address(pbSignature), dwSigLen.toInt(), hPubKey.toLong(), address(szDescription), dwFlags.toInt())

fun CryptVerifySignatureA(hHash: ULong, pbSignature: CValuesRef<*>?, dwSigLen: UInt, hPubKey: ULong, szDescription: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptVerifySignatureA(hHash, pbSignature?.getPointer(this), dwSigLen, hPubKey, szDescription?.getPointer(this), dwFlags) }

fun CryptVerifySignatureW(hHash: ULong, pbSignature: CPointer<*>?, dwSigLen: UInt, hPubKey: ULong, szDescription: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 27, "ADVAPI32.dll", "CryptVerifySignatureW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(hHash.toLong(), address(pbSignature), dwSigLen.toInt(), hPubKey.toLong(), address(szDescription), dwFlags.toInt())

fun CryptVerifySignatureW(hHash: ULong, pbSignature: CValuesRef<*>?, dwSigLen: UInt, hPubKey: ULong, szDescription: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptVerifySignatureW(hHash, pbSignature?.getPointer(this), dwSigLen, hPubKey, szDescription?.getPointer(this), dwFlags) }

fun CryptSetProviderA(pszProvName: CPointer<*>?, dwProvType: UInt): Int = proc(procs, 28, "ADVAPI32.dll", "CryptSetProviderA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszProvName), dwProvType.toInt())

fun CryptSetProviderA(pszProvName: CValuesRef<*>?, dwProvType: UInt): Int = memScoped { CryptSetProviderA(pszProvName?.getPointer(this), dwProvType) }

fun CryptSetProviderW(pszProvName: CPointer<*>?, dwProvType: UInt): Int = proc(procs, 29, "ADVAPI32.dll", "CryptSetProviderW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszProvName), dwProvType.toInt())

fun CryptSetProviderW(pszProvName: CValuesRef<*>?, dwProvType: UInt): Int = memScoped { CryptSetProviderW(pszProvName?.getPointer(this), dwProvType) }

fun CryptSetProviderExA(pszProvName: CPointer<*>?, dwProvType: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 30, "ADVAPI32.dll", "CryptSetProviderExA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pszProvName), dwProvType.toInt(), address(pdwReserved), dwFlags.toInt())

fun CryptSetProviderExA(pszProvName: CValuesRef<*>?, dwProvType: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptSetProviderExA(pszProvName?.getPointer(this), dwProvType, pdwReserved?.getPointer(this), dwFlags) }

fun CryptSetProviderExW(pszProvName: CPointer<*>?, dwProvType: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 31, "ADVAPI32.dll", "CryptSetProviderExW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pszProvName), dwProvType.toInt(), address(pdwReserved), dwFlags.toInt())

fun CryptSetProviderExW(pszProvName: CValuesRef<*>?, dwProvType: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptSetProviderExW(pszProvName?.getPointer(this), dwProvType, pdwReserved?.getPointer(this), dwFlags) }

fun CryptGetDefaultProviderA(dwProvType: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pszProvName: CPointer<*>?, pcbProvName: CPointer<*>?): Int = proc(procs, 32, "ADVAPI32.dll", "CryptGetDefaultProviderA").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwProvType.toInt(), address(pdwReserved), dwFlags.toInt(), address(pszProvName), address(pcbProvName))

fun CryptGetDefaultProviderA(dwProvType: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pszProvName: CValuesRef<*>?, pcbProvName: CValuesRef<*>?): Int = memScoped { CryptGetDefaultProviderA(dwProvType, pdwReserved?.getPointer(this), dwFlags, pszProvName?.getPointer(this), pcbProvName?.getPointer(this)) }

fun CryptGetDefaultProviderW(dwProvType: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pszProvName: CPointer<*>?, pcbProvName: CPointer<*>?): Int = proc(procs, 33, "ADVAPI32.dll", "CryptGetDefaultProviderW").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwProvType.toInt(), address(pdwReserved), dwFlags.toInt(), address(pszProvName), address(pcbProvName))

fun CryptGetDefaultProviderW(dwProvType: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pszProvName: CValuesRef<*>?, pcbProvName: CValuesRef<*>?): Int = memScoped { CryptGetDefaultProviderW(dwProvType, pdwReserved?.getPointer(this), dwFlags, pszProvName?.getPointer(this), pcbProvName?.getPointer(this)) }

fun CryptEnumProviderTypesA(dwIndex: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pdwProvType: CPointer<*>?, szTypeName: CPointer<*>?, pcbTypeName: CPointer<*>?): Int = proc(procs, 34, "ADVAPI32.dll", "CryptEnumProviderTypesA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwIndex.toInt(), address(pdwReserved), dwFlags.toInt(), address(pdwProvType), address(szTypeName), address(pcbTypeName))

fun CryptEnumProviderTypesA(dwIndex: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pdwProvType: CValuesRef<*>?, szTypeName: CValuesRef<*>?, pcbTypeName: CValuesRef<*>?): Int = memScoped { CryptEnumProviderTypesA(dwIndex, pdwReserved?.getPointer(this), dwFlags, pdwProvType?.getPointer(this), szTypeName?.getPointer(this), pcbTypeName?.getPointer(this)) }

fun CryptEnumProviderTypesW(dwIndex: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pdwProvType: CPointer<*>?, szTypeName: CPointer<*>?, pcbTypeName: CPointer<*>?): Int = proc(procs, 35, "ADVAPI32.dll", "CryptEnumProviderTypesW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwIndex.toInt(), address(pdwReserved), dwFlags.toInt(), address(pdwProvType), address(szTypeName), address(pcbTypeName))

fun CryptEnumProviderTypesW(dwIndex: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pdwProvType: CValuesRef<*>?, szTypeName: CValuesRef<*>?, pcbTypeName: CValuesRef<*>?): Int = memScoped { CryptEnumProviderTypesW(dwIndex, pdwReserved?.getPointer(this), dwFlags, pdwProvType?.getPointer(this), szTypeName?.getPointer(this), pcbTypeName?.getPointer(this)) }

fun CryptEnumProvidersA(dwIndex: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pdwProvType: CPointer<*>?, szProvName: CPointer<*>?, pcbProvName: CPointer<*>?): Int = proc(procs, 36, "ADVAPI32.dll", "CryptEnumProvidersA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwIndex.toInt(), address(pdwReserved), dwFlags.toInt(), address(pdwProvType), address(szProvName), address(pcbProvName))

fun CryptEnumProvidersA(dwIndex: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pdwProvType: CValuesRef<*>?, szProvName: CValuesRef<*>?, pcbProvName: CValuesRef<*>?): Int = memScoped { CryptEnumProvidersA(dwIndex, pdwReserved?.getPointer(this), dwFlags, pdwProvType?.getPointer(this), szProvName?.getPointer(this), pcbProvName?.getPointer(this)) }

fun CryptEnumProvidersW(dwIndex: UInt, pdwReserved: CPointer<*>?, dwFlags: UInt, pdwProvType: CPointer<*>?, szProvName: CPointer<*>?, pcbProvName: CPointer<*>?): Int = proc(procs, 37, "ADVAPI32.dll", "CryptEnumProvidersW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwIndex.toInt(), address(pdwReserved), dwFlags.toInt(), address(pdwProvType), address(szProvName), address(pcbProvName))

fun CryptEnumProvidersW(dwIndex: UInt, pdwReserved: CValuesRef<*>?, dwFlags: UInt, pdwProvType: CValuesRef<*>?, szProvName: CValuesRef<*>?, pcbProvName: CValuesRef<*>?): Int = memScoped { CryptEnumProvidersW(dwIndex, pdwReserved?.getPointer(this), dwFlags, pdwProvType?.getPointer(this), szProvName?.getPointer(this), pcbProvName?.getPointer(this)) }

fun CryptContextAddRef(hProv: ULong, pdwReserved: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 38, "ADVAPI32.dll", "CryptContextAddRef").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hProv.toLong(), address(pdwReserved), dwFlags.toInt())

fun CryptContextAddRef(hProv: ULong, pdwReserved: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptContextAddRef(hProv, pdwReserved?.getPointer(this), dwFlags) }

fun CryptDuplicateKey(hKey: ULong, pdwReserved: CPointer<*>?, dwFlags: UInt, phKey: CPointer<*>?): Int = proc(procs, 39, "ADVAPI32.dll", "CryptDuplicateKey").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hKey.toLong(), address(pdwReserved), dwFlags.toInt(), address(phKey))

fun CryptDuplicateKey(hKey: ULong, pdwReserved: CValuesRef<*>?, dwFlags: UInt, phKey: CValuesRef<*>?): Int = memScoped { CryptDuplicateKey(hKey, pdwReserved?.getPointer(this), dwFlags, phKey?.getPointer(this)) }

fun CryptDuplicateHash(hHash: ULong, pdwReserved: CPointer<*>?, dwFlags: UInt, phHash: CPointer<*>?): Int = proc(procs, 40, "ADVAPI32.dll", "CryptDuplicateHash").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hHash.toLong(), address(pdwReserved), dwFlags.toInt(), address(phHash))

fun CryptDuplicateHash(hHash: ULong, pdwReserved: CValuesRef<*>?, dwFlags: UInt, phHash: CValuesRef<*>?): Int = memScoped { CryptDuplicateHash(hHash, pdwReserved?.getPointer(this), dwFlags, phHash?.getPointer(this)) }

fun BCryptOpenAlgorithmProvider(phAlgorithm: CPointer<*>?, pszAlgId: CPointer<*>?, pszImplementation: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 41, "bcrypt.dll", "BCryptOpenAlgorithmProvider").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(phAlgorithm), address(pszAlgId), address(pszImplementation), dwFlags.toInt())

fun BCryptOpenAlgorithmProvider(phAlgorithm: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, pszImplementation: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptOpenAlgorithmProvider(phAlgorithm?.getPointer(this), pszAlgId?.getPointer(this), pszImplementation?.getPointer(this), dwFlags) }

fun BCryptEnumAlgorithms(dwAlgOperations: UInt, pAlgCount: CPointer<*>?, ppAlgList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 42, "bcrypt.dll", "BCryptEnumAlgorithms").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(dwAlgOperations.toInt(), address(pAlgCount), address(ppAlgList), dwFlags.toInt())

fun BCryptEnumAlgorithms(dwAlgOperations: UInt, pAlgCount: CValuesRef<*>?, ppAlgList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptEnumAlgorithms(dwAlgOperations, pAlgCount?.getPointer(this), ppAlgList?.getPointer(this), dwFlags) }

fun BCryptEnumProviders(pszAlgId: CPointer<*>?, pImplCount: CPointer<*>?, ppImplList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 43, "bcrypt.dll", "BCryptEnumProviders").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszAlgId), address(pImplCount), address(ppImplList), dwFlags.toInt())

fun BCryptEnumProviders(pszAlgId: CValuesRef<*>?, pImplCount: CValuesRef<*>?, ppImplList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptEnumProviders(pszAlgId?.getPointer(this), pImplCount?.getPointer(this), ppImplList?.getPointer(this), dwFlags) }

fun BCryptGetProperty(hObject: CPointer<*>?, pszProperty: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 44, "bcrypt.dll", "BCryptGetProperty").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hObject), address(pszProperty), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptGetProperty(hObject: CValuesRef<*>?, pszProperty: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptGetProperty(hObject?.getPointer(this), pszProperty?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun BCryptSetProperty(hObject: CPointer<*>?, pszProperty: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 45, "bcrypt.dll", "BCryptSetProperty").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hObject), address(pszProperty), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun BCryptSetProperty(hObject: CValuesRef<*>?, pszProperty: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { BCryptSetProperty(hObject?.getPointer(this), pszProperty?.getPointer(this), pbInput?.getPointer(this), cbInput, dwFlags) }

fun BCryptCloseAlgorithmProvider(hAlgorithm: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 46, "bcrypt.dll", "BCryptCloseAlgorithmProvider").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hAlgorithm), dwFlags.toInt())

fun BCryptCloseAlgorithmProvider(hAlgorithm: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptCloseAlgorithmProvider(hAlgorithm?.getPointer(this), dwFlags) }

fun BCryptFreeBuffer(pvBuffer: CPointer<*>?): Unit = proc(procs, 47, "bcrypt.dll", "BCryptFreeBuffer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvBuffer))

fun BCryptFreeBuffer(pvBuffer: CValuesRef<*>?): Unit = memScoped { BCryptFreeBuffer(pvBuffer?.getPointer(this)) }

fun BCryptGenerateSymmetricKey(hAlgorithm: CPointer<*>?, phKey: CPointer<*>?, pbKeyObject: CPointer<*>?, cbKeyObject: UInt, pbSecret: CPointer<*>?, cbSecret: UInt, dwFlags: UInt): Int = proc(procs, 48, "bcrypt.dll", "BCryptGenerateSymmetricKey").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(phKey), address(pbKeyObject), cbKeyObject.toInt(), address(pbSecret), cbSecret.toInt(), dwFlags.toInt())

fun BCryptGenerateSymmetricKey(hAlgorithm: CValuesRef<*>?, phKey: CValuesRef<*>?, pbKeyObject: CValuesRef<*>?, cbKeyObject: UInt, pbSecret: CValuesRef<*>?, cbSecret: UInt, dwFlags: UInt): Int = memScoped { BCryptGenerateSymmetricKey(hAlgorithm?.getPointer(this), phKey?.getPointer(this), pbKeyObject?.getPointer(this), cbKeyObject, pbSecret?.getPointer(this), cbSecret, dwFlags) }

fun BCryptGenerateKeyPair(hAlgorithm: CPointer<*>?, phKey: CPointer<*>?, dwLength: UInt, dwFlags: UInt): Int = proc(procs, 49, "bcrypt.dll", "BCryptGenerateKeyPair").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(phKey), dwLength.toInt(), dwFlags.toInt())

fun BCryptGenerateKeyPair(hAlgorithm: CValuesRef<*>?, phKey: CValuesRef<*>?, dwLength: UInt, dwFlags: UInt): Int = memScoped { BCryptGenerateKeyPair(hAlgorithm?.getPointer(this), phKey?.getPointer(this), dwLength, dwFlags) }

fun BCryptEncrypt(hKey: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, pPaddingInfo: CPointer<*>?, pbIV: CPointer<*>?, cbIV: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 50, "bcrypt.dll", "BCryptEncrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pbInput), cbInput.toInt(), address(pPaddingInfo), address(pbIV), cbIV.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptEncrypt(hKey: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, pPaddingInfo: CValuesRef<*>?, pbIV: CValuesRef<*>?, cbIV: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptEncrypt(hKey?.getPointer(this), pbInput?.getPointer(this), cbInput, pPaddingInfo?.getPointer(this), pbIV?.getPointer(this), cbIV, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun BCryptDecrypt(hKey: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, pPaddingInfo: CPointer<*>?, pbIV: CPointer<*>?, cbIV: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 51, "bcrypt.dll", "BCryptDecrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pbInput), cbInput.toInt(), address(pPaddingInfo), address(pbIV), cbIV.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptDecrypt(hKey: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, pPaddingInfo: CValuesRef<*>?, pbIV: CValuesRef<*>?, cbIV: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptDecrypt(hKey?.getPointer(this), pbInput?.getPointer(this), cbInput, pPaddingInfo?.getPointer(this), pbIV?.getPointer(this), cbIV, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun BCryptExportKey(hKey: CPointer<*>?, hExportKey: CPointer<*>?, pszBlobType: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 52, "bcrypt.dll", "BCryptExportKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(hExportKey), address(pszBlobType), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptExportKey(hKey: CValuesRef<*>?, hExportKey: CValuesRef<*>?, pszBlobType: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptExportKey(hKey?.getPointer(this), hExportKey?.getPointer(this), pszBlobType?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun BCryptImportKey(hAlgorithm: CPointer<*>?, hImportKey: CPointer<*>?, pszBlobType: CPointer<*>?, phKey: CPointer<*>?, pbKeyObject: CPointer<*>?, cbKeyObject: UInt, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 53, "bcrypt.dll", "BCryptImportKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(hImportKey), address(pszBlobType), address(phKey), address(pbKeyObject), cbKeyObject.toInt(), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun BCryptImportKey(hAlgorithm: CValuesRef<*>?, hImportKey: CValuesRef<*>?, pszBlobType: CValuesRef<*>?, phKey: CValuesRef<*>?, pbKeyObject: CValuesRef<*>?, cbKeyObject: UInt, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { BCryptImportKey(hAlgorithm?.getPointer(this), hImportKey?.getPointer(this), pszBlobType?.getPointer(this), phKey?.getPointer(this), pbKeyObject?.getPointer(this), cbKeyObject, pbInput?.getPointer(this), cbInput, dwFlags) }

fun BCryptImportKeyPair(hAlgorithm: CPointer<*>?, hImportKey: CPointer<*>?, pszBlobType: CPointer<*>?, phKey: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 54, "bcrypt.dll", "BCryptImportKeyPair").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(hImportKey), address(pszBlobType), address(phKey), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun BCryptImportKeyPair(hAlgorithm: CValuesRef<*>?, hImportKey: CValuesRef<*>?, pszBlobType: CValuesRef<*>?, phKey: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { BCryptImportKeyPair(hAlgorithm?.getPointer(this), hImportKey?.getPointer(this), pszBlobType?.getPointer(this), phKey?.getPointer(this), pbInput?.getPointer(this), cbInput, dwFlags) }

fun BCryptDuplicateKey(hKey: CPointer<*>?, phNewKey: CPointer<*>?, pbKeyObject: CPointer<*>?, cbKeyObject: UInt, dwFlags: UInt): Int = proc(procs, 55, "bcrypt.dll", "BCryptDuplicateKey").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hKey), address(phNewKey), address(pbKeyObject), cbKeyObject.toInt(), dwFlags.toInt())

fun BCryptDuplicateKey(hKey: CValuesRef<*>?, phNewKey: CValuesRef<*>?, pbKeyObject: CValuesRef<*>?, cbKeyObject: UInt, dwFlags: UInt): Int = memScoped { BCryptDuplicateKey(hKey?.getPointer(this), phNewKey?.getPointer(this), pbKeyObject?.getPointer(this), cbKeyObject, dwFlags) }

fun BCryptFinalizeKeyPair(hKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 56, "bcrypt.dll", "BCryptFinalizeKeyPair").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hKey), dwFlags.toInt())

fun BCryptFinalizeKeyPair(hKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptFinalizeKeyPair(hKey?.getPointer(this), dwFlags) }

fun BCryptDestroyKey(hKey: CPointer<*>?): Int = proc(procs, 57, "bcrypt.dll", "BCryptDestroyKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hKey))

fun BCryptDestroyKey(hKey: CValuesRef<*>?): Int = memScoped { BCryptDestroyKey(hKey?.getPointer(this)) }

fun BCryptDestroySecret(hSecret: CPointer<*>?): Int = proc(procs, 58, "bcrypt.dll", "BCryptDestroySecret").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSecret))

fun BCryptDestroySecret(hSecret: CValuesRef<*>?): Int = memScoped { BCryptDestroySecret(hSecret?.getPointer(this)) }

fun BCryptSignHash(hKey: CPointer<*>?, pPaddingInfo: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 59, "bcrypt.dll", "BCryptSignHash").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pPaddingInfo), address(pbInput), cbInput.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptSignHash(hKey: CValuesRef<*>?, pPaddingInfo: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptSignHash(hKey?.getPointer(this), pPaddingInfo?.getPointer(this), pbInput?.getPointer(this), cbInput, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun BCryptVerifySignature(hKey: CPointer<*>?, pPaddingInfo: CPointer<*>?, pbHash: CPointer<*>?, cbHash: UInt, pbSignature: CPointer<*>?, cbSignature: UInt, dwFlags: UInt): Int = proc(procs, 60, "bcrypt.dll", "BCryptVerifySignature").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hKey), address(pPaddingInfo), address(pbHash), cbHash.toInt(), address(pbSignature), cbSignature.toInt(), dwFlags.toInt())

fun BCryptVerifySignature(hKey: CValuesRef<*>?, pPaddingInfo: CValuesRef<*>?, pbHash: CValuesRef<*>?, cbHash: UInt, pbSignature: CValuesRef<*>?, cbSignature: UInt, dwFlags: UInt): Int = memScoped { BCryptVerifySignature(hKey?.getPointer(this), pPaddingInfo?.getPointer(this), pbHash?.getPointer(this), cbHash, pbSignature?.getPointer(this), cbSignature, dwFlags) }

fun BCryptSecretAgreement(hPrivKey: CPointer<*>?, hPubKey: CPointer<*>?, phAgreedSecret: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 61, "bcrypt.dll", "BCryptSecretAgreement").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hPrivKey), address(hPubKey), address(phAgreedSecret), dwFlags.toInt())

fun BCryptSecretAgreement(hPrivKey: CValuesRef<*>?, hPubKey: CValuesRef<*>?, phAgreedSecret: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptSecretAgreement(hPrivKey?.getPointer(this), hPubKey?.getPointer(this), phAgreedSecret?.getPointer(this), dwFlags) }

fun BCryptDeriveKey(hSharedSecret: CPointer<*>?, pwszKDF: CPointer<*>?, pParameterList: CPointer<*>?, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 62, "bcrypt.dll", "BCryptDeriveKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hSharedSecret), address(pwszKDF), address(pParameterList), address(pbDerivedKey), cbDerivedKey.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptDeriveKey(hSharedSecret: CValuesRef<*>?, pwszKDF: CValuesRef<*>?, pParameterList: CValuesRef<*>?, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptDeriveKey(hSharedSecret?.getPointer(this), pwszKDF?.getPointer(this), pParameterList?.getPointer(this), pbDerivedKey?.getPointer(this), cbDerivedKey, pcbResult?.getPointer(this), dwFlags) }

fun BCryptKeyDerivation(hKey: CPointer<*>?, pParameterList: CPointer<*>?, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 63, "bcrypt.dll", "BCryptKeyDerivation").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pParameterList), address(pbDerivedKey), cbDerivedKey.toInt(), address(pcbResult), dwFlags.toInt())

fun BCryptKeyDerivation(hKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptKeyDerivation(hKey?.getPointer(this), pParameterList?.getPointer(this), pbDerivedKey?.getPointer(this), cbDerivedKey, pcbResult?.getPointer(this), dwFlags) }

fun BCryptCreateHash(hAlgorithm: CPointer<*>?, phHash: CPointer<*>?, pbHashObject: CPointer<*>?, cbHashObject: UInt, pbSecret: CPointer<*>?, cbSecret: UInt, dwFlags: UInt): Int = proc(procs, 64, "bcrypt.dll", "BCryptCreateHash").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(phHash), address(pbHashObject), cbHashObject.toInt(), address(pbSecret), cbSecret.toInt(), dwFlags.toInt())

fun BCryptCreateHash(hAlgorithm: CValuesRef<*>?, phHash: CValuesRef<*>?, pbHashObject: CValuesRef<*>?, cbHashObject: UInt, pbSecret: CValuesRef<*>?, cbSecret: UInt, dwFlags: UInt): Int = memScoped { BCryptCreateHash(hAlgorithm?.getPointer(this), phHash?.getPointer(this), pbHashObject?.getPointer(this), cbHashObject, pbSecret?.getPointer(this), cbSecret, dwFlags) }

fun BCryptHashData(hHash: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 65, "bcrypt.dll", "BCryptHashData").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hHash), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun BCryptHashData(hHash: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { BCryptHashData(hHash?.getPointer(this), pbInput?.getPointer(this), cbInput, dwFlags) }

fun BCryptFinishHash(hHash: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, dwFlags: UInt): Int = proc(procs, 66, "bcrypt.dll", "BCryptFinishHash").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hHash), address(pbOutput), cbOutput.toInt(), dwFlags.toInt())

fun BCryptFinishHash(hHash: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, dwFlags: UInt): Int = memScoped { BCryptFinishHash(hHash?.getPointer(this), pbOutput?.getPointer(this), cbOutput, dwFlags) }

fun BCryptCreateMultiHash(hAlgorithm: CPointer<*>?, phHash: CPointer<*>?, nHashes: UInt, pbHashObject: CPointer<*>?, cbHashObject: UInt, pbSecret: CPointer<*>?, cbSecret: UInt, dwFlags: UInt): Int = proc(procs, 67, "bcrypt.dll", "BCryptCreateMultiHash").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(phHash), nHashes.toInt(), address(pbHashObject), cbHashObject.toInt(), address(pbSecret), cbSecret.toInt(), dwFlags.toInt())

fun BCryptCreateMultiHash(hAlgorithm: CValuesRef<*>?, phHash: CValuesRef<*>?, nHashes: UInt, pbHashObject: CValuesRef<*>?, cbHashObject: UInt, pbSecret: CValuesRef<*>?, cbSecret: UInt, dwFlags: UInt): Int = memScoped { BCryptCreateMultiHash(hAlgorithm?.getPointer(this), phHash?.getPointer(this), nHashes, pbHashObject?.getPointer(this), cbHashObject, pbSecret?.getPointer(this), cbSecret, dwFlags) }

fun BCryptProcessMultiOperations(hObject: CPointer<*>?, operationType: Int, pOperations: CPointer<*>?, cbOperations: UInt, dwFlags: UInt): Int = proc(procs, 68, "bcrypt.dll", "BCryptProcessMultiOperations").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hObject), operationType, address(pOperations), cbOperations.toInt(), dwFlags.toInt())

fun BCryptProcessMultiOperations(hObject: CValuesRef<*>?, operationType: Int, pOperations: CValuesRef<*>?, cbOperations: UInt, dwFlags: UInt): Int = memScoped { BCryptProcessMultiOperations(hObject?.getPointer(this), operationType, pOperations?.getPointer(this), cbOperations, dwFlags) }

fun BCryptDuplicateHash(hHash: CPointer<*>?, phNewHash: CPointer<*>?, pbHashObject: CPointer<*>?, cbHashObject: UInt, dwFlags: UInt): Int = proc(procs, 69, "bcrypt.dll", "BCryptDuplicateHash").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hHash), address(phNewHash), address(pbHashObject), cbHashObject.toInt(), dwFlags.toInt())

fun BCryptDuplicateHash(hHash: CValuesRef<*>?, phNewHash: CValuesRef<*>?, pbHashObject: CValuesRef<*>?, cbHashObject: UInt, dwFlags: UInt): Int = memScoped { BCryptDuplicateHash(hHash?.getPointer(this), phNewHash?.getPointer(this), pbHashObject?.getPointer(this), cbHashObject, dwFlags) }

fun BCryptDestroyHash(hHash: CPointer<*>?): Int = proc(procs, 70, "bcrypt.dll", "BCryptDestroyHash").toCPointer<CFunction<(Long) -> Int>>()!!(address(hHash))

fun BCryptDestroyHash(hHash: CValuesRef<*>?): Int = memScoped { BCryptDestroyHash(hHash?.getPointer(this)) }

fun BCryptHash(hAlgorithm: CPointer<*>?, pbSecret: CPointer<*>?, cbSecret: UInt, pbInput: CPointer<*>?, cbInput: UInt, pbOutput: CPointer<*>?, cbOutput: UInt): Int = proc(procs, 71, "bcrypt.dll", "BCryptHash").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hAlgorithm), address(pbSecret), cbSecret.toInt(), address(pbInput), cbInput.toInt(), address(pbOutput), cbOutput.toInt())

fun BCryptHash(hAlgorithm: CValuesRef<*>?, pbSecret: CValuesRef<*>?, cbSecret: UInt, pbInput: CValuesRef<*>?, cbInput: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt): Int = memScoped { BCryptHash(hAlgorithm?.getPointer(this), pbSecret?.getPointer(this), cbSecret, pbInput?.getPointer(this), cbInput, pbOutput?.getPointer(this), cbOutput) }

fun BCryptGenRandom(hAlgorithm: CPointer<*>?, pbBuffer: CPointer<*>?, cbBuffer: UInt, dwFlags: UInt): Int = proc(procs, 72, "bcrypt.dll", "BCryptGenRandom").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hAlgorithm), address(pbBuffer), cbBuffer.toInt(), dwFlags.toInt())

fun BCryptGenRandom(hAlgorithm: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, cbBuffer: UInt, dwFlags: UInt): Int = memScoped { BCryptGenRandom(hAlgorithm?.getPointer(this), pbBuffer?.getPointer(this), cbBuffer, dwFlags) }

fun BCryptDeriveKeyCapi(hHash: CPointer<*>?, hTargetAlg: CPointer<*>?, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, dwFlags: UInt): Int = proc(procs, 73, "bcrypt.dll", "BCryptDeriveKeyCapi").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hHash), address(hTargetAlg), address(pbDerivedKey), cbDerivedKey.toInt(), dwFlags.toInt())

fun BCryptDeriveKeyCapi(hHash: CValuesRef<*>?, hTargetAlg: CValuesRef<*>?, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, dwFlags: UInt): Int = memScoped { BCryptDeriveKeyCapi(hHash?.getPointer(this), hTargetAlg?.getPointer(this), pbDerivedKey?.getPointer(this), cbDerivedKey, dwFlags) }

fun BCryptDeriveKeyPBKDF2(hPrf: CPointer<*>?, pbPassword: CPointer<*>?, cbPassword: UInt, pbSalt: CPointer<*>?, cbSalt: UInt, cIterations: ULong, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, dwFlags: UInt): Int = proc(procs, 74, "bcrypt.dll", "BCryptDeriveKeyPBKDF2").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(hPrf), address(pbPassword), cbPassword.toInt(), address(pbSalt), cbSalt.toInt(), cIterations.toLong(), address(pbDerivedKey), cbDerivedKey.toInt(), dwFlags.toInt())

fun BCryptDeriveKeyPBKDF2(hPrf: CValuesRef<*>?, pbPassword: CValuesRef<*>?, cbPassword: UInt, pbSalt: CValuesRef<*>?, cbSalt: UInt, cIterations: ULong, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, dwFlags: UInt): Int = memScoped { BCryptDeriveKeyPBKDF2(hPrf?.getPointer(this), pbPassword?.getPointer(this), cbPassword, pbSalt?.getPointer(this), cbSalt, cIterations, pbDerivedKey?.getPointer(this), cbDerivedKey, dwFlags) }

fun BCryptEncapsulate(hKey: CPointer<*>?, pbSecretKey: CPointer<*>?, cbSecretKey: UInt, pcbSecretKey: CPointer<*>?, pbCipherText: CPointer<*>?, cbCipherText: UInt, pcbCipherText: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 75, "bcrypt.dll", "BCryptEncapsulate").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pbSecretKey), cbSecretKey.toInt(), address(pcbSecretKey), address(pbCipherText), cbCipherText.toInt(), address(pcbCipherText), dwFlags.toInt())

fun BCryptEncapsulate(hKey: CValuesRef<*>?, pbSecretKey: CValuesRef<*>?, cbSecretKey: UInt, pcbSecretKey: CValuesRef<*>?, pbCipherText: CValuesRef<*>?, cbCipherText: UInt, pcbCipherText: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptEncapsulate(hKey?.getPointer(this), pbSecretKey?.getPointer(this), cbSecretKey, pcbSecretKey?.getPointer(this), pbCipherText?.getPointer(this), cbCipherText, pcbCipherText?.getPointer(this), dwFlags) }

fun BCryptDecapsulate(hKey: CPointer<*>?, pbCipherText: CPointer<*>?, cbCipherText: UInt, pbSecretKey: CPointer<*>?, cbSecretKey: UInt, pcbSecretKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 76, "bcrypt.dll", "BCryptDecapsulate").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(pbCipherText), cbCipherText.toInt(), address(pbSecretKey), cbSecretKey.toInt(), address(pcbSecretKey), dwFlags.toInt())

fun BCryptDecapsulate(hKey: CValuesRef<*>?, pbCipherText: CValuesRef<*>?, cbCipherText: UInt, pbSecretKey: CValuesRef<*>?, cbSecretKey: UInt, pcbSecretKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BCryptDecapsulate(hKey?.getPointer(this), pbCipherText?.getPointer(this), cbCipherText, pbSecretKey?.getPointer(this), cbSecretKey, pcbSecretKey?.getPointer(this), dwFlags) }

fun BCryptQueryProviderRegistration(pszProvider: CPointer<*>?, dwMode: UInt, dwInterface: UInt, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 77, "bcrypt.dll", "BCryptQueryProviderRegistration").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pszProvider), dwMode.toInt(), dwInterface.toInt(), address(pcbBuffer), address(ppBuffer))

fun BCryptQueryProviderRegistration(pszProvider: CValuesRef<*>?, dwMode: UInt, dwInterface: UInt, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptQueryProviderRegistration(pszProvider?.getPointer(this), dwMode, dwInterface, pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptEnumRegisteredProviders(pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 78, "bcrypt.dll", "BCryptEnumRegisteredProviders").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcbBuffer), address(ppBuffer))

fun BCryptEnumRegisteredProviders(pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptEnumRegisteredProviders(pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptCreateContext(dwTable: UInt, pszContext: CPointer<*>?, pConfig: CPointer<*>?): Int = proc(procs, 79, "bcrypt.dll", "BCryptCreateContext").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), address(pConfig))

fun BCryptCreateContext(dwTable: UInt, pszContext: CValuesRef<*>?, pConfig: CValuesRef<*>?): Int = memScoped { BCryptCreateContext(dwTable, pszContext?.getPointer(this), pConfig?.getPointer(this)) }

fun BCryptDeleteContext(dwTable: UInt, pszContext: CPointer<*>?): Int = proc(procs, 80, "bcrypt.dll", "BCryptDeleteContext").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext))

fun BCryptDeleteContext(dwTable: UInt, pszContext: CValuesRef<*>?): Int = memScoped { BCryptDeleteContext(dwTable, pszContext?.getPointer(this)) }

fun BCryptEnumContexts(dwTable: UInt, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 81, "bcrypt.dll", "BCryptEnumContexts").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pcbBuffer), address(ppBuffer))

fun BCryptEnumContexts(dwTable: UInt, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptEnumContexts(dwTable, pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptConfigureContext(dwTable: UInt, pszContext: CPointer<*>?, pConfig: CPointer<*>?): Int = proc(procs, 82, "bcrypt.dll", "BCryptConfigureContext").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), address(pConfig))

fun BCryptConfigureContext(dwTable: UInt, pszContext: CValuesRef<*>?, pConfig: CValuesRef<*>?): Int = memScoped { BCryptConfigureContext(dwTable, pszContext?.getPointer(this), pConfig?.getPointer(this)) }

fun BCryptQueryContextConfiguration(dwTable: UInt, pszContext: CPointer<*>?, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 83, "bcrypt.dll", "BCryptQueryContextConfiguration").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), address(pcbBuffer), address(ppBuffer))

fun BCryptQueryContextConfiguration(dwTable: UInt, pszContext: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptQueryContextConfiguration(dwTable, pszContext?.getPointer(this), pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptAddContextFunction(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, dwPosition: UInt): Int = proc(procs, 84, "bcrypt.dll", "BCryptAddContextFunction").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), dwPosition.toInt())

fun BCryptAddContextFunction(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, dwPosition: UInt): Int = memScoped { BCryptAddContextFunction(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), dwPosition) }

fun BCryptRemoveContextFunction(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?): Int = proc(procs, 85, "bcrypt.dll", "BCryptRemoveContextFunction").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction))

fun BCryptRemoveContextFunction(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?): Int = memScoped { BCryptRemoveContextFunction(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this)) }

fun BCryptEnumContextFunctions(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 86, "bcrypt.dll", "BCryptEnumContextFunctions").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pcbBuffer), address(ppBuffer))

fun BCryptEnumContextFunctions(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptEnumContextFunctions(dwTable, pszContext?.getPointer(this), dwInterface, pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptConfigureContextFunction(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pConfig: CPointer<*>?): Int = proc(procs, 87, "bcrypt.dll", "BCryptConfigureContextFunction").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pConfig))

fun BCryptConfigureContextFunction(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pConfig: CValuesRef<*>?): Int = memScoped { BCryptConfigureContextFunction(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pConfig?.getPointer(this)) }

fun BCryptQueryContextFunctionConfiguration(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 88, "bcrypt.dll", "BCryptQueryContextFunctionConfiguration").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pcbBuffer), address(ppBuffer))

fun BCryptQueryContextFunctionConfiguration(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptQueryContextFunctionConfiguration(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptEnumContextFunctionProviders(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 89, "bcrypt.dll", "BCryptEnumContextFunctionProviders").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pcbBuffer), address(ppBuffer))

fun BCryptEnumContextFunctionProviders(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptEnumContextFunctionProviders(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptSetContextFunctionProperty(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pszProperty: CPointer<*>?, cbValue: UInt, pbValue: CPointer<*>?): Int = proc(procs, 90, "bcrypt.dll", "BCryptSetContextFunctionProperty").toCPointer<CFunction<(Int, Long, Int, Long, Long, Int, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pszProperty), cbValue.toInt(), address(pbValue))

fun BCryptSetContextFunctionProperty(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pszProperty: CValuesRef<*>?, cbValue: UInt, pbValue: CValuesRef<*>?): Int = memScoped { BCryptSetContextFunctionProperty(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pszProperty?.getPointer(this), cbValue, pbValue?.getPointer(this)) }

fun BCryptQueryContextFunctionProperty(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pszProperty: CPointer<*>?, pcbValue: CPointer<*>?, ppbValue: CPointer<*>?): Int = proc(procs, 91, "bcrypt.dll", "BCryptQueryContextFunctionProperty").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pszProperty), address(pcbValue), address(ppbValue))

fun BCryptQueryContextFunctionProperty(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pszProperty: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppbValue: CValuesRef<*>?): Int = memScoped { BCryptQueryContextFunctionProperty(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pszProperty?.getPointer(this), pcbValue?.getPointer(this), ppbValue?.getPointer(this)) }

fun BCryptRegisterConfigChangeNotify(phEvent: CPointer<*>?): Int = proc(procs, 92, "bcrypt.dll", "BCryptRegisterConfigChangeNotify").toCPointer<CFunction<(Long) -> Int>>()!!(address(phEvent))

fun BCryptRegisterConfigChangeNotify(phEvent: CValuesRef<*>?): Int = memScoped { BCryptRegisterConfigChangeNotify(phEvent?.getPointer(this)) }

fun BCryptUnregisterConfigChangeNotify(hEvent: CPointer<*>?): Int = proc(procs, 93, "bcrypt.dll", "BCryptUnregisterConfigChangeNotify").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun BCryptUnregisterConfigChangeNotify(hEvent: CValuesRef<*>?): Int = memScoped { BCryptUnregisterConfigChangeNotify(hEvent?.getPointer(this)) }

fun BCryptResolveProviders(pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pszProvider: CPointer<*>?, dwMode: UInt, dwFlags: UInt, pcbBuffer: CPointer<*>?, ppBuffer: CPointer<*>?): Int = proc(procs, 94, "bcrypt.dll", "BCryptResolveProviders").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pszContext), dwInterface.toInt(), address(pszFunction), address(pszProvider), dwMode.toInt(), dwFlags.toInt(), address(pcbBuffer), address(ppBuffer))

fun BCryptResolveProviders(pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pszProvider: CValuesRef<*>?, dwMode: UInt, dwFlags: UInt, pcbBuffer: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BCryptResolveProviders(pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pszProvider?.getPointer(this), dwMode, dwFlags, pcbBuffer?.getPointer(this), ppBuffer?.getPointer(this)) }

fun BCryptGetFipsAlgorithmMode(pfEnabled: CPointer<*>?): Int = proc(procs, 95, "bcrypt.dll", "BCryptGetFipsAlgorithmMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfEnabled))

fun BCryptGetFipsAlgorithmMode(pfEnabled: CValuesRef<*>?): Int = memScoped { BCryptGetFipsAlgorithmMode(pfEnabled?.getPointer(this)) }

fun NCryptOpenStorageProvider(phProvider: CPointer<*>?, pszProviderName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 96, "ncrypt.dll", "NCryptOpenStorageProvider").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(phProvider), address(pszProviderName), dwFlags.toInt())

fun NCryptOpenStorageProvider(phProvider: CValuesRef<*>?, pszProviderName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptOpenStorageProvider(phProvider?.getPointer(this), pszProviderName?.getPointer(this), dwFlags) }

fun NCryptEnumAlgorithms(hProvider: ULong, dwAlgOperations: UInt, pdwAlgCount: CPointer<*>?, ppAlgList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 97, "ncrypt.dll", "NCryptEnumAlgorithms").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(hProvider.toLong(), dwAlgOperations.toInt(), address(pdwAlgCount), address(ppAlgList), dwFlags.toInt())

fun NCryptEnumAlgorithms(hProvider: ULong, dwAlgOperations: UInt, pdwAlgCount: CValuesRef<*>?, ppAlgList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptEnumAlgorithms(hProvider, dwAlgOperations, pdwAlgCount?.getPointer(this), ppAlgList?.getPointer(this), dwFlags) }

fun NCryptIsAlgSupported(hProvider: ULong, pszAlgId: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 98, "ncrypt.dll", "NCryptIsAlgSupported").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hProvider.toLong(), address(pszAlgId), dwFlags.toInt())

fun NCryptIsAlgSupported(hProvider: ULong, pszAlgId: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptIsAlgSupported(hProvider, pszAlgId?.getPointer(this), dwFlags) }

fun NCryptEnumKeys(hProvider: ULong, pszScope: CPointer<*>?, ppKeyName: CPointer<*>?, ppEnumState: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 99, "ncrypt.dll", "NCryptEnumKeys").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hProvider.toLong(), address(pszScope), address(ppKeyName), address(ppEnumState), dwFlags.toInt())

fun NCryptEnumKeys(hProvider: ULong, pszScope: CValuesRef<*>?, ppKeyName: CValuesRef<*>?, ppEnumState: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptEnumKeys(hProvider, pszScope?.getPointer(this), ppKeyName?.getPointer(this), ppEnumState?.getPointer(this), dwFlags) }

fun NCryptEnumStorageProviders(pdwProviderCount: CPointer<*>?, ppProviderList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 100, "ncrypt.dll", "NCryptEnumStorageProviders").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pdwProviderCount), address(ppProviderList), dwFlags.toInt())

fun NCryptEnumStorageProviders(pdwProviderCount: CValuesRef<*>?, ppProviderList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptEnumStorageProviders(pdwProviderCount?.getPointer(this), ppProviderList?.getPointer(this), dwFlags) }

fun NCryptFreeBuffer(pvInput: CPointer<*>?): Int = proc(procs, 101, "ncrypt.dll", "NCryptFreeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvInput))

fun NCryptFreeBuffer(pvInput: CValuesRef<*>?): Int = memScoped { NCryptFreeBuffer(pvInput?.getPointer(this)) }

fun NCryptOpenKey(hProvider: ULong, phKey: CPointer<*>?, pszKeyName: CPointer<*>?, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = proc(procs, 102, "ncrypt.dll", "NCryptOpenKey").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(hProvider.toLong(), address(phKey), address(pszKeyName), dwLegacyKeySpec.toInt(), dwFlags.toInt())

fun NCryptOpenKey(hProvider: ULong, phKey: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = memScoped { NCryptOpenKey(hProvider, phKey?.getPointer(this), pszKeyName?.getPointer(this), dwLegacyKeySpec, dwFlags) }

fun NCryptCreatePersistedKey(hProvider: ULong, phKey: CPointer<*>?, pszAlgId: CPointer<*>?, pszKeyName: CPointer<*>?, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = proc(procs, 103, "ncrypt.dll", "NCryptCreatePersistedKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(hProvider.toLong(), address(phKey), address(pszAlgId), address(pszKeyName), dwLegacyKeySpec.toInt(), dwFlags.toInt())

fun NCryptCreatePersistedKey(hProvider: ULong, phKey: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = memScoped { NCryptCreatePersistedKey(hProvider, phKey?.getPointer(this), pszAlgId?.getPointer(this), pszKeyName?.getPointer(this), dwLegacyKeySpec, dwFlags) }

fun NCryptGetProperty(hObject: ULong, pszProperty: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 104, "ncrypt.dll", "NCryptGetProperty").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(hObject.toLong(), address(pszProperty), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptGetProperty(hObject: ULong, pszProperty: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptGetProperty(hObject, pszProperty?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun NCryptSetProperty(hObject: ULong, pszProperty: CPointer<*>?, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 105, "ncrypt.dll", "NCryptSetProperty").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(hObject.toLong(), address(pszProperty), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun NCryptSetProperty(hObject: ULong, pszProperty: CValuesRef<*>?, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { NCryptSetProperty(hObject, pszProperty?.getPointer(this), pbInput?.getPointer(this), cbInput, dwFlags) }

fun NCryptFinalizeKey(hKey: ULong, dwFlags: UInt): Int = proc(procs, 106, "ncrypt.dll", "NCryptFinalizeKey").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hKey.toLong(), dwFlags.toInt())

fun NCryptEncrypt(hKey: ULong, pbInput: CPointer<*>?, cbInput: UInt, pPaddingInfo: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 107, "ncrypt.dll", "NCryptEncrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pbInput), cbInput.toInt(), address(pPaddingInfo), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptEncrypt(hKey: ULong, pbInput: CValuesRef<*>?, cbInput: UInt, pPaddingInfo: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptEncrypt(hKey, pbInput?.getPointer(this), cbInput, pPaddingInfo?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun NCryptDecrypt(hKey: ULong, pbInput: CPointer<*>?, cbInput: UInt, pPaddingInfo: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 108, "ncrypt.dll", "NCryptDecrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pbInput), cbInput.toInt(), address(pPaddingInfo), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptDecrypt(hKey: ULong, pbInput: CValuesRef<*>?, cbInput: UInt, pPaddingInfo: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptDecrypt(hKey, pbInput?.getPointer(this), cbInput, pPaddingInfo?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun NCryptEncapsulate(hKey: ULong, pbSecretKey: CPointer<*>?, cbSecretKey: UInt, pcbSecretKey: CPointer<*>?, pbCipherText: CPointer<*>?, cbCipherText: UInt, pcbCipherText: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 109, "ncrypt.dll", "NCryptEncapsulate").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pbSecretKey), cbSecretKey.toInt(), address(pcbSecretKey), address(pbCipherText), cbCipherText.toInt(), address(pcbCipherText), dwFlags.toInt())

fun NCryptEncapsulate(hKey: ULong, pbSecretKey: CValuesRef<*>?, cbSecretKey: UInt, pcbSecretKey: CValuesRef<*>?, pbCipherText: CValuesRef<*>?, cbCipherText: UInt, pcbCipherText: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptEncapsulate(hKey, pbSecretKey?.getPointer(this), cbSecretKey, pcbSecretKey?.getPointer(this), pbCipherText?.getPointer(this), cbCipherText, pcbCipherText?.getPointer(this), dwFlags) }

fun NCryptDecapsulate(hKey: ULong, pbCipherText: CPointer<*>?, cbCipherText: UInt, pbSecretKey: CPointer<*>?, cbSecretKey: UInt, pcbSecretKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 110, "ncrypt.dll", "NCryptDecapsulate").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pbCipherText), cbCipherText.toInt(), address(pbSecretKey), cbSecretKey.toInt(), address(pcbSecretKey), dwFlags.toInt())

fun NCryptDecapsulate(hKey: ULong, pbCipherText: CValuesRef<*>?, cbCipherText: UInt, pbSecretKey: CValuesRef<*>?, cbSecretKey: UInt, pcbSecretKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptDecapsulate(hKey, pbCipherText?.getPointer(this), cbCipherText, pbSecretKey?.getPointer(this), cbSecretKey, pcbSecretKey?.getPointer(this), dwFlags) }

fun NCryptImportKey(hProvider: ULong, hImportKey: ULong, pszBlobType: CPointer<*>?, pParameterList: CPointer<*>?, phKey: CPointer<*>?, pbData: CPointer<*>?, cbData: UInt, dwFlags: UInt): Int = proc(procs, 111, "ncrypt.dll", "NCryptImportKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(hProvider.toLong(), hImportKey.toLong(), address(pszBlobType), address(pParameterList), address(phKey), address(pbData), cbData.toInt(), dwFlags.toInt())

fun NCryptImportKey(hProvider: ULong, hImportKey: ULong, pszBlobType: CValuesRef<*>?, pParameterList: CValuesRef<*>?, phKey: CValuesRef<*>?, pbData: CValuesRef<*>?, cbData: UInt, dwFlags: UInt): Int = memScoped { NCryptImportKey(hProvider, hImportKey, pszBlobType?.getPointer(this), pParameterList?.getPointer(this), phKey?.getPointer(this), pbData?.getPointer(this), cbData, dwFlags) }

fun NCryptExportKey(hKey: ULong, hExportKey: ULong, pszBlobType: CPointer<*>?, pParameterList: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 112, "ncrypt.dll", "NCryptExportKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), hExportKey.toLong(), address(pszBlobType), address(pParameterList), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptExportKey(hKey: ULong, hExportKey: ULong, pszBlobType: CValuesRef<*>?, pParameterList: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptExportKey(hKey, hExportKey, pszBlobType?.getPointer(this), pParameterList?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun NCryptSignHash(hKey: ULong, pPaddingInfo: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, pbSignature: CPointer<*>?, cbSignature: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 113, "ncrypt.dll", "NCryptSignHash").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pPaddingInfo), address(pbHashValue), cbHashValue.toInt(), address(pbSignature), cbSignature.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptSignHash(hKey: ULong, pPaddingInfo: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pbSignature: CValuesRef<*>?, cbSignature: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptSignHash(hKey, pPaddingInfo?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, pbSignature?.getPointer(this), cbSignature, pcbResult?.getPointer(this), dwFlags) }

fun NCryptVerifySignature(hKey: ULong, pPaddingInfo: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, pbSignature: CPointer<*>?, cbSignature: UInt, dwFlags: UInt): Int = proc(procs, 114, "ncrypt.dll", "NCryptVerifySignature").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(hKey.toLong(), address(pPaddingInfo), address(pbHashValue), cbHashValue.toInt(), address(pbSignature), cbSignature.toInt(), dwFlags.toInt())

fun NCryptVerifySignature(hKey: ULong, pPaddingInfo: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pbSignature: CValuesRef<*>?, cbSignature: UInt, dwFlags: UInt): Int = memScoped { NCryptVerifySignature(hKey, pPaddingInfo?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, pbSignature?.getPointer(this), cbSignature, dwFlags) }

fun NCryptDeleteKey(hKey: ULong, dwFlags: UInt): Int = proc(procs, 115, "ncrypt.dll", "NCryptDeleteKey").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hKey.toLong(), dwFlags.toInt())

fun NCryptFreeObject(hObject: ULong): Int = proc(procs, 116, "ncrypt.dll", "NCryptFreeObject").toCPointer<CFunction<(Long) -> Int>>()!!(hObject.toLong())

fun NCryptIsKeyHandle(hKey: ULong): Int = proc(procs, 117, "ncrypt.dll", "NCryptIsKeyHandle").toCPointer<CFunction<(Long) -> Int>>()!!(hKey.toLong())

fun NCryptTranslateHandle(phProvider: CPointer<*>?, phKey: CPointer<*>?, hLegacyProv: ULong, hLegacyKey: ULong, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = proc(procs, 118, "ncrypt.dll", "NCryptTranslateHandle").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(phProvider), address(phKey), hLegacyProv.toLong(), hLegacyKey.toLong(), dwLegacyKeySpec.toInt(), dwFlags.toInt())

fun NCryptTranslateHandle(phProvider: CValuesRef<*>?, phKey: CValuesRef<*>?, hLegacyProv: ULong, hLegacyKey: ULong, dwLegacyKeySpec: UInt, dwFlags: UInt): Int = memScoped { NCryptTranslateHandle(phProvider?.getPointer(this), phKey?.getPointer(this), hLegacyProv, hLegacyKey, dwLegacyKeySpec, dwFlags) }

fun NCryptNotifyChangeKey(hProvider: ULong, phEvent: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 119, "ncrypt.dll", "NCryptNotifyChangeKey").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hProvider.toLong(), address(phEvent), dwFlags.toInt())

fun NCryptNotifyChangeKey(hProvider: ULong, phEvent: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptNotifyChangeKey(hProvider, phEvent?.getPointer(this), dwFlags) }

fun NCryptSecretAgreement(hPrivKey: ULong, hPubKey: ULong, phAgreedSecret: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 120, "ncrypt.dll", "NCryptSecretAgreement").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hPrivKey.toLong(), hPubKey.toLong(), address(phAgreedSecret), dwFlags.toInt())

fun NCryptSecretAgreement(hPrivKey: ULong, hPubKey: ULong, phAgreedSecret: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptSecretAgreement(hPrivKey, hPubKey, phAgreedSecret?.getPointer(this), dwFlags) }

fun NCryptDeriveKey(hSharedSecret: ULong, pwszKDF: CPointer<*>?, pParameterList: CPointer<*>?, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 121, "ncrypt.dll", "NCryptDeriveKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(hSharedSecret.toLong(), address(pwszKDF), address(pParameterList), address(pbDerivedKey), cbDerivedKey.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptDeriveKey(hSharedSecret: ULong, pwszKDF: CValuesRef<*>?, pParameterList: CValuesRef<*>?, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptDeriveKey(hSharedSecret, pwszKDF?.getPointer(this), pParameterList?.getPointer(this), pbDerivedKey?.getPointer(this), cbDerivedKey, pcbResult?.getPointer(this), dwFlags) }

fun NCryptKeyDerivation(hKey: ULong, pParameterList: CPointer<*>?, pbDerivedKey: CPointer<*>?, cbDerivedKey: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 122, "ncrypt.dll", "NCryptKeyDerivation").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(hKey.toLong(), address(pParameterList), address(pbDerivedKey), cbDerivedKey.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptKeyDerivation(hKey: ULong, pParameterList: CValuesRef<*>?, pbDerivedKey: CValuesRef<*>?, cbDerivedKey: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptKeyDerivation(hKey, pParameterList?.getPointer(this), pbDerivedKey?.getPointer(this), cbDerivedKey, pcbResult?.getPointer(this), dwFlags) }

fun NCryptCreateClaim(hSubjectKey: ULong, hAuthorityKey: ULong, dwClaimType: UInt, pParameterList: CPointer<*>?, pbClaimBlob: CPointer<*>?, cbClaimBlob: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 123, "ncrypt.dll", "NCryptCreateClaim").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hSubjectKey.toLong(), hAuthorityKey.toLong(), dwClaimType.toInt(), address(pParameterList), address(pbClaimBlob), cbClaimBlob.toInt(), address(pcbResult), dwFlags.toInt())

fun NCryptCreateClaim(hSubjectKey: ULong, hAuthorityKey: ULong, dwClaimType: UInt, pParameterList: CValuesRef<*>?, pbClaimBlob: CValuesRef<*>?, cbClaimBlob: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptCreateClaim(hSubjectKey, hAuthorityKey, dwClaimType, pParameterList?.getPointer(this), pbClaimBlob?.getPointer(this), cbClaimBlob, pcbResult?.getPointer(this), dwFlags) }

fun NCryptVerifyClaim(hSubjectKey: ULong, hAuthorityKey: ULong, dwClaimType: UInt, pParameterList: CPointer<*>?, pbClaimBlob: CPointer<*>?, cbClaimBlob: UInt, pOutput: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 124, "ncrypt.dll", "NCryptVerifyClaim").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hSubjectKey.toLong(), hAuthorityKey.toLong(), dwClaimType.toInt(), address(pParameterList), address(pbClaimBlob), cbClaimBlob.toInt(), address(pOutput), dwFlags.toInt())

fun NCryptVerifyClaim(hSubjectKey: ULong, hAuthorityKey: ULong, dwClaimType: UInt, pParameterList: CValuesRef<*>?, pbClaimBlob: CValuesRef<*>?, cbClaimBlob: UInt, pOutput: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptVerifyClaim(hSubjectKey, hAuthorityKey, dwClaimType, pParameterList?.getPointer(this), pbClaimBlob?.getPointer(this), cbClaimBlob, pOutput?.getPointer(this), dwFlags) }

fun CryptFormatObject(dwCertEncodingType: UInt, dwFormatType: UInt, dwFormatStrType: UInt, pFormatStruct: CPointer<*>?, lpszStructType: CPointer<*>?, pbEncoded: CPointer<*>?, cbEncoded: UInt, pbFormat: CPointer<*>?, pcbFormat: CPointer<*>?): Int = proc(procs, 125, "CRYPT32.dll", "CryptFormatObject").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), dwFormatType.toInt(), dwFormatStrType.toInt(), address(pFormatStruct), address(lpszStructType), address(pbEncoded), cbEncoded.toInt(), address(pbFormat), address(pcbFormat))

fun CryptFormatObject(dwCertEncodingType: UInt, dwFormatType: UInt, dwFormatStrType: UInt, pFormatStruct: CValuesRef<*>?, lpszStructType: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, pbFormat: CValuesRef<*>?, pcbFormat: CValuesRef<*>?): Int = memScoped { CryptFormatObject(dwCertEncodingType, dwFormatType, dwFormatStrType, pFormatStruct?.getPointer(this), lpszStructType?.getPointer(this), pbEncoded?.getPointer(this), cbEncoded, pbFormat?.getPointer(this), pcbFormat?.getPointer(this)) }

fun CryptEncodeObjectEx(dwCertEncodingType: UInt, lpszStructType: CPointer<*>?, pvStructInfo: CPointer<*>?, dwFlags: UInt, pEncodePara: CPointer<*>?, pvEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?): Int = proc(procs, 126, "CRYPT32.dll", "CryptEncodeObjectEx").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(lpszStructType), address(pvStructInfo), dwFlags.toInt(), address(pEncodePara), address(pvEncoded), address(pcbEncoded))

fun CryptEncodeObjectEx(dwCertEncodingType: UInt, lpszStructType: CValuesRef<*>?, pvStructInfo: CValuesRef<*>?, dwFlags: UInt, pEncodePara: CValuesRef<*>?, pvEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?): Int = memScoped { CryptEncodeObjectEx(dwCertEncodingType, lpszStructType?.getPointer(this), pvStructInfo?.getPointer(this), dwFlags, pEncodePara?.getPointer(this), pvEncoded?.getPointer(this), pcbEncoded?.getPointer(this)) }

fun CryptEncodeObject(dwCertEncodingType: UInt, lpszStructType: CPointer<*>?, pvStructInfo: CPointer<*>?, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?): Int = proc(procs, 127, "CRYPT32.dll", "CryptEncodeObject").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(lpszStructType), address(pvStructInfo), address(pbEncoded), address(pcbEncoded))

fun CryptEncodeObject(dwCertEncodingType: UInt, lpszStructType: CValuesRef<*>?, pvStructInfo: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?): Int = memScoped { CryptEncodeObject(dwCertEncodingType, lpszStructType?.getPointer(this), pvStructInfo?.getPointer(this), pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this)) }

fun CryptDecodeObjectEx(dwCertEncodingType: UInt, lpszStructType: CPointer<*>?, pbEncoded: CPointer<*>?, cbEncoded: UInt, dwFlags: UInt, pDecodePara: CPointer<*>?, pvStructInfo: CPointer<*>?, pcbStructInfo: CPointer<*>?): Int = proc(procs, 128, "CRYPT32.dll", "CryptDecodeObjectEx").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(lpszStructType), address(pbEncoded), cbEncoded.toInt(), dwFlags.toInt(), address(pDecodePara), address(pvStructInfo), address(pcbStructInfo))

fun CryptDecodeObjectEx(dwCertEncodingType: UInt, lpszStructType: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, dwFlags: UInt, pDecodePara: CValuesRef<*>?, pvStructInfo: CValuesRef<*>?, pcbStructInfo: CValuesRef<*>?): Int = memScoped { CryptDecodeObjectEx(dwCertEncodingType, lpszStructType?.getPointer(this), pbEncoded?.getPointer(this), cbEncoded, dwFlags, pDecodePara?.getPointer(this), pvStructInfo?.getPointer(this), pcbStructInfo?.getPointer(this)) }

fun CryptDecodeObject(dwCertEncodingType: UInt, lpszStructType: CPointer<*>?, pbEncoded: CPointer<*>?, cbEncoded: UInt, dwFlags: UInt, pvStructInfo: CPointer<*>?, pcbStructInfo: CPointer<*>?): Int = proc(procs, 129, "CRYPT32.dll", "CryptDecodeObject").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(lpszStructType), address(pbEncoded), cbEncoded.toInt(), dwFlags.toInt(), address(pvStructInfo), address(pcbStructInfo))

fun CryptDecodeObject(dwCertEncodingType: UInt, lpszStructType: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, dwFlags: UInt, pvStructInfo: CValuesRef<*>?, pcbStructInfo: CValuesRef<*>?): Int = memScoped { CryptDecodeObject(dwCertEncodingType, lpszStructType?.getPointer(this), pbEncoded?.getPointer(this), cbEncoded, dwFlags, pvStructInfo?.getPointer(this), pcbStructInfo?.getPointer(this)) }

fun CryptInstallOIDFunctionAddress(hModule: CPointer<*>?, dwEncodingType: UInt, pszFuncName: CPointer<*>?, cFuncEntry: UInt, rgFuncEntry: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 130, "CRYPT32.dll", "CryptInstallOIDFunctionAddress").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(hModule), dwEncodingType.toInt(), address(pszFuncName), cFuncEntry.toInt(), address(rgFuncEntry), dwFlags.toInt())

fun CryptInstallOIDFunctionAddress(hModule: CValuesRef<*>?, dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, cFuncEntry: UInt, rgFuncEntry: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptInstallOIDFunctionAddress(hModule?.getPointer(this), dwEncodingType, pszFuncName?.getPointer(this), cFuncEntry, rgFuncEntry?.getPointer(this), dwFlags) }

fun CryptInitOIDFunctionSet(pszFuncName: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 131, "CRYPT32.dll", "CryptInitOIDFunctionSet").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pszFuncName), dwFlags.toInt()).toCPointer<COpaque>()

fun CryptInitOIDFunctionSet(pszFuncName: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { CryptInitOIDFunctionSet(pszFuncName?.getPointer(this), dwFlags) }

fun CryptGetOIDFunctionAddress(hFuncSet: CPointer<*>?, dwEncodingType: UInt, pszOID: CPointer<*>?, dwFlags: UInt, ppvFuncAddr: CPointer<*>?, phFuncAddr: CPointer<*>?): Int = proc(procs, 132, "CRYPT32.dll", "CryptGetOIDFunctionAddress").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hFuncSet), dwEncodingType.toInt(), address(pszOID), dwFlags.toInt(), address(ppvFuncAddr), address(phFuncAddr))

fun CryptGetOIDFunctionAddress(hFuncSet: CValuesRef<*>?, dwEncodingType: UInt, pszOID: CValuesRef<*>?, dwFlags: UInt, ppvFuncAddr: CValuesRef<*>?, phFuncAddr: CValuesRef<*>?): Int = memScoped { CryptGetOIDFunctionAddress(hFuncSet?.getPointer(this), dwEncodingType, pszOID?.getPointer(this), dwFlags, ppvFuncAddr?.getPointer(this), phFuncAddr?.getPointer(this)) }

fun CryptGetDefaultOIDDllList(hFuncSet: CPointer<*>?, dwEncodingType: UInt, pwszDllList: CPointer<*>?, pcchDllList: CPointer<*>?): Int = proc(procs, 133, "CRYPT32.dll", "CryptGetDefaultOIDDllList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hFuncSet), dwEncodingType.toInt(), address(pwszDllList), address(pcchDllList))

fun CryptGetDefaultOIDDllList(hFuncSet: CValuesRef<*>?, dwEncodingType: UInt, pwszDllList: CValuesRef<*>?, pcchDllList: CValuesRef<*>?): Int = memScoped { CryptGetDefaultOIDDllList(hFuncSet?.getPointer(this), dwEncodingType, pwszDllList?.getPointer(this), pcchDllList?.getPointer(this)) }

fun CryptGetDefaultOIDFunctionAddress(hFuncSet: CPointer<*>?, dwEncodingType: UInt, pwszDll: CPointer<*>?, dwFlags: UInt, ppvFuncAddr: CPointer<*>?, phFuncAddr: CPointer<*>?): Int = proc(procs, 134, "CRYPT32.dll", "CryptGetDefaultOIDFunctionAddress").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hFuncSet), dwEncodingType.toInt(), address(pwszDll), dwFlags.toInt(), address(ppvFuncAddr), address(phFuncAddr))

fun CryptGetDefaultOIDFunctionAddress(hFuncSet: CValuesRef<*>?, dwEncodingType: UInt, pwszDll: CValuesRef<*>?, dwFlags: UInt, ppvFuncAddr: CValuesRef<*>?, phFuncAddr: CValuesRef<*>?): Int = memScoped { CryptGetDefaultOIDFunctionAddress(hFuncSet?.getPointer(this), dwEncodingType, pwszDll?.getPointer(this), dwFlags, ppvFuncAddr?.getPointer(this), phFuncAddr?.getPointer(this)) }

fun CryptFreeOIDFunctionAddress(hFuncAddr: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 135, "CRYPT32.dll", "CryptFreeOIDFunctionAddress").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hFuncAddr), dwFlags.toInt())

fun CryptFreeOIDFunctionAddress(hFuncAddr: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptFreeOIDFunctionAddress(hFuncAddr?.getPointer(this), dwFlags) }

fun CryptRegisterOIDFunction(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pszOID: CPointer<*>?, pwszDll: CPointer<*>?, pszOverrideFuncName: CPointer<*>?): Int = proc(procs, 136, "CRYPT32.dll", "CryptRegisterOIDFunction").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pszOID), address(pwszDll), address(pszOverrideFuncName))

fun CryptRegisterOIDFunction(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pszOID: CValuesRef<*>?, pwszDll: CValuesRef<*>?, pszOverrideFuncName: CValuesRef<*>?): Int = memScoped { CryptRegisterOIDFunction(dwEncodingType, pszFuncName?.getPointer(this), pszOID?.getPointer(this), pwszDll?.getPointer(this), pszOverrideFuncName?.getPointer(this)) }

fun CryptUnregisterOIDFunction(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pszOID: CPointer<*>?): Int = proc(procs, 137, "CRYPT32.dll", "CryptUnregisterOIDFunction").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pszOID))

fun CryptUnregisterOIDFunction(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pszOID: CValuesRef<*>?): Int = memScoped { CryptUnregisterOIDFunction(dwEncodingType, pszFuncName?.getPointer(this), pszOID?.getPointer(this)) }

fun CryptRegisterDefaultOIDFunction(dwEncodingType: UInt, pszFuncName: CPointer<*>?, dwIndex: UInt, pwszDll: CPointer<*>?): Int = proc(procs, 138, "CRYPT32.dll", "CryptRegisterDefaultOIDFunction").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), dwIndex.toInt(), address(pwszDll))

fun CryptRegisterDefaultOIDFunction(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, dwIndex: UInt, pwszDll: CValuesRef<*>?): Int = memScoped { CryptRegisterDefaultOIDFunction(dwEncodingType, pszFuncName?.getPointer(this), dwIndex, pwszDll?.getPointer(this)) }

fun CryptUnregisterDefaultOIDFunction(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pwszDll: CPointer<*>?): Int = proc(procs, 139, "CRYPT32.dll", "CryptUnregisterDefaultOIDFunction").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pwszDll))

fun CryptUnregisterDefaultOIDFunction(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pwszDll: CValuesRef<*>?): Int = memScoped { CryptUnregisterDefaultOIDFunction(dwEncodingType, pszFuncName?.getPointer(this), pwszDll?.getPointer(this)) }

fun CryptSetOIDFunctionValue(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pszOID: CPointer<*>?, pwszValueName: CPointer<*>?, dwValueType: UInt, pbValueData: CPointer<*>?, cbValueData: UInt): Int = proc(procs, 140, "CRYPT32.dll", "CryptSetOIDFunctionValue").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Int) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pszOID), address(pwszValueName), dwValueType.toInt(), address(pbValueData), cbValueData.toInt())

fun CryptSetOIDFunctionValue(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pszOID: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, dwValueType: UInt, pbValueData: CValuesRef<*>?, cbValueData: UInt): Int = memScoped { CryptSetOIDFunctionValue(dwEncodingType, pszFuncName?.getPointer(this), pszOID?.getPointer(this), pwszValueName?.getPointer(this), dwValueType, pbValueData?.getPointer(this), cbValueData) }

fun CryptGetOIDFunctionValue(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pszOID: CPointer<*>?, pwszValueName: CPointer<*>?, pdwValueType: CPointer<*>?, pbValueData: CPointer<*>?, pcbValueData: CPointer<*>?): Int = proc(procs, 141, "CRYPT32.dll", "CryptGetOIDFunctionValue").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pszOID), address(pwszValueName), address(pdwValueType), address(pbValueData), address(pcbValueData))

fun CryptGetOIDFunctionValue(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pszOID: CValuesRef<*>?, pwszValueName: CValuesRef<*>?, pdwValueType: CValuesRef<*>?, pbValueData: CValuesRef<*>?, pcbValueData: CValuesRef<*>?): Int = memScoped { CryptGetOIDFunctionValue(dwEncodingType, pszFuncName?.getPointer(this), pszOID?.getPointer(this), pwszValueName?.getPointer(this), pdwValueType?.getPointer(this), pbValueData?.getPointer(this), pcbValueData?.getPointer(this)) }

fun CryptEnumOIDFunction(dwEncodingType: UInt, pszFuncName: CPointer<*>?, pszOID: CPointer<*>?, dwFlags: UInt, pvArg: CPointer<*>?, pfnEnumOIDFunc: CPointer<*>?): Int = proc(procs, 142, "CRYPT32.dll", "CryptEnumOIDFunction").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pszFuncName), address(pszOID), dwFlags.toInt(), address(pvArg), address(pfnEnumOIDFunc))

fun CryptEnumOIDFunction(dwEncodingType: UInt, pszFuncName: CValuesRef<*>?, pszOID: CValuesRef<*>?, dwFlags: UInt, pvArg: CValuesRef<*>?, pfnEnumOIDFunc: CValuesRef<*>?): Int = memScoped { CryptEnumOIDFunction(dwEncodingType, pszFuncName?.getPointer(this), pszOID?.getPointer(this), dwFlags, pvArg?.getPointer(this), pfnEnumOIDFunc?.getPointer(this)) }

fun CryptFindOIDInfo(dwKeyType: UInt, pvKey: CPointer<*>?, dwGroupId: UInt): COpaquePointer? = proc(procs, 143, "CRYPT32.dll", "CryptFindOIDInfo").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(dwKeyType.toInt(), address(pvKey), dwGroupId.toInt()).toCPointer<COpaque>()

fun CryptFindOIDInfo(dwKeyType: UInt, pvKey: CValuesRef<*>?, dwGroupId: UInt): COpaquePointer? = memScoped { CryptFindOIDInfo(dwKeyType, pvKey?.getPointer(this), dwGroupId) }

fun CryptRegisterOIDInfo(pInfo: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 144, "CRYPT32.dll", "CryptRegisterOIDInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pInfo), dwFlags.toInt())

fun CryptRegisterOIDInfo(pInfo: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptRegisterOIDInfo(pInfo?.getPointer(this), dwFlags) }

fun CryptUnregisterOIDInfo(pInfo: CPointer<*>?): Int = proc(procs, 145, "CRYPT32.dll", "CryptUnregisterOIDInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInfo))

fun CryptUnregisterOIDInfo(pInfo: CValuesRef<*>?): Int = memScoped { CryptUnregisterOIDInfo(pInfo?.getPointer(this)) }

fun CryptEnumOIDInfo(dwGroupId: UInt, dwFlags: UInt, pvArg: CPointer<*>?, pfnEnumOIDInfo: CPointer<*>?): Int = proc(procs, 146, "CRYPT32.dll", "CryptEnumOIDInfo").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwGroupId.toInt(), dwFlags.toInt(), address(pvArg), address(pfnEnumOIDInfo))

fun CryptEnumOIDInfo(dwGroupId: UInt, dwFlags: UInt, pvArg: CValuesRef<*>?, pfnEnumOIDInfo: CValuesRef<*>?): Int = memScoped { CryptEnumOIDInfo(dwGroupId, dwFlags, pvArg?.getPointer(this), pfnEnumOIDInfo?.getPointer(this)) }

fun CryptFindLocalizedName(pwszCryptName: CPointer<*>?): COpaquePointer? = proc(procs, 147, "CRYPT32.dll", "CryptFindLocalizedName").toCPointer<CFunction<(Long) -> Long>>()!!(address(pwszCryptName)).toCPointer<COpaque>()

fun CryptFindLocalizedName(pwszCryptName: CValuesRef<*>?): COpaquePointer? = memScoped { CryptFindLocalizedName(pwszCryptName?.getPointer(this)) }

fun CryptMsgOpenToEncode(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, pvMsgEncodeInfo: CPointer<*>?, pszInnerContentObjID: CPointer<*>?, pStreamInfo: CPointer<*>?): COpaquePointer? = proc(procs, 148, "CRYPT32.dll", "CryptMsgOpenToEncode").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Long>>()!!(dwMsgEncodingType.toInt(), dwFlags.toInt(), dwMsgType.toInt(), address(pvMsgEncodeInfo), address(pszInnerContentObjID), address(pStreamInfo)).toCPointer<COpaque>()

fun CryptMsgOpenToEncode(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, pvMsgEncodeInfo: CValuesRef<*>?, pszInnerContentObjID: CValuesRef<*>?, pStreamInfo: CValuesRef<*>?): COpaquePointer? = memScoped { CryptMsgOpenToEncode(dwMsgEncodingType, dwFlags, dwMsgType, pvMsgEncodeInfo?.getPointer(this), pszInnerContentObjID?.getPointer(this), pStreamInfo?.getPointer(this)) }

fun CryptMsgCalculateEncodedLength(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, pvMsgEncodeInfo: CPointer<*>?, pszInnerContentObjID: CPointer<*>?, cbData: UInt): UInt = proc(procs, 149, "CRYPT32.dll", "CryptMsgCalculateEncodedLength").toCPointer<CFunction<(Int, Int, Int, Long, Long, Int) -> Int>>()!!(dwMsgEncodingType.toInt(), dwFlags.toInt(), dwMsgType.toInt(), address(pvMsgEncodeInfo), address(pszInnerContentObjID), cbData.toInt()).toUInt()

fun CryptMsgCalculateEncodedLength(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, pvMsgEncodeInfo: CValuesRef<*>?, pszInnerContentObjID: CValuesRef<*>?, cbData: UInt): UInt = memScoped { CryptMsgCalculateEncodedLength(dwMsgEncodingType, dwFlags, dwMsgType, pvMsgEncodeInfo?.getPointer(this), pszInnerContentObjID?.getPointer(this), cbData) }

fun CryptMsgOpenToDecode(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, hCryptProv: ULong, pRecipientInfo: CPointer<*>?, pStreamInfo: CPointer<*>?): COpaquePointer? = proc(procs, 150, "CRYPT32.dll", "CryptMsgOpenToDecode").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Long>>()!!(dwMsgEncodingType.toInt(), dwFlags.toInt(), dwMsgType.toInt(), hCryptProv.toLong(), address(pRecipientInfo), address(pStreamInfo)).toCPointer<COpaque>()

fun CryptMsgOpenToDecode(dwMsgEncodingType: UInt, dwFlags: UInt, dwMsgType: UInt, hCryptProv: ULong, pRecipientInfo: CValuesRef<*>?, pStreamInfo: CValuesRef<*>?): COpaquePointer? = memScoped { CryptMsgOpenToDecode(dwMsgEncodingType, dwFlags, dwMsgType, hCryptProv, pRecipientInfo?.getPointer(this), pStreamInfo?.getPointer(this)) }

fun CryptMsgDuplicate(hCryptMsg: CPointer<*>?): COpaquePointer? = proc(procs, 151, "CRYPT32.dll", "CryptMsgDuplicate").toCPointer<CFunction<(Long) -> Long>>()!!(address(hCryptMsg)).toCPointer<COpaque>()

fun CryptMsgDuplicate(hCryptMsg: CValuesRef<*>?): COpaquePointer? = memScoped { CryptMsgDuplicate(hCryptMsg?.getPointer(this)) }

fun CryptMsgClose(hCryptMsg: CPointer<*>?): Int = proc(procs, 152, "CRYPT32.dll", "CryptMsgClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCryptMsg))

fun CryptMsgClose(hCryptMsg: CValuesRef<*>?): Int = memScoped { CryptMsgClose(hCryptMsg?.getPointer(this)) }

fun CryptMsgUpdate(hCryptMsg: CPointer<*>?, pbData: CPointer<*>?, cbData: UInt, fFinal: Int): Int = proc(procs, 153, "CRYPT32.dll", "CryptMsgUpdate").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hCryptMsg), address(pbData), cbData.toInt(), fFinal)

fun CryptMsgUpdate(hCryptMsg: CValuesRef<*>?, pbData: CValuesRef<*>?, cbData: UInt, fFinal: Int): Int = memScoped { CryptMsgUpdate(hCryptMsg?.getPointer(this), pbData?.getPointer(this), cbData, fFinal) }

fun CryptMsgGetParam(hCryptMsg: CPointer<*>?, dwParamType: UInt, dwIndex: UInt, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 154, "CRYPT32.dll", "CryptMsgGetParam").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hCryptMsg), dwParamType.toInt(), dwIndex.toInt(), address(pvData), address(pcbData))

fun CryptMsgGetParam(hCryptMsg: CValuesRef<*>?, dwParamType: UInt, dwIndex: UInt, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CryptMsgGetParam(hCryptMsg?.getPointer(this), dwParamType, dwIndex, pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CryptMsgControl(hCryptMsg: CPointer<*>?, dwFlags: UInt, dwCtrlType: UInt, pvCtrlPara: CPointer<*>?): Int = proc(procs, 155, "CRYPT32.dll", "CryptMsgControl").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hCryptMsg), dwFlags.toInt(), dwCtrlType.toInt(), address(pvCtrlPara))

fun CryptMsgControl(hCryptMsg: CValuesRef<*>?, dwFlags: UInt, dwCtrlType: UInt, pvCtrlPara: CValuesRef<*>?): Int = memScoped { CryptMsgControl(hCryptMsg?.getPointer(this), dwFlags, dwCtrlType, pvCtrlPara?.getPointer(this)) }

fun CryptMsgVerifyCountersignatureEncoded(hCryptProv: ULong, dwEncodingType: UInt, pbSignerInfo: CPointer<*>?, cbSignerInfo: UInt, pbSignerInfoCountersignature: CPointer<*>?, cbSignerInfoCountersignature: UInt, pciCountersigner: CPointer<*>?): Int = proc(procs, 156, "CRYPT32.dll", "CryptMsgVerifyCountersignatureEncoded").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCryptProv.toLong(), dwEncodingType.toInt(), address(pbSignerInfo), cbSignerInfo.toInt(), address(pbSignerInfoCountersignature), cbSignerInfoCountersignature.toInt(), address(pciCountersigner))

fun CryptMsgVerifyCountersignatureEncoded(hCryptProv: ULong, dwEncodingType: UInt, pbSignerInfo: CValuesRef<*>?, cbSignerInfo: UInt, pbSignerInfoCountersignature: CValuesRef<*>?, cbSignerInfoCountersignature: UInt, pciCountersigner: CValuesRef<*>?): Int = memScoped { CryptMsgVerifyCountersignatureEncoded(hCryptProv, dwEncodingType, pbSignerInfo?.getPointer(this), cbSignerInfo, pbSignerInfoCountersignature?.getPointer(this), cbSignerInfoCountersignature, pciCountersigner?.getPointer(this)) }

fun CryptMsgVerifyCountersignatureEncodedEx(hCryptProv: ULong, dwEncodingType: UInt, pbSignerInfo: CPointer<*>?, cbSignerInfo: UInt, pbSignerInfoCountersignature: CPointer<*>?, cbSignerInfoCountersignature: UInt, dwSignerType: UInt, pvSigner: CPointer<*>?, dwFlags: UInt, pvExtra: CPointer<*>?): Int = proc(procs, 157, "CRYPT32.dll", "CryptMsgVerifyCountersignatureEncodedEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(hCryptProv.toLong(), dwEncodingType.toInt(), address(pbSignerInfo), cbSignerInfo.toInt(), address(pbSignerInfoCountersignature), cbSignerInfoCountersignature.toInt(), dwSignerType.toInt(), address(pvSigner), dwFlags.toInt(), address(pvExtra))

fun CryptMsgVerifyCountersignatureEncodedEx(hCryptProv: ULong, dwEncodingType: UInt, pbSignerInfo: CValuesRef<*>?, cbSignerInfo: UInt, pbSignerInfoCountersignature: CValuesRef<*>?, cbSignerInfoCountersignature: UInt, dwSignerType: UInt, pvSigner: CValuesRef<*>?, dwFlags: UInt, pvExtra: CValuesRef<*>?): Int = memScoped { CryptMsgVerifyCountersignatureEncodedEx(hCryptProv, dwEncodingType, pbSignerInfo?.getPointer(this), cbSignerInfo, pbSignerInfoCountersignature?.getPointer(this), cbSignerInfoCountersignature, dwSignerType, pvSigner?.getPointer(this), dwFlags, pvExtra?.getPointer(this)) }

fun CryptMsgCountersign(hCryptMsg: CPointer<*>?, dwIndex: UInt, cCountersigners: UInt, rgCountersigners: CPointer<*>?): Int = proc(procs, 158, "CRYPT32.dll", "CryptMsgCountersign").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hCryptMsg), dwIndex.toInt(), cCountersigners.toInt(), address(rgCountersigners))

fun CryptMsgCountersign(hCryptMsg: CValuesRef<*>?, dwIndex: UInt, cCountersigners: UInt, rgCountersigners: CValuesRef<*>?): Int = memScoped { CryptMsgCountersign(hCryptMsg?.getPointer(this), dwIndex, cCountersigners, rgCountersigners?.getPointer(this)) }

fun CryptMsgCountersignEncoded(dwEncodingType: UInt, pbSignerInfo: CPointer<*>?, cbSignerInfo: UInt, cCountersigners: UInt, rgCountersigners: CPointer<*>?, pbCountersignature: CPointer<*>?, pcbCountersignature: CPointer<*>?): Int = proc(procs, 159, "CRYPT32.dll", "CryptMsgCountersignEncoded").toCPointer<CFunction<(Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), address(pbSignerInfo), cbSignerInfo.toInt(), cCountersigners.toInt(), address(rgCountersigners), address(pbCountersignature), address(pcbCountersignature))

fun CryptMsgCountersignEncoded(dwEncodingType: UInt, pbSignerInfo: CValuesRef<*>?, cbSignerInfo: UInt, cCountersigners: UInt, rgCountersigners: CValuesRef<*>?, pbCountersignature: CValuesRef<*>?, pcbCountersignature: CValuesRef<*>?): Int = memScoped { CryptMsgCountersignEncoded(dwEncodingType, pbSignerInfo?.getPointer(this), cbSignerInfo, cCountersigners, rgCountersigners?.getPointer(this), pbCountersignature?.getPointer(this), pcbCountersignature?.getPointer(this)) }

fun CertOpenStore(lpszStoreProvider: CPointer<*>?, dwEncodingType: UInt, hCryptProv: ULong, dwFlags: UInt, pvPara: CPointer<*>?): COpaquePointer? = proc(procs, 160, "CRYPT32.dll", "CertOpenStore").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(lpszStoreProvider), dwEncodingType.toInt(), hCryptProv.toLong(), dwFlags.toInt(), address(pvPara)).toCPointer<COpaque>()

fun CertOpenStore(lpszStoreProvider: CValuesRef<*>?, dwEncodingType: UInt, hCryptProv: ULong, dwFlags: UInt, pvPara: CValuesRef<*>?): COpaquePointer? = memScoped { CertOpenStore(lpszStoreProvider?.getPointer(this), dwEncodingType, hCryptProv, dwFlags, pvPara?.getPointer(this)) }

fun CertDuplicateStore(hCertStore: CPointer<*>?): COpaquePointer? = proc(procs, 161, "CRYPT32.dll", "CertDuplicateStore").toCPointer<CFunction<(Long) -> Long>>()!!(address(hCertStore)).toCPointer<COpaque>()

fun CertDuplicateStore(hCertStore: CValuesRef<*>?): COpaquePointer? = memScoped { CertDuplicateStore(hCertStore?.getPointer(this)) }

fun CertSaveStore(hCertStore: CPointer<*>?, dwEncodingType: UInt, dwSaveAs: UInt, dwSaveTo: UInt, pvSaveToPara: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 162, "CRYPT32.dll", "CertSaveStore").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(hCertStore), dwEncodingType.toInt(), dwSaveAs.toInt(), dwSaveTo.toInt(), address(pvSaveToPara), dwFlags.toInt())

fun CertSaveStore(hCertStore: CValuesRef<*>?, dwEncodingType: UInt, dwSaveAs: UInt, dwSaveTo: UInt, pvSaveToPara: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CertSaveStore(hCertStore?.getPointer(this), dwEncodingType, dwSaveAs, dwSaveTo, pvSaveToPara?.getPointer(this), dwFlags) }

fun CertCloseStore(hCertStore: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 163, "CRYPT32.dll", "CertCloseStore").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hCertStore), dwFlags.toInt())

fun CertCloseStore(hCertStore: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CertCloseStore(hCertStore?.getPointer(this), dwFlags) }

fun CertGetSubjectCertificateFromStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, pCertId: CPointer<*>?): COpaquePointer? = proc(procs, 164, "CRYPT32.dll", "CertGetSubjectCertificateFromStore").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hCertStore), dwCertEncodingType.toInt(), address(pCertId)).toCPointer<COpaque>()

fun CertGetSubjectCertificateFromStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, pCertId: CValuesRef<*>?): COpaquePointer? = memScoped { CertGetSubjectCertificateFromStore(hCertStore?.getPointer(this), dwCertEncodingType, pCertId?.getPointer(this)) }

fun CertEnumCertificatesInStore(hCertStore: CPointer<*>?, pPrevCertContext: CPointer<*>?): COpaquePointer? = proc(procs, 165, "CRYPT32.dll", "CertEnumCertificatesInStore").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCertStore), address(pPrevCertContext)).toCPointer<COpaque>()

fun CertEnumCertificatesInStore(hCertStore: CValuesRef<*>?, pPrevCertContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertEnumCertificatesInStore(hCertStore?.getPointer(this), pPrevCertContext?.getPointer(this)) }

fun CertFindCertificateInStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CPointer<*>?, pPrevCertContext: CPointer<*>?): COpaquePointer? = proc(procs, 166, "CRYPT32.dll", "CertFindCertificateInStore").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Long>>()!!(address(hCertStore), dwCertEncodingType.toInt(), dwFindFlags.toInt(), dwFindType.toInt(), address(pvFindPara), address(pPrevCertContext)).toCPointer<COpaque>()

fun CertFindCertificateInStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CValuesRef<*>?, pPrevCertContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindCertificateInStore(hCertStore?.getPointer(this), dwCertEncodingType, dwFindFlags, dwFindType, pvFindPara?.getPointer(this), pPrevCertContext?.getPointer(this)) }

fun CertGetIssuerCertificateFromStore(hCertStore: CPointer<*>?, pSubjectContext: CPointer<*>?, pPrevIssuerContext: CPointer<*>?, pdwFlags: CPointer<*>?): COpaquePointer? = proc(procs, 167, "CRYPT32.dll", "CertGetIssuerCertificateFromStore").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hCertStore), address(pSubjectContext), address(pPrevIssuerContext), address(pdwFlags)).toCPointer<COpaque>()

fun CertGetIssuerCertificateFromStore(hCertStore: CValuesRef<*>?, pSubjectContext: CValuesRef<*>?, pPrevIssuerContext: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): COpaquePointer? = memScoped { CertGetIssuerCertificateFromStore(hCertStore?.getPointer(this), pSubjectContext?.getPointer(this), pPrevIssuerContext?.getPointer(this), pdwFlags?.getPointer(this)) }

fun CertVerifySubjectCertificateContext(pSubject: CPointer<*>?, pIssuer: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 168, "CRYPT32.dll", "CertVerifySubjectCertificateContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSubject), address(pIssuer), address(pdwFlags))

fun CertVerifySubjectCertificateContext(pSubject: CValuesRef<*>?, pIssuer: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { CertVerifySubjectCertificateContext(pSubject?.getPointer(this), pIssuer?.getPointer(this), pdwFlags?.getPointer(this)) }

fun CertDuplicateCertificateContext(pCertContext: CPointer<*>?): COpaquePointer? = proc(procs, 169, "CRYPT32.dll", "CertDuplicateCertificateContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(pCertContext)).toCPointer<COpaque>()

fun CertDuplicateCertificateContext(pCertContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertDuplicateCertificateContext(pCertContext?.getPointer(this)) }

fun CertCreateCertificateContext(dwCertEncodingType: UInt, pbCertEncoded: CPointer<*>?, cbCertEncoded: UInt): COpaquePointer? = proc(procs, 170, "CRYPT32.dll", "CertCreateCertificateContext").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(dwCertEncodingType.toInt(), address(pbCertEncoded), cbCertEncoded.toInt()).toCPointer<COpaque>()

fun CertCreateCertificateContext(dwCertEncodingType: UInt, pbCertEncoded: CValuesRef<*>?, cbCertEncoded: UInt): COpaquePointer? = memScoped { CertCreateCertificateContext(dwCertEncodingType, pbCertEncoded?.getPointer(this), cbCertEncoded) }

fun CertFreeCertificateContext(pCertContext: CPointer<*>?): Int = proc(procs, 171, "CRYPT32.dll", "CertFreeCertificateContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCertContext))

fun CertFreeCertificateContext(pCertContext: CValuesRef<*>?): Int = memScoped { CertFreeCertificateContext(pCertContext?.getPointer(this)) }

fun CertSetCertificateContextProperty(pCertContext: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CPointer<*>?): Int = proc(procs, 172, "CRYPT32.dll", "CertSetCertificateContextProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pCertContext), dwPropId.toInt(), dwFlags.toInt(), address(pvData))

fun CertSetCertificateContextProperty(pCertContext: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CValuesRef<*>?): Int = memScoped { CertSetCertificateContextProperty(pCertContext?.getPointer(this), dwPropId, dwFlags, pvData?.getPointer(this)) }

fun CertGetCertificateContextProperty(pCertContext: CPointer<*>?, dwPropId: UInt, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 173, "CRYPT32.dll", "CertGetCertificateContextProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCertContext), dwPropId.toInt(), address(pvData), address(pcbData))

fun CertGetCertificateContextProperty(pCertContext: CValuesRef<*>?, dwPropId: UInt, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CertGetCertificateContextProperty(pCertContext?.getPointer(this), dwPropId, pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CertEnumCertificateContextProperties(pCertContext: CPointer<*>?, dwPropId: UInt): UInt = proc(procs, 174, "CRYPT32.dll", "CertEnumCertificateContextProperties").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pCertContext), dwPropId.toInt()).toUInt()

fun CertEnumCertificateContextProperties(pCertContext: CValuesRef<*>?, dwPropId: UInt): UInt = memScoped { CertEnumCertificateContextProperties(pCertContext?.getPointer(this), dwPropId) }

fun CertCreateCTLEntryFromCertificateContextProperties(pCertContext: CPointer<*>?, cOptAttr: UInt, rgOptAttr: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, pCtlEntry: CPointer<*>?, pcbCtlEntry: CPointer<*>?): Int = proc(procs, 175, "CRYPT32.dll", "CertCreateCTLEntryFromCertificateContextProperties").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(pCertContext), cOptAttr.toInt(), address(rgOptAttr), dwFlags.toInt(), address(pvReserved), address(pCtlEntry), address(pcbCtlEntry))

fun CertCreateCTLEntryFromCertificateContextProperties(pCertContext: CValuesRef<*>?, cOptAttr: UInt, rgOptAttr: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, pCtlEntry: CValuesRef<*>?, pcbCtlEntry: CValuesRef<*>?): Int = memScoped { CertCreateCTLEntryFromCertificateContextProperties(pCertContext?.getPointer(this), cOptAttr, rgOptAttr?.getPointer(this), dwFlags, pvReserved?.getPointer(this), pCtlEntry?.getPointer(this), pcbCtlEntry?.getPointer(this)) }

fun CertSetCertificateContextPropertiesFromCTLEntry(pCertContext: CPointer<*>?, pCtlEntry: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 176, "CRYPT32.dll", "CertSetCertificateContextPropertiesFromCTLEntry").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pCertContext), address(pCtlEntry), dwFlags.toInt())

fun CertSetCertificateContextPropertiesFromCTLEntry(pCertContext: CValuesRef<*>?, pCtlEntry: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CertSetCertificateContextPropertiesFromCTLEntry(pCertContext?.getPointer(this), pCtlEntry?.getPointer(this), dwFlags) }

fun CertGetCRLFromStore(hCertStore: CPointer<*>?, pIssuerContext: CPointer<*>?, pPrevCrlContext: CPointer<*>?, pdwFlags: CPointer<*>?): COpaquePointer? = proc(procs, 177, "CRYPT32.dll", "CertGetCRLFromStore").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hCertStore), address(pIssuerContext), address(pPrevCrlContext), address(pdwFlags)).toCPointer<COpaque>()

fun CertGetCRLFromStore(hCertStore: CValuesRef<*>?, pIssuerContext: CValuesRef<*>?, pPrevCrlContext: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): COpaquePointer? = memScoped { CertGetCRLFromStore(hCertStore?.getPointer(this), pIssuerContext?.getPointer(this), pPrevCrlContext?.getPointer(this), pdwFlags?.getPointer(this)) }

fun CertEnumCRLsInStore(hCertStore: CPointer<*>?, pPrevCrlContext: CPointer<*>?): COpaquePointer? = proc(procs, 178, "CRYPT32.dll", "CertEnumCRLsInStore").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCertStore), address(pPrevCrlContext)).toCPointer<COpaque>()

fun CertEnumCRLsInStore(hCertStore: CValuesRef<*>?, pPrevCrlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertEnumCRLsInStore(hCertStore?.getPointer(this), pPrevCrlContext?.getPointer(this)) }

fun CertFindCRLInStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CPointer<*>?, pPrevCrlContext: CPointer<*>?): COpaquePointer? = proc(procs, 179, "CRYPT32.dll", "CertFindCRLInStore").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Long>>()!!(address(hCertStore), dwCertEncodingType.toInt(), dwFindFlags.toInt(), dwFindType.toInt(), address(pvFindPara), address(pPrevCrlContext)).toCPointer<COpaque>()

fun CertFindCRLInStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CValuesRef<*>?, pPrevCrlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindCRLInStore(hCertStore?.getPointer(this), dwCertEncodingType, dwFindFlags, dwFindType, pvFindPara?.getPointer(this), pPrevCrlContext?.getPointer(this)) }

fun CertDuplicateCRLContext(pCrlContext: CPointer<*>?): COpaquePointer? = proc(procs, 180, "CRYPT32.dll", "CertDuplicateCRLContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(pCrlContext)).toCPointer<COpaque>()

fun CertDuplicateCRLContext(pCrlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertDuplicateCRLContext(pCrlContext?.getPointer(this)) }

fun CertCreateCRLContext(dwCertEncodingType: UInt, pbCrlEncoded: CPointer<*>?, cbCrlEncoded: UInt): COpaquePointer? = proc(procs, 181, "CRYPT32.dll", "CertCreateCRLContext").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(dwCertEncodingType.toInt(), address(pbCrlEncoded), cbCrlEncoded.toInt()).toCPointer<COpaque>()

fun CertCreateCRLContext(dwCertEncodingType: UInt, pbCrlEncoded: CValuesRef<*>?, cbCrlEncoded: UInt): COpaquePointer? = memScoped { CertCreateCRLContext(dwCertEncodingType, pbCrlEncoded?.getPointer(this), cbCrlEncoded) }

fun CertFreeCRLContext(pCrlContext: CPointer<*>?): Int = proc(procs, 182, "CRYPT32.dll", "CertFreeCRLContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCrlContext))

fun CertFreeCRLContext(pCrlContext: CValuesRef<*>?): Int = memScoped { CertFreeCRLContext(pCrlContext?.getPointer(this)) }

fun CertSetCRLContextProperty(pCrlContext: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CPointer<*>?): Int = proc(procs, 183, "CRYPT32.dll", "CertSetCRLContextProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pCrlContext), dwPropId.toInt(), dwFlags.toInt(), address(pvData))

fun CertSetCRLContextProperty(pCrlContext: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CValuesRef<*>?): Int = memScoped { CertSetCRLContextProperty(pCrlContext?.getPointer(this), dwPropId, dwFlags, pvData?.getPointer(this)) }

fun CertGetCRLContextProperty(pCrlContext: CPointer<*>?, dwPropId: UInt, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 184, "CRYPT32.dll", "CertGetCRLContextProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCrlContext), dwPropId.toInt(), address(pvData), address(pcbData))

fun CertGetCRLContextProperty(pCrlContext: CValuesRef<*>?, dwPropId: UInt, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CertGetCRLContextProperty(pCrlContext?.getPointer(this), dwPropId, pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CertEnumCRLContextProperties(pCrlContext: CPointer<*>?, dwPropId: UInt): UInt = proc(procs, 185, "CRYPT32.dll", "CertEnumCRLContextProperties").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pCrlContext), dwPropId.toInt()).toUInt()

fun CertEnumCRLContextProperties(pCrlContext: CValuesRef<*>?, dwPropId: UInt): UInt = memScoped { CertEnumCRLContextProperties(pCrlContext?.getPointer(this), dwPropId) }

fun CertFindCertificateInCRL(pCert: CPointer<*>?, pCrlContext: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, ppCrlEntry: CPointer<*>?): Int = proc(procs, 186, "CRYPT32.dll", "CertFindCertificateInCRL").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pCert), address(pCrlContext), dwFlags.toInt(), address(pvReserved), address(ppCrlEntry))

fun CertFindCertificateInCRL(pCert: CValuesRef<*>?, pCrlContext: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, ppCrlEntry: CValuesRef<*>?): Int = memScoped { CertFindCertificateInCRL(pCert?.getPointer(this), pCrlContext?.getPointer(this), dwFlags, pvReserved?.getPointer(this), ppCrlEntry?.getPointer(this)) }

fun CertIsValidCRLForCertificate(pCert: CPointer<*>?, pCrl: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 187, "CRYPT32.dll", "CertIsValidCRLForCertificate").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pCert), address(pCrl), dwFlags.toInt(), address(pvReserved))

fun CertIsValidCRLForCertificate(pCert: CValuesRef<*>?, pCrl: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CertIsValidCRLForCertificate(pCert?.getPointer(this), pCrl?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CertAddEncodedCertificateToStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, pbCertEncoded: CPointer<*>?, cbCertEncoded: UInt, dwAddDisposition: UInt, ppCertContext: CPointer<*>?): Int = proc(procs, 188, "CRYPT32.dll", "CertAddEncodedCertificateToStore").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hCertStore), dwCertEncodingType.toInt(), address(pbCertEncoded), cbCertEncoded.toInt(), dwAddDisposition.toInt(), address(ppCertContext))

fun CertAddEncodedCertificateToStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, pbCertEncoded: CValuesRef<*>?, cbCertEncoded: UInt, dwAddDisposition: UInt, ppCertContext: CValuesRef<*>?): Int = memScoped { CertAddEncodedCertificateToStore(hCertStore?.getPointer(this), dwCertEncodingType, pbCertEncoded?.getPointer(this), cbCertEncoded, dwAddDisposition, ppCertContext?.getPointer(this)) }

fun CertAddCertificateContextToStore(hCertStore: CPointer<*>?, pCertContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 189, "CRYPT32.dll", "CertAddCertificateContextToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCertContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCertificateContextToStore(hCertStore: CValuesRef<*>?, pCertContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCertificateContextToStore(hCertStore?.getPointer(this), pCertContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertAddSerializedElementToStore(hCertStore: CPointer<*>?, pbElement: CPointer<*>?, cbElement: UInt, dwAddDisposition: UInt, dwFlags: UInt, dwContextTypeFlags: UInt, pdwContextType: CPointer<*>?, ppvContext: CPointer<*>?): Int = proc(procs, 190, "CRYPT32.dll", "CertAddSerializedElementToStore").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hCertStore), address(pbElement), cbElement.toInt(), dwAddDisposition.toInt(), dwFlags.toInt(), dwContextTypeFlags.toInt(), address(pdwContextType), address(ppvContext))

fun CertAddSerializedElementToStore(hCertStore: CValuesRef<*>?, pbElement: CValuesRef<*>?, cbElement: UInt, dwAddDisposition: UInt, dwFlags: UInt, dwContextTypeFlags: UInt, pdwContextType: CValuesRef<*>?, ppvContext: CValuesRef<*>?): Int = memScoped { CertAddSerializedElementToStore(hCertStore?.getPointer(this), pbElement?.getPointer(this), cbElement, dwAddDisposition, dwFlags, dwContextTypeFlags, pdwContextType?.getPointer(this), ppvContext?.getPointer(this)) }

fun CertDeleteCertificateFromStore(pCertContext: CPointer<*>?): Int = proc(procs, 191, "CRYPT32.dll", "CertDeleteCertificateFromStore").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCertContext))

fun CertDeleteCertificateFromStore(pCertContext: CValuesRef<*>?): Int = memScoped { CertDeleteCertificateFromStore(pCertContext?.getPointer(this)) }

fun CertAddEncodedCRLToStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, pbCrlEncoded: CPointer<*>?, cbCrlEncoded: UInt, dwAddDisposition: UInt, ppCrlContext: CPointer<*>?): Int = proc(procs, 192, "CRYPT32.dll", "CertAddEncodedCRLToStore").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hCertStore), dwCertEncodingType.toInt(), address(pbCrlEncoded), cbCrlEncoded.toInt(), dwAddDisposition.toInt(), address(ppCrlContext))

fun CertAddEncodedCRLToStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, pbCrlEncoded: CValuesRef<*>?, cbCrlEncoded: UInt, dwAddDisposition: UInt, ppCrlContext: CValuesRef<*>?): Int = memScoped { CertAddEncodedCRLToStore(hCertStore?.getPointer(this), dwCertEncodingType, pbCrlEncoded?.getPointer(this), cbCrlEncoded, dwAddDisposition, ppCrlContext?.getPointer(this)) }

fun CertAddCRLContextToStore(hCertStore: CPointer<*>?, pCrlContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 193, "CRYPT32.dll", "CertAddCRLContextToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCrlContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCRLContextToStore(hCertStore: CValuesRef<*>?, pCrlContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCRLContextToStore(hCertStore?.getPointer(this), pCrlContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertDeleteCRLFromStore(pCrlContext: CPointer<*>?): Int = proc(procs, 194, "CRYPT32.dll", "CertDeleteCRLFromStore").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCrlContext))

fun CertDeleteCRLFromStore(pCrlContext: CValuesRef<*>?): Int = memScoped { CertDeleteCRLFromStore(pCrlContext?.getPointer(this)) }

fun CertSerializeCertificateStoreElement(pCertContext: CPointer<*>?, dwFlags: UInt, pbElement: CPointer<*>?, pcbElement: CPointer<*>?): Int = proc(procs, 195, "CRYPT32.dll", "CertSerializeCertificateStoreElement").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCertContext), dwFlags.toInt(), address(pbElement), address(pcbElement))

fun CertSerializeCertificateStoreElement(pCertContext: CValuesRef<*>?, dwFlags: UInt, pbElement: CValuesRef<*>?, pcbElement: CValuesRef<*>?): Int = memScoped { CertSerializeCertificateStoreElement(pCertContext?.getPointer(this), dwFlags, pbElement?.getPointer(this), pcbElement?.getPointer(this)) }

fun CertSerializeCRLStoreElement(pCrlContext: CPointer<*>?, dwFlags: UInt, pbElement: CPointer<*>?, pcbElement: CPointer<*>?): Int = proc(procs, 196, "CRYPT32.dll", "CertSerializeCRLStoreElement").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCrlContext), dwFlags.toInt(), address(pbElement), address(pcbElement))

fun CertSerializeCRLStoreElement(pCrlContext: CValuesRef<*>?, dwFlags: UInt, pbElement: CValuesRef<*>?, pcbElement: CValuesRef<*>?): Int = memScoped { CertSerializeCRLStoreElement(pCrlContext?.getPointer(this), dwFlags, pbElement?.getPointer(this), pcbElement?.getPointer(this)) }

fun CertDuplicateCTLContext(pCtlContext: CPointer<*>?): COpaquePointer? = proc(procs, 197, "CRYPT32.dll", "CertDuplicateCTLContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(pCtlContext)).toCPointer<COpaque>()

fun CertDuplicateCTLContext(pCtlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertDuplicateCTLContext(pCtlContext?.getPointer(this)) }

fun CertCreateCTLContext(dwMsgAndCertEncodingType: UInt, pbCtlEncoded: CPointer<*>?, cbCtlEncoded: UInt): COpaquePointer? = proc(procs, 198, "CRYPT32.dll", "CertCreateCTLContext").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(dwMsgAndCertEncodingType.toInt(), address(pbCtlEncoded), cbCtlEncoded.toInt()).toCPointer<COpaque>()

fun CertCreateCTLContext(dwMsgAndCertEncodingType: UInt, pbCtlEncoded: CValuesRef<*>?, cbCtlEncoded: UInt): COpaquePointer? = memScoped { CertCreateCTLContext(dwMsgAndCertEncodingType, pbCtlEncoded?.getPointer(this), cbCtlEncoded) }

fun CertFreeCTLContext(pCtlContext: CPointer<*>?): Int = proc(procs, 199, "CRYPT32.dll", "CertFreeCTLContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCtlContext))

fun CertFreeCTLContext(pCtlContext: CValuesRef<*>?): Int = memScoped { CertFreeCTLContext(pCtlContext?.getPointer(this)) }

fun CertSetCTLContextProperty(pCtlContext: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CPointer<*>?): Int = proc(procs, 200, "CRYPT32.dll", "CertSetCTLContextProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pCtlContext), dwPropId.toInt(), dwFlags.toInt(), address(pvData))

fun CertSetCTLContextProperty(pCtlContext: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CValuesRef<*>?): Int = memScoped { CertSetCTLContextProperty(pCtlContext?.getPointer(this), dwPropId, dwFlags, pvData?.getPointer(this)) }

fun CertGetCTLContextProperty(pCtlContext: CPointer<*>?, dwPropId: UInt, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 201, "CRYPT32.dll", "CertGetCTLContextProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCtlContext), dwPropId.toInt(), address(pvData), address(pcbData))

fun CertGetCTLContextProperty(pCtlContext: CValuesRef<*>?, dwPropId: UInt, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CertGetCTLContextProperty(pCtlContext?.getPointer(this), dwPropId, pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CertEnumCTLContextProperties(pCtlContext: CPointer<*>?, dwPropId: UInt): UInt = proc(procs, 202, "CRYPT32.dll", "CertEnumCTLContextProperties").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pCtlContext), dwPropId.toInt()).toUInt()

fun CertEnumCTLContextProperties(pCtlContext: CValuesRef<*>?, dwPropId: UInt): UInt = memScoped { CertEnumCTLContextProperties(pCtlContext?.getPointer(this), dwPropId) }

fun CertEnumCTLsInStore(hCertStore: CPointer<*>?, pPrevCtlContext: CPointer<*>?): COpaquePointer? = proc(procs, 203, "CRYPT32.dll", "CertEnumCTLsInStore").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCertStore), address(pPrevCtlContext)).toCPointer<COpaque>()

fun CertEnumCTLsInStore(hCertStore: CValuesRef<*>?, pPrevCtlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertEnumCTLsInStore(hCertStore?.getPointer(this), pPrevCtlContext?.getPointer(this)) }

fun CertFindSubjectInCTL(dwEncodingType: UInt, dwSubjectType: UInt, pvSubject: CPointer<*>?, pCtlContext: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 204, "CRYPT32.dll", "CertFindSubjectInCTL").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Long>>()!!(dwEncodingType.toInt(), dwSubjectType.toInt(), address(pvSubject), address(pCtlContext), dwFlags.toInt()).toCPointer<COpaque>()

fun CertFindSubjectInCTL(dwEncodingType: UInt, dwSubjectType: UInt, pvSubject: CValuesRef<*>?, pCtlContext: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { CertFindSubjectInCTL(dwEncodingType, dwSubjectType, pvSubject?.getPointer(this), pCtlContext?.getPointer(this), dwFlags) }

fun CertFindCTLInStore(hCertStore: CPointer<*>?, dwMsgAndCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CPointer<*>?, pPrevCtlContext: CPointer<*>?): COpaquePointer? = proc(procs, 205, "CRYPT32.dll", "CertFindCTLInStore").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Long>>()!!(address(hCertStore), dwMsgAndCertEncodingType.toInt(), dwFindFlags.toInt(), dwFindType.toInt(), address(pvFindPara), address(pPrevCtlContext)).toCPointer<COpaque>()

fun CertFindCTLInStore(hCertStore: CValuesRef<*>?, dwMsgAndCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CValuesRef<*>?, pPrevCtlContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindCTLInStore(hCertStore?.getPointer(this), dwMsgAndCertEncodingType, dwFindFlags, dwFindType, pvFindPara?.getPointer(this), pPrevCtlContext?.getPointer(this)) }

fun CertAddEncodedCTLToStore(hCertStore: CPointer<*>?, dwMsgAndCertEncodingType: UInt, pbCtlEncoded: CPointer<*>?, cbCtlEncoded: UInt, dwAddDisposition: UInt, ppCtlContext: CPointer<*>?): Int = proc(procs, 206, "CRYPT32.dll", "CertAddEncodedCTLToStore").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hCertStore), dwMsgAndCertEncodingType.toInt(), address(pbCtlEncoded), cbCtlEncoded.toInt(), dwAddDisposition.toInt(), address(ppCtlContext))

fun CertAddEncodedCTLToStore(hCertStore: CValuesRef<*>?, dwMsgAndCertEncodingType: UInt, pbCtlEncoded: CValuesRef<*>?, cbCtlEncoded: UInt, dwAddDisposition: UInt, ppCtlContext: CValuesRef<*>?): Int = memScoped { CertAddEncodedCTLToStore(hCertStore?.getPointer(this), dwMsgAndCertEncodingType, pbCtlEncoded?.getPointer(this), cbCtlEncoded, dwAddDisposition, ppCtlContext?.getPointer(this)) }

fun CertAddCTLContextToStore(hCertStore: CPointer<*>?, pCtlContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 207, "CRYPT32.dll", "CertAddCTLContextToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCtlContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCTLContextToStore(hCertStore: CValuesRef<*>?, pCtlContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCTLContextToStore(hCertStore?.getPointer(this), pCtlContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertSerializeCTLStoreElement(pCtlContext: CPointer<*>?, dwFlags: UInt, pbElement: CPointer<*>?, pcbElement: CPointer<*>?): Int = proc(procs, 208, "CRYPT32.dll", "CertSerializeCTLStoreElement").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCtlContext), dwFlags.toInt(), address(pbElement), address(pcbElement))

fun CertSerializeCTLStoreElement(pCtlContext: CValuesRef<*>?, dwFlags: UInt, pbElement: CValuesRef<*>?, pcbElement: CValuesRef<*>?): Int = memScoped { CertSerializeCTLStoreElement(pCtlContext?.getPointer(this), dwFlags, pbElement?.getPointer(this), pcbElement?.getPointer(this)) }

fun CertDeleteCTLFromStore(pCtlContext: CPointer<*>?): Int = proc(procs, 209, "CRYPT32.dll", "CertDeleteCTLFromStore").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCtlContext))

fun CertDeleteCTLFromStore(pCtlContext: CValuesRef<*>?): Int = memScoped { CertDeleteCTLFromStore(pCtlContext?.getPointer(this)) }

fun CertAddCertificateLinkToStore(hCertStore: CPointer<*>?, pCertContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 210, "CRYPT32.dll", "CertAddCertificateLinkToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCertContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCertificateLinkToStore(hCertStore: CValuesRef<*>?, pCertContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCertificateLinkToStore(hCertStore?.getPointer(this), pCertContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertAddCRLLinkToStore(hCertStore: CPointer<*>?, pCrlContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 211, "CRYPT32.dll", "CertAddCRLLinkToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCrlContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCRLLinkToStore(hCertStore: CValuesRef<*>?, pCrlContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCRLLinkToStore(hCertStore?.getPointer(this), pCrlContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertAddCTLLinkToStore(hCertStore: CPointer<*>?, pCtlContext: CPointer<*>?, dwAddDisposition: UInt, ppStoreContext: CPointer<*>?): Int = proc(procs, 212, "CRYPT32.dll", "CertAddCTLLinkToStore").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hCertStore), address(pCtlContext), dwAddDisposition.toInt(), address(ppStoreContext))

fun CertAddCTLLinkToStore(hCertStore: CValuesRef<*>?, pCtlContext: CValuesRef<*>?, dwAddDisposition: UInt, ppStoreContext: CValuesRef<*>?): Int = memScoped { CertAddCTLLinkToStore(hCertStore?.getPointer(this), pCtlContext?.getPointer(this), dwAddDisposition, ppStoreContext?.getPointer(this)) }

fun CertAddStoreToCollection(hCollectionStore: CPointer<*>?, hSiblingStore: CPointer<*>?, dwUpdateFlags: UInt, dwPriority: UInt): Int = proc(procs, 213, "CRYPT32.dll", "CertAddStoreToCollection").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hCollectionStore), address(hSiblingStore), dwUpdateFlags.toInt(), dwPriority.toInt())

fun CertAddStoreToCollection(hCollectionStore: CValuesRef<*>?, hSiblingStore: CValuesRef<*>?, dwUpdateFlags: UInt, dwPriority: UInt): Int = memScoped { CertAddStoreToCollection(hCollectionStore?.getPointer(this), hSiblingStore?.getPointer(this), dwUpdateFlags, dwPriority) }

fun CertRemoveStoreFromCollection(hCollectionStore: CPointer<*>?, hSiblingStore: CPointer<*>?): Unit = proc(procs, 214, "CRYPT32.dll", "CertRemoveStoreFromCollection").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(hCollectionStore), address(hSiblingStore))

fun CertRemoveStoreFromCollection(hCollectionStore: CValuesRef<*>?, hSiblingStore: CValuesRef<*>?): Unit = memScoped { CertRemoveStoreFromCollection(hCollectionStore?.getPointer(this), hSiblingStore?.getPointer(this)) }

fun CertControlStore(hCertStore: CPointer<*>?, dwFlags: UInt, dwCtrlType: UInt, pvCtrlPara: CPointer<*>?): Int = proc(procs, 215, "CRYPT32.dll", "CertControlStore").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hCertStore), dwFlags.toInt(), dwCtrlType.toInt(), address(pvCtrlPara))

fun CertControlStore(hCertStore: CValuesRef<*>?, dwFlags: UInt, dwCtrlType: UInt, pvCtrlPara: CValuesRef<*>?): Int = memScoped { CertControlStore(hCertStore?.getPointer(this), dwFlags, dwCtrlType, pvCtrlPara?.getPointer(this)) }

fun CertSetStoreProperty(hCertStore: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CPointer<*>?): Int = proc(procs, 216, "CRYPT32.dll", "CertSetStoreProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hCertStore), dwPropId.toInt(), dwFlags.toInt(), address(pvData))

fun CertSetStoreProperty(hCertStore: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pvData: CValuesRef<*>?): Int = memScoped { CertSetStoreProperty(hCertStore?.getPointer(this), dwPropId, dwFlags, pvData?.getPointer(this)) }

fun CertGetStoreProperty(hCertStore: CPointer<*>?, dwPropId: UInt, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 217, "CRYPT32.dll", "CertGetStoreProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hCertStore), dwPropId.toInt(), address(pvData), address(pcbData))

fun CertGetStoreProperty(hCertStore: CValuesRef<*>?, dwPropId: UInt, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CertGetStoreProperty(hCertStore?.getPointer(this), dwPropId, pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CertCreateContext(dwContextType: UInt, dwEncodingType: UInt, pbEncoded: CPointer<*>?, cbEncoded: UInt, dwFlags: UInt, pCreatePara: CPointer<*>?): COpaquePointer? = proc(procs, 218, "CRYPT32.dll", "CertCreateContext").toCPointer<CFunction<(Int, Int, Long, Int, Int, Long) -> Long>>()!!(dwContextType.toInt(), dwEncodingType.toInt(), address(pbEncoded), cbEncoded.toInt(), dwFlags.toInt(), address(pCreatePara)).toCPointer<COpaque>()

fun CertCreateContext(dwContextType: UInt, dwEncodingType: UInt, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, dwFlags: UInt, pCreatePara: CValuesRef<*>?): COpaquePointer? = memScoped { CertCreateContext(dwContextType, dwEncodingType, pbEncoded?.getPointer(this), cbEncoded, dwFlags, pCreatePara?.getPointer(this)) }

fun CertRegisterSystemStore(pvSystemStore: CPointer<*>?, dwFlags: UInt, pStoreInfo: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 219, "CRYPT32.dll", "CertRegisterSystemStore").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pvSystemStore), dwFlags.toInt(), address(pStoreInfo), address(pvReserved))

fun CertRegisterSystemStore(pvSystemStore: CValuesRef<*>?, dwFlags: UInt, pStoreInfo: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { CertRegisterSystemStore(pvSystemStore?.getPointer(this), dwFlags, pStoreInfo?.getPointer(this), pvReserved?.getPointer(this)) }

fun CertRegisterPhysicalStore(pvSystemStore: CPointer<*>?, dwFlags: UInt, pwszStoreName: CPointer<*>?, pStoreInfo: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 220, "CRYPT32.dll", "CertRegisterPhysicalStore").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pvSystemStore), dwFlags.toInt(), address(pwszStoreName), address(pStoreInfo), address(pvReserved))

fun CertRegisterPhysicalStore(pvSystemStore: CValuesRef<*>?, dwFlags: UInt, pwszStoreName: CValuesRef<*>?, pStoreInfo: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { CertRegisterPhysicalStore(pvSystemStore?.getPointer(this), dwFlags, pwszStoreName?.getPointer(this), pStoreInfo?.getPointer(this), pvReserved?.getPointer(this)) }

fun CertUnregisterSystemStore(pvSystemStore: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 221, "CRYPT32.dll", "CertUnregisterSystemStore").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pvSystemStore), dwFlags.toInt())

fun CertUnregisterSystemStore(pvSystemStore: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CertUnregisterSystemStore(pvSystemStore?.getPointer(this), dwFlags) }

fun CertUnregisterPhysicalStore(pvSystemStore: CPointer<*>?, dwFlags: UInt, pwszStoreName: CPointer<*>?): Int = proc(procs, 222, "CRYPT32.dll", "CertUnregisterPhysicalStore").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pvSystemStore), dwFlags.toInt(), address(pwszStoreName))

fun CertUnregisterPhysicalStore(pvSystemStore: CValuesRef<*>?, dwFlags: UInt, pwszStoreName: CValuesRef<*>?): Int = memScoped { CertUnregisterPhysicalStore(pvSystemStore?.getPointer(this), dwFlags, pwszStoreName?.getPointer(this)) }

fun CertEnumSystemStoreLocation(dwFlags: UInt, pvArg: CPointer<*>?, pfnEnum: CPointer<*>?): Int = proc(procs, 223, "CRYPT32.dll", "CertEnumSystemStoreLocation").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pvArg), address(pfnEnum))

fun CertEnumSystemStoreLocation(dwFlags: UInt, pvArg: CValuesRef<*>?, pfnEnum: CValuesRef<*>?): Int = memScoped { CertEnumSystemStoreLocation(dwFlags, pvArg?.getPointer(this), pfnEnum?.getPointer(this)) }

fun CertEnumSystemStore(dwFlags: UInt, pvSystemStoreLocationPara: CPointer<*>?, pvArg: CPointer<*>?, pfnEnum: CPointer<*>?): Int = proc(procs, 224, "CRYPT32.dll", "CertEnumSystemStore").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pvSystemStoreLocationPara), address(pvArg), address(pfnEnum))

fun CertEnumSystemStore(dwFlags: UInt, pvSystemStoreLocationPara: CValuesRef<*>?, pvArg: CValuesRef<*>?, pfnEnum: CValuesRef<*>?): Int = memScoped { CertEnumSystemStore(dwFlags, pvSystemStoreLocationPara?.getPointer(this), pvArg?.getPointer(this), pfnEnum?.getPointer(this)) }

fun CertEnumPhysicalStore(pvSystemStore: CPointer<*>?, dwFlags: UInt, pvArg: CPointer<*>?, pfnEnum: CPointer<*>?): Int = proc(procs, 225, "CRYPT32.dll", "CertEnumPhysicalStore").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pvSystemStore), dwFlags.toInt(), address(pvArg), address(pfnEnum))

fun CertEnumPhysicalStore(pvSystemStore: CValuesRef<*>?, dwFlags: UInt, pvArg: CValuesRef<*>?, pfnEnum: CValuesRef<*>?): Int = memScoped { CertEnumPhysicalStore(pvSystemStore?.getPointer(this), dwFlags, pvArg?.getPointer(this), pfnEnum?.getPointer(this)) }

fun CertGetEnhancedKeyUsage(pCertContext: CPointer<*>?, dwFlags: UInt, pUsage: CPointer<*>?, pcbUsage: CPointer<*>?): Int = proc(procs, 226, "CRYPT32.dll", "CertGetEnhancedKeyUsage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pCertContext), dwFlags.toInt(), address(pUsage), address(pcbUsage))

fun CertGetEnhancedKeyUsage(pCertContext: CValuesRef<*>?, dwFlags: UInt, pUsage: CValuesRef<*>?, pcbUsage: CValuesRef<*>?): Int = memScoped { CertGetEnhancedKeyUsage(pCertContext?.getPointer(this), dwFlags, pUsage?.getPointer(this), pcbUsage?.getPointer(this)) }

fun CertSetEnhancedKeyUsage(pCertContext: CPointer<*>?, pUsage: CPointer<*>?): Int = proc(procs, 227, "CRYPT32.dll", "CertSetEnhancedKeyUsage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCertContext), address(pUsage))

fun CertSetEnhancedKeyUsage(pCertContext: CValuesRef<*>?, pUsage: CValuesRef<*>?): Int = memScoped { CertSetEnhancedKeyUsage(pCertContext?.getPointer(this), pUsage?.getPointer(this)) }

fun CertAddEnhancedKeyUsageIdentifier(pCertContext: CPointer<*>?, pszUsageIdentifier: CPointer<*>?): Int = proc(procs, 228, "CRYPT32.dll", "CertAddEnhancedKeyUsageIdentifier").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCertContext), address(pszUsageIdentifier))

fun CertAddEnhancedKeyUsageIdentifier(pCertContext: CValuesRef<*>?, pszUsageIdentifier: CValuesRef<*>?): Int = memScoped { CertAddEnhancedKeyUsageIdentifier(pCertContext?.getPointer(this), pszUsageIdentifier?.getPointer(this)) }

fun CertRemoveEnhancedKeyUsageIdentifier(pCertContext: CPointer<*>?, pszUsageIdentifier: CPointer<*>?): Int = proc(procs, 229, "CRYPT32.dll", "CertRemoveEnhancedKeyUsageIdentifier").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCertContext), address(pszUsageIdentifier))

fun CertRemoveEnhancedKeyUsageIdentifier(pCertContext: CValuesRef<*>?, pszUsageIdentifier: CValuesRef<*>?): Int = memScoped { CertRemoveEnhancedKeyUsageIdentifier(pCertContext?.getPointer(this), pszUsageIdentifier?.getPointer(this)) }

fun CertGetValidUsages(cCerts: UInt, rghCerts: CPointer<*>?, cNumOIDs: CPointer<*>?, rghOIDs: CPointer<*>?, pcbOIDs: CPointer<*>?): Int = proc(procs, 230, "CRYPT32.dll", "CertGetValidUsages").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(cCerts.toInt(), address(rghCerts), address(cNumOIDs), address(rghOIDs), address(pcbOIDs))

fun CertGetValidUsages(cCerts: UInt, rghCerts: CValuesRef<*>?, cNumOIDs: CValuesRef<*>?, rghOIDs: CValuesRef<*>?, pcbOIDs: CValuesRef<*>?): Int = memScoped { CertGetValidUsages(cCerts, rghCerts?.getPointer(this), cNumOIDs?.getPointer(this), rghOIDs?.getPointer(this), pcbOIDs?.getPointer(this)) }

fun CryptMsgGetAndVerifySigner(hCryptMsg: CPointer<*>?, cSignerStore: UInt, rghSignerStore: CPointer<*>?, dwFlags: UInt, ppSigner: CPointer<*>?, pdwSignerIndex: CPointer<*>?): Int = proc(procs, 231, "CRYPT32.dll", "CryptMsgGetAndVerifySigner").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hCryptMsg), cSignerStore.toInt(), address(rghSignerStore), dwFlags.toInt(), address(ppSigner), address(pdwSignerIndex))

fun CryptMsgGetAndVerifySigner(hCryptMsg: CValuesRef<*>?, cSignerStore: UInt, rghSignerStore: CValuesRef<*>?, dwFlags: UInt, ppSigner: CValuesRef<*>?, pdwSignerIndex: CValuesRef<*>?): Int = memScoped { CryptMsgGetAndVerifySigner(hCryptMsg?.getPointer(this), cSignerStore, rghSignerStore?.getPointer(this), dwFlags, ppSigner?.getPointer(this), pdwSignerIndex?.getPointer(this)) }

fun CryptMsgSignCTL(dwMsgEncodingType: UInt, pbCtlContent: CPointer<*>?, cbCtlContent: UInt, pSignInfo: CPointer<*>?, dwFlags: UInt, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?): Int = proc(procs, 232, "CRYPT32.dll", "CryptMsgSignCTL").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(dwMsgEncodingType.toInt(), address(pbCtlContent), cbCtlContent.toInt(), address(pSignInfo), dwFlags.toInt(), address(pbEncoded), address(pcbEncoded))

fun CryptMsgSignCTL(dwMsgEncodingType: UInt, pbCtlContent: CValuesRef<*>?, cbCtlContent: UInt, pSignInfo: CValuesRef<*>?, dwFlags: UInt, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?): Int = memScoped { CryptMsgSignCTL(dwMsgEncodingType, pbCtlContent?.getPointer(this), cbCtlContent, pSignInfo?.getPointer(this), dwFlags, pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this)) }

fun CryptMsgEncodeAndSignCTL(dwMsgEncodingType: UInt, pCtlInfo: CPointer<*>?, pSignInfo: CPointer<*>?, dwFlags: UInt, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?): Int = proc(procs, 233, "CRYPT32.dll", "CryptMsgEncodeAndSignCTL").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long) -> Int>>()!!(dwMsgEncodingType.toInt(), address(pCtlInfo), address(pSignInfo), dwFlags.toInt(), address(pbEncoded), address(pcbEncoded))

fun CryptMsgEncodeAndSignCTL(dwMsgEncodingType: UInt, pCtlInfo: CValuesRef<*>?, pSignInfo: CValuesRef<*>?, dwFlags: UInt, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?): Int = memScoped { CryptMsgEncodeAndSignCTL(dwMsgEncodingType, pCtlInfo?.getPointer(this), pSignInfo?.getPointer(this), dwFlags, pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this)) }

fun CertFindSubjectInSortedCTL(pSubjectIdentifier: CPointer<*>?, pCtlContext: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, pEncodedAttributes: CPointer<*>?): Int = proc(procs, 234, "CRYPT32.dll", "CertFindSubjectInSortedCTL").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pSubjectIdentifier), address(pCtlContext), dwFlags.toInt(), address(pvReserved), address(pEncodedAttributes))

fun CertFindSubjectInSortedCTL(pSubjectIdentifier: CValuesRef<*>?, pCtlContext: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, pEncodedAttributes: CValuesRef<*>?): Int = memScoped { CertFindSubjectInSortedCTL(pSubjectIdentifier?.getPointer(this), pCtlContext?.getPointer(this), dwFlags, pvReserved?.getPointer(this), pEncodedAttributes?.getPointer(this)) }

fun CertEnumSubjectInSortedCTL(pCtlContext: CPointer<*>?, ppvNextSubject: CPointer<*>?, pSubjectIdentifier: CPointer<*>?, pEncodedAttributes: CPointer<*>?): Int = proc(procs, 235, "CRYPT32.dll", "CertEnumSubjectInSortedCTL").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pCtlContext), address(ppvNextSubject), address(pSubjectIdentifier), address(pEncodedAttributes))

fun CertEnumSubjectInSortedCTL(pCtlContext: CValuesRef<*>?, ppvNextSubject: CValuesRef<*>?, pSubjectIdentifier: CValuesRef<*>?, pEncodedAttributes: CValuesRef<*>?): Int = memScoped { CertEnumSubjectInSortedCTL(pCtlContext?.getPointer(this), ppvNextSubject?.getPointer(this), pSubjectIdentifier?.getPointer(this), pEncodedAttributes?.getPointer(this)) }

fun CertVerifyCTLUsage(dwEncodingType: UInt, dwSubjectType: UInt, pvSubject: CPointer<*>?, pSubjectUsage: CPointer<*>?, dwFlags: UInt, pVerifyUsagePara: CPointer<*>?, pVerifyUsageStatus: CPointer<*>?): Int = proc(procs, 236, "CRYPT32.dll", "CertVerifyCTLUsage").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), dwSubjectType.toInt(), address(pvSubject), address(pSubjectUsage), dwFlags.toInt(), address(pVerifyUsagePara), address(pVerifyUsageStatus))

fun CertVerifyCTLUsage(dwEncodingType: UInt, dwSubjectType: UInt, pvSubject: CValuesRef<*>?, pSubjectUsage: CValuesRef<*>?, dwFlags: UInt, pVerifyUsagePara: CValuesRef<*>?, pVerifyUsageStatus: CValuesRef<*>?): Int = memScoped { CertVerifyCTLUsage(dwEncodingType, dwSubjectType, pvSubject?.getPointer(this), pSubjectUsage?.getPointer(this), dwFlags, pVerifyUsagePara?.getPointer(this), pVerifyUsageStatus?.getPointer(this)) }

fun CertVerifyRevocation(dwEncodingType: UInt, dwRevType: UInt, cContext: UInt, rgpvContext: CPointer<*>?, dwFlags: UInt, pRevPara: CPointer<*>?, pRevStatus: CPointer<*>?): Int = proc(procs, 237, "CRYPT32.dll", "CertVerifyRevocation").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(dwEncodingType.toInt(), dwRevType.toInt(), cContext.toInt(), address(rgpvContext), dwFlags.toInt(), address(pRevPara), address(pRevStatus))

fun CertVerifyRevocation(dwEncodingType: UInt, dwRevType: UInt, cContext: UInt, rgpvContext: CValuesRef<*>?, dwFlags: UInt, pRevPara: CValuesRef<*>?, pRevStatus: CValuesRef<*>?): Int = memScoped { CertVerifyRevocation(dwEncodingType, dwRevType, cContext, rgpvContext?.getPointer(this), dwFlags, pRevPara?.getPointer(this), pRevStatus?.getPointer(this)) }

fun CertCompareIntegerBlob(pInt1: CPointer<*>?, pInt2: CPointer<*>?): Int = proc(procs, 238, "CRYPT32.dll", "CertCompareIntegerBlob").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pInt1), address(pInt2))

fun CertCompareIntegerBlob(pInt1: CValuesRef<*>?, pInt2: CValuesRef<*>?): Int = memScoped { CertCompareIntegerBlob(pInt1?.getPointer(this), pInt2?.getPointer(this)) }

fun CertCompareCertificate(dwCertEncodingType: UInt, pCertId1: CPointer<*>?, pCertId2: CPointer<*>?): Int = proc(procs, 239, "CRYPT32.dll", "CertCompareCertificate").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pCertId1), address(pCertId2))

fun CertCompareCertificate(dwCertEncodingType: UInt, pCertId1: CValuesRef<*>?, pCertId2: CValuesRef<*>?): Int = memScoped { CertCompareCertificate(dwCertEncodingType, pCertId1?.getPointer(this), pCertId2?.getPointer(this)) }

fun CertCompareCertificateName(dwCertEncodingType: UInt, pCertName1: CPointer<*>?, pCertName2: CPointer<*>?): Int = proc(procs, 240, "CRYPT32.dll", "CertCompareCertificateName").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pCertName1), address(pCertName2))

fun CertCompareCertificateName(dwCertEncodingType: UInt, pCertName1: CValuesRef<*>?, pCertName2: CValuesRef<*>?): Int = memScoped { CertCompareCertificateName(dwCertEncodingType, pCertName1?.getPointer(this), pCertName2?.getPointer(this)) }

fun CertIsRDNAttrsInCertificateName(dwCertEncodingType: UInt, dwFlags: UInt, pCertName: CPointer<*>?, pRDN: CPointer<*>?): Int = proc(procs, 241, "CRYPT32.dll", "CertIsRDNAttrsInCertificateName").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), dwFlags.toInt(), address(pCertName), address(pRDN))

fun CertIsRDNAttrsInCertificateName(dwCertEncodingType: UInt, dwFlags: UInt, pCertName: CValuesRef<*>?, pRDN: CValuesRef<*>?): Int = memScoped { CertIsRDNAttrsInCertificateName(dwCertEncodingType, dwFlags, pCertName?.getPointer(this), pRDN?.getPointer(this)) }

fun CertComparePublicKeyInfo(dwCertEncodingType: UInt, pPublicKey1: CPointer<*>?, pPublicKey2: CPointer<*>?): Int = proc(procs, 242, "CRYPT32.dll", "CertComparePublicKeyInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pPublicKey1), address(pPublicKey2))

fun CertComparePublicKeyInfo(dwCertEncodingType: UInt, pPublicKey1: CValuesRef<*>?, pPublicKey2: CValuesRef<*>?): Int = memScoped { CertComparePublicKeyInfo(dwCertEncodingType, pPublicKey1?.getPointer(this), pPublicKey2?.getPointer(this)) }

fun CertGetPublicKeyLength(dwCertEncodingType: UInt, pPublicKey: CPointer<*>?): UInt = proc(procs, 243, "CRYPT32.dll", "CertGetPublicKeyLength").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pPublicKey)).toUInt()

fun CertGetPublicKeyLength(dwCertEncodingType: UInt, pPublicKey: CValuesRef<*>?): UInt = memScoped { CertGetPublicKeyLength(dwCertEncodingType, pPublicKey?.getPointer(this)) }

fun CryptVerifyCertificateSignature(hCryptProv: ULong, dwCertEncodingType: UInt, pbEncoded: CPointer<*>?, cbEncoded: UInt, pPublicKey: CPointer<*>?): Int = proc(procs, 244, "CRYPT32.dll", "CryptVerifyCertificateSignature").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hCryptProv.toLong(), dwCertEncodingType.toInt(), address(pbEncoded), cbEncoded.toInt(), address(pPublicKey))

fun CryptVerifyCertificateSignature(hCryptProv: ULong, dwCertEncodingType: UInt, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, pPublicKey: CValuesRef<*>?): Int = memScoped { CryptVerifyCertificateSignature(hCryptProv, dwCertEncodingType, pbEncoded?.getPointer(this), cbEncoded, pPublicKey?.getPointer(this)) }

fun CryptVerifyCertificateSignatureEx(hCryptProv: ULong, dwCertEncodingType: UInt, dwSubjectType: UInt, pvSubject: CPointer<*>?, dwIssuerType: UInt, pvIssuer: CPointer<*>?, dwFlags: UInt, pvExtra: CPointer<*>?): Int = proc(procs, 245, "CRYPT32.dll", "CryptVerifyCertificateSignatureEx").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCryptProv.toLong(), dwCertEncodingType.toInt(), dwSubjectType.toInt(), address(pvSubject), dwIssuerType.toInt(), address(pvIssuer), dwFlags.toInt(), address(pvExtra))

fun CryptVerifyCertificateSignatureEx(hCryptProv: ULong, dwCertEncodingType: UInt, dwSubjectType: UInt, pvSubject: CValuesRef<*>?, dwIssuerType: UInt, pvIssuer: CValuesRef<*>?, dwFlags: UInt, pvExtra: CValuesRef<*>?): Int = memScoped { CryptVerifyCertificateSignatureEx(hCryptProv, dwCertEncodingType, dwSubjectType, pvSubject?.getPointer(this), dwIssuerType, pvIssuer?.getPointer(this), dwFlags, pvExtra?.getPointer(this)) }

fun CertIsStrongHashToSign(pStrongSignPara: CPointer<*>?, pwszCNGHashAlgid: CPointer<*>?, pSigningCert: CPointer<*>?): Int = proc(procs, 246, "CRYPT32.dll", "CertIsStrongHashToSign").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStrongSignPara), address(pwszCNGHashAlgid), address(pSigningCert))

fun CertIsStrongHashToSign(pStrongSignPara: CValuesRef<*>?, pwszCNGHashAlgid: CValuesRef<*>?, pSigningCert: CValuesRef<*>?): Int = memScoped { CertIsStrongHashToSign(pStrongSignPara?.getPointer(this), pwszCNGHashAlgid?.getPointer(this), pSigningCert?.getPointer(this)) }

fun CryptHashToBeSigned(hCryptProv: ULong, dwCertEncodingType: UInt, pbEncoded: CPointer<*>?, cbEncoded: UInt, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 247, "CRYPT32.dll", "CryptHashToBeSigned").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(hCryptProv.toLong(), dwCertEncodingType.toInt(), address(pbEncoded), cbEncoded.toInt(), address(pbComputedHash), address(pcbComputedHash))

fun CryptHashToBeSigned(hCryptProv: ULong, dwCertEncodingType: UInt, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptHashToBeSigned(hCryptProv, dwCertEncodingType, pbEncoded?.getPointer(this), cbEncoded, pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptHashCertificate(hCryptProv: ULong, Algid: UInt, dwFlags: UInt, pbEncoded: CPointer<*>?, cbEncoded: UInt, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 248, "CRYPT32.dll", "CryptHashCertificate").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(hCryptProv.toLong(), Algid.toInt(), dwFlags.toInt(), address(pbEncoded), cbEncoded.toInt(), address(pbComputedHash), address(pcbComputedHash))

fun CryptHashCertificate(hCryptProv: ULong, Algid: UInt, dwFlags: UInt, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptHashCertificate(hCryptProv, Algid, dwFlags, pbEncoded?.getPointer(this), cbEncoded, pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptHashCertificate2(pwszCNGHashAlgid: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, pbEncoded: CPointer<*>?, cbEncoded: UInt, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 249, "CRYPT32.dll", "CryptHashCertificate2").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(pwszCNGHashAlgid), dwFlags.toInt(), address(pvReserved), address(pbEncoded), cbEncoded.toInt(), address(pbComputedHash), address(pcbComputedHash))

fun CryptHashCertificate2(pwszCNGHashAlgid: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, cbEncoded: UInt, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptHashCertificate2(pwszCNGHashAlgid?.getPointer(this), dwFlags, pvReserved?.getPointer(this), pbEncoded?.getPointer(this), cbEncoded, pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptSignCertificate(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pbEncodedToBeSigned: CPointer<*>?, cbEncodedToBeSigned: UInt, pSignatureAlgorithm: CPointer<*>?, pvHashAuxInfo: CPointer<*>?, pbSignature: CPointer<*>?, pcbSignature: CPointer<*>?): Int = proc(procs, 250, "CRYPT32.dll", "CryptSignCertificate").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(hCryptProvOrNCryptKey.toLong(), dwKeySpec.toInt(), dwCertEncodingType.toInt(), address(pbEncodedToBeSigned), cbEncodedToBeSigned.toInt(), address(pSignatureAlgorithm), address(pvHashAuxInfo), address(pbSignature), address(pcbSignature))

fun CryptSignCertificate(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pbEncodedToBeSigned: CValuesRef<*>?, cbEncodedToBeSigned: UInt, pSignatureAlgorithm: CValuesRef<*>?, pvHashAuxInfo: CValuesRef<*>?, pbSignature: CValuesRef<*>?, pcbSignature: CValuesRef<*>?): Int = memScoped { CryptSignCertificate(hCryptProvOrNCryptKey, dwKeySpec, dwCertEncodingType, pbEncodedToBeSigned?.getPointer(this), cbEncodedToBeSigned, pSignatureAlgorithm?.getPointer(this), pvHashAuxInfo?.getPointer(this), pbSignature?.getPointer(this), pcbSignature?.getPointer(this)) }

fun CryptSignAndEncodeCertificate(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, lpszStructType: CPointer<*>?, pvStructInfo: CPointer<*>?, pSignatureAlgorithm: CPointer<*>?, pvHashAuxInfo: CPointer<*>?, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?): Int = proc(procs, 251, "CRYPT32.dll", "CryptSignAndEncodeCertificate").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hCryptProvOrNCryptKey.toLong(), dwKeySpec.toInt(), dwCertEncodingType.toInt(), address(lpszStructType), address(pvStructInfo), address(pSignatureAlgorithm), address(pvHashAuxInfo), address(pbEncoded), address(pcbEncoded))

fun CryptSignAndEncodeCertificate(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, lpszStructType: CValuesRef<*>?, pvStructInfo: CValuesRef<*>?, pSignatureAlgorithm: CValuesRef<*>?, pvHashAuxInfo: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?): Int = memScoped { CryptSignAndEncodeCertificate(hCryptProvOrNCryptKey, dwKeySpec, dwCertEncodingType, lpszStructType?.getPointer(this), pvStructInfo?.getPointer(this), pSignatureAlgorithm?.getPointer(this), pvHashAuxInfo?.getPointer(this), pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this)) }

fun CertVerifyTimeValidity(pTimeToVerify: CPointer<*>?, pCertInfo: CPointer<*>?): Int = proc(procs, 252, "CRYPT32.dll", "CertVerifyTimeValidity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pTimeToVerify), address(pCertInfo))

fun CertVerifyTimeValidity(pTimeToVerify: CValuesRef<*>?, pCertInfo: CValuesRef<*>?): Int = memScoped { CertVerifyTimeValidity(pTimeToVerify?.getPointer(this), pCertInfo?.getPointer(this)) }

fun CertVerifyCRLTimeValidity(pTimeToVerify: CPointer<*>?, pCrlInfo: CPointer<*>?): Int = proc(procs, 253, "CRYPT32.dll", "CertVerifyCRLTimeValidity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pTimeToVerify), address(pCrlInfo))

fun CertVerifyCRLTimeValidity(pTimeToVerify: CValuesRef<*>?, pCrlInfo: CValuesRef<*>?): Int = memScoped { CertVerifyCRLTimeValidity(pTimeToVerify?.getPointer(this), pCrlInfo?.getPointer(this)) }

fun CertVerifyValidityNesting(pSubjectInfo: CPointer<*>?, pIssuerInfo: CPointer<*>?): Int = proc(procs, 254, "CRYPT32.dll", "CertVerifyValidityNesting").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pIssuerInfo))

fun CertVerifyValidityNesting(pSubjectInfo: CValuesRef<*>?, pIssuerInfo: CValuesRef<*>?): Int = memScoped { CertVerifyValidityNesting(pSubjectInfo?.getPointer(this), pIssuerInfo?.getPointer(this)) }

fun CertVerifyCRLRevocation(dwCertEncodingType: UInt, pCertId: CPointer<*>?, cCrlInfo: UInt, rgpCrlInfo: CPointer<*>?): Int = proc(procs, 255, "CRYPT32.dll", "CertVerifyCRLRevocation").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pCertId), cCrlInfo.toInt(), address(rgpCrlInfo))

fun CertVerifyCRLRevocation(dwCertEncodingType: UInt, pCertId: CValuesRef<*>?, cCrlInfo: UInt, rgpCrlInfo: CValuesRef<*>?): Int = memScoped { CertVerifyCRLRevocation(dwCertEncodingType, pCertId?.getPointer(this), cCrlInfo, rgpCrlInfo?.getPointer(this)) }

fun CertAlgIdToOID(dwAlgId: UInt): COpaquePointer? = proc(procs, 256, "CRYPT32.dll", "CertAlgIdToOID").toCPointer<CFunction<(Int) -> Long>>()!!(dwAlgId.toInt()).toCPointer<COpaque>()

fun CertOIDToAlgId(pszObjId: CPointer<*>?): UInt = proc(procs, 257, "CRYPT32.dll", "CertOIDToAlgId").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszObjId)).toUInt()

fun CertOIDToAlgId(pszObjId: CValuesRef<*>?): UInt = memScoped { CertOIDToAlgId(pszObjId?.getPointer(this)) }

fun CertFindExtension(pszObjId: CPointer<*>?, cExtensions: UInt, rgExtensions: CPointer<*>?): COpaquePointer? = proc(procs, 258, "CRYPT32.dll", "CertFindExtension").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pszObjId), cExtensions.toInt(), address(rgExtensions)).toCPointer<COpaque>()

fun CertFindExtension(pszObjId: CValuesRef<*>?, cExtensions: UInt, rgExtensions: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindExtension(pszObjId?.getPointer(this), cExtensions, rgExtensions?.getPointer(this)) }

fun CertFindAttribute(pszObjId: CPointer<*>?, cAttr: UInt, rgAttr: CPointer<*>?): COpaquePointer? = proc(procs, 259, "CRYPT32.dll", "CertFindAttribute").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pszObjId), cAttr.toInt(), address(rgAttr)).toCPointer<COpaque>()

fun CertFindAttribute(pszObjId: CValuesRef<*>?, cAttr: UInt, rgAttr: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindAttribute(pszObjId?.getPointer(this), cAttr, rgAttr?.getPointer(this)) }

fun CertFindRDNAttr(pszObjId: CPointer<*>?, pName: CPointer<*>?): COpaquePointer? = proc(procs, 260, "CRYPT32.dll", "CertFindRDNAttr").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pszObjId), address(pName)).toCPointer<COpaque>()

fun CertFindRDNAttr(pszObjId: CValuesRef<*>?, pName: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindRDNAttr(pszObjId?.getPointer(this), pName?.getPointer(this)) }

fun CertGetIntendedKeyUsage(dwCertEncodingType: UInt, pCertInfo: CPointer<*>?, pbKeyUsage: CPointer<*>?, cbKeyUsage: UInt): Int = proc(procs, 261, "CRYPT32.dll", "CertGetIntendedKeyUsage").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(dwCertEncodingType.toInt(), address(pCertInfo), address(pbKeyUsage), cbKeyUsage.toInt())

fun CertGetIntendedKeyUsage(dwCertEncodingType: UInt, pCertInfo: CValuesRef<*>?, pbKeyUsage: CValuesRef<*>?, cbKeyUsage: UInt): Int = memScoped { CertGetIntendedKeyUsage(dwCertEncodingType, pCertInfo?.getPointer(this), pbKeyUsage?.getPointer(this), cbKeyUsage) }

fun CryptInstallDefaultContext(hCryptProv: ULong, dwDefaultType: UInt, pvDefaultPara: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, phDefaultContext: CPointer<*>?): Int = proc(procs, 262, "CRYPT32.dll", "CryptInstallDefaultContext").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(hCryptProv.toLong(), dwDefaultType.toInt(), address(pvDefaultPara), dwFlags.toInt(), address(pvReserved), address(phDefaultContext))

fun CryptInstallDefaultContext(hCryptProv: ULong, dwDefaultType: UInt, pvDefaultPara: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, phDefaultContext: CValuesRef<*>?): Int = memScoped { CryptInstallDefaultContext(hCryptProv, dwDefaultType, pvDefaultPara?.getPointer(this), dwFlags, pvReserved?.getPointer(this), phDefaultContext?.getPointer(this)) }

fun CryptUninstallDefaultContext(hDefaultContext: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 263, "CRYPT32.dll", "CryptUninstallDefaultContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDefaultContext), dwFlags.toInt(), address(pvReserved))

fun CryptUninstallDefaultContext(hDefaultContext: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CryptUninstallDefaultContext(hDefaultContext?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CryptExportPublicKeyInfo(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pInfo: CPointer<*>?, pcbInfo: CPointer<*>?): Int = proc(procs, 264, "CRYPT32.dll", "CryptExportPublicKeyInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(hCryptProvOrNCryptKey.toLong(), dwKeySpec.toInt(), dwCertEncodingType.toInt(), address(pInfo), address(pcbInfo))

fun CryptExportPublicKeyInfo(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pInfo: CValuesRef<*>?, pcbInfo: CValuesRef<*>?): Int = memScoped { CryptExportPublicKeyInfo(hCryptProvOrNCryptKey, dwKeySpec, dwCertEncodingType, pInfo?.getPointer(this), pcbInfo?.getPointer(this)) }

fun CryptExportPublicKeyInfoEx(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pszPublicKeyObjId: CPointer<*>?, dwFlags: UInt, pvAuxInfo: CPointer<*>?, pInfo: CPointer<*>?, pcbInfo: CPointer<*>?): Int = proc(procs, 265, "CRYPT32.dll", "CryptExportPublicKeyInfoEx").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(hCryptProvOrNCryptKey.toLong(), dwKeySpec.toInt(), dwCertEncodingType.toInt(), address(pszPublicKeyObjId), dwFlags.toInt(), address(pvAuxInfo), address(pInfo), address(pcbInfo))

fun CryptExportPublicKeyInfoEx(hCryptProvOrNCryptKey: ULong, dwKeySpec: UInt, dwCertEncodingType: UInt, pszPublicKeyObjId: CValuesRef<*>?, dwFlags: UInt, pvAuxInfo: CValuesRef<*>?, pInfo: CValuesRef<*>?, pcbInfo: CValuesRef<*>?): Int = memScoped { CryptExportPublicKeyInfoEx(hCryptProvOrNCryptKey, dwKeySpec, dwCertEncodingType, pszPublicKeyObjId?.getPointer(this), dwFlags, pvAuxInfo?.getPointer(this), pInfo?.getPointer(this), pcbInfo?.getPointer(this)) }

fun CryptExportPublicKeyInfoFromBCryptKeyHandle(hBCryptKey: CPointer<*>?, dwCertEncodingType: UInt, pszPublicKeyObjId: CPointer<*>?, dwFlags: UInt, pvAuxInfo: CPointer<*>?, pInfo: CPointer<*>?, pcbInfo: CPointer<*>?): Int = proc(procs, 266, "CRYPT32.dll", "CryptExportPublicKeyInfoFromBCryptKeyHandle").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hBCryptKey), dwCertEncodingType.toInt(), address(pszPublicKeyObjId), dwFlags.toInt(), address(pvAuxInfo), address(pInfo), address(pcbInfo))

fun CryptExportPublicKeyInfoFromBCryptKeyHandle(hBCryptKey: CValuesRef<*>?, dwCertEncodingType: UInt, pszPublicKeyObjId: CValuesRef<*>?, dwFlags: UInt, pvAuxInfo: CValuesRef<*>?, pInfo: CValuesRef<*>?, pcbInfo: CValuesRef<*>?): Int = memScoped { CryptExportPublicKeyInfoFromBCryptKeyHandle(hBCryptKey?.getPointer(this), dwCertEncodingType, pszPublicKeyObjId?.getPointer(this), dwFlags, pvAuxInfo?.getPointer(this), pInfo?.getPointer(this), pcbInfo?.getPointer(this)) }

fun CryptImportPublicKeyInfo(hCryptProv: ULong, dwCertEncodingType: UInt, pInfo: CPointer<*>?, phKey: CPointer<*>?): Int = proc(procs, 267, "CRYPT32.dll", "CryptImportPublicKeyInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hCryptProv.toLong(), dwCertEncodingType.toInt(), address(pInfo), address(phKey))

fun CryptImportPublicKeyInfo(hCryptProv: ULong, dwCertEncodingType: UInt, pInfo: CValuesRef<*>?, phKey: CValuesRef<*>?): Int = memScoped { CryptImportPublicKeyInfo(hCryptProv, dwCertEncodingType, pInfo?.getPointer(this), phKey?.getPointer(this)) }

fun CryptImportPublicKeyInfoEx(hCryptProv: ULong, dwCertEncodingType: UInt, pInfo: CPointer<*>?, aiKeyAlg: UInt, dwFlags: UInt, pvAuxInfo: CPointer<*>?, phKey: CPointer<*>?): Int = proc(procs, 268, "CRYPT32.dll", "CryptImportPublicKeyInfoEx").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(hCryptProv.toLong(), dwCertEncodingType.toInt(), address(pInfo), aiKeyAlg.toInt(), dwFlags.toInt(), address(pvAuxInfo), address(phKey))

fun CryptImportPublicKeyInfoEx(hCryptProv: ULong, dwCertEncodingType: UInt, pInfo: CValuesRef<*>?, aiKeyAlg: UInt, dwFlags: UInt, pvAuxInfo: CValuesRef<*>?, phKey: CValuesRef<*>?): Int = memScoped { CryptImportPublicKeyInfoEx(hCryptProv, dwCertEncodingType, pInfo?.getPointer(this), aiKeyAlg, dwFlags, pvAuxInfo?.getPointer(this), phKey?.getPointer(this)) }

fun CryptImportPublicKeyInfoEx2(dwCertEncodingType: UInt, pInfo: CPointer<*>?, dwFlags: UInt, pvAuxInfo: CPointer<*>?, phKey: CPointer<*>?): Int = proc(procs, 269, "CRYPT32.dll", "CryptImportPublicKeyInfoEx2").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pInfo), dwFlags.toInt(), address(pvAuxInfo), address(phKey))

fun CryptImportPublicKeyInfoEx2(dwCertEncodingType: UInt, pInfo: CValuesRef<*>?, dwFlags: UInt, pvAuxInfo: CValuesRef<*>?, phKey: CValuesRef<*>?): Int = memScoped { CryptImportPublicKeyInfoEx2(dwCertEncodingType, pInfo?.getPointer(this), dwFlags, pvAuxInfo?.getPointer(this), phKey?.getPointer(this)) }

fun CryptAcquireCertificatePrivateKey(pCert: CPointer<*>?, dwFlags: UInt, pvParameters: CPointer<*>?, phCryptProvOrNCryptKey: CPointer<*>?, pdwKeySpec: CPointer<*>?, pfCallerFreeProvOrNCryptKey: CPointer<*>?): Int = proc(procs, 270, "CRYPT32.dll", "CryptAcquireCertificatePrivateKey").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pCert), dwFlags.toInt(), address(pvParameters), address(phCryptProvOrNCryptKey), address(pdwKeySpec), address(pfCallerFreeProvOrNCryptKey))

fun CryptAcquireCertificatePrivateKey(pCert: CValuesRef<*>?, dwFlags: UInt, pvParameters: CValuesRef<*>?, phCryptProvOrNCryptKey: CValuesRef<*>?, pdwKeySpec: CValuesRef<*>?, pfCallerFreeProvOrNCryptKey: CValuesRef<*>?): Int = memScoped { CryptAcquireCertificatePrivateKey(pCert?.getPointer(this), dwFlags, pvParameters?.getPointer(this), phCryptProvOrNCryptKey?.getPointer(this), pdwKeySpec?.getPointer(this), pfCallerFreeProvOrNCryptKey?.getPointer(this)) }

fun CryptFindCertificateKeyProvInfo(pCert: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 271, "CRYPT32.dll", "CryptFindCertificateKeyProvInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pCert), dwFlags.toInt(), address(pvReserved))

fun CryptFindCertificateKeyProvInfo(pCert: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CryptFindCertificateKeyProvInfo(pCert?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CryptImportPKCS8(sPrivateKeyAndParams: CValue<CRYPT_PKCS8_IMPORT_PARAMS>, dwFlags: UInt, phCryptProv: CPointer<*>?, pvAuxInfo: CPointer<*>?): Int = memScoped { proc(procs, 272, "CRYPT32.dll", "CryptImportPKCS8").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(sPrivateKeyAndParams.getPointer(this), sizeOf<CRYPT_PKCS8_IMPORT_PARAMS>()), dwFlags.toInt(), address(phCryptProv), address(pvAuxInfo)) }

fun CryptImportPKCS8(sPrivateKeyAndParams: CValue<CRYPT_PKCS8_IMPORT_PARAMS>, dwFlags: UInt, phCryptProv: CValuesRef<*>?, pvAuxInfo: CValuesRef<*>?): Int = memScoped { CryptImportPKCS8(sPrivateKeyAndParams, dwFlags, phCryptProv?.getPointer(this), pvAuxInfo?.getPointer(this)) }

fun CryptExportPKCS8(hCryptProv: ULong, dwKeySpec: UInt, pszPrivateKeyObjId: CPointer<*>?, dwFlags: UInt, pvAuxInfo: CPointer<*>?, pbPrivateKeyBlob: CPointer<*>?, pcbPrivateKeyBlob: CPointer<*>?): Int = proc(procs, 273, "CRYPT32.dll", "CryptExportPKCS8").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(hCryptProv.toLong(), dwKeySpec.toInt(), address(pszPrivateKeyObjId), dwFlags.toInt(), address(pvAuxInfo), address(pbPrivateKeyBlob), address(pcbPrivateKeyBlob))

fun CryptExportPKCS8(hCryptProv: ULong, dwKeySpec: UInt, pszPrivateKeyObjId: CValuesRef<*>?, dwFlags: UInt, pvAuxInfo: CValuesRef<*>?, pbPrivateKeyBlob: CValuesRef<*>?, pcbPrivateKeyBlob: CValuesRef<*>?): Int = memScoped { CryptExportPKCS8(hCryptProv, dwKeySpec, pszPrivateKeyObjId?.getPointer(this), dwFlags, pvAuxInfo?.getPointer(this), pbPrivateKeyBlob?.getPointer(this), pcbPrivateKeyBlob?.getPointer(this)) }

fun CryptHashPublicKeyInfo(hCryptProv: ULong, Algid: UInt, dwFlags: UInt, dwCertEncodingType: UInt, pInfo: CPointer<*>?, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 274, "CRYPT32.dll", "CryptHashPublicKeyInfo").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(hCryptProv.toLong(), Algid.toInt(), dwFlags.toInt(), dwCertEncodingType.toInt(), address(pInfo), address(pbComputedHash), address(pcbComputedHash))

fun CryptHashPublicKeyInfo(hCryptProv: ULong, Algid: UInt, dwFlags: UInt, dwCertEncodingType: UInt, pInfo: CValuesRef<*>?, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptHashPublicKeyInfo(hCryptProv, Algid, dwFlags, dwCertEncodingType, pInfo?.getPointer(this), pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CertRDNValueToStrA(dwValueType: UInt, pValue: CPointer<*>?, psz: CPointer<*>?, csz: UInt): UInt = proc(procs, 275, "CRYPT32.dll", "CertRDNValueToStrA").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(dwValueType.toInt(), address(pValue), address(psz), csz.toInt()).toUInt()

fun CertRDNValueToStrA(dwValueType: UInt, pValue: CValuesRef<*>?, psz: CValuesRef<*>?, csz: UInt): UInt = memScoped { CertRDNValueToStrA(dwValueType, pValue?.getPointer(this), psz?.getPointer(this), csz) }

fun CertRDNValueToStrW(dwValueType: UInt, pValue: CPointer<*>?, psz: CPointer<*>?, csz: UInt): UInt = proc(procs, 276, "CRYPT32.dll", "CertRDNValueToStrW").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(dwValueType.toInt(), address(pValue), address(psz), csz.toInt()).toUInt()

fun CertRDNValueToStrW(dwValueType: UInt, pValue: CValuesRef<*>?, psz: CValuesRef<*>?, csz: UInt): UInt = memScoped { CertRDNValueToStrW(dwValueType, pValue?.getPointer(this), psz?.getPointer(this), csz) }

fun CertNameToStrA(dwCertEncodingType: UInt, pName: CPointer<*>?, dwStrType: UInt, psz: CPointer<*>?, csz: UInt): UInt = proc(procs, 277, "CRYPT32.dll", "CertNameToStrA").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwCertEncodingType.toInt(), address(pName), dwStrType.toInt(), address(psz), csz.toInt()).toUInt()

fun CertNameToStrA(dwCertEncodingType: UInt, pName: CValuesRef<*>?, dwStrType: UInt, psz: CValuesRef<*>?, csz: UInt): UInt = memScoped { CertNameToStrA(dwCertEncodingType, pName?.getPointer(this), dwStrType, psz?.getPointer(this), csz) }

fun CertNameToStrW(dwCertEncodingType: UInt, pName: CPointer<*>?, dwStrType: UInt, psz: CPointer<*>?, csz: UInt): UInt = proc(procs, 278, "CRYPT32.dll", "CertNameToStrW").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwCertEncodingType.toInt(), address(pName), dwStrType.toInt(), address(psz), csz.toInt()).toUInt()

fun CertNameToStrW(dwCertEncodingType: UInt, pName: CValuesRef<*>?, dwStrType: UInt, psz: CValuesRef<*>?, csz: UInt): UInt = memScoped { CertNameToStrW(dwCertEncodingType, pName?.getPointer(this), dwStrType, psz?.getPointer(this), csz) }

fun CertStrToNameA(dwCertEncodingType: UInt, pszX500: CPointer<*>?, dwStrType: UInt, pvReserved: CPointer<*>?, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?, ppszError: CPointer<*>?): Int = proc(procs, 279, "CRYPT32.dll", "CertStrToNameA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pszX500), dwStrType.toInt(), address(pvReserved), address(pbEncoded), address(pcbEncoded), address(ppszError))

fun CertStrToNameA(dwCertEncodingType: UInt, pszX500: CValuesRef<*>?, dwStrType: UInt, pvReserved: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?, ppszError: CValuesRef<*>?): Int = memScoped { CertStrToNameA(dwCertEncodingType, pszX500?.getPointer(this), dwStrType, pvReserved?.getPointer(this), pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this), ppszError?.getPointer(this)) }

fun CertStrToNameW(dwCertEncodingType: UInt, pszX500: CPointer<*>?, dwStrType: UInt, pvReserved: CPointer<*>?, pbEncoded: CPointer<*>?, pcbEncoded: CPointer<*>?, ppszError: CPointer<*>?): Int = proc(procs, 280, "CRYPT32.dll", "CertStrToNameW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pszX500), dwStrType.toInt(), address(pvReserved), address(pbEncoded), address(pcbEncoded), address(ppszError))

fun CertStrToNameW(dwCertEncodingType: UInt, pszX500: CValuesRef<*>?, dwStrType: UInt, pvReserved: CValuesRef<*>?, pbEncoded: CValuesRef<*>?, pcbEncoded: CValuesRef<*>?, ppszError: CValuesRef<*>?): Int = memScoped { CertStrToNameW(dwCertEncodingType, pszX500?.getPointer(this), dwStrType, pvReserved?.getPointer(this), pbEncoded?.getPointer(this), pcbEncoded?.getPointer(this), ppszError?.getPointer(this)) }

fun CertGetNameStringA(pCertContext: CPointer<*>?, dwType: UInt, dwFlags: UInt, pvTypePara: CPointer<*>?, pszNameString: CPointer<*>?, cchNameString: UInt): UInt = proc(procs, 281, "CRYPT32.dll", "CertGetNameStringA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(pCertContext), dwType.toInt(), dwFlags.toInt(), address(pvTypePara), address(pszNameString), cchNameString.toInt()).toUInt()

fun CertGetNameStringA(pCertContext: CValuesRef<*>?, dwType: UInt, dwFlags: UInt, pvTypePara: CValuesRef<*>?, pszNameString: CValuesRef<*>?, cchNameString: UInt): UInt = memScoped { CertGetNameStringA(pCertContext?.getPointer(this), dwType, dwFlags, pvTypePara?.getPointer(this), pszNameString?.getPointer(this), cchNameString) }

fun CertGetNameStringW(pCertContext: CPointer<*>?, dwType: UInt, dwFlags: UInt, pvTypePara: CPointer<*>?, pszNameString: CPointer<*>?, cchNameString: UInt): UInt = proc(procs, 282, "CRYPT32.dll", "CertGetNameStringW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(pCertContext), dwType.toInt(), dwFlags.toInt(), address(pvTypePara), address(pszNameString), cchNameString.toInt()).toUInt()

fun CertGetNameStringW(pCertContext: CValuesRef<*>?, dwType: UInt, dwFlags: UInt, pvTypePara: CValuesRef<*>?, pszNameString: CValuesRef<*>?, cchNameString: UInt): UInt = memScoped { CertGetNameStringW(pCertContext?.getPointer(this), dwType, dwFlags, pvTypePara?.getPointer(this), pszNameString?.getPointer(this), cchNameString) }

fun CryptSignMessage(pSignPara: CPointer<*>?, fDetachedSignature: Int, cToBeSigned: UInt, rgpbToBeSigned: CPointer<*>?, rgcbToBeSigned: CPointer<*>?, pbSignedBlob: CPointer<*>?, pcbSignedBlob: CPointer<*>?): Int = proc(procs, 283, "CRYPT32.dll", "CryptSignMessage").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSignPara), fDetachedSignature, cToBeSigned.toInt(), address(rgpbToBeSigned), address(rgcbToBeSigned), address(pbSignedBlob), address(pcbSignedBlob))

fun CryptSignMessage(pSignPara: CValuesRef<*>?, fDetachedSignature: Int, cToBeSigned: UInt, rgpbToBeSigned: CValuesRef<*>?, rgcbToBeSigned: CValuesRef<*>?, pbSignedBlob: CValuesRef<*>?, pcbSignedBlob: CValuesRef<*>?): Int = memScoped { CryptSignMessage(pSignPara?.getPointer(this), fDetachedSignature, cToBeSigned, rgpbToBeSigned?.getPointer(this), rgcbToBeSigned?.getPointer(this), pbSignedBlob?.getPointer(this), pcbSignedBlob?.getPointer(this)) }

fun CryptVerifyMessageSignature(pVerifyPara: CPointer<*>?, dwSignerIndex: UInt, pbSignedBlob: CPointer<*>?, cbSignedBlob: UInt, pbDecoded: CPointer<*>?, pcbDecoded: CPointer<*>?, ppSignerCert: CPointer<*>?): Int = proc(procs, 284, "CRYPT32.dll", "CryptVerifyMessageSignature").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(pVerifyPara), dwSignerIndex.toInt(), address(pbSignedBlob), cbSignedBlob.toInt(), address(pbDecoded), address(pcbDecoded), address(ppSignerCert))

fun CryptVerifyMessageSignature(pVerifyPara: CValuesRef<*>?, dwSignerIndex: UInt, pbSignedBlob: CValuesRef<*>?, cbSignedBlob: UInt, pbDecoded: CValuesRef<*>?, pcbDecoded: CValuesRef<*>?, ppSignerCert: CValuesRef<*>?): Int = memScoped { CryptVerifyMessageSignature(pVerifyPara?.getPointer(this), dwSignerIndex, pbSignedBlob?.getPointer(this), cbSignedBlob, pbDecoded?.getPointer(this), pcbDecoded?.getPointer(this), ppSignerCert?.getPointer(this)) }

fun CryptGetMessageSignerCount(dwMsgEncodingType: UInt, pbSignedBlob: CPointer<*>?, cbSignedBlob: UInt): Int = proc(procs, 285, "CRYPT32.dll", "CryptGetMessageSignerCount").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwMsgEncodingType.toInt(), address(pbSignedBlob), cbSignedBlob.toInt())

fun CryptGetMessageSignerCount(dwMsgEncodingType: UInt, pbSignedBlob: CValuesRef<*>?, cbSignedBlob: UInt): Int = memScoped { CryptGetMessageSignerCount(dwMsgEncodingType, pbSignedBlob?.getPointer(this), cbSignedBlob) }

fun CryptGetMessageCertificates(dwMsgAndCertEncodingType: UInt, hCryptProv: ULong, dwFlags: UInt, pbSignedBlob: CPointer<*>?, cbSignedBlob: UInt): COpaquePointer? = proc(procs, 286, "CRYPT32.dll", "CryptGetMessageCertificates").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Long>>()!!(dwMsgAndCertEncodingType.toInt(), hCryptProv.toLong(), dwFlags.toInt(), address(pbSignedBlob), cbSignedBlob.toInt()).toCPointer<COpaque>()

fun CryptGetMessageCertificates(dwMsgAndCertEncodingType: UInt, hCryptProv: ULong, dwFlags: UInt, pbSignedBlob: CValuesRef<*>?, cbSignedBlob: UInt): COpaquePointer? = memScoped { CryptGetMessageCertificates(dwMsgAndCertEncodingType, hCryptProv, dwFlags, pbSignedBlob?.getPointer(this), cbSignedBlob) }

fun CryptVerifyDetachedMessageSignature(pVerifyPara: CPointer<*>?, dwSignerIndex: UInt, pbDetachedSignBlob: CPointer<*>?, cbDetachedSignBlob: UInt, cToBeSigned: UInt, rgpbToBeSigned: CPointer<*>?, rgcbToBeSigned: CPointer<*>?, ppSignerCert: CPointer<*>?): Int = proc(procs, 287, "CRYPT32.dll", "CryptVerifyDetachedMessageSignature").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pVerifyPara), dwSignerIndex.toInt(), address(pbDetachedSignBlob), cbDetachedSignBlob.toInt(), cToBeSigned.toInt(), address(rgpbToBeSigned), address(rgcbToBeSigned), address(ppSignerCert))

fun CryptVerifyDetachedMessageSignature(pVerifyPara: CValuesRef<*>?, dwSignerIndex: UInt, pbDetachedSignBlob: CValuesRef<*>?, cbDetachedSignBlob: UInt, cToBeSigned: UInt, rgpbToBeSigned: CValuesRef<*>?, rgcbToBeSigned: CValuesRef<*>?, ppSignerCert: CValuesRef<*>?): Int = memScoped { CryptVerifyDetachedMessageSignature(pVerifyPara?.getPointer(this), dwSignerIndex, pbDetachedSignBlob?.getPointer(this), cbDetachedSignBlob, cToBeSigned, rgpbToBeSigned?.getPointer(this), rgcbToBeSigned?.getPointer(this), ppSignerCert?.getPointer(this)) }

fun CryptEncryptMessage(pEncryptPara: CPointer<*>?, cRecipientCert: UInt, rgpRecipientCert: CPointer<*>?, pbToBeEncrypted: CPointer<*>?, cbToBeEncrypted: UInt, pbEncryptedBlob: CPointer<*>?, pcbEncryptedBlob: CPointer<*>?): Int = proc(procs, 288, "CRYPT32.dll", "CryptEncryptMessage").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(pEncryptPara), cRecipientCert.toInt(), address(rgpRecipientCert), address(pbToBeEncrypted), cbToBeEncrypted.toInt(), address(pbEncryptedBlob), address(pcbEncryptedBlob))

fun CryptEncryptMessage(pEncryptPara: CValuesRef<*>?, cRecipientCert: UInt, rgpRecipientCert: CValuesRef<*>?, pbToBeEncrypted: CValuesRef<*>?, cbToBeEncrypted: UInt, pbEncryptedBlob: CValuesRef<*>?, pcbEncryptedBlob: CValuesRef<*>?): Int = memScoped { CryptEncryptMessage(pEncryptPara?.getPointer(this), cRecipientCert, rgpRecipientCert?.getPointer(this), pbToBeEncrypted?.getPointer(this), cbToBeEncrypted, pbEncryptedBlob?.getPointer(this), pcbEncryptedBlob?.getPointer(this)) }

fun CryptDecryptMessage(pDecryptPara: CPointer<*>?, pbEncryptedBlob: CPointer<*>?, cbEncryptedBlob: UInt, pbDecrypted: CPointer<*>?, pcbDecrypted: CPointer<*>?, ppXchgCert: CPointer<*>?): Int = proc(procs, 289, "CRYPT32.dll", "CryptDecryptMessage").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pDecryptPara), address(pbEncryptedBlob), cbEncryptedBlob.toInt(), address(pbDecrypted), address(pcbDecrypted), address(ppXchgCert))

fun CryptDecryptMessage(pDecryptPara: CValuesRef<*>?, pbEncryptedBlob: CValuesRef<*>?, cbEncryptedBlob: UInt, pbDecrypted: CValuesRef<*>?, pcbDecrypted: CValuesRef<*>?, ppXchgCert: CValuesRef<*>?): Int = memScoped { CryptDecryptMessage(pDecryptPara?.getPointer(this), pbEncryptedBlob?.getPointer(this), cbEncryptedBlob, pbDecrypted?.getPointer(this), pcbDecrypted?.getPointer(this), ppXchgCert?.getPointer(this)) }

fun CryptSignAndEncryptMessage(pSignPara: CPointer<*>?, pEncryptPara: CPointer<*>?, cRecipientCert: UInt, rgpRecipientCert: CPointer<*>?, pbToBeSignedAndEncrypted: CPointer<*>?, cbToBeSignedAndEncrypted: UInt, pbSignedAndEncryptedBlob: CPointer<*>?, pcbSignedAndEncryptedBlob: CPointer<*>?): Int = proc(procs, 290, "CRYPT32.dll", "CryptSignAndEncryptMessage").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(pSignPara), address(pEncryptPara), cRecipientCert.toInt(), address(rgpRecipientCert), address(pbToBeSignedAndEncrypted), cbToBeSignedAndEncrypted.toInt(), address(pbSignedAndEncryptedBlob), address(pcbSignedAndEncryptedBlob))

fun CryptSignAndEncryptMessage(pSignPara: CValuesRef<*>?, pEncryptPara: CValuesRef<*>?, cRecipientCert: UInt, rgpRecipientCert: CValuesRef<*>?, pbToBeSignedAndEncrypted: CValuesRef<*>?, cbToBeSignedAndEncrypted: UInt, pbSignedAndEncryptedBlob: CValuesRef<*>?, pcbSignedAndEncryptedBlob: CValuesRef<*>?): Int = memScoped { CryptSignAndEncryptMessage(pSignPara?.getPointer(this), pEncryptPara?.getPointer(this), cRecipientCert, rgpRecipientCert?.getPointer(this), pbToBeSignedAndEncrypted?.getPointer(this), cbToBeSignedAndEncrypted, pbSignedAndEncryptedBlob?.getPointer(this), pcbSignedAndEncryptedBlob?.getPointer(this)) }

fun CryptDecryptAndVerifyMessageSignature(pDecryptPara: CPointer<*>?, pVerifyPara: CPointer<*>?, dwSignerIndex: UInt, pbEncryptedBlob: CPointer<*>?, cbEncryptedBlob: UInt, pbDecrypted: CPointer<*>?, pcbDecrypted: CPointer<*>?, ppXchgCert: CPointer<*>?, ppSignerCert: CPointer<*>?): Int = proc(procs, 291, "CRYPT32.dll", "CryptDecryptAndVerifyMessageSignature").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pDecryptPara), address(pVerifyPara), dwSignerIndex.toInt(), address(pbEncryptedBlob), cbEncryptedBlob.toInt(), address(pbDecrypted), address(pcbDecrypted), address(ppXchgCert), address(ppSignerCert))

fun CryptDecryptAndVerifyMessageSignature(pDecryptPara: CValuesRef<*>?, pVerifyPara: CValuesRef<*>?, dwSignerIndex: UInt, pbEncryptedBlob: CValuesRef<*>?, cbEncryptedBlob: UInt, pbDecrypted: CValuesRef<*>?, pcbDecrypted: CValuesRef<*>?, ppXchgCert: CValuesRef<*>?, ppSignerCert: CValuesRef<*>?): Int = memScoped { CryptDecryptAndVerifyMessageSignature(pDecryptPara?.getPointer(this), pVerifyPara?.getPointer(this), dwSignerIndex, pbEncryptedBlob?.getPointer(this), cbEncryptedBlob, pbDecrypted?.getPointer(this), pcbDecrypted?.getPointer(this), ppXchgCert?.getPointer(this), ppSignerCert?.getPointer(this)) }

fun CryptDecodeMessage(dwMsgTypeFlags: UInt, pDecryptPara: CPointer<*>?, pVerifyPara: CPointer<*>?, dwSignerIndex: UInt, pbEncodedBlob: CPointer<*>?, cbEncodedBlob: UInt, dwPrevInnerContentType: UInt, pdwMsgType: CPointer<*>?, pdwInnerContentType: CPointer<*>?, pbDecoded: CPointer<*>?, pcbDecoded: CPointer<*>?, ppXchgCert: CPointer<*>?, ppSignerCert: CPointer<*>?): Int = proc(procs, 292, "CRYPT32.dll", "CryptDecodeMessage").toCPointer<CFunction<(Int, Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwMsgTypeFlags.toInt(), address(pDecryptPara), address(pVerifyPara), dwSignerIndex.toInt(), address(pbEncodedBlob), cbEncodedBlob.toInt(), dwPrevInnerContentType.toInt(), address(pdwMsgType), address(pdwInnerContentType), address(pbDecoded), address(pcbDecoded), address(ppXchgCert), address(ppSignerCert))

fun CryptDecodeMessage(dwMsgTypeFlags: UInt, pDecryptPara: CValuesRef<*>?, pVerifyPara: CValuesRef<*>?, dwSignerIndex: UInt, pbEncodedBlob: CValuesRef<*>?, cbEncodedBlob: UInt, dwPrevInnerContentType: UInt, pdwMsgType: CValuesRef<*>?, pdwInnerContentType: CValuesRef<*>?, pbDecoded: CValuesRef<*>?, pcbDecoded: CValuesRef<*>?, ppXchgCert: CValuesRef<*>?, ppSignerCert: CValuesRef<*>?): Int = memScoped { CryptDecodeMessage(dwMsgTypeFlags, pDecryptPara?.getPointer(this), pVerifyPara?.getPointer(this), dwSignerIndex, pbEncodedBlob?.getPointer(this), cbEncodedBlob, dwPrevInnerContentType, pdwMsgType?.getPointer(this), pdwInnerContentType?.getPointer(this), pbDecoded?.getPointer(this), pcbDecoded?.getPointer(this), ppXchgCert?.getPointer(this), ppSignerCert?.getPointer(this)) }

fun CryptHashMessage(pHashPara: CPointer<*>?, fDetachedHash: Int, cToBeHashed: UInt, rgpbToBeHashed: CPointer<*>?, rgcbToBeHashed: CPointer<*>?, pbHashedBlob: CPointer<*>?, pcbHashedBlob: CPointer<*>?, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 293, "CRYPT32.dll", "CryptHashMessage").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pHashPara), fDetachedHash, cToBeHashed.toInt(), address(rgpbToBeHashed), address(rgcbToBeHashed), address(pbHashedBlob), address(pcbHashedBlob), address(pbComputedHash), address(pcbComputedHash))

fun CryptHashMessage(pHashPara: CValuesRef<*>?, fDetachedHash: Int, cToBeHashed: UInt, rgpbToBeHashed: CValuesRef<*>?, rgcbToBeHashed: CValuesRef<*>?, pbHashedBlob: CValuesRef<*>?, pcbHashedBlob: CValuesRef<*>?, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptHashMessage(pHashPara?.getPointer(this), fDetachedHash, cToBeHashed, rgpbToBeHashed?.getPointer(this), rgcbToBeHashed?.getPointer(this), pbHashedBlob?.getPointer(this), pcbHashedBlob?.getPointer(this), pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptVerifyMessageHash(pHashPara: CPointer<*>?, pbHashedBlob: CPointer<*>?, cbHashedBlob: UInt, pbToBeHashed: CPointer<*>?, pcbToBeHashed: CPointer<*>?, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 294, "CRYPT32.dll", "CryptVerifyMessageHash").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pHashPara), address(pbHashedBlob), cbHashedBlob.toInt(), address(pbToBeHashed), address(pcbToBeHashed), address(pbComputedHash), address(pcbComputedHash))

fun CryptVerifyMessageHash(pHashPara: CValuesRef<*>?, pbHashedBlob: CValuesRef<*>?, cbHashedBlob: UInt, pbToBeHashed: CValuesRef<*>?, pcbToBeHashed: CValuesRef<*>?, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptVerifyMessageHash(pHashPara?.getPointer(this), pbHashedBlob?.getPointer(this), cbHashedBlob, pbToBeHashed?.getPointer(this), pcbToBeHashed?.getPointer(this), pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptVerifyDetachedMessageHash(pHashPara: CPointer<*>?, pbDetachedHashBlob: CPointer<*>?, cbDetachedHashBlob: UInt, cToBeHashed: UInt, rgpbToBeHashed: CPointer<*>?, rgcbToBeHashed: CPointer<*>?, pbComputedHash: CPointer<*>?, pcbComputedHash: CPointer<*>?): Int = proc(procs, 295, "CRYPT32.dll", "CryptVerifyDetachedMessageHash").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pHashPara), address(pbDetachedHashBlob), cbDetachedHashBlob.toInt(), cToBeHashed.toInt(), address(rgpbToBeHashed), address(rgcbToBeHashed), address(pbComputedHash), address(pcbComputedHash))

fun CryptVerifyDetachedMessageHash(pHashPara: CValuesRef<*>?, pbDetachedHashBlob: CValuesRef<*>?, cbDetachedHashBlob: UInt, cToBeHashed: UInt, rgpbToBeHashed: CValuesRef<*>?, rgcbToBeHashed: CValuesRef<*>?, pbComputedHash: CValuesRef<*>?, pcbComputedHash: CValuesRef<*>?): Int = memScoped { CryptVerifyDetachedMessageHash(pHashPara?.getPointer(this), pbDetachedHashBlob?.getPointer(this), cbDetachedHashBlob, cToBeHashed, rgpbToBeHashed?.getPointer(this), rgcbToBeHashed?.getPointer(this), pbComputedHash?.getPointer(this), pcbComputedHash?.getPointer(this)) }

fun CryptSignMessageWithKey(pSignPara: CPointer<*>?, pbToBeSigned: CPointer<*>?, cbToBeSigned: UInt, pbSignedBlob: CPointer<*>?, pcbSignedBlob: CPointer<*>?): Int = proc(procs, 296, "CRYPT32.dll", "CryptSignMessageWithKey").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pSignPara), address(pbToBeSigned), cbToBeSigned.toInt(), address(pbSignedBlob), address(pcbSignedBlob))

fun CryptSignMessageWithKey(pSignPara: CValuesRef<*>?, pbToBeSigned: CValuesRef<*>?, cbToBeSigned: UInt, pbSignedBlob: CValuesRef<*>?, pcbSignedBlob: CValuesRef<*>?): Int = memScoped { CryptSignMessageWithKey(pSignPara?.getPointer(this), pbToBeSigned?.getPointer(this), cbToBeSigned, pbSignedBlob?.getPointer(this), pcbSignedBlob?.getPointer(this)) }

fun CryptVerifyMessageSignatureWithKey(pVerifyPara: CPointer<*>?, pPublicKeyInfo: CPointer<*>?, pbSignedBlob: CPointer<*>?, cbSignedBlob: UInt, pbDecoded: CPointer<*>?, pcbDecoded: CPointer<*>?): Int = proc(procs, 297, "CRYPT32.dll", "CryptVerifyMessageSignatureWithKey").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pVerifyPara), address(pPublicKeyInfo), address(pbSignedBlob), cbSignedBlob.toInt(), address(pbDecoded), address(pcbDecoded))

fun CryptVerifyMessageSignatureWithKey(pVerifyPara: CValuesRef<*>?, pPublicKeyInfo: CValuesRef<*>?, pbSignedBlob: CValuesRef<*>?, cbSignedBlob: UInt, pbDecoded: CValuesRef<*>?, pcbDecoded: CValuesRef<*>?): Int = memScoped { CryptVerifyMessageSignatureWithKey(pVerifyPara?.getPointer(this), pPublicKeyInfo?.getPointer(this), pbSignedBlob?.getPointer(this), cbSignedBlob, pbDecoded?.getPointer(this), pcbDecoded?.getPointer(this)) }

fun CertOpenSystemStoreA(hProv: ULong, szSubsystemProtocol: CPointer<*>?): COpaquePointer? = proc(procs, 298, "CRYPT32.dll", "CertOpenSystemStoreA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hProv.toLong(), address(szSubsystemProtocol)).toCPointer<COpaque>()

fun CertOpenSystemStoreA(hProv: ULong, szSubsystemProtocol: CValuesRef<*>?): COpaquePointer? = memScoped { CertOpenSystemStoreA(hProv, szSubsystemProtocol?.getPointer(this)) }

fun CertOpenSystemStoreW(hProv: ULong, szSubsystemProtocol: CPointer<*>?): COpaquePointer? = proc(procs, 299, "CRYPT32.dll", "CertOpenSystemStoreW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hProv.toLong(), address(szSubsystemProtocol)).toCPointer<COpaque>()

fun CertOpenSystemStoreW(hProv: ULong, szSubsystemProtocol: CValuesRef<*>?): COpaquePointer? = memScoped { CertOpenSystemStoreW(hProv, szSubsystemProtocol?.getPointer(this)) }

fun CertAddEncodedCertificateToSystemStoreA(szCertStoreName: CPointer<*>?, pbCertEncoded: CPointer<*>?, cbCertEncoded: UInt): Int = proc(procs, 300, "CRYPT32.dll", "CertAddEncodedCertificateToSystemStoreA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szCertStoreName), address(pbCertEncoded), cbCertEncoded.toInt())

fun CertAddEncodedCertificateToSystemStoreA(szCertStoreName: CValuesRef<*>?, pbCertEncoded: CValuesRef<*>?, cbCertEncoded: UInt): Int = memScoped { CertAddEncodedCertificateToSystemStoreA(szCertStoreName?.getPointer(this), pbCertEncoded?.getPointer(this), cbCertEncoded) }

fun CertAddEncodedCertificateToSystemStoreW(szCertStoreName: CPointer<*>?, pbCertEncoded: CPointer<*>?, cbCertEncoded: UInt): Int = proc(procs, 301, "CRYPT32.dll", "CertAddEncodedCertificateToSystemStoreW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szCertStoreName), address(pbCertEncoded), cbCertEncoded.toInt())

fun CertAddEncodedCertificateToSystemStoreW(szCertStoreName: CValuesRef<*>?, pbCertEncoded: CValuesRef<*>?, cbCertEncoded: UInt): Int = memScoped { CertAddEncodedCertificateToSystemStoreW(szCertStoreName?.getPointer(this), pbCertEncoded?.getPointer(this), cbCertEncoded) }

fun FindCertsByIssuer(pCertChains: CPointer<*>?, pcbCertChains: CPointer<*>?, pcCertChains: CPointer<*>?, pbEncodedIssuerName: CPointer<*>?, cbEncodedIssuerName: UInt, pwszPurpose: CPointer<*>?, dwKeySpec: UInt): Int = proc(procs, 302, "WINTRUST.dll", "FindCertsByIssuer").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(pCertChains), address(pcbCertChains), address(pcCertChains), address(pbEncodedIssuerName), cbEncodedIssuerName.toInt(), address(pwszPurpose), dwKeySpec.toInt())

fun FindCertsByIssuer(pCertChains: CValuesRef<*>?, pcbCertChains: CValuesRef<*>?, pcCertChains: CValuesRef<*>?, pbEncodedIssuerName: CValuesRef<*>?, cbEncodedIssuerName: UInt, pwszPurpose: CValuesRef<*>?, dwKeySpec: UInt): Int = memScoped { FindCertsByIssuer(pCertChains?.getPointer(this), pcbCertChains?.getPointer(this), pcCertChains?.getPointer(this), pbEncodedIssuerName?.getPointer(this), cbEncodedIssuerName, pwszPurpose?.getPointer(this), dwKeySpec) }

fun CryptQueryObject(dwObjectType: UInt, pvObject: CPointer<*>?, dwExpectedContentTypeFlags: UInt, dwExpectedFormatTypeFlags: UInt, dwFlags: UInt, pdwMsgAndCertEncodingType: CPointer<*>?, pdwContentType: CPointer<*>?, pdwFormatType: CPointer<*>?, phCertStore: CPointer<*>?, phMsg: CPointer<*>?, ppvContext: CPointer<*>?): Int = proc(procs, 303, "CRYPT32.dll", "CryptQueryObject").toCPointer<CFunction<(Int, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwObjectType.toInt(), address(pvObject), dwExpectedContentTypeFlags.toInt(), dwExpectedFormatTypeFlags.toInt(), dwFlags.toInt(), address(pdwMsgAndCertEncodingType), address(pdwContentType), address(pdwFormatType), address(phCertStore), address(phMsg), address(ppvContext))

fun CryptQueryObject(dwObjectType: UInt, pvObject: CValuesRef<*>?, dwExpectedContentTypeFlags: UInt, dwExpectedFormatTypeFlags: UInt, dwFlags: UInt, pdwMsgAndCertEncodingType: CValuesRef<*>?, pdwContentType: CValuesRef<*>?, pdwFormatType: CValuesRef<*>?, phCertStore: CValuesRef<*>?, phMsg: CValuesRef<*>?, ppvContext: CValuesRef<*>?): Int = memScoped { CryptQueryObject(dwObjectType, pvObject?.getPointer(this), dwExpectedContentTypeFlags, dwExpectedFormatTypeFlags, dwFlags, pdwMsgAndCertEncodingType?.getPointer(this), pdwContentType?.getPointer(this), pdwFormatType?.getPointer(this), phCertStore?.getPointer(this), phMsg?.getPointer(this), ppvContext?.getPointer(this)) }

fun CryptMemAlloc(cbSize: UInt): COpaquePointer? = proc(procs, 304, "CRYPT32.dll", "CryptMemAlloc").toCPointer<CFunction<(Int) -> Long>>()!!(cbSize.toInt()).toCPointer<COpaque>()

fun CryptMemRealloc(pv: CPointer<*>?, cbSize: UInt): COpaquePointer? = proc(procs, 305, "CRYPT32.dll", "CryptMemRealloc").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pv), cbSize.toInt()).toCPointer<COpaque>()

fun CryptMemRealloc(pv: CValuesRef<*>?, cbSize: UInt): COpaquePointer? = memScoped { CryptMemRealloc(pv?.getPointer(this), cbSize) }

fun CryptMemFree(pv: CPointer<*>?): Unit = proc(procs, 306, "CRYPT32.dll", "CryptMemFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pv))

fun CryptMemFree(pv: CValuesRef<*>?): Unit = memScoped { CryptMemFree(pv?.getPointer(this)) }

fun CryptCreateAsyncHandle(dwFlags: UInt, phAsync: CPointer<*>?): Int = proc(procs, 307, "CRYPT32.dll", "CryptCreateAsyncHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(phAsync))

fun CryptCreateAsyncHandle(dwFlags: UInt, phAsync: CValuesRef<*>?): Int = memScoped { CryptCreateAsyncHandle(dwFlags, phAsync?.getPointer(this)) }

fun CryptSetAsyncParam(hAsync: Long, pszParamOid: CPointer<*>?, pvParam: CPointer<*>?, pfnFree: CPointer<*>?): Int = proc(procs, 308, "CRYPT32.dll", "CryptSetAsyncParam").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hAsync, address(pszParamOid), address(pvParam), address(pfnFree))

fun CryptSetAsyncParam(hAsync: Long, pszParamOid: CValuesRef<*>?, pvParam: CValuesRef<*>?, pfnFree: CValuesRef<*>?): Int = memScoped { CryptSetAsyncParam(hAsync, pszParamOid?.getPointer(this), pvParam?.getPointer(this), pfnFree?.getPointer(this)) }

fun CryptGetAsyncParam(hAsync: Long, pszParamOid: CPointer<*>?, ppvParam: CPointer<*>?, ppfnFree: CPointer<*>?): Int = proc(procs, 309, "CRYPT32.dll", "CryptGetAsyncParam").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hAsync, address(pszParamOid), address(ppvParam), address(ppfnFree))

fun CryptGetAsyncParam(hAsync: Long, pszParamOid: CValuesRef<*>?, ppvParam: CValuesRef<*>?, ppfnFree: CValuesRef<*>?): Int = memScoped { CryptGetAsyncParam(hAsync, pszParamOid?.getPointer(this), ppvParam?.getPointer(this), ppfnFree?.getPointer(this)) }

fun CryptCloseAsyncHandle(hAsync: Long): Int = proc(procs, 310, "CRYPT32.dll", "CryptCloseAsyncHandle").toCPointer<CFunction<(Long) -> Int>>()!!(hAsync)

fun CryptRetrieveObjectByUrlA(pszUrl: CPointer<*>?, pszObjectOid: CPointer<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, ppvObject: CPointer<*>?, hAsyncRetrieve: Long, pCredentials: CPointer<*>?, pvVerify: CPointer<*>?, pAuxInfo: CPointer<*>?): Int = proc(procs, 311, "CRYPTNET.dll", "CryptRetrieveObjectByUrlA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszUrl), address(pszObjectOid), dwRetrievalFlags.toInt(), dwTimeout.toInt(), address(ppvObject), hAsyncRetrieve, address(pCredentials), address(pvVerify), address(pAuxInfo))

fun CryptRetrieveObjectByUrlA(pszUrl: CValuesRef<*>?, pszObjectOid: CValuesRef<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, ppvObject: CValuesRef<*>?, hAsyncRetrieve: Long, pCredentials: CValuesRef<*>?, pvVerify: CValuesRef<*>?, pAuxInfo: CValuesRef<*>?): Int = memScoped { CryptRetrieveObjectByUrlA(pszUrl?.getPointer(this), pszObjectOid?.getPointer(this), dwRetrievalFlags, dwTimeout, ppvObject?.getPointer(this), hAsyncRetrieve, pCredentials?.getPointer(this), pvVerify?.getPointer(this), pAuxInfo?.getPointer(this)) }

fun CryptRetrieveObjectByUrlW(pszUrl: CPointer<*>?, pszObjectOid: CPointer<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, ppvObject: CPointer<*>?, hAsyncRetrieve: Long, pCredentials: CPointer<*>?, pvVerify: CPointer<*>?, pAuxInfo: CPointer<*>?): Int = proc(procs, 312, "CRYPTNET.dll", "CryptRetrieveObjectByUrlW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszUrl), address(pszObjectOid), dwRetrievalFlags.toInt(), dwTimeout.toInt(), address(ppvObject), hAsyncRetrieve, address(pCredentials), address(pvVerify), address(pAuxInfo))

fun CryptRetrieveObjectByUrlW(pszUrl: CValuesRef<*>?, pszObjectOid: CValuesRef<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, ppvObject: CValuesRef<*>?, hAsyncRetrieve: Long, pCredentials: CValuesRef<*>?, pvVerify: CValuesRef<*>?, pAuxInfo: CValuesRef<*>?): Int = memScoped { CryptRetrieveObjectByUrlW(pszUrl?.getPointer(this), pszObjectOid?.getPointer(this), dwRetrievalFlags, dwTimeout, ppvObject?.getPointer(this), hAsyncRetrieve, pCredentials?.getPointer(this), pvVerify?.getPointer(this), pAuxInfo?.getPointer(this)) }

fun CryptInstallCancelRetrieval(pfnCancel: CPointer<*>?, pvArg: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 313, "CRYPTNET.dll", "CryptInstallCancelRetrieval").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pfnCancel), address(pvArg), dwFlags.toInt(), address(pvReserved))

fun CryptInstallCancelRetrieval(pfnCancel: CValuesRef<*>?, pvArg: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CryptInstallCancelRetrieval(pfnCancel?.getPointer(this), pvArg?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CryptUninstallCancelRetrieval(dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 314, "CRYPTNET.dll", "CryptUninstallCancelRetrieval").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(pvReserved))

fun CryptUninstallCancelRetrieval(dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { CryptUninstallCancelRetrieval(dwFlags, pvReserved?.getPointer(this)) }

fun CryptGetObjectUrl(pszUrlOid: CPointer<*>?, pvPara: CPointer<*>?, dwFlags: UInt, pUrlArray: CPointer<*>?, pcbUrlArray: CPointer<*>?, pUrlInfo: CPointer<*>?, pcbUrlInfo: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 315, "CRYPTNET.dll", "CryptGetObjectUrl").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszUrlOid), address(pvPara), dwFlags.toInt(), address(pUrlArray), address(pcbUrlArray), address(pUrlInfo), address(pcbUrlInfo), address(pvReserved))

fun CryptGetObjectUrl(pszUrlOid: CValuesRef<*>?, pvPara: CValuesRef<*>?, dwFlags: UInt, pUrlArray: CValuesRef<*>?, pcbUrlArray: CValuesRef<*>?, pUrlInfo: CValuesRef<*>?, pcbUrlInfo: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { CryptGetObjectUrl(pszUrlOid?.getPointer(this), pvPara?.getPointer(this), dwFlags, pUrlArray?.getPointer(this), pcbUrlArray?.getPointer(this), pUrlInfo?.getPointer(this), pcbUrlInfo?.getPointer(this), pvReserved?.getPointer(this)) }

fun CertCreateSelfSignCertificate(hCryptProvOrNCryptKey: ULong, pSubjectIssuerBlob: CPointer<*>?, dwFlags: UInt, pKeyProvInfo: CPointer<*>?, pSignatureAlgorithm: CPointer<*>?, pStartTime: CPointer<*>?, pEndTime: CPointer<*>?, pExtensions: CPointer<*>?): COpaquePointer? = proc(procs, 316, "CRYPT32.dll", "CertCreateSelfSignCertificate").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Long>>()!!(hCryptProvOrNCryptKey.toLong(), address(pSubjectIssuerBlob), dwFlags.toInt(), address(pKeyProvInfo), address(pSignatureAlgorithm), address(pStartTime), address(pEndTime), address(pExtensions)).toCPointer<COpaque>()

fun CertCreateSelfSignCertificate(hCryptProvOrNCryptKey: ULong, pSubjectIssuerBlob: CValuesRef<*>?, dwFlags: UInt, pKeyProvInfo: CValuesRef<*>?, pSignatureAlgorithm: CValuesRef<*>?, pStartTime: CValuesRef<*>?, pEndTime: CValuesRef<*>?, pExtensions: CValuesRef<*>?): COpaquePointer? = memScoped { CertCreateSelfSignCertificate(hCryptProvOrNCryptKey, pSubjectIssuerBlob?.getPointer(this), dwFlags, pKeyProvInfo?.getPointer(this), pSignatureAlgorithm?.getPointer(this), pStartTime?.getPointer(this), pEndTime?.getPointer(this), pExtensions?.getPointer(this)) }

fun CryptGetKeyIdentifierProperty(pKeyIdentifier: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CPointer<*>?, pvReserved: CPointer<*>?, pvData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 317, "CRYPT32.dll", "CryptGetKeyIdentifierProperty").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pKeyIdentifier), dwPropId.toInt(), dwFlags.toInt(), address(pwszComputerName), address(pvReserved), address(pvData), address(pcbData))

fun CryptGetKeyIdentifierProperty(pKeyIdentifier: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { CryptGetKeyIdentifierProperty(pKeyIdentifier?.getPointer(this), dwPropId, dwFlags, pwszComputerName?.getPointer(this), pvReserved?.getPointer(this), pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun CryptSetKeyIdentifierProperty(pKeyIdentifier: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CPointer<*>?, pvReserved: CPointer<*>?, pvData: CPointer<*>?): Int = proc(procs, 318, "CRYPT32.dll", "CryptSetKeyIdentifierProperty").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pKeyIdentifier), dwPropId.toInt(), dwFlags.toInt(), address(pwszComputerName), address(pvReserved), address(pvData))

fun CryptSetKeyIdentifierProperty(pKeyIdentifier: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pvData: CValuesRef<*>?): Int = memScoped { CryptSetKeyIdentifierProperty(pKeyIdentifier?.getPointer(this), dwPropId, dwFlags, pwszComputerName?.getPointer(this), pvReserved?.getPointer(this), pvData?.getPointer(this)) }

fun CryptEnumKeyIdentifierProperties(pKeyIdentifier: CPointer<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CPointer<*>?, pvReserved: CPointer<*>?, pvArg: CPointer<*>?, pfnEnum: CPointer<*>?): Int = proc(procs, 319, "CRYPT32.dll", "CryptEnumKeyIdentifierProperties").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pKeyIdentifier), dwPropId.toInt(), dwFlags.toInt(), address(pwszComputerName), address(pvReserved), address(pvArg), address(pfnEnum))

fun CryptEnumKeyIdentifierProperties(pKeyIdentifier: CValuesRef<*>?, dwPropId: UInt, dwFlags: UInt, pwszComputerName: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pvArg: CValuesRef<*>?, pfnEnum: CValuesRef<*>?): Int = memScoped { CryptEnumKeyIdentifierProperties(pKeyIdentifier?.getPointer(this), dwPropId, dwFlags, pwszComputerName?.getPointer(this), pvReserved?.getPointer(this), pvArg?.getPointer(this), pfnEnum?.getPointer(this)) }

fun CryptCreateKeyIdentifierFromCSP(dwCertEncodingType: UInt, pszPubKeyOID: CPointer<*>?, pPubKeyStruc: CPointer<*>?, cbPubKeyStruc: UInt, dwFlags: UInt, pvReserved: CPointer<*>?, pbHash: CPointer<*>?, pcbHash: CPointer<*>?): Int = proc(procs, 320, "CRYPT32.dll", "CryptCreateKeyIdentifierFromCSP").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(dwCertEncodingType.toInt(), address(pszPubKeyOID), address(pPubKeyStruc), cbPubKeyStruc.toInt(), dwFlags.toInt(), address(pvReserved), address(pbHash), address(pcbHash))

fun CryptCreateKeyIdentifierFromCSP(dwCertEncodingType: UInt, pszPubKeyOID: CValuesRef<*>?, pPubKeyStruc: CValuesRef<*>?, cbPubKeyStruc: UInt, dwFlags: UInt, pvReserved: CValuesRef<*>?, pbHash: CValuesRef<*>?, pcbHash: CValuesRef<*>?): Int = memScoped { CryptCreateKeyIdentifierFromCSP(dwCertEncodingType, pszPubKeyOID?.getPointer(this), pPubKeyStruc?.getPointer(this), cbPubKeyStruc, dwFlags, pvReserved?.getPointer(this), pbHash?.getPointer(this), pcbHash?.getPointer(this)) }

fun CertCreateCertificateChainEngine(pConfig: CPointer<*>?, phChainEngine: CPointer<*>?): Int = proc(procs, 321, "CRYPT32.dll", "CertCreateCertificateChainEngine").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pConfig), address(phChainEngine))

fun CertCreateCertificateChainEngine(pConfig: CValuesRef<*>?, phChainEngine: CValuesRef<*>?): Int = memScoped { CertCreateCertificateChainEngine(pConfig?.getPointer(this), phChainEngine?.getPointer(this)) }

fun CertFreeCertificateChainEngine(hChainEngine: CPointer<*>?): Unit = proc(procs, 322, "CRYPT32.dll", "CertFreeCertificateChainEngine").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hChainEngine))

fun CertFreeCertificateChainEngine(hChainEngine: CValuesRef<*>?): Unit = memScoped { CertFreeCertificateChainEngine(hChainEngine?.getPointer(this)) }

fun CertResyncCertificateChainEngine(hChainEngine: CPointer<*>?): Int = proc(procs, 323, "CRYPT32.dll", "CertResyncCertificateChainEngine").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChainEngine))

fun CertResyncCertificateChainEngine(hChainEngine: CValuesRef<*>?): Int = memScoped { CertResyncCertificateChainEngine(hChainEngine?.getPointer(this)) }

fun CertGetCertificateChain(hChainEngine: CPointer<*>?, pCertContext: CPointer<*>?, pTime: CPointer<*>?, hAdditionalStore: CPointer<*>?, pChainPara: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?, ppChainContext: CPointer<*>?): Int = proc(procs, 324, "CRYPT32.dll", "CertGetCertificateChain").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hChainEngine), address(pCertContext), address(pTime), address(hAdditionalStore), address(pChainPara), dwFlags.toInt(), address(pvReserved), address(ppChainContext))

fun CertGetCertificateChain(hChainEngine: CValuesRef<*>?, pCertContext: CValuesRef<*>?, pTime: CValuesRef<*>?, hAdditionalStore: CValuesRef<*>?, pChainPara: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?, ppChainContext: CValuesRef<*>?): Int = memScoped { CertGetCertificateChain(hChainEngine?.getPointer(this), pCertContext?.getPointer(this), pTime?.getPointer(this), hAdditionalStore?.getPointer(this), pChainPara?.getPointer(this), dwFlags, pvReserved?.getPointer(this), ppChainContext?.getPointer(this)) }

fun CertFreeCertificateChain(pChainContext: CPointer<*>?): Unit = proc(procs, 325, "CRYPT32.dll", "CertFreeCertificateChain").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pChainContext))

fun CertFreeCertificateChain(pChainContext: CValuesRef<*>?): Unit = memScoped { CertFreeCertificateChain(pChainContext?.getPointer(this)) }

fun CertDuplicateCertificateChain(pChainContext: CPointer<*>?): COpaquePointer? = proc(procs, 326, "CRYPT32.dll", "CertDuplicateCertificateChain").toCPointer<CFunction<(Long) -> Long>>()!!(address(pChainContext)).toCPointer<COpaque>()

fun CertDuplicateCertificateChain(pChainContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertDuplicateCertificateChain(pChainContext?.getPointer(this)) }

fun CertFindChainInStore(hCertStore: CPointer<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CPointer<*>?, pPrevChainContext: CPointer<*>?): COpaquePointer? = proc(procs, 327, "CRYPT32.dll", "CertFindChainInStore").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Long>>()!!(address(hCertStore), dwCertEncodingType.toInt(), dwFindFlags.toInt(), dwFindType.toInt(), address(pvFindPara), address(pPrevChainContext)).toCPointer<COpaque>()

fun CertFindChainInStore(hCertStore: CValuesRef<*>?, dwCertEncodingType: UInt, dwFindFlags: UInt, dwFindType: UInt, pvFindPara: CValuesRef<*>?, pPrevChainContext: CValuesRef<*>?): COpaquePointer? = memScoped { CertFindChainInStore(hCertStore?.getPointer(this), dwCertEncodingType, dwFindFlags, dwFindType, pvFindPara?.getPointer(this), pPrevChainContext?.getPointer(this)) }

fun CertVerifyCertificateChainPolicy(pszPolicyOID: CPointer<*>?, pChainContext: CPointer<*>?, pPolicyPara: CPointer<*>?, pPolicyStatus: CPointer<*>?): Int = proc(procs, 328, "CRYPT32.dll", "CertVerifyCertificateChainPolicy").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszPolicyOID), address(pChainContext), address(pPolicyPara), address(pPolicyStatus))

fun CertVerifyCertificateChainPolicy(pszPolicyOID: CValuesRef<*>?, pChainContext: CValuesRef<*>?, pPolicyPara: CValuesRef<*>?, pPolicyStatus: CValuesRef<*>?): Int = memScoped { CertVerifyCertificateChainPolicy(pszPolicyOID?.getPointer(this), pChainContext?.getPointer(this), pPolicyPara?.getPointer(this), pPolicyStatus?.getPointer(this)) }

fun CryptStringToBinaryA(pszString: CPointer<*>?, cchString: UInt, dwFlags: UInt, pbBinary: CPointer<*>?, pcbBinary: CPointer<*>?, pdwSkip: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 329, "CRYPT32.dll", "CryptStringToBinaryA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pszString), cchString.toInt(), dwFlags.toInt(), address(pbBinary), address(pcbBinary), address(pdwSkip), address(pdwFlags))

fun CryptStringToBinaryA(pszString: CValuesRef<*>?, cchString: UInt, dwFlags: UInt, pbBinary: CValuesRef<*>?, pcbBinary: CValuesRef<*>?, pdwSkip: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { CryptStringToBinaryA(pszString?.getPointer(this), cchString, dwFlags, pbBinary?.getPointer(this), pcbBinary?.getPointer(this), pdwSkip?.getPointer(this), pdwFlags?.getPointer(this)) }

fun CryptStringToBinaryW(pszString: CPointer<*>?, cchString: UInt, dwFlags: UInt, pbBinary: CPointer<*>?, pcbBinary: CPointer<*>?, pdwSkip: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 330, "CRYPT32.dll", "CryptStringToBinaryW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pszString), cchString.toInt(), dwFlags.toInt(), address(pbBinary), address(pcbBinary), address(pdwSkip), address(pdwFlags))

fun CryptStringToBinaryW(pszString: CValuesRef<*>?, cchString: UInt, dwFlags: UInt, pbBinary: CValuesRef<*>?, pcbBinary: CValuesRef<*>?, pdwSkip: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { CryptStringToBinaryW(pszString?.getPointer(this), cchString, dwFlags, pbBinary?.getPointer(this), pcbBinary?.getPointer(this), pdwSkip?.getPointer(this), pdwFlags?.getPointer(this)) }

fun CryptBinaryToStringA(pbBinary: CPointer<*>?, cbBinary: UInt, dwFlags: UInt, pszString: CPointer<*>?, pcchString: CPointer<*>?): Int = proc(procs, 331, "CRYPT32.dll", "CryptBinaryToStringA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pbBinary), cbBinary.toInt(), dwFlags.toInt(), address(pszString), address(pcchString))

fun CryptBinaryToStringA(pbBinary: CValuesRef<*>?, cbBinary: UInt, dwFlags: UInt, pszString: CValuesRef<*>?, pcchString: CValuesRef<*>?): Int = memScoped { CryptBinaryToStringA(pbBinary?.getPointer(this), cbBinary, dwFlags, pszString?.getPointer(this), pcchString?.getPointer(this)) }

fun CryptBinaryToStringW(pbBinary: CPointer<*>?, cbBinary: UInt, dwFlags: UInt, pszString: CPointer<*>?, pcchString: CPointer<*>?): Int = proc(procs, 332, "CRYPT32.dll", "CryptBinaryToStringW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pbBinary), cbBinary.toInt(), dwFlags.toInt(), address(pszString), address(pcchString))

fun CryptBinaryToStringW(pbBinary: CValuesRef<*>?, cbBinary: UInt, dwFlags: UInt, pszString: CValuesRef<*>?, pcchString: CValuesRef<*>?): Int = memScoped { CryptBinaryToStringW(pbBinary?.getPointer(this), cbBinary, dwFlags, pszString?.getPointer(this), pcchString?.getPointer(this)) }

fun PFXImportCertStore(pPFX: CPointer<*>?, szPassword: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 333, "CRYPT32.dll", "PFXImportCertStore").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(pPFX), address(szPassword), dwFlags.toInt()).toCPointer<COpaque>()

fun PFXImportCertStore(pPFX: CValuesRef<*>?, szPassword: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { PFXImportCertStore(pPFX?.getPointer(this), szPassword?.getPointer(this), dwFlags) }

fun PFXIsPFXBlob(pPFX: CPointer<*>?): Int = proc(procs, 334, "CRYPT32.dll", "PFXIsPFXBlob").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPFX))

fun PFXIsPFXBlob(pPFX: CValuesRef<*>?): Int = memScoped { PFXIsPFXBlob(pPFX?.getPointer(this)) }

fun PFXVerifyPassword(pPFX: CPointer<*>?, szPassword: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 335, "CRYPT32.dll", "PFXVerifyPassword").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pPFX), address(szPassword), dwFlags.toInt())

fun PFXVerifyPassword(pPFX: CValuesRef<*>?, szPassword: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { PFXVerifyPassword(pPFX?.getPointer(this), szPassword?.getPointer(this), dwFlags) }

fun PFXExportCertStoreEx(hStore: CPointer<*>?, pPFX: CPointer<*>?, szPassword: CPointer<*>?, pvPara: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 336, "CRYPT32.dll", "PFXExportCertStoreEx").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hStore), address(pPFX), address(szPassword), address(pvPara), dwFlags.toInt())

fun PFXExportCertStoreEx(hStore: CValuesRef<*>?, pPFX: CValuesRef<*>?, szPassword: CValuesRef<*>?, pvPara: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { PFXExportCertStoreEx(hStore?.getPointer(this), pPFX?.getPointer(this), szPassword?.getPointer(this), pvPara?.getPointer(this), dwFlags) }

fun PFXExportCertStore(hStore: CPointer<*>?, pPFX: CPointer<*>?, szPassword: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 337, "CRYPT32.dll", "PFXExportCertStore").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hStore), address(pPFX), address(szPassword), dwFlags.toInt())

fun PFXExportCertStore(hStore: CValuesRef<*>?, pPFX: CValuesRef<*>?, szPassword: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { PFXExportCertStore(hStore?.getPointer(this), pPFX?.getPointer(this), szPassword?.getPointer(this), dwFlags) }

fun CertOpenServerOcspResponse(pChainContext: CPointer<*>?, dwFlags: UInt, pOpenPara: CPointer<*>?): COpaquePointer? = proc(procs, 338, "CRYPT32.dll", "CertOpenServerOcspResponse").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pChainContext), dwFlags.toInt(), address(pOpenPara)).toCPointer<COpaque>()

fun CertOpenServerOcspResponse(pChainContext: CValuesRef<*>?, dwFlags: UInt, pOpenPara: CValuesRef<*>?): COpaquePointer? = memScoped { CertOpenServerOcspResponse(pChainContext?.getPointer(this), dwFlags, pOpenPara?.getPointer(this)) }

fun CertAddRefServerOcspResponse(hServerOcspResponse: CPointer<*>?): Unit = proc(procs, 339, "CRYPT32.dll", "CertAddRefServerOcspResponse").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hServerOcspResponse))

fun CertAddRefServerOcspResponse(hServerOcspResponse: CValuesRef<*>?): Unit = memScoped { CertAddRefServerOcspResponse(hServerOcspResponse?.getPointer(this)) }

fun CertCloseServerOcspResponse(hServerOcspResponse: CPointer<*>?, dwFlags: UInt): Unit = proc(procs, 340, "CRYPT32.dll", "CertCloseServerOcspResponse").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(hServerOcspResponse), dwFlags.toInt())

fun CertCloseServerOcspResponse(hServerOcspResponse: CValuesRef<*>?, dwFlags: UInt): Unit = memScoped { CertCloseServerOcspResponse(hServerOcspResponse?.getPointer(this), dwFlags) }

fun CertGetServerOcspResponseContext(hServerOcspResponse: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): COpaquePointer? = proc(procs, 341, "CRYPT32.dll", "CertGetServerOcspResponseContext").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hServerOcspResponse), dwFlags.toInt(), address(pvReserved)).toCPointer<COpaque>()

fun CertGetServerOcspResponseContext(hServerOcspResponse: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): COpaquePointer? = memScoped { CertGetServerOcspResponseContext(hServerOcspResponse?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun CertAddRefServerOcspResponseContext(pServerOcspResponseContext: CPointer<*>?): Unit = proc(procs, 342, "CRYPT32.dll", "CertAddRefServerOcspResponseContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pServerOcspResponseContext))

fun CertAddRefServerOcspResponseContext(pServerOcspResponseContext: CValuesRef<*>?): Unit = memScoped { CertAddRefServerOcspResponseContext(pServerOcspResponseContext?.getPointer(this)) }

fun CertFreeServerOcspResponseContext(pServerOcspResponseContext: CPointer<*>?): Unit = proc(procs, 343, "CRYPT32.dll", "CertFreeServerOcspResponseContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pServerOcspResponseContext))

fun CertFreeServerOcspResponseContext(pServerOcspResponseContext: CValuesRef<*>?): Unit = memScoped { CertFreeServerOcspResponseContext(pServerOcspResponseContext?.getPointer(this)) }

fun CertRetrieveLogoOrBiometricInfo(pCertContext: CPointer<*>?, lpszLogoOrBiometricType: CPointer<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, dwFlags: UInt, pvReserved: CPointer<*>?, ppbData: CPointer<*>?, pcbData: CPointer<*>?, ppwszMimeType: CPointer<*>?): Int = proc(procs, 344, "CRYPT32.dll", "CertRetrieveLogoOrBiometricInfo").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pCertContext), address(lpszLogoOrBiometricType), dwRetrievalFlags.toInt(), dwTimeout.toInt(), dwFlags.toInt(), address(pvReserved), address(ppbData), address(pcbData), address(ppwszMimeType))

fun CertRetrieveLogoOrBiometricInfo(pCertContext: CValuesRef<*>?, lpszLogoOrBiometricType: CValuesRef<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, dwFlags: UInt, pvReserved: CValuesRef<*>?, ppbData: CValuesRef<*>?, pcbData: CValuesRef<*>?, ppwszMimeType: CValuesRef<*>?): Int = memScoped { CertRetrieveLogoOrBiometricInfo(pCertContext?.getPointer(this), lpszLogoOrBiometricType?.getPointer(this), dwRetrievalFlags, dwTimeout, dwFlags, pvReserved?.getPointer(this), ppbData?.getPointer(this), pcbData?.getPointer(this), ppwszMimeType?.getPointer(this)) }

fun CertSelectCertificateChains(pSelectionContext: CPointer<*>?, dwFlags: UInt, pChainParameters: CPointer<*>?, cCriteria: UInt, rgpCriteria: CPointer<*>?, hStore: CPointer<*>?, pcSelection: CPointer<*>?, pprgpSelection: CPointer<*>?): Int = proc(procs, 345, "CRYPT32.dll", "CertSelectCertificateChains").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSelectionContext), dwFlags.toInt(), address(pChainParameters), cCriteria.toInt(), address(rgpCriteria), address(hStore), address(pcSelection), address(pprgpSelection))

fun CertSelectCertificateChains(pSelectionContext: CValuesRef<*>?, dwFlags: UInt, pChainParameters: CValuesRef<*>?, cCriteria: UInt, rgpCriteria: CValuesRef<*>?, hStore: CValuesRef<*>?, pcSelection: CValuesRef<*>?, pprgpSelection: CValuesRef<*>?): Int = memScoped { CertSelectCertificateChains(pSelectionContext?.getPointer(this), dwFlags, pChainParameters?.getPointer(this), cCriteria, rgpCriteria?.getPointer(this), hStore?.getPointer(this), pcSelection?.getPointer(this), pprgpSelection?.getPointer(this)) }

fun CertFreeCertificateChainList(prgpSelection: CPointer<*>?): Unit = proc(procs, 346, "CRYPT32.dll", "CertFreeCertificateChainList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(prgpSelection))

fun CertFreeCertificateChainList(prgpSelection: CValuesRef<*>?): Unit = memScoped { CertFreeCertificateChainList(prgpSelection?.getPointer(this)) }

fun CryptRetrieveTimeStamp(wszUrl: CPointer<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, pszHashId: CPointer<*>?, pPara: CPointer<*>?, pbData: CPointer<*>?, cbData: UInt, ppTsContext: CPointer<*>?, ppTsSigner: CPointer<*>?, phStore: CPointer<*>?): Int = proc(procs, 347, "CRYPT32.dll", "CryptRetrieveTimeStamp").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(wszUrl), dwRetrievalFlags.toInt(), dwTimeout.toInt(), address(pszHashId), address(pPara), address(pbData), cbData.toInt(), address(ppTsContext), address(ppTsSigner), address(phStore))

fun CryptRetrieveTimeStamp(wszUrl: CValuesRef<*>?, dwRetrievalFlags: UInt, dwTimeout: UInt, pszHashId: CValuesRef<*>?, pPara: CValuesRef<*>?, pbData: CValuesRef<*>?, cbData: UInt, ppTsContext: CValuesRef<*>?, ppTsSigner: CValuesRef<*>?, phStore: CValuesRef<*>?): Int = memScoped { CryptRetrieveTimeStamp(wszUrl?.getPointer(this), dwRetrievalFlags, dwTimeout, pszHashId?.getPointer(this), pPara?.getPointer(this), pbData?.getPointer(this), cbData, ppTsContext?.getPointer(this), ppTsSigner?.getPointer(this), phStore?.getPointer(this)) }

fun CryptVerifyTimeStampSignature(pbTSContentInfo: CPointer<*>?, cbTSContentInfo: UInt, pbData: CPointer<*>?, cbData: UInt, hAdditionalStore: CPointer<*>?, ppTsContext: CPointer<*>?, ppTsSigner: CPointer<*>?, phStore: CPointer<*>?): Int = proc(procs, 348, "CRYPT32.dll", "CryptVerifyTimeStampSignature").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pbTSContentInfo), cbTSContentInfo.toInt(), address(pbData), cbData.toInt(), address(hAdditionalStore), address(ppTsContext), address(ppTsSigner), address(phStore))

fun CryptVerifyTimeStampSignature(pbTSContentInfo: CValuesRef<*>?, cbTSContentInfo: UInt, pbData: CValuesRef<*>?, cbData: UInt, hAdditionalStore: CValuesRef<*>?, ppTsContext: CValuesRef<*>?, ppTsSigner: CValuesRef<*>?, phStore: CValuesRef<*>?): Int = memScoped { CryptVerifyTimeStampSignature(pbTSContentInfo?.getPointer(this), cbTSContentInfo, pbData?.getPointer(this), cbData, hAdditionalStore?.getPointer(this), ppTsContext?.getPointer(this), ppTsSigner?.getPointer(this), phStore?.getPointer(this)) }

fun CertIsWeakHash(dwHashUseType: UInt, pwszCNGHashAlgid: CPointer<*>?, dwChainFlags: UInt, pSignerChainContext: CPointer<*>?, pTimeStamp: CPointer<*>?, pwszFileName: CPointer<*>?): Int = proc(procs, 349, "CRYPT32.dll", "CertIsWeakHash").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwHashUseType.toInt(), address(pwszCNGHashAlgid), dwChainFlags.toInt(), address(pSignerChainContext), address(pTimeStamp), address(pwszFileName))

fun CertIsWeakHash(dwHashUseType: UInt, pwszCNGHashAlgid: CValuesRef<*>?, dwChainFlags: UInt, pSignerChainContext: CValuesRef<*>?, pTimeStamp: CValuesRef<*>?, pwszFileName: CValuesRef<*>?): Int = memScoped { CertIsWeakHash(dwHashUseType, pwszCNGHashAlgid?.getPointer(this), dwChainFlags, pSignerChainContext?.getPointer(this), pTimeStamp?.getPointer(this), pwszFileName?.getPointer(this)) }

fun CryptProtectData(pDataIn: CPointer<*>?, szDataDescr: CPointer<*>?, pOptionalEntropy: CPointer<*>?, pvReserved: CPointer<*>?, pPromptStruct: CPointer<*>?, dwFlags: UInt, pDataOut: CPointer<*>?): Int = proc(procs, 350, "CRYPT32.dll", "CryptProtectData").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pDataIn), address(szDataDescr), address(pOptionalEntropy), address(pvReserved), address(pPromptStruct), dwFlags.toInt(), address(pDataOut))

fun CryptProtectData(pDataIn: CValuesRef<*>?, szDataDescr: CValuesRef<*>?, pOptionalEntropy: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pPromptStruct: CValuesRef<*>?, dwFlags: UInt, pDataOut: CValuesRef<*>?): Int = memScoped { CryptProtectData(pDataIn?.getPointer(this), szDataDescr?.getPointer(this), pOptionalEntropy?.getPointer(this), pvReserved?.getPointer(this), pPromptStruct?.getPointer(this), dwFlags, pDataOut?.getPointer(this)) }

fun CryptUnprotectData(pDataIn: CPointer<*>?, ppszDataDescr: CPointer<*>?, pOptionalEntropy: CPointer<*>?, pvReserved: CPointer<*>?, pPromptStruct: CPointer<*>?, dwFlags: UInt, pDataOut: CPointer<*>?): Int = proc(procs, 351, "CRYPT32.dll", "CryptUnprotectData").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pDataIn), address(ppszDataDescr), address(pOptionalEntropy), address(pvReserved), address(pPromptStruct), dwFlags.toInt(), address(pDataOut))

fun CryptUnprotectData(pDataIn: CValuesRef<*>?, ppszDataDescr: CValuesRef<*>?, pOptionalEntropy: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pPromptStruct: CValuesRef<*>?, dwFlags: UInt, pDataOut: CValuesRef<*>?): Int = memScoped { CryptUnprotectData(pDataIn?.getPointer(this), ppszDataDescr?.getPointer(this), pOptionalEntropy?.getPointer(this), pvReserved?.getPointer(this), pPromptStruct?.getPointer(this), dwFlags, pDataOut?.getPointer(this)) }

fun CryptUpdateProtectedState(pOldSid: CPointer<*>?, pwszOldPassword: CPointer<*>?, dwFlags: UInt, pdwSuccessCount: CPointer<*>?, pdwFailureCount: CPointer<*>?): Int = proc(procs, 352, "CRYPT32.dll", "CryptUpdateProtectedState").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pOldSid), address(pwszOldPassword), dwFlags.toInt(), address(pdwSuccessCount), address(pdwFailureCount))

fun CryptUpdateProtectedState(pOldSid: CValuesRef<*>?, pwszOldPassword: CValuesRef<*>?, dwFlags: UInt, pdwSuccessCount: CValuesRef<*>?, pdwFailureCount: CValuesRef<*>?): Int = memScoped { CryptUpdateProtectedState(pOldSid?.getPointer(this), pwszOldPassword?.getPointer(this), dwFlags, pdwSuccessCount?.getPointer(this), pdwFailureCount?.getPointer(this)) }

fun CryptProtectMemory(pDataIn: CPointer<*>?, cbDataIn: UInt, dwFlags: UInt): Int = proc(procs, 353, "CRYPT32.dll", "CryptProtectMemory").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pDataIn), cbDataIn.toInt(), dwFlags.toInt())

fun CryptProtectMemory(pDataIn: CValuesRef<*>?, cbDataIn: UInt, dwFlags: UInt): Int = memScoped { CryptProtectMemory(pDataIn?.getPointer(this), cbDataIn, dwFlags) }

fun CryptUnprotectMemory(pDataIn: CPointer<*>?, cbDataIn: UInt, dwFlags: UInt): Int = proc(procs, 354, "CRYPT32.dll", "CryptUnprotectMemory").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pDataIn), cbDataIn.toInt(), dwFlags.toInt())

fun CryptUnprotectMemory(pDataIn: CValuesRef<*>?, cbDataIn: UInt, dwFlags: UInt): Int = memScoped { CryptUnprotectMemory(pDataIn?.getPointer(this), cbDataIn, dwFlags) }

fun NCryptRegisterProtectionDescriptorName(pwszName: CPointer<*>?, pwszDescriptorString: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 355, "ncrypt.dll", "NCryptRegisterProtectionDescriptorName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pwszName), address(pwszDescriptorString), dwFlags.toInt())

fun NCryptRegisterProtectionDescriptorName(pwszName: CValuesRef<*>?, pwszDescriptorString: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptRegisterProtectionDescriptorName(pwszName?.getPointer(this), pwszDescriptorString?.getPointer(this), dwFlags) }

fun NCryptQueryProtectionDescriptorName(pwszName: CPointer<*>?, pwszDescriptorString: CPointer<*>?, pcDescriptorString: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 356, "ncrypt.dll", "NCryptQueryProtectionDescriptorName").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pwszName), address(pwszDescriptorString), address(pcDescriptorString), dwFlags.toInt())

fun NCryptQueryProtectionDescriptorName(pwszName: CValuesRef<*>?, pwszDescriptorString: CValuesRef<*>?, pcDescriptorString: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { NCryptQueryProtectionDescriptorName(pwszName?.getPointer(this), pwszDescriptorString?.getPointer(this), pcDescriptorString?.getPointer(this), dwFlags) }

fun NCryptCreateProtectionDescriptor(pwszDescriptorString: CPointer<*>?, dwFlags: UInt, phDescriptor: CPointer<*>?): Int = proc(procs, 357, "ncrypt.dll", "NCryptCreateProtectionDescriptor").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pwszDescriptorString), dwFlags.toInt(), address(phDescriptor))

fun NCryptCreateProtectionDescriptor(pwszDescriptorString: CValuesRef<*>?, dwFlags: UInt, phDescriptor: CValuesRef<*>?): Int = memScoped { NCryptCreateProtectionDescriptor(pwszDescriptorString?.getPointer(this), dwFlags, phDescriptor?.getPointer(this)) }

fun NCryptCloseProtectionDescriptor(hDescriptor: CPointer<*>?): Int = proc(procs, 358, "ncrypt.dll", "NCryptCloseProtectionDescriptor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDescriptor))

fun NCryptCloseProtectionDescriptor(hDescriptor: CValuesRef<*>?): Int = memScoped { NCryptCloseProtectionDescriptor(hDescriptor?.getPointer(this)) }

fun NCryptGetProtectionDescriptorInfo(hDescriptor: CPointer<*>?, pMemPara: CPointer<*>?, dwInfoType: UInt, ppvInfo: CPointer<*>?): Int = proc(procs, 359, "ncrypt.dll", "NCryptGetProtectionDescriptorInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hDescriptor), address(pMemPara), dwInfoType.toInt(), address(ppvInfo))

fun NCryptGetProtectionDescriptorInfo(hDescriptor: CValuesRef<*>?, pMemPara: CValuesRef<*>?, dwInfoType: UInt, ppvInfo: CValuesRef<*>?): Int = memScoped { NCryptGetProtectionDescriptorInfo(hDescriptor?.getPointer(this), pMemPara?.getPointer(this), dwInfoType, ppvInfo?.getPointer(this)) }

fun NCryptProtectSecret(hDescriptor: CPointer<*>?, dwFlags: UInt, pbData: CPointer<*>?, cbData: UInt, pMemPara: CPointer<*>?, hWnd: CPointer<*>?, ppbProtectedBlob: CPointer<*>?, pcbProtectedBlob: CPointer<*>?): Int = proc(procs, 360, "ncrypt.dll", "NCryptProtectSecret").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hDescriptor), dwFlags.toInt(), address(pbData), cbData.toInt(), address(pMemPara), address(hWnd), address(ppbProtectedBlob), address(pcbProtectedBlob))

fun NCryptProtectSecret(hDescriptor: CValuesRef<*>?, dwFlags: UInt, pbData: CValuesRef<*>?, cbData: UInt, pMemPara: CValuesRef<*>?, hWnd: CValuesRef<*>?, ppbProtectedBlob: CValuesRef<*>?, pcbProtectedBlob: CValuesRef<*>?): Int = memScoped { NCryptProtectSecret(hDescriptor?.getPointer(this), dwFlags, pbData?.getPointer(this), cbData, pMemPara?.getPointer(this), hWnd?.getPointer(this), ppbProtectedBlob?.getPointer(this), pcbProtectedBlob?.getPointer(this)) }

fun NCryptUnprotectSecret(phDescriptor: CPointer<*>?, dwFlags: UInt, pbProtectedBlob: CPointer<*>?, cbProtectedBlob: UInt, pMemPara: CPointer<*>?, hWnd: CPointer<*>?, ppbData: CPointer<*>?, pcbData: CPointer<*>?): Int = proc(procs, 361, "ncrypt.dll", "NCryptUnprotectSecret").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(phDescriptor), dwFlags.toInt(), address(pbProtectedBlob), cbProtectedBlob.toInt(), address(pMemPara), address(hWnd), address(ppbData), address(pcbData))

fun NCryptUnprotectSecret(phDescriptor: CValuesRef<*>?, dwFlags: UInt, pbProtectedBlob: CValuesRef<*>?, cbProtectedBlob: UInt, pMemPara: CValuesRef<*>?, hWnd: CValuesRef<*>?, ppbData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { NCryptUnprotectSecret(phDescriptor?.getPointer(this), dwFlags, pbProtectedBlob?.getPointer(this), cbProtectedBlob, pMemPara?.getPointer(this), hWnd?.getPointer(this), ppbData?.getPointer(this), pcbData?.getPointer(this)) }

fun NCryptStreamOpenToProtect(hDescriptor: CPointer<*>?, dwFlags: UInt, hWnd: CPointer<*>?, pStreamInfo: CPointer<*>?, phStream: CPointer<*>?): Int = proc(procs, 362, "ncrypt.dll", "NCryptStreamOpenToProtect").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hDescriptor), dwFlags.toInt(), address(hWnd), address(pStreamInfo), address(phStream))

fun NCryptStreamOpenToProtect(hDescriptor: CValuesRef<*>?, dwFlags: UInt, hWnd: CValuesRef<*>?, pStreamInfo: CValuesRef<*>?, phStream: CValuesRef<*>?): Int = memScoped { NCryptStreamOpenToProtect(hDescriptor?.getPointer(this), dwFlags, hWnd?.getPointer(this), pStreamInfo?.getPointer(this), phStream?.getPointer(this)) }

fun NCryptStreamOpenToUnprotect(pStreamInfo: CPointer<*>?, dwFlags: UInt, hWnd: CPointer<*>?, phStream: CPointer<*>?): Int = proc(procs, 363, "ncrypt.dll", "NCryptStreamOpenToUnprotect").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pStreamInfo), dwFlags.toInt(), address(hWnd), address(phStream))

fun NCryptStreamOpenToUnprotect(pStreamInfo: CValuesRef<*>?, dwFlags: UInt, hWnd: CValuesRef<*>?, phStream: CValuesRef<*>?): Int = memScoped { NCryptStreamOpenToUnprotect(pStreamInfo?.getPointer(this), dwFlags, hWnd?.getPointer(this), phStream?.getPointer(this)) }

fun NCryptStreamOpenToUnprotectEx(pStreamInfo: CPointer<*>?, dwFlags: UInt, hWnd: CPointer<*>?, phStream: CPointer<*>?): Int = proc(procs, 364, "ncrypt.dll", "NCryptStreamOpenToUnprotectEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pStreamInfo), dwFlags.toInt(), address(hWnd), address(phStream))

fun NCryptStreamOpenToUnprotectEx(pStreamInfo: CValuesRef<*>?, dwFlags: UInt, hWnd: CValuesRef<*>?, phStream: CValuesRef<*>?): Int = memScoped { NCryptStreamOpenToUnprotectEx(pStreamInfo?.getPointer(this), dwFlags, hWnd?.getPointer(this), phStream?.getPointer(this)) }

fun NCryptStreamUpdate(hStream: CPointer<*>?, pbData: CPointer<*>?, cbData: ULong, fFinal: Int): Int = proc(procs, 365, "ncrypt.dll", "NCryptStreamUpdate").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hStream), address(pbData), cbData.toLong(), fFinal)

fun NCryptStreamUpdate(hStream: CValuesRef<*>?, pbData: CValuesRef<*>?, cbData: ULong, fFinal: Int): Int = memScoped { NCryptStreamUpdate(hStream?.getPointer(this), pbData?.getPointer(this), cbData, fFinal) }

fun NCryptStreamClose(hStream: CPointer<*>?): Int = proc(procs, 366, "ncrypt.dll", "NCryptStreamClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hStream))

fun NCryptStreamClose(hStream: CValuesRef<*>?): Int = memScoped { NCryptStreamClose(hStream?.getPointer(this)) }

fun SignError(): Int = proc(procs, 367, "Mssign32.dll", "SignError").toCPointer<CFunction<() -> Int>>()!!()

fun SignerFreeSignerContext(pSignerContext: CPointer<*>?): Int = proc(procs, 368, "Mssign32.dll", "SignerFreeSignerContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSignerContext))

fun SignerFreeSignerContext(pSignerContext: CValuesRef<*>?): Int = memScoped { SignerFreeSignerContext(pSignerContext?.getPointer(this)) }

fun SignerSign(pSubjectInfo: CPointer<*>?, pSignerCert: CPointer<*>?, pSignatureInfo: CPointer<*>?, pProviderInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?): Int = proc(procs, 369, "Mssign32.dll", "SignerSign").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pSignerCert), address(pSignatureInfo), address(pProviderInfo), address(pwszHttpTimeStamp), address(psRequest), address(pSipData))

fun SignerSign(pSubjectInfo: CValuesRef<*>?, pSignerCert: CValuesRef<*>?, pSignatureInfo: CValuesRef<*>?, pProviderInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?): Int = memScoped { SignerSign(pSubjectInfo?.getPointer(this), pSignerCert?.getPointer(this), pSignatureInfo?.getPointer(this), pProviderInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this)) }

fun SignerSignEx(dwFlags: UInt, pSubjectInfo: CPointer<*>?, pSignerCert: CPointer<*>?, pSignatureInfo: CPointer<*>?, pProviderInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?): Int = proc(procs, 370, "Mssign32.dll", "SignerSignEx").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pSubjectInfo), address(pSignerCert), address(pSignatureInfo), address(pProviderInfo), address(pwszHttpTimeStamp), address(psRequest), address(pSipData), address(ppSignerContext))

fun SignerSignEx(dwFlags: UInt, pSubjectInfo: CValuesRef<*>?, pSignerCert: CValuesRef<*>?, pSignatureInfo: CValuesRef<*>?, pProviderInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?): Int = memScoped { SignerSignEx(dwFlags, pSubjectInfo?.getPointer(this), pSignerCert?.getPointer(this), pSignatureInfo?.getPointer(this), pProviderInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this)) }

fun SignerSignEx2(dwFlags: UInt, pSubjectInfo: CPointer<*>?, pSignerCert: CPointer<*>?, pSignatureInfo: CPointer<*>?, pProviderInfo: CPointer<*>?, dwTimestampFlags: UInt, pszTimestampAlgorithmOid: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?, pCryptoPolicy: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 371, "Mssign32.dll", "SignerSignEx2").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pSubjectInfo), address(pSignerCert), address(pSignatureInfo), address(pProviderInfo), dwTimestampFlags.toInt(), address(pszTimestampAlgorithmOid), address(pwszHttpTimeStamp), address(psRequest), address(pSipData), address(ppSignerContext), address(pCryptoPolicy), address(pReserved))

fun SignerSignEx2(dwFlags: UInt, pSubjectInfo: CValuesRef<*>?, pSignerCert: CValuesRef<*>?, pSignatureInfo: CValuesRef<*>?, pProviderInfo: CValuesRef<*>?, dwTimestampFlags: UInt, pszTimestampAlgorithmOid: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?, pCryptoPolicy: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { SignerSignEx2(dwFlags, pSubjectInfo?.getPointer(this), pSignerCert?.getPointer(this), pSignatureInfo?.getPointer(this), pProviderInfo?.getPointer(this), dwTimestampFlags, pszTimestampAlgorithmOid?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this), pCryptoPolicy?.getPointer(this), pReserved?.getPointer(this)) }

fun SignerSignEx3(dwFlags: UInt, pSubjectInfo: CPointer<*>?, pSignerCert: CPointer<*>?, pSignatureInfo: CPointer<*>?, pProviderInfo: CPointer<*>?, dwTimestampFlags: UInt, pszTimestampAlgorithmOid: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?, pCryptoPolicy: CPointer<*>?, pDigestSignInfo: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 372, "Mssign32.dll", "SignerSignEx3").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pSubjectInfo), address(pSignerCert), address(pSignatureInfo), address(pProviderInfo), dwTimestampFlags.toInt(), address(pszTimestampAlgorithmOid), address(pwszHttpTimeStamp), address(psRequest), address(pSipData), address(ppSignerContext), address(pCryptoPolicy), address(pDigestSignInfo), address(pReserved))

fun SignerSignEx3(dwFlags: UInt, pSubjectInfo: CValuesRef<*>?, pSignerCert: CValuesRef<*>?, pSignatureInfo: CValuesRef<*>?, pProviderInfo: CValuesRef<*>?, dwTimestampFlags: UInt, pszTimestampAlgorithmOid: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?, pCryptoPolicy: CValuesRef<*>?, pDigestSignInfo: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { SignerSignEx3(dwFlags, pSubjectInfo?.getPointer(this), pSignerCert?.getPointer(this), pSignatureInfo?.getPointer(this), pProviderInfo?.getPointer(this), dwTimestampFlags, pszTimestampAlgorithmOid?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this), pCryptoPolicy?.getPointer(this), pDigestSignInfo?.getPointer(this), pReserved?.getPointer(this)) }

fun SignerTimeStamp(pSubjectInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?): Int = proc(procs, 373, "Mssign32.dll", "SignerTimeStamp").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSubjectInfo), address(pwszHttpTimeStamp), address(psRequest), address(pSipData))

fun SignerTimeStamp(pSubjectInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?): Int = memScoped { SignerTimeStamp(pSubjectInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this)) }

fun SignerTimeStampEx(dwFlags: UInt, pSubjectInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?): Int = proc(procs, 374, "Mssign32.dll", "SignerTimeStampEx").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pSubjectInfo), address(pwszHttpTimeStamp), address(psRequest), address(pSipData), address(ppSignerContext))

fun SignerTimeStampEx(dwFlags: UInt, pSubjectInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?): Int = memScoped { SignerTimeStampEx(dwFlags, pSubjectInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this)) }

fun SignerTimeStampEx2(dwFlags: UInt, pSubjectInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, dwAlgId: UInt, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?): Int = proc(procs, 375, "Mssign32.dll", "SignerTimeStampEx2").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pSubjectInfo), address(pwszHttpTimeStamp), dwAlgId.toInt(), address(psRequest), address(pSipData), address(ppSignerContext))

fun SignerTimeStampEx2(dwFlags: UInt, pSubjectInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, dwAlgId: UInt, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?): Int = memScoped { SignerTimeStampEx2(dwFlags, pSubjectInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), dwAlgId, psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this)) }

fun SignerTimeStampEx3(dwFlags: UInt, dwIndex: UInt, pSubjectInfo: CPointer<*>?, pwszHttpTimeStamp: CPointer<*>?, pszAlgorithmOid: CPointer<*>?, psRequest: CPointer<*>?, pSipData: CPointer<*>?, ppSignerContext: CPointer<*>?, pCryptoPolicy: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 376, "Mssign32.dll", "SignerTimeStampEx3").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), dwIndex.toInt(), address(pSubjectInfo), address(pwszHttpTimeStamp), address(pszAlgorithmOid), address(psRequest), address(pSipData), address(ppSignerContext), address(pCryptoPolicy), address(pReserved))

fun SignerTimeStampEx3(dwFlags: UInt, dwIndex: UInt, pSubjectInfo: CValuesRef<*>?, pwszHttpTimeStamp: CValuesRef<*>?, pszAlgorithmOid: CValuesRef<*>?, psRequest: CValuesRef<*>?, pSipData: CValuesRef<*>?, ppSignerContext: CValuesRef<*>?, pCryptoPolicy: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { SignerTimeStampEx3(dwFlags, dwIndex, pSubjectInfo?.getPointer(this), pwszHttpTimeStamp?.getPointer(this), pszAlgorithmOid?.getPointer(this), psRequest?.getPointer(this), pSipData?.getPointer(this), ppSignerContext?.getPointer(this), pCryptoPolicy?.getPointer(this), pReserved?.getPointer(this)) }

fun CryptXmlClose(hCryptXml: CPointer<*>?): Int = proc(procs, 377, "CRYPTXML.dll", "CryptXmlClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCryptXml))

fun CryptXmlClose(hCryptXml: CValuesRef<*>?): Int = memScoped { CryptXmlClose(hCryptXml?.getPointer(this)) }

fun CryptXmlGetTransforms(ppConfig: CPointer<*>?): Int = proc(procs, 378, "CRYPTXML.dll", "CryptXmlGetTransforms").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppConfig))

fun CryptXmlGetTransforms(ppConfig: CValuesRef<*>?): Int = memScoped { CryptXmlGetTransforms(ppConfig?.getPointer(this)) }

fun CryptXmlOpenToEncode(pConfig: CPointer<*>?, dwFlags: UInt, wszId: CPointer<*>?, rgProperty: CPointer<*>?, cProperty: UInt, pEncoded: CPointer<*>?, phSignature: CPointer<*>?): Int = proc(procs, 379, "CRYPTXML.dll", "CryptXmlOpenToEncode").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(pConfig), dwFlags.toInt(), address(wszId), address(rgProperty), cProperty.toInt(), address(pEncoded), address(phSignature))

fun CryptXmlOpenToEncode(pConfig: CValuesRef<*>?, dwFlags: UInt, wszId: CValuesRef<*>?, rgProperty: CValuesRef<*>?, cProperty: UInt, pEncoded: CValuesRef<*>?, phSignature: CValuesRef<*>?): Int = memScoped { CryptXmlOpenToEncode(pConfig?.getPointer(this), dwFlags, wszId?.getPointer(this), rgProperty?.getPointer(this), cProperty, pEncoded?.getPointer(this), phSignature?.getPointer(this)) }

fun CryptXmlOpenToDecode(pConfig: CPointer<*>?, dwFlags: UInt, rgProperty: CPointer<*>?, cProperty: UInt, pEncoded: CPointer<*>?, phCryptXml: CPointer<*>?): Int = proc(procs, 380, "CRYPTXML.dll", "CryptXmlOpenToDecode").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pConfig), dwFlags.toInt(), address(rgProperty), cProperty.toInt(), address(pEncoded), address(phCryptXml))

fun CryptXmlOpenToDecode(pConfig: CValuesRef<*>?, dwFlags: UInt, rgProperty: CValuesRef<*>?, cProperty: UInt, pEncoded: CValuesRef<*>?, phCryptXml: CValuesRef<*>?): Int = memScoped { CryptXmlOpenToDecode(pConfig?.getPointer(this), dwFlags, rgProperty?.getPointer(this), cProperty, pEncoded?.getPointer(this), phCryptXml?.getPointer(this)) }

fun CryptXmlAddObject(hSignatureOrObject: CPointer<*>?, dwFlags: UInt, rgProperty: CPointer<*>?, cProperty: UInt, pEncoded: CPointer<*>?, ppObject: CPointer<*>?): Int = proc(procs, 381, "CRYPTXML.dll", "CryptXmlAddObject").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hSignatureOrObject), dwFlags.toInt(), address(rgProperty), cProperty.toInt(), address(pEncoded), address(ppObject))

fun CryptXmlAddObject(hSignatureOrObject: CValuesRef<*>?, dwFlags: UInt, rgProperty: CValuesRef<*>?, cProperty: UInt, pEncoded: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { CryptXmlAddObject(hSignatureOrObject?.getPointer(this), dwFlags, rgProperty?.getPointer(this), cProperty, pEncoded?.getPointer(this), ppObject?.getPointer(this)) }

fun CryptXmlCreateReference(hCryptXml: CPointer<*>?, dwFlags: UInt, wszId: CPointer<*>?, wszURI: CPointer<*>?, wszType: CPointer<*>?, pDigestMethod: CPointer<*>?, cTransform: UInt, rgTransform: CPointer<*>?, phReference: CPointer<*>?): Int = proc(procs, 382, "CRYPTXML.dll", "CryptXmlCreateReference").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hCryptXml), dwFlags.toInt(), address(wszId), address(wszURI), address(wszType), address(pDigestMethod), cTransform.toInt(), address(rgTransform), address(phReference))

fun CryptXmlCreateReference(hCryptXml: CValuesRef<*>?, dwFlags: UInt, wszId: CValuesRef<*>?, wszURI: CValuesRef<*>?, wszType: CValuesRef<*>?, pDigestMethod: CValuesRef<*>?, cTransform: UInt, rgTransform: CValuesRef<*>?, phReference: CValuesRef<*>?): Int = memScoped { CryptXmlCreateReference(hCryptXml?.getPointer(this), dwFlags, wszId?.getPointer(this), wszURI?.getPointer(this), wszType?.getPointer(this), pDigestMethod?.getPointer(this), cTransform, rgTransform?.getPointer(this), phReference?.getPointer(this)) }

fun CryptXmlDigestReference(hReference: CPointer<*>?, dwFlags: UInt, pDataProviderIn: CPointer<*>?): Int = proc(procs, 383, "CRYPTXML.dll", "CryptXmlDigestReference").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hReference), dwFlags.toInt(), address(pDataProviderIn))

fun CryptXmlDigestReference(hReference: CValuesRef<*>?, dwFlags: UInt, pDataProviderIn: CValuesRef<*>?): Int = memScoped { CryptXmlDigestReference(hReference?.getPointer(this), dwFlags, pDataProviderIn?.getPointer(this)) }

fun CryptXmlSetHMACSecret(hSignature: CPointer<*>?, pbSecret: CPointer<*>?, cbSecret: UInt): Int = proc(procs, 384, "CRYPTXML.dll", "CryptXmlSetHMACSecret").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hSignature), address(pbSecret), cbSecret.toInt())

fun CryptXmlSetHMACSecret(hSignature: CValuesRef<*>?, pbSecret: CValuesRef<*>?, cbSecret: UInt): Int = memScoped { CryptXmlSetHMACSecret(hSignature?.getPointer(this), pbSecret?.getPointer(this), cbSecret) }

fun CryptXmlSign(hSignature: CPointer<*>?, hKey: ULong, dwKeySpec: UInt, dwFlags: UInt, dwKeyInfoSpec: Int, pvKeyInfoSpec: CPointer<*>?, pSignatureMethod: CPointer<*>?, pCanonicalization: CPointer<*>?): Int = proc(procs, 385, "CRYPTXML.dll", "CryptXmlSign").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(hSignature), hKey.toLong(), dwKeySpec.toInt(), dwFlags.toInt(), dwKeyInfoSpec, address(pvKeyInfoSpec), address(pSignatureMethod), address(pCanonicalization))

fun CryptXmlSign(hSignature: CValuesRef<*>?, hKey: ULong, dwKeySpec: UInt, dwFlags: UInt, dwKeyInfoSpec: Int, pvKeyInfoSpec: CValuesRef<*>?, pSignatureMethod: CValuesRef<*>?, pCanonicalization: CValuesRef<*>?): Int = memScoped { CryptXmlSign(hSignature?.getPointer(this), hKey, dwKeySpec, dwFlags, dwKeyInfoSpec, pvKeyInfoSpec?.getPointer(this), pSignatureMethod?.getPointer(this), pCanonicalization?.getPointer(this)) }

fun CryptXmlImportPublicKey(dwFlags: UInt, pKeyValue: CPointer<*>?, phKey: CPointer<*>?): Int = proc(procs, 386, "CRYPTXML.dll", "CryptXmlImportPublicKey").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pKeyValue), address(phKey))

fun CryptXmlImportPublicKey(dwFlags: UInt, pKeyValue: CValuesRef<*>?, phKey: CValuesRef<*>?): Int = memScoped { CryptXmlImportPublicKey(dwFlags, pKeyValue?.getPointer(this), phKey?.getPointer(this)) }

fun CryptXmlVerifySignature(hSignature: CPointer<*>?, hKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 387, "CRYPTXML.dll", "CryptXmlVerifySignature").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hSignature), address(hKey), dwFlags.toInt())

fun CryptXmlVerifySignature(hSignature: CValuesRef<*>?, hKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptXmlVerifySignature(hSignature?.getPointer(this), hKey?.getPointer(this), dwFlags) }

fun CryptXmlGetDocContext(hCryptXml: CPointer<*>?, ppStruct: CPointer<*>?): Int = proc(procs, 388, "CRYPTXML.dll", "CryptXmlGetDocContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCryptXml), address(ppStruct))

fun CryptXmlGetDocContext(hCryptXml: CValuesRef<*>?, ppStruct: CValuesRef<*>?): Int = memScoped { CryptXmlGetDocContext(hCryptXml?.getPointer(this), ppStruct?.getPointer(this)) }

fun CryptXmlGetSignature(hCryptXml: CPointer<*>?, ppStruct: CPointer<*>?): Int = proc(procs, 389, "CRYPTXML.dll", "CryptXmlGetSignature").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCryptXml), address(ppStruct))

fun CryptXmlGetSignature(hCryptXml: CValuesRef<*>?, ppStruct: CValuesRef<*>?): Int = memScoped { CryptXmlGetSignature(hCryptXml?.getPointer(this), ppStruct?.getPointer(this)) }

fun CryptXmlGetReference(hCryptXml: CPointer<*>?, ppStruct: CPointer<*>?): Int = proc(procs, 390, "CRYPTXML.dll", "CryptXmlGetReference").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCryptXml), address(ppStruct))

fun CryptXmlGetReference(hCryptXml: CValuesRef<*>?, ppStruct: CValuesRef<*>?): Int = memScoped { CryptXmlGetReference(hCryptXml?.getPointer(this), ppStruct?.getPointer(this)) }

fun CryptXmlGetStatus(hCryptXml: CPointer<*>?, pStatus: CPointer<*>?): Int = proc(procs, 391, "CRYPTXML.dll", "CryptXmlGetStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCryptXml), address(pStatus))

fun CryptXmlGetStatus(hCryptXml: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { CryptXmlGetStatus(hCryptXml?.getPointer(this), pStatus?.getPointer(this)) }

fun CryptXmlEncode(hCryptXml: CPointer<*>?, dwCharset: Int, rgProperty: CPointer<*>?, cProperty: UInt, pvCallbackState: CPointer<*>?, pfnWrite: CPointer<*>?): Int = proc(procs, 392, "CRYPTXML.dll", "CryptXmlEncode").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hCryptXml), dwCharset, address(rgProperty), cProperty.toInt(), address(pvCallbackState), address(pfnWrite))

fun CryptXmlEncode(hCryptXml: CValuesRef<*>?, dwCharset: Int, rgProperty: CValuesRef<*>?, cProperty: UInt, pvCallbackState: CValuesRef<*>?, pfnWrite: CValuesRef<*>?): Int = memScoped { CryptXmlEncode(hCryptXml?.getPointer(this), dwCharset, rgProperty?.getPointer(this), cProperty, pvCallbackState?.getPointer(this), pfnWrite?.getPointer(this)) }

fun CryptXmlGetAlgorithmInfo(pXmlAlgorithm: CPointer<*>?, dwFlags: UInt, ppAlgInfo: CPointer<*>?): Int = proc(procs, 393, "CRYPTXML.dll", "CryptXmlGetAlgorithmInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pXmlAlgorithm), dwFlags.toInt(), address(ppAlgInfo))

fun CryptXmlGetAlgorithmInfo(pXmlAlgorithm: CValuesRef<*>?, dwFlags: UInt, ppAlgInfo: CValuesRef<*>?): Int = memScoped { CryptXmlGetAlgorithmInfo(pXmlAlgorithm?.getPointer(this), dwFlags, ppAlgInfo?.getPointer(this)) }

fun CryptXmlFindAlgorithmInfo(dwFindByType: UInt, pvFindBy: CPointer<*>?, dwGroupId: UInt, dwFlags: UInt): COpaquePointer? = proc(procs, 394, "CRYPTXML.dll", "CryptXmlFindAlgorithmInfo").toCPointer<CFunction<(Int, Long, Int, Int) -> Long>>()!!(dwFindByType.toInt(), address(pvFindBy), dwGroupId.toInt(), dwFlags.toInt()).toCPointer<COpaque>()

fun CryptXmlFindAlgorithmInfo(dwFindByType: UInt, pvFindBy: CValuesRef<*>?, dwGroupId: UInt, dwFlags: UInt): COpaquePointer? = memScoped { CryptXmlFindAlgorithmInfo(dwFindByType, pvFindBy?.getPointer(this), dwGroupId, dwFlags) }

fun CryptXmlEnumAlgorithmInfo(dwGroupId: UInt, dwFlags: UInt, pvArg: CPointer<*>?, pfnEnumAlgInfo: CPointer<*>?): Int = proc(procs, 395, "CRYPTXML.dll", "CryptXmlEnumAlgorithmInfo").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwGroupId.toInt(), dwFlags.toInt(), address(pvArg), address(pfnEnumAlgInfo))

fun CryptXmlEnumAlgorithmInfo(dwGroupId: UInt, dwFlags: UInt, pvArg: CValuesRef<*>?, pfnEnumAlgInfo: CValuesRef<*>?): Int = memScoped { CryptXmlEnumAlgorithmInfo(dwGroupId, dwFlags, pvArg?.getPointer(this), pfnEnumAlgInfo?.getPointer(this)) }

fun GetToken(cPolicyChain: UInt, pPolicyChain: CPointer<*>?, securityToken: CPointer<*>?, phProofTokenCrypto: CPointer<*>?): Int = proc(procs, 396, "infocardapi.dll", "GetToken").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cPolicyChain.toInt(), address(pPolicyChain), address(securityToken), address(phProofTokenCrypto))

fun GetToken(cPolicyChain: UInt, pPolicyChain: CValuesRef<*>?, securityToken: CValuesRef<*>?, phProofTokenCrypto: CValuesRef<*>?): Int = memScoped { GetToken(cPolicyChain, pPolicyChain?.getPointer(this), securityToken?.getPointer(this), phProofTokenCrypto?.getPointer(this)) }

fun ManageCardSpace(): Int = proc(procs, 397, "infocardapi.dll", "ManageCardSpace").toCPointer<CFunction<() -> Int>>()!!()

fun ImportInformationCard(fileName: CPointer<*>?): Int = proc(procs, 398, "infocardapi.dll", "ImportInformationCard").toCPointer<CFunction<(Long) -> Int>>()!!(address(fileName))

fun ImportInformationCard(fileName: CValuesRef<*>?): Int = memScoped { ImportInformationCard(fileName?.getPointer(this)) }

fun Encrypt(hCrypto: CPointer<*>?, fOAEP: Int, cbInData: UInt, pInData: CPointer<*>?, pcbOutData: CPointer<*>?, ppOutData: CPointer<*>?): Int = proc(procs, 399, "infocardapi.dll", "Encrypt").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), fOAEP, cbInData.toInt(), address(pInData), address(pcbOutData), address(ppOutData))

fun Encrypt(hCrypto: CValuesRef<*>?, fOAEP: Int, cbInData: UInt, pInData: CValuesRef<*>?, pcbOutData: CValuesRef<*>?, ppOutData: CValuesRef<*>?): Int = memScoped { Encrypt(hCrypto?.getPointer(this), fOAEP, cbInData, pInData?.getPointer(this), pcbOutData?.getPointer(this), ppOutData?.getPointer(this)) }

fun Decrypt(hCrypto: CPointer<*>?, fOAEP: Int, cbInData: UInt, pInData: CPointer<*>?, pcbOutData: CPointer<*>?, ppOutData: CPointer<*>?): Int = proc(procs, 400, "infocardapi.dll", "Decrypt").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), fOAEP, cbInData.toInt(), address(pInData), address(pcbOutData), address(ppOutData))

fun Decrypt(hCrypto: CValuesRef<*>?, fOAEP: Int, cbInData: UInt, pInData: CValuesRef<*>?, pcbOutData: CValuesRef<*>?, ppOutData: CValuesRef<*>?): Int = memScoped { Decrypt(hCrypto?.getPointer(this), fOAEP, cbInData, pInData?.getPointer(this), pcbOutData?.getPointer(this), ppOutData?.getPointer(this)) }

fun SignHash(hCrypto: CPointer<*>?, cbHash: UInt, pHash: CPointer<*>?, hashAlgOid: CPointer<*>?, pcbSig: CPointer<*>?, ppSig: CPointer<*>?): Int = proc(procs, 401, "infocardapi.dll", "SignHash").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hCrypto), cbHash.toInt(), address(pHash), address(hashAlgOid), address(pcbSig), address(ppSig))

fun SignHash(hCrypto: CValuesRef<*>?, cbHash: UInt, pHash: CValuesRef<*>?, hashAlgOid: CValuesRef<*>?, pcbSig: CValuesRef<*>?, ppSig: CValuesRef<*>?): Int = memScoped { SignHash(hCrypto?.getPointer(this), cbHash, pHash?.getPointer(this), hashAlgOid?.getPointer(this), pcbSig?.getPointer(this), ppSig?.getPointer(this)) }

fun VerifyHash(hCrypto: CPointer<*>?, cbHash: UInt, pHash: CPointer<*>?, hashAlgOid: CPointer<*>?, cbSig: UInt, pSig: CPointer<*>?, pfVerified: CPointer<*>?): Int = proc(procs, 402, "infocardapi.dll", "VerifyHash").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(hCrypto), cbHash.toInt(), address(pHash), address(hashAlgOid), cbSig.toInt(), address(pSig), address(pfVerified))

fun VerifyHash(hCrypto: CValuesRef<*>?, cbHash: UInt, pHash: CValuesRef<*>?, hashAlgOid: CValuesRef<*>?, cbSig: UInt, pSig: CValuesRef<*>?, pfVerified: CValuesRef<*>?): Int = memScoped { VerifyHash(hCrypto?.getPointer(this), cbHash, pHash?.getPointer(this), hashAlgOid?.getPointer(this), cbSig, pSig?.getPointer(this), pfVerified?.getPointer(this)) }

fun GetCryptoTransform(hSymmetricCrypto: CPointer<*>?, mode: UInt, padding: Int, feedbackSize: UInt, direction: Int, cbIV: UInt, pIV: CPointer<*>?, pphTransform: CPointer<*>?): Int = proc(procs, 403, "infocardapi.dll", "GetCryptoTransform").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hSymmetricCrypto), mode.toInt(), padding, feedbackSize.toInt(), direction, cbIV.toInt(), address(pIV), address(pphTransform))

fun GetCryptoTransform(hSymmetricCrypto: CValuesRef<*>?, mode: UInt, padding: Int, feedbackSize: UInt, direction: Int, cbIV: UInt, pIV: CValuesRef<*>?, pphTransform: CValuesRef<*>?): Int = memScoped { GetCryptoTransform(hSymmetricCrypto?.getPointer(this), mode, padding, feedbackSize, direction, cbIV, pIV?.getPointer(this), pphTransform?.getPointer(this)) }

fun GetKeyedHash(hSymmetricCrypto: CPointer<*>?, pphHash: CPointer<*>?): Int = proc(procs, 404, "infocardapi.dll", "GetKeyedHash").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSymmetricCrypto), address(pphHash))

fun GetKeyedHash(hSymmetricCrypto: CValuesRef<*>?, pphHash: CValuesRef<*>?): Int = memScoped { GetKeyedHash(hSymmetricCrypto?.getPointer(this), pphHash?.getPointer(this)) }

fun TransformBlock(hCrypto: CPointer<*>?, cbInData: UInt, pInData: CPointer<*>?, pcbOutData: CPointer<*>?, ppOutData: CPointer<*>?): Int = proc(procs, 405, "infocardapi.dll", "TransformBlock").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), cbInData.toInt(), address(pInData), address(pcbOutData), address(ppOutData))

fun TransformBlock(hCrypto: CValuesRef<*>?, cbInData: UInt, pInData: CValuesRef<*>?, pcbOutData: CValuesRef<*>?, ppOutData: CValuesRef<*>?): Int = memScoped { TransformBlock(hCrypto?.getPointer(this), cbInData, pInData?.getPointer(this), pcbOutData?.getPointer(this), ppOutData?.getPointer(this)) }

fun TransformFinalBlock(hCrypto: CPointer<*>?, cbInData: UInt, pInData: CPointer<*>?, pcbOutData: CPointer<*>?, ppOutData: CPointer<*>?): Int = proc(procs, 406, "infocardapi.dll", "TransformFinalBlock").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), cbInData.toInt(), address(pInData), address(pcbOutData), address(ppOutData))

fun TransformFinalBlock(hCrypto: CValuesRef<*>?, cbInData: UInt, pInData: CValuesRef<*>?, pcbOutData: CValuesRef<*>?, ppOutData: CValuesRef<*>?): Int = memScoped { TransformFinalBlock(hCrypto?.getPointer(this), cbInData, pInData?.getPointer(this), pcbOutData?.getPointer(this), ppOutData?.getPointer(this)) }

fun HashCore(hCrypto: CPointer<*>?, cbInData: UInt, pInData: CPointer<*>?): Int = proc(procs, 407, "infocardapi.dll", "HashCore").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hCrypto), cbInData.toInt(), address(pInData))

fun HashCore(hCrypto: CValuesRef<*>?, cbInData: UInt, pInData: CValuesRef<*>?): Int = memScoped { HashCore(hCrypto?.getPointer(this), cbInData, pInData?.getPointer(this)) }

fun HashFinal(hCrypto: CPointer<*>?, cbInData: UInt, pInData: CPointer<*>?, pcbOutData: CPointer<*>?, ppOutData: CPointer<*>?): Int = proc(procs, 408, "infocardapi.dll", "HashFinal").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), cbInData.toInt(), address(pInData), address(pcbOutData), address(ppOutData))

fun HashFinal(hCrypto: CValuesRef<*>?, cbInData: UInt, pInData: CValuesRef<*>?, pcbOutData: CValuesRef<*>?, ppOutData: CValuesRef<*>?): Int = memScoped { HashFinal(hCrypto?.getPointer(this), cbInData, pInData?.getPointer(this), pcbOutData?.getPointer(this), ppOutData?.getPointer(this)) }

fun FreeToken(pAllocMemory: CPointer<*>?): Int = proc(procs, 409, "infocardapi.dll", "FreeToken").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAllocMemory))

fun FreeToken(pAllocMemory: CValuesRef<*>?): Int = memScoped { FreeToken(pAllocMemory?.getPointer(this)) }

fun CloseCryptoHandle(hCrypto: CPointer<*>?): Int = proc(procs, 410, "infocardapi.dll", "CloseCryptoHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCrypto))

fun CloseCryptoHandle(hCrypto: CValuesRef<*>?): Int = memScoped { CloseCryptoHandle(hCrypto?.getPointer(this)) }

fun GenerateDerivedKey(hCrypto: CPointer<*>?, cbLabel: UInt, pLabel: CPointer<*>?, cbNonce: UInt, pNonce: CPointer<*>?, derivedKeyLength: UInt, offset: UInt, algId: CPointer<*>?, pcbKey: CPointer<*>?, ppKey: CPointer<*>?): Int = proc(procs, 411, "infocardapi.dll", "GenerateDerivedKey").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hCrypto), cbLabel.toInt(), address(pLabel), cbNonce.toInt(), address(pNonce), derivedKeyLength.toInt(), offset.toInt(), address(algId), address(pcbKey), address(ppKey))

fun GenerateDerivedKey(hCrypto: CValuesRef<*>?, cbLabel: UInt, pLabel: CValuesRef<*>?, cbNonce: UInt, pNonce: CValuesRef<*>?, derivedKeyLength: UInt, offset: UInt, algId: CValuesRef<*>?, pcbKey: CValuesRef<*>?, ppKey: CValuesRef<*>?): Int = memScoped { GenerateDerivedKey(hCrypto?.getPointer(this), cbLabel, pLabel?.getPointer(this), cbNonce, pNonce?.getPointer(this), derivedKeyLength, offset, algId?.getPointer(this), pcbKey?.getPointer(this), ppKey?.getPointer(this)) }

fun GetBrowserToken(dwParamType: UInt, pParam: CPointer<*>?, pcbToken: CPointer<*>?, ppToken: CPointer<*>?): Int = proc(procs, 412, "infocardapi.dll", "GetBrowserToken").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwParamType.toInt(), address(pParam), address(pcbToken), address(ppToken))

fun GetBrowserToken(dwParamType: UInt, pParam: CValuesRef<*>?, pcbToken: CValuesRef<*>?, ppToken: CValuesRef<*>?): Int = memScoped { GetBrowserToken(dwParamType, pParam?.getPointer(this), pcbToken?.getPointer(this), ppToken?.getPointer(this)) }

fun GetCipherInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 413, "bcryptprimitives.dll", "GetCipherInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetCipherInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetCipherInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetHashInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 414, "bcryptprimitives.dll", "GetHashInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetHashInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetHashInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetAsymmetricEncryptionInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 415, "bcryptprimitives.dll", "GetAsymmetricEncryptionInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetAsymmetricEncryptionInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetAsymmetricEncryptionInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetSecretAgreementInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 416, "bcryptprimitives.dll", "GetSecretAgreementInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetSecretAgreementInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetSecretAgreementInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetSignatureInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 417, "bcryptprimitives.dll", "GetSignatureInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetSignatureInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetSignatureInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetRngInterface(pszProviderName: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 418, "bcryptprimitives.dll", "GetRngInterface").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(ppFunctionTable), dwFlags.toInt())

fun GetRngInterface(pszProviderName: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetRngInterface(pszProviderName?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun GetKeyDerivationInterface(pszProviderName: CPointer<*>?, pszAlgId: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 419, "bcryptprimitives.dll", "GetKeyDerivationInterface").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(pszAlgId), address(ppFunctionTable), dwFlags.toInt())

fun GetKeyDerivationInterface(pszProviderName: CValuesRef<*>?, pszAlgId: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetKeyDerivationInterface(pszProviderName?.getPointer(this), pszAlgId?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun BCryptRegisterProvider(pszProvider: CPointer<*>?, dwFlags: UInt, pReg: CPointer<*>?): Int = proc(procs, 420, "bcrypt.dll", "BCryptRegisterProvider").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszProvider), dwFlags.toInt(), address(pReg))

fun BCryptRegisterProvider(pszProvider: CValuesRef<*>?, dwFlags: UInt, pReg: CValuesRef<*>?): Int = memScoped { BCryptRegisterProvider(pszProvider?.getPointer(this), dwFlags, pReg?.getPointer(this)) }

fun BCryptUnregisterProvider(pszProvider: CPointer<*>?): Int = proc(procs, 421, "bcrypt.dll", "BCryptUnregisterProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszProvider))

fun BCryptUnregisterProvider(pszProvider: CValuesRef<*>?): Int = memScoped { BCryptUnregisterProvider(pszProvider?.getPointer(this)) }

fun BCryptAddContextFunctionProvider(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pszProvider: CPointer<*>?, dwPosition: UInt): Int = proc(procs, 422, "bcrypt.dll", "BCryptAddContextFunctionProvider").toCPointer<CFunction<(Int, Long, Int, Long, Long, Int) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pszProvider), dwPosition.toInt())

fun BCryptAddContextFunctionProvider(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pszProvider: CValuesRef<*>?, dwPosition: UInt): Int = memScoped { BCryptAddContextFunctionProvider(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pszProvider?.getPointer(this), dwPosition) }

fun BCryptRemoveContextFunctionProvider(dwTable: UInt, pszContext: CPointer<*>?, dwInterface: UInt, pszFunction: CPointer<*>?, pszProvider: CPointer<*>?): Int = proc(procs, 423, "bcrypt.dll", "BCryptRemoveContextFunctionProvider").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwTable.toInt(), address(pszContext), dwInterface.toInt(), address(pszFunction), address(pszProvider))

fun BCryptRemoveContextFunctionProvider(dwTable: UInt, pszContext: CValuesRef<*>?, dwInterface: UInt, pszFunction: CValuesRef<*>?, pszProvider: CValuesRef<*>?): Int = memScoped { BCryptRemoveContextFunctionProvider(dwTable, pszContext?.getPointer(this), dwInterface, pszFunction?.getPointer(this), pszProvider?.getPointer(this)) }

fun GetKeyStorageInterface(pszProviderName: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 424, "ncrypt.dll", "GetKeyStorageInterface").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(ppFunctionTable), dwFlags.toInt())

fun GetKeyStorageInterface(pszProviderName: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetKeyStorageInterface(pszProviderName?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun SslChangeNotify(hEvent: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 425, "ncrypt.dll", "SslChangeNotify").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hEvent), dwFlags.toInt())

fun SslChangeNotify(hEvent: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslChangeNotify(hEvent?.getPointer(this), dwFlags) }

fun SslComputeClientAuthHash(hSslProvider: ULong, hMasterKey: ULong, hHandshakeHash: ULong, pszAlgId: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 426, "ncrypt.dll", "SslComputeClientAuthHash").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), hHandshakeHash.toLong(), address(pszAlgId), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslComputeClientAuthHash(hSslProvider: ULong, hMasterKey: ULong, hHandshakeHash: ULong, pszAlgId: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslComputeClientAuthHash(hSslProvider, hMasterKey, hHandshakeHash, pszAlgId?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslComputeEapKeyBlock(hSslProvider: ULong, hMasterKey: ULong, pbRandoms: CPointer<*>?, cbRandoms: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 427, "ncrypt.dll", "SslComputeEapKeyBlock").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), address(pbRandoms), cbRandoms.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslComputeEapKeyBlock(hSslProvider: ULong, hMasterKey: ULong, pbRandoms: CValuesRef<*>?, cbRandoms: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslComputeEapKeyBlock(hSslProvider, hMasterKey, pbRandoms?.getPointer(this), cbRandoms, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslComputeFinishedHash(hSslProvider: ULong, hMasterKey: ULong, hHandshakeHash: ULong, pbOutput: CPointer<*>?, cbOutput: UInt, dwFlags: UInt): Int = proc(procs, 428, "ncrypt.dll", "SslComputeFinishedHash").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), hHandshakeHash.toLong(), address(pbOutput), cbOutput.toInt(), dwFlags.toInt())

fun SslComputeFinishedHash(hSslProvider: ULong, hMasterKey: ULong, hHandshakeHash: ULong, pbOutput: CValuesRef<*>?, cbOutput: UInt, dwFlags: UInt): Int = memScoped { SslComputeFinishedHash(hSslProvider, hMasterKey, hHandshakeHash, pbOutput?.getPointer(this), cbOutput, dwFlags) }

fun SslCreateEphemeralKey(hSslProvider: ULong, phEphemeralKey: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, dwKeyBitLen: UInt, pbParams: CPointer<*>?, cbParams: UInt, dwFlags: UInt): Int = proc(procs, 429, "ncrypt.dll", "SslCreateEphemeralKey").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), address(phEphemeralKey), dwProtocol.toInt(), dwCipherSuite.toInt(), dwKeyType.toInt(), dwKeyBitLen.toInt(), address(pbParams), cbParams.toInt(), dwFlags.toInt())

fun SslCreateEphemeralKey(hSslProvider: ULong, phEphemeralKey: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, dwKeyBitLen: UInt, pbParams: CValuesRef<*>?, cbParams: UInt, dwFlags: UInt): Int = memScoped { SslCreateEphemeralKey(hSslProvider, phEphemeralKey?.getPointer(this), dwProtocol, dwCipherSuite, dwKeyType, dwKeyBitLen, pbParams?.getPointer(this), cbParams, dwFlags) }

fun SslCreateHandshakeHash(hSslProvider: ULong, phHandshakeHash: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, dwFlags: UInt): Int = proc(procs, 430, "ncrypt.dll", "SslCreateHandshakeHash").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(hSslProvider.toLong(), address(phHandshakeHash), dwProtocol.toInt(), dwCipherSuite.toInt(), dwFlags.toInt())

fun SslCreateHandshakeHash(hSslProvider: ULong, phHandshakeHash: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, dwFlags: UInt): Int = memScoped { SslCreateHandshakeHash(hSslProvider, phHandshakeHash?.getPointer(this), dwProtocol, dwCipherSuite, dwFlags) }

fun SslDecryptPacket(hSslProvider: ULong, hKey: ULong, pbInput: CPointer<*>?, cbInput: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, SequenceNumber: ULong, dwFlags: UInt): Int = proc(procs, 431, "ncrypt.dll", "SslDecryptPacket").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hKey.toLong(), address(pbInput), cbInput.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), SequenceNumber.toLong(), dwFlags.toInt())

fun SslDecryptPacket(hSslProvider: ULong, hKey: ULong, pbInput: CValuesRef<*>?, cbInput: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, SequenceNumber: ULong, dwFlags: UInt): Int = memScoped { SslDecryptPacket(hSslProvider, hKey, pbInput?.getPointer(this), cbInput, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), SequenceNumber, dwFlags) }

fun SslEncryptPacket(hSslProvider: ULong, hKey: ULong, pbInput: CPointer<*>?, cbInput: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, SequenceNumber: ULong, dwContentType: UInt, dwFlags: UInt): Int = proc(procs, 432, "ncrypt.dll", "SslEncryptPacket").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hKey.toLong(), address(pbInput), cbInput.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), SequenceNumber.toLong(), dwContentType.toInt(), dwFlags.toInt())

fun SslEncryptPacket(hSslProvider: ULong, hKey: ULong, pbInput: CValuesRef<*>?, cbInput: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, SequenceNumber: ULong, dwContentType: UInt, dwFlags: UInt): Int = memScoped { SslEncryptPacket(hSslProvider, hKey, pbInput?.getPointer(this), cbInput, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), SequenceNumber, dwContentType, dwFlags) }

fun SslEnumCipherSuites(hSslProvider: ULong, hPrivateKey: ULong, ppCipherSuite: CPointer<*>?, ppEnumState: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 433, "ncrypt.dll", "SslEnumCipherSuites").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), address(ppCipherSuite), address(ppEnumState), dwFlags.toInt())

fun SslEnumCipherSuites(hSslProvider: ULong, hPrivateKey: ULong, ppCipherSuite: CValuesRef<*>?, ppEnumState: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEnumCipherSuites(hSslProvider, hPrivateKey, ppCipherSuite?.getPointer(this), ppEnumState?.getPointer(this), dwFlags) }

fun SslEnumCipherSuitesEx(hSslProvider: ULong, hPrivateKey: ULong, ppCipherSuite: CPointer<*>?, ppEnumState: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 434, "ncrypt.dll", "SslEnumCipherSuitesEx").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), address(ppCipherSuite), address(ppEnumState), dwFlags.toInt())

fun SslEnumCipherSuitesEx(hSslProvider: ULong, hPrivateKey: ULong, ppCipherSuite: CValuesRef<*>?, ppEnumState: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEnumCipherSuitesEx(hSslProvider, hPrivateKey, ppCipherSuite?.getPointer(this), ppEnumState?.getPointer(this), dwFlags) }

fun SslEnumEccCurves(hSslProvider: ULong, pEccCurveCount: CPointer<*>?, ppEccCurve: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 435, "ncrypt.dll", "SslEnumEccCurves").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), address(pEccCurveCount), address(ppEccCurve), dwFlags.toInt())

fun SslEnumEccCurves(hSslProvider: ULong, pEccCurveCount: CValuesRef<*>?, ppEccCurve: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEnumEccCurves(hSslProvider, pEccCurveCount?.getPointer(this), ppEccCurve?.getPointer(this), dwFlags) }

fun SslEnumProtocolProviders(pdwProviderCount: CPointer<*>?, ppProviderList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 436, "ncrypt.dll", "SslEnumProtocolProviders").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pdwProviderCount), address(ppProviderList), dwFlags.toInt())

fun SslEnumProtocolProviders(pdwProviderCount: CValuesRef<*>?, ppProviderList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslEnumProtocolProviders(pdwProviderCount?.getPointer(this), ppProviderList?.getPointer(this), dwFlags) }

fun SslExportKey(hSslProvider: ULong, hKey: ULong, pszBlobType: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 437, "ncrypt.dll", "SslExportKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hKey.toLong(), address(pszBlobType), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslExportKey(hSslProvider: ULong, hKey: ULong, pszBlobType: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExportKey(hSslProvider, hKey, pszBlobType?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslFreeBuffer(pvInput: CPointer<*>?): Int = proc(procs, 438, "ncrypt.dll", "SslFreeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvInput))

fun SslFreeBuffer(pvInput: CValuesRef<*>?): Int = memScoped { SslFreeBuffer(pvInput?.getPointer(this)) }

fun SslFreeObject(hObject: ULong, dwFlags: UInt): Int = proc(procs, 439, "ncrypt.dll", "SslFreeObject").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hObject.toLong(), dwFlags.toInt())

fun SslGenerateMasterKey(hSslProvider: ULong, hPrivateKey: ULong, hPublicKey: ULong, phMasterKey: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 440, "ncrypt.dll", "SslGenerateMasterKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), hPublicKey.toLong(), address(phMasterKey), dwProtocol.toInt(), dwCipherSuite.toInt(), address(pParameterList), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslGenerateMasterKey(hSslProvider: ULong, hPrivateKey: ULong, hPublicKey: ULong, phMasterKey: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGenerateMasterKey(hSslProvider, hPrivateKey, hPublicKey, phMasterKey?.getPointer(this), dwProtocol, dwCipherSuite, pParameterList?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslGenerateSessionKeys(hSslProvider: ULong, hMasterKey: ULong, phReadKey: CPointer<*>?, phWriteKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 441, "ncrypt.dll", "SslGenerateSessionKeys").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), address(phReadKey), address(phWriteKey), address(pParameterList), dwFlags.toInt())

fun SslGenerateSessionKeys(hSslProvider: ULong, hMasterKey: ULong, phReadKey: CValuesRef<*>?, phWriteKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGenerateSessionKeys(hSslProvider, hMasterKey, phReadKey?.getPointer(this), phWriteKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslGetKeyProperty(hKey: ULong, pszProperty: CPointer<*>?, ppbOutput: CPointer<*>?, pcbOutput: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 442, "ncrypt.dll", "SslGetKeyProperty").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hKey.toLong(), address(pszProperty), address(ppbOutput), address(pcbOutput), dwFlags.toInt())

fun SslGetKeyProperty(hKey: ULong, pszProperty: CValuesRef<*>?, ppbOutput: CValuesRef<*>?, pcbOutput: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGetKeyProperty(hKey, pszProperty?.getPointer(this), ppbOutput?.getPointer(this), pcbOutput?.getPointer(this), dwFlags) }

fun SslGetProviderProperty(hSslProvider: ULong, pszProperty: CPointer<*>?, ppbOutput: CPointer<*>?, pcbOutput: CPointer<*>?, ppEnumState: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 443, "ncrypt.dll", "SslGetProviderProperty").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), address(pszProperty), address(ppbOutput), address(pcbOutput), address(ppEnumState), dwFlags.toInt())

fun SslGetProviderProperty(hSslProvider: ULong, pszProperty: CValuesRef<*>?, ppbOutput: CValuesRef<*>?, pcbOutput: CValuesRef<*>?, ppEnumState: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGetProviderProperty(hSslProvider, pszProperty?.getPointer(this), ppbOutput?.getPointer(this), pcbOutput?.getPointer(this), ppEnumState?.getPointer(this), dwFlags) }

fun SslHashHandshake(hSslProvider: ULong, hHandshakeHash: ULong, pbInput: CPointer<*>?, cbInput: UInt, dwFlags: UInt): Int = proc(procs, 444, "ncrypt.dll", "SslHashHandshake").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hHandshakeHash.toLong(), address(pbInput), cbInput.toInt(), dwFlags.toInt())

fun SslHashHandshake(hSslProvider: ULong, hHandshakeHash: ULong, pbInput: CValuesRef<*>?, cbInput: UInt, dwFlags: UInt): Int = memScoped { SslHashHandshake(hSslProvider, hHandshakeHash, pbInput?.getPointer(this), cbInput, dwFlags) }

fun SslImportKey(hSslProvider: ULong, phKey: CPointer<*>?, pszBlobType: CPointer<*>?, pbKeyBlob: CPointer<*>?, cbKeyBlob: UInt, dwFlags: UInt): Int = proc(procs, 445, "ncrypt.dll", "SslImportKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), address(phKey), address(pszBlobType), address(pbKeyBlob), cbKeyBlob.toInt(), dwFlags.toInt())

fun SslImportKey(hSslProvider: ULong, phKey: CValuesRef<*>?, pszBlobType: CValuesRef<*>?, pbKeyBlob: CValuesRef<*>?, cbKeyBlob: UInt, dwFlags: UInt): Int = memScoped { SslImportKey(hSslProvider, phKey?.getPointer(this), pszBlobType?.getPointer(this), pbKeyBlob?.getPointer(this), cbKeyBlob, dwFlags) }

fun SslImportMasterKey(hSslProvider: ULong, hPrivateKey: ULong, phMasterKey: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CPointer<*>?, pbEncryptedKey: CPointer<*>?, cbEncryptedKey: UInt, dwFlags: UInt): Int = proc(procs, 446, "ncrypt.dll", "SslImportMasterKey").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), address(phMasterKey), dwProtocol.toInt(), dwCipherSuite.toInt(), address(pParameterList), address(pbEncryptedKey), cbEncryptedKey.toInt(), dwFlags.toInt())

fun SslImportMasterKey(hSslProvider: ULong, hPrivateKey: ULong, phMasterKey: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CValuesRef<*>?, pbEncryptedKey: CValuesRef<*>?, cbEncryptedKey: UInt, dwFlags: UInt): Int = memScoped { SslImportMasterKey(hSslProvider, hPrivateKey, phMasterKey?.getPointer(this), dwProtocol, dwCipherSuite, pParameterList?.getPointer(this), pbEncryptedKey?.getPointer(this), cbEncryptedKey, dwFlags) }

fun SslLookupCipherSuiteInfo(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, pCipherSuite: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 447, "ncrypt.dll", "SslLookupCipherSuiteInfo").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), dwProtocol.toInt(), dwCipherSuite.toInt(), dwKeyType.toInt(), address(pCipherSuite), dwFlags.toInt())

fun SslLookupCipherSuiteInfo(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, pCipherSuite: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslLookupCipherSuiteInfo(hSslProvider, dwProtocol, dwCipherSuite, dwKeyType, pCipherSuite?.getPointer(this), dwFlags) }

fun SslOpenPrivateKey(hSslProvider: ULong, phPrivateKey: CPointer<*>?, pCertContext: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 448, "ncrypt.dll", "SslOpenPrivateKey").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), address(phPrivateKey), address(pCertContext), dwFlags.toInt())

fun SslOpenPrivateKey(hSslProvider: ULong, phPrivateKey: CValuesRef<*>?, pCertContext: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslOpenPrivateKey(hSslProvider, phPrivateKey?.getPointer(this), pCertContext?.getPointer(this), dwFlags) }

fun SslOpenProvider(phSslProvider: CPointer<*>?, pszProviderName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 449, "ncrypt.dll", "SslOpenProvider").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(phSslProvider), address(pszProviderName), dwFlags.toInt())

fun SslOpenProvider(phSslProvider: CValuesRef<*>?, pszProviderName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslOpenProvider(phSslProvider?.getPointer(this), pszProviderName?.getPointer(this), dwFlags) }

fun SslSignHash(hSslProvider: ULong, hPrivateKey: ULong, pbHashValue: CPointer<*>?, cbHashValue: UInt, pbSignature: CPointer<*>?, cbSignature: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 450, "ncrypt.dll", "SslSignHash").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), address(pbHashValue), cbHashValue.toInt(), address(pbSignature), cbSignature.toInt(), address(pcbResult), dwFlags.toInt())

fun SslSignHash(hSslProvider: ULong, hPrivateKey: ULong, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pbSignature: CValuesRef<*>?, cbSignature: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslSignHash(hSslProvider, hPrivateKey, pbHashValue?.getPointer(this), cbHashValue, pbSignature?.getPointer(this), cbSignature, pcbResult?.getPointer(this), dwFlags) }

fun SslVerifySignature(hSslProvider: ULong, hPublicKey: ULong, pbHashValue: CPointer<*>?, cbHashValue: UInt, pbSignature: CPointer<*>?, cbSignature: UInt, dwFlags: UInt): Int = proc(procs, 451, "ncrypt.dll", "SslVerifySignature").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hPublicKey.toLong(), address(pbHashValue), cbHashValue.toInt(), address(pbSignature), cbSignature.toInt(), dwFlags.toInt())

fun SslVerifySignature(hSslProvider: ULong, hPublicKey: ULong, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pbSignature: CValuesRef<*>?, cbSignature: UInt, dwFlags: UInt): Int = memScoped { SslVerifySignature(hSslProvider, hPublicKey, pbHashValue?.getPointer(this), cbHashValue, pbSignature?.getPointer(this), cbSignature, dwFlags) }

fun SslLookupCipherLengths(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, pCipherLengths: CPointer<*>?, cbCipherLengths: UInt, dwFlags: UInt): Int = proc(procs, 452, "ncrypt.dll", "SslLookupCipherLengths").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), dwProtocol.toInt(), dwCipherSuite.toInt(), dwKeyType.toInt(), address(pCipherLengths), cbCipherLengths.toInt(), dwFlags.toInt())

fun SslLookupCipherLengths(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, pCipherLengths: CValuesRef<*>?, cbCipherLengths: UInt, dwFlags: UInt): Int = memScoped { SslLookupCipherLengths(hSslProvider, dwProtocol, dwCipherSuite, dwKeyType, pCipherLengths?.getPointer(this), cbCipherLengths, dwFlags) }

fun SslCreateClientAuthHash(hSslProvider: ULong, phHandshakeHash: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pszHashAlgId: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 453, "ncrypt.dll", "SslCreateClientAuthHash").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), address(phHandshakeHash), dwProtocol.toInt(), dwCipherSuite.toInt(), address(pszHashAlgId), dwFlags.toInt())

fun SslCreateClientAuthHash(hSslProvider: ULong, phHandshakeHash: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pszHashAlgId: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslCreateClientAuthHash(hSslProvider, phHandshakeHash?.getPointer(this), dwProtocol, dwCipherSuite, pszHashAlgId?.getPointer(this), dwFlags) }

fun SslGetCipherSuitePRFHashAlgorithm(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, szPRFHash: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 454, "ncrypt.dll", "SslGetCipherSuitePRFHashAlgorithm").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), dwProtocol.toInt(), dwCipherSuite.toInt(), dwKeyType.toInt(), address(szPRFHash), dwFlags.toInt())

fun SslGetCipherSuitePRFHashAlgorithm(hSslProvider: ULong, dwProtocol: UInt, dwCipherSuite: UInt, dwKeyType: UInt, szPRFHash: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGetCipherSuitePRFHashAlgorithm(hSslProvider, dwProtocol, dwCipherSuite, dwKeyType, szPRFHash?.getPointer(this), dwFlags) }

fun SslComputeSessionHash(hSslProvider: ULong, hHandshakeHash: ULong, dwProtocol: UInt, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 455, "ncrypt.dll", "SslComputeSessionHash").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hHandshakeHash.toLong(), dwProtocol.toInt(), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslComputeSessionHash(hSslProvider: ULong, hHandshakeHash: ULong, dwProtocol: UInt, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslComputeSessionHash(hSslProvider, hHandshakeHash, dwProtocol, pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslGeneratePreMasterKey(hSslProvider: ULong, hPublicKey: ULong, phPreMasterKey: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CPointer<*>?, pbOutput: CPointer<*>?, cbOutput: UInt, pcbResult: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 456, "ncrypt.dll", "SslGeneratePreMasterKey").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPublicKey.toLong(), address(phPreMasterKey), dwProtocol.toInt(), dwCipherSuite.toInt(), address(pParameterList), address(pbOutput), cbOutput.toInt(), address(pcbResult), dwFlags.toInt())

fun SslGeneratePreMasterKey(hSslProvider: ULong, hPublicKey: ULong, phPreMasterKey: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CValuesRef<*>?, pbOutput: CValuesRef<*>?, cbOutput: UInt, pcbResult: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslGeneratePreMasterKey(hSslProvider, hPublicKey, phPreMasterKey?.getPointer(this), dwProtocol, dwCipherSuite, pParameterList?.getPointer(this), pbOutput?.getPointer(this), cbOutput, pcbResult?.getPointer(this), dwFlags) }

fun SslExportKeyingMaterial(hSslProvider: ULong, hMasterKey: ULong, sLabel: CPointer<*>?, pbRandoms: CPointer<*>?, cbRandoms: UInt, pbContextValue: CPointer<*>?, cbContextValue: UShort, pbOutput: CPointer<*>?, cbOutput: UInt, dwFlags: UInt): Int = proc(procs, 457, "ncrypt.dll", "SslExportKeyingMaterial").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Int, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), address(sLabel), address(pbRandoms), cbRandoms.toInt(), address(pbContextValue), cbContextValue.toInt(), address(pbOutput), cbOutput.toInt(), dwFlags.toInt())

fun SslExportKeyingMaterial(hSslProvider: ULong, hMasterKey: ULong, sLabel: CValuesRef<*>?, pbRandoms: CValuesRef<*>?, cbRandoms: UInt, pbContextValue: CValuesRef<*>?, cbContextValue: UShort, pbOutput: CValuesRef<*>?, cbOutput: UInt, dwFlags: UInt): Int = memScoped { SslExportKeyingMaterial(hSslProvider, hMasterKey, sLabel?.getPointer(this), pbRandoms?.getPointer(this), cbRandoms, pbContextValue?.getPointer(this), cbContextValue, pbOutput?.getPointer(this), cbOutput, dwFlags) }

fun SslExtractEarlyKey(hSslProvider: ULong, hPreSharedKey: ULong, phEarlyKey: CPointer<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 458, "ncrypt.dll", "SslExtractEarlyKey").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPreSharedKey.toLong(), address(phEarlyKey), dwProtocol.toInt(), dwCipherSuite.toInt(), address(pParameterList), dwFlags.toInt())

fun SslExtractEarlyKey(hSslProvider: ULong, hPreSharedKey: ULong, phEarlyKey: CValuesRef<*>?, dwProtocol: UInt, dwCipherSuite: UInt, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExtractEarlyKey(hSslProvider, hPreSharedKey, phEarlyKey?.getPointer(this), dwProtocol, dwCipherSuite, pParameterList?.getPointer(this), dwFlags) }

fun SslExtractHandshakeKey(hSslProvider: ULong, hPrivateKey: ULong, hPublicKey: ULong, hEarlyKey: ULong, phHandshakeKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 459, "ncrypt.dll", "SslExtractHandshakeKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hPrivateKey.toLong(), hPublicKey.toLong(), hEarlyKey.toLong(), address(phHandshakeKey), address(pParameterList), dwFlags.toInt())

fun SslExtractHandshakeKey(hSslProvider: ULong, hPrivateKey: ULong, hPublicKey: ULong, hEarlyKey: ULong, phHandshakeKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExtractHandshakeKey(hSslProvider, hPrivateKey, hPublicKey, hEarlyKey, phHandshakeKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExtractMasterKey(hSslProvider: ULong, hHandshakeKey: ULong, phMasterKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 460, "ncrypt.dll", "SslExtractMasterKey").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hHandshakeKey.toLong(), address(phMasterKey), address(pParameterList), dwFlags.toInt())

fun SslExtractMasterKey(hSslProvider: ULong, hHandshakeKey: ULong, phMasterKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExtractMasterKey(hSslProvider, hHandshakeKey, phMasterKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExpandTrafficKeys(hSslProvider: ULong, hBaseKey: ULong, hHashValue: ULong, phClientTrafficKey: CPointer<*>?, phServerTrafficKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 461, "ncrypt.dll", "SslExpandTrafficKeys").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hBaseKey.toLong(), hHashValue.toLong(), address(phClientTrafficKey), address(phServerTrafficKey), address(pParameterList), dwFlags.toInt())

fun SslExpandTrafficKeys(hSslProvider: ULong, hBaseKey: ULong, hHashValue: ULong, phClientTrafficKey: CValuesRef<*>?, phServerTrafficKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandTrafficKeys(hSslProvider, hBaseKey, hHashValue, phClientTrafficKey?.getPointer(this), phServerTrafficKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExpandWriteKey(hSslProvider: ULong, hBaseTrafficKey: ULong, phWriteKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 462, "ncrypt.dll", "SslExpandWriteKey").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hBaseTrafficKey.toLong(), address(phWriteKey), address(pParameterList), dwFlags.toInt())

fun SslExpandWriteKey(hSslProvider: ULong, hBaseTrafficKey: ULong, phWriteKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandWriteKey(hSslProvider, hBaseTrafficKey, phWriteKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExpandExporterMasterKey(hSslProvider: ULong, hBaseKey: ULong, hHashValue: ULong, phExporterMasterKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 463, "ncrypt.dll", "SslExpandExporterMasterKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hBaseKey.toLong(), hHashValue.toLong(), address(phExporterMasterKey), address(pParameterList), dwFlags.toInt())

fun SslExpandExporterMasterKey(hSslProvider: ULong, hBaseKey: ULong, hHashValue: ULong, phExporterMasterKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandExporterMasterKey(hSslProvider, hBaseKey, hHashValue, phExporterMasterKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExpandResumptionMasterKey(hSslProvider: ULong, hMasterKey: ULong, hHashValue: ULong, phResumptionMasterKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 464, "ncrypt.dll", "SslExpandResumptionMasterKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hMasterKey.toLong(), hHashValue.toLong(), address(phResumptionMasterKey), address(pParameterList), dwFlags.toInt())

fun SslExpandResumptionMasterKey(hSslProvider: ULong, hMasterKey: ULong, hHashValue: ULong, phResumptionMasterKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandResumptionMasterKey(hSslProvider, hMasterKey, hHashValue, phResumptionMasterKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslDuplicateTranscriptHash(hSslProvider: ULong, hTranscriptHash: ULong, phTranscriptHash: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 465, "ncrypt.dll", "SslDuplicateTranscriptHash").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hTranscriptHash.toLong(), address(phTranscriptHash), dwFlags.toInt())

fun SslDuplicateTranscriptHash(hSslProvider: ULong, hTranscriptHash: ULong, phTranscriptHash: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslDuplicateTranscriptHash(hSslProvider, hTranscriptHash, phTranscriptHash?.getPointer(this), dwFlags) }

fun SslExpandBinderKey(hSslProvider: ULong, hEarlyKey: ULong, phBinderKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 466, "ncrypt.dll", "SslExpandBinderKey").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hEarlyKey.toLong(), address(phBinderKey), address(pParameterList), dwFlags.toInt())

fun SslExpandBinderKey(hSslProvider: ULong, hEarlyKey: ULong, phBinderKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandBinderKey(hSslProvider, hEarlyKey, phBinderKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun SslExpandPreSharedKey(hSslProvider: ULong, hResumptionMasterKey: ULong, pbTicketNonce: CPointer<*>?, cbTicketNonce: UInt, phPreSharedKey: CPointer<*>?, pParameterList: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 467, "ncrypt.dll", "SslExpandPreSharedKey").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(hSslProvider.toLong(), hResumptionMasterKey.toLong(), address(pbTicketNonce), cbTicketNonce.toInt(), address(phPreSharedKey), address(pParameterList), dwFlags.toInt())

fun SslExpandPreSharedKey(hSslProvider: ULong, hResumptionMasterKey: ULong, pbTicketNonce: CValuesRef<*>?, cbTicketNonce: UInt, phPreSharedKey: CValuesRef<*>?, pParameterList: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SslExpandPreSharedKey(hSslProvider, hResumptionMasterKey, pbTicketNonce?.getPointer(this), cbTicketNonce, phPreSharedKey?.getPointer(this), pParameterList?.getPointer(this), dwFlags) }

fun GetSChannelInterface(pszProviderName: CPointer<*>?, ppFunctionTable: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 468, "ncrypt.dll", "GetSChannelInterface").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszProviderName), address(ppFunctionTable), dwFlags.toInt())

fun GetSChannelInterface(pszProviderName: CValuesRef<*>?, ppFunctionTable: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetSChannelInterface(pszProviderName?.getPointer(this), ppFunctionTable?.getPointer(this), dwFlags) }

fun SslIncrementProviderReferenceCount(hSslProvider: ULong): Int = proc(procs, 469, "ncrypt.dll", "SslIncrementProviderReferenceCount").toCPointer<CFunction<(Long) -> Int>>()!!(hSslProvider.toLong())

fun SslDecrementProviderReferenceCount(hSslProvider: ULong): Int = proc(procs, 470, "ncrypt.dll", "SslDecrementProviderReferenceCount").toCPointer<CFunction<(Long) -> Int>>()!!(hSslProvider.toLong())

typealias BCRYPTGENRANDOM_FLAGS = UInt

const val BCRYPT_RNG_USE_ENTROPY_IN_BUFFER: UInt = 0x1u

const val BCRYPT_USE_SYSTEM_PREFERRED_RNG: UInt = 0x2u

class BCRYPT_ALGORITHM_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias BCRYPT_ALG_HANDLE = COpaquePointer?

class BCRYPT_ASYMMETRIC_ENCRYPTION_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GenerateKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FinalizeKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Encrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Decrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ImportKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var DestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var SignHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class BCRYPT_AUTHENTICATED_CIPHER_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwInfoVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbNonce: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbNonce: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbAuthData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbTag: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pbMacContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbMacContext: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var cbAAD: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cbData: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class BCRYPT_CIPHER_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GenerateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Encrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Decrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ImportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DuplicateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var DestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class BCRYPT_DH_KEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias BCRYPT_DH_KEY_BLOB_MAGIC = UInt

const val BCRYPT_DH_PUBLIC_MAGIC: UInt = 0x42504844u

const val BCRYPT_DH_PRIVATE_MAGIC: UInt = 0x56504844u

class BCRYPT_DH_PARAMETER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMagic: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class BCRYPT_DSA_KEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Count: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val Seed: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val q: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class BCRYPT_DSA_KEY_BLOB_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hashAlgorithm: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var standardVersion: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbSeedLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbGroupSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Count: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

typealias BCRYPT_DSA_MAGIC = UInt

const val BCRYPT_DSA_PUBLIC_MAGIC: UInt = 0x42505344u

const val BCRYPT_DSA_PRIVATE_MAGIC: UInt = 0x56505344u

class BCRYPT_DSA_PARAMETER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var cbLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMagic: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Count: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Seed: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val q: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class BCRYPT_DSA_PARAMETER_HEADER_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var cbLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMagic: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hashAlgorithm: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var standardVersion: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbSeedLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbGroupSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Count: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class BCRYPT_ECCFULLKEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCurveType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwCurveGenerationAlgId: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbFieldLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbSubgroupOrder: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbCofactor: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbSeed: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class BCRYPT_ECCKEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class BCRYPT_ECC_CURVE_NAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwEccCurveNames: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEccCurveNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BCRYPT_ECC_PARAMETER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCurveType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwCurveGenerationAlgId: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbFieldLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbSubgroupOrder: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbCofactor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbSeed: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias BCRYPT_FLAGS = UInt

const val BCRYPT_BLOCK_PADDING: UInt = 0x1u

const val BCRYPT_PAD_NONE: UInt = 0x1u

const val BCRYPT_PAD_OAEP: UInt = 0x4u

const val BCRYPT_PAD_PKCS1: UInt = 0x2u

const val BCRYPT_PAD_PSS: UInt = 0x8u

typealias BCRYPT_HANDLE = COpaquePointer?

class BCRYPT_HASH_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CreateHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var HashData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var FinishHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var DuplicateHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DestroyHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var CreateMultiHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ProcessMultiOperations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

typealias BCRYPT_HASH_HANDLE = COpaquePointer?

typealias BCRYPT_HASH_OPERATION_TYPE = Int

const val BCRYPT_HASH_OPERATION_HASH_DATA: Int = 1

const val BCRYPT_HASH_OPERATION_FINISH_HASH: Int = 2

typealias BCRYPT_INTERFACE = UInt

const val BCRYPT_ASYMMETRIC_ENCRYPTION_INTERFACE: UInt = 0x3u

const val BCRYPT_CIPHER_INTERFACE: UInt = 0x1u

const val BCRYPT_HASH_INTERFACE: UInt = 0x2u

const val BCRYPT_RNG_INTERFACE: UInt = 0x6u

const val BCRYPT_SECRET_AGREEMENT_INTERFACE: UInt = 0x4u

const val BCRYPT_SIGNATURE_INTERFACE: UInt = 0x5u

const val NCRYPT_KEY_STORAGE_INTERFACE: UInt = 0x10001u

const val NCRYPT_SCHANNEL_INTERFACE: UInt = 0x10002u

const val NCRYPT_SCHANNEL_SIGNATURE_INTERFACE: UInt = 0x10003u

class BCRYPT_INTERFACE_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var MajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class BCRYPT_KEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class BCRYPT_KEY_DATA_BLOB_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbKeyData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class BCRYPT_KEY_DERIVATION_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GenerateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var KeyDerivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ImportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DuplicateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias BCRYPT_KEY_HANDLE = COpaquePointer?

class BCRYPT_KEY_LENGTHS_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwMinLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMaxLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwIncrement: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class BCRYPT_MULTI_HASH_OPERATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var iHash: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hashOperation: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pbBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbBuffer: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class BCRYPT_MULTI_OBJECT_LENGTH_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbPerObject: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbPerElement: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias BCRYPT_MULTI_OPERATION_TYPE = Int

const val BCRYPT_OPERATION_TYPE_HASH: Int = 1

class BCRYPT_OAEP_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pbLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbLabel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class BCRYPT_OID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbOID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BCRYPT_OID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwOIDCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pOIDs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias BCRYPT_OPEN_ALGORITHM_PROVIDER_FLAGS = UInt

const val BCRYPT_ALG_HANDLE_HMAC_FLAG: UInt = 0x8u

const val BCRYPT_PROV_DISPATCH: UInt = 0x1u

const val BCRYPT_HASH_REUSABLE_FLAG: UInt = 0x20u

typealias BCRYPT_OPERATION = UInt

const val BCRYPT_CIPHER_OPERATION: UInt = 0x1u

const val BCRYPT_HASH_OPERATION: UInt = 0x2u

const val BCRYPT_ASYMMETRIC_ENCRYPTION_OPERATION: UInt = 0x4u

const val BCRYPT_SECRET_AGREEMENT_OPERATION: UInt = 0x8u

const val BCRYPT_SIGNATURE_OPERATION: UInt = 0x10u

const val BCRYPT_RNG_OPERATION: UInt = 0x20u

class BCRYPT_PARAMETER_SET_KEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbParameterSet: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class BCRYPT_PARAMETER_SET_NAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwParameterSetNames: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppszParameterSetNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BCRYPT_PKCS11_RSA_AES_WRAP_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbPaddingAlgId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbPaddingLabel: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class BCRYPT_PKCS1_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pszAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class BCRYPT_PQDSA_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pbCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbCtx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszPrehashAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class BCRYPT_PROVIDER_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pszProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class BCRYPT_PSS_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbSalt: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias BCRYPT_QUERY_PROVIDER_MODE = UInt

const val CRYPT_ANY: UInt = 0x4u

const val CRYPT_UM: UInt = 0x1u

const val CRYPT_KM: UInt = 0x2u

const val CRYPT_MM: UInt = 0x3u

typealias BCRYPT_RESOLVE_PROVIDERS_FLAGS = UInt

const val CRYPT_ALL_FUNCTIONS: UInt = 0x1u

const val CRYPT_ALL_PROVIDERS: UInt = 0x2u

class BCRYPT_RNG_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GenRandom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class BCRYPT_RSAKEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BitLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbPublicExp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbModulus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbPrime1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbPrime2: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias BCRYPT_RSAKEY_BLOB_MAGIC = UInt

const val BCRYPT_RSAPUBLIC_MAGIC: UInt = 0x31415352u

const val BCRYPT_RSAPRIVATE_MAGIC: UInt = 0x32415352u

const val BCRYPT_RSAFULLPRIVATE_MAGIC: UInt = 0x33415352u

class BCRYPT_SECRET_AGREEMENT_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SecretAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DeriveKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var DestroySecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var GenerateKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var FinalizeKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ImportKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var DestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias BCRYPT_SECRET_HANDLE = COpaquePointer?

class BCRYPT_SIGNATURE_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CloseAlgorithmProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GenerateKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FinalizeKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SignHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ImportKeyPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var DestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

typealias BCRYPT_TABLE = UInt

const val CRYPT_LOCAL: UInt = 0x1u

const val CRYPT_DOMAIN: UInt = 0x2u

class BCryptBuffer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbBuffer: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BufferType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BCryptBufferDesc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cBuffers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pBuffers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CARD_AUTHENTICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PinId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbPinData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val pbPinData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class CARD_AUTHENTICATE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbSessionPin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cAttemptsRemaining: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val pbSessionPin: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class CARD_CACHE_FILE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var bVersion: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bPinsFreshness: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wContainersFreshness: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wFilesFreshness: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class CARD_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fCertificateCompression: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fKeyGen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CARD_CHANGE_AUTHENTICATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAuthenticatingPinId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbAuthenticatingPinData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwTargetPinId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbTargetData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cRetryCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val pbData: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class CARD_CHANGE_AUTHENTICATOR_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cAttemptsRemaining: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CARD_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(504, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbAtr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbAtr: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwszCardName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnCspAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnCspReAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnCspFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnCspCacheAddFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnCspCacheLookupFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnCspCacheDeleteFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pvCacheContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pfnCspPadData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var hSCardCtx: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var hScard: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var pvVendorSpecific: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pfnCardDeleteContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pfnCardQueryCapabilities: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pfnCardDeleteContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pfnCardCreateContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pfnCardGetContainerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pfnCardAuthenticatePin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var pfnCardGetChallenge: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var pfnCardAuthenticateChallenge: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var pfnCardUnblockPin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var pfnCardChangeAuthenticator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var pfnCardDeauthenticate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var pfnCardCreateDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var pfnCardDeleteDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var pvUnused3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var pvUnused4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var pfnCardCreateFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var pfnCardReadFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var pfnCardWriteFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var pfnCardDeleteFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var pfnCardEnumFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var pfnCardGetFileInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var pfnCardQueryFreeSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var pfnCardQueryKeySizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var pfnCardSignData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var pfnCardRSADecrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var pfnCardConstructDHAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var pfnCardDeriveKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var pfnCardDestroyDHAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
    var pfnCspGetDHAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(344L).value
        set(value) {
            memberAt<COpaquePointerVar>(344L).value = value
        }
    var pfnCardGetChallengeEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
    var pfnCardAuthenticateEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(360L).value
        set(value) {
            memberAt<COpaquePointerVar>(360L).value = value
        }
    var pfnCardChangeAuthenticatorEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(368L).value
        set(value) {
            memberAt<COpaquePointerVar>(368L).value = value
        }
    var pfnCardDeauthenticateEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(376L).value
        set(value) {
            memberAt<COpaquePointerVar>(376L).value = value
        }
    var pfnCardGetContainerProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(384L).value
        set(value) {
            memberAt<COpaquePointerVar>(384L).value = value
        }
    var pfnCardSetContainerProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(392L).value
        set(value) {
            memberAt<COpaquePointerVar>(392L).value = value
        }
    var pfnCardGetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(400L).value
        set(value) {
            memberAt<COpaquePointerVar>(400L).value = value
        }
    var pfnCardSetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(408L).value
        set(value) {
            memberAt<COpaquePointerVar>(408L).value = value
        }
    var pfnCspUnpadData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(416L).value
        set(value) {
            memberAt<COpaquePointerVar>(416L).value = value
        }
    var pfnMDImportSessionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(424L).value
        set(value) {
            memberAt<COpaquePointerVar>(424L).value = value
        }
    var pfnMDEncryptData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(432L).value
        set(value) {
            memberAt<COpaquePointerVar>(432L).value = value
        }
    var pfnCardImportSessionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(440L).value
        set(value) {
            memberAt<COpaquePointerVar>(440L).value = value
        }
    var pfnCardGetSharedKeyHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(448L).value
        set(value) {
            memberAt<COpaquePointerVar>(448L).value = value
        }
    var pfnCardGetAlgorithmProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(456L).value
        set(value) {
            memberAt<COpaquePointerVar>(456L).value = value
        }
    var pfnCardGetKeyProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(464L).value
        set(value) {
            memberAt<COpaquePointerVar>(464L).value = value
        }
    var pfnCardSetKeyProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(472L).value
        set(value) {
            memberAt<COpaquePointerVar>(472L).value = value
        }
    var pfnCardDestroyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(480L).value
        set(value) {
            memberAt<COpaquePointerVar>(480L).value = value
        }
    var pfnCardProcessEncryptedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(488L).value
        set(value) {
            memberAt<COpaquePointerVar>(488L).value = value
        }
    var pfnCardCreateContainerEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(496L).value
        set(value) {
            memberAt<COpaquePointerVar>(496L).value = value
        }
}

class CARD_DERIVE_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszKDF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bSecretAgreementIndex: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var pParameterList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pbDerivedKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbDerivedKey: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pwszAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwKeyLen: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var hKey: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class CARD_DH_AGREEMENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bContainerIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwPublicKey: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pbPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pbReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbReserved: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var bSecretAgreementIndex: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
}

typealias CARD_DIRECTORY_ACCESS_CONDITION = Int

const val InvalidDirAc: Int = 0

const val UserCreateDeleteDirAc: Int = 1

const val AdminCreateDeleteDirAc: Int = 2

class CARD_ENCRYPTED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pbEncryptedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbEncryptedData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CARD_FILE_ACCESS_CONDITION = Int

const val InvalidAc: Int = 0

const val EveryoneReadUserWriteAc: Int = 1

const val UserWriteExecuteAc: Int = 2

const val EveryoneReadAdminWriteAc: Int = 3

const val UnknownAc: Int = 4

const val UserReadWriteAc: Int = 5

const val AdminReadWriteAc: Int = 6

class CARD_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbFileSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AccessCondition: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CARD_FREE_SPACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBytesAvailable: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwKeyContainersAvailable: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxKeyContainers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CARD_IMPORT_KEYPAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bContainerIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PinId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwKeySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbInput: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val pbInput: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class CARD_KEY_SIZES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMinimumBitlen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDefaultBitlen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaximumBitlen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwIncrementalBitlen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CARD_RSA_DECRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bContainerIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pPaddingInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwPaddingType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class CARD_SIGNING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bContainerIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSigningFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var aiHashAlg: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbSignedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbSignedData: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pPaddingInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwPaddingType: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias CASetupProperty = Int

const val ENUM_SETUPPROP_INVALID: Int = -1

const val ENUM_SETUPPROP_CATYPE: Int = 0

const val ENUM_SETUPPROP_CAKEYINFORMATION: Int = 1

const val ENUM_SETUPPROP_INTERACTIVE: Int = 2

const val ENUM_SETUPPROP_CANAME: Int = 3

const val ENUM_SETUPPROP_CADSSUFFIX: Int = 4

const val ENUM_SETUPPROP_VALIDITYPERIOD: Int = 5

const val ENUM_SETUPPROP_VALIDITYPERIODUNIT: Int = 6

const val ENUM_SETUPPROP_EXPIRATIONDATE: Int = 7

const val ENUM_SETUPPROP_PRESERVEDATABASE: Int = 8

const val ENUM_SETUPPROP_DATABASEDIRECTORY: Int = 9

const val ENUM_SETUPPROP_LOGDIRECTORY: Int = 10

const val ENUM_SETUPPROP_SHAREDFOLDER: Int = 11

const val ENUM_SETUPPROP_PARENTCAMACHINE: Int = 12

const val ENUM_SETUPPROP_PARENTCANAME: Int = 13

const val ENUM_SETUPPROP_REQUESTFILE: Int = 14

const val ENUM_SETUPPROP_WEBCAMACHINE: Int = 15

const val ENUM_SETUPPROP_WEBCANAME: Int = 16

val CCertSrvSetup: CValue<GUID> get() = guidOf(0x961f180fu, 0xf55cu, 0x413du, 0xa9b37d2af4d8e42fuL)

val CCertSrvSetupKeyInformation: CValue<GUID> get() = guidOf(0x38373906u, 0x5433u, 0x4633u, 0xb0fb29b7e78262e1uL)

val CCertificateEnrollmentPolicyServerSetup: CValue<GUID> get() = guidOf(0xafe2fa32u, 0x41b1u, 0x459du, 0xa5de49add8a72182uL)

val CCertificateEnrollmentServerSetup: CValue<GUID> get() = guidOf(0x9902f3bcu, 0x88afu, 0x4cf8u, 0xae627140531552b6uL)

typealias CEPSetupProperty = Int

const val ENUM_CEPSETUPPROP_AUTHENTICATION: Int = 0

const val ENUM_CEPSETUPPROP_SSLCERTHASH: Int = 1

const val ENUM_CEPSETUPPROP_URL: Int = 2

const val ENUM_CEPSETUPPROP_KEYBASED_RENEWAL: Int = 3

class CERTIFICATE_CHAIN_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var certCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rawCertificates: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_ACCESS_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszAccessMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val AccessLocation: CERT_ALT_NAME_ENTRY get() = memberAt(8L)
}

class CERT_ALT_NAME_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var pOtherName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwszRfc822Name: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwszDNSName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val DirectoryName: CRYPT_INTEGER_BLOB get() = memberAt(0L)
        var pwszURL: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val IPAddress: CRYPT_INTEGER_BLOB get() = memberAt(0L)
        var pszRegisteredID: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwAltNameChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CERT_ALT_NAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cAltEntry: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgAltEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_AUTHORITY_INFO_ACCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cAccDescr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgAccDescr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_AUTHORITY_KEY_ID2_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val AuthorityCertIssuer: CERT_ALT_NAME_INFO get() = memberAt(16L)
    val AuthorityCertSerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class CERT_AUTHORITY_KEY_ID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val CertIssuer: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    val CertSerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class CERT_BASIC_CONSTRAINTS2_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fCA: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fPathLenConstraint: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwPathLenConstraint: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CERT_BASIC_CONSTRAINTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val SubjectType: CRYPT_BIT_BLOB get() = memberAt(0L)
    var fPathLenConstraint: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwPathLenConstraint: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cSubtreesConstraint: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgSubtreesConstraint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CERT_BIOMETRIC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var dwPredefined: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pszObjId: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwTypeOfBiometricDataChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    val HashedUrl: CERT_HASHED_URL get() = memberAt(16L)
}

typealias CERT_BIOMETRIC_DATA_TYPE = UInt

const val CERT_BIOMETRIC_PREDEFINED_DATA_CHOICE: UInt = 0x1u

const val CERT_BIOMETRIC_OID_DATA_CHOICE: UInt = 0x2u

class CERT_BIOMETRIC_EXT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cBiometricData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgBiometricData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_CHAIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cCerts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var certs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val keyLocatorInfo: CRYPT_KEY_PROV_INFO get() = memberAt(16L)
}

class CERT_CHAIN_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TrustStatus: CERT_TRUST_STATUS get() = memberAt(4L)
    var cChain: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var rgpChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cLowerQualityChainContext: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgpLowerQualityChainContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var fHasRevocationFreshnessTime: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var dwRevocationFreshnessTime: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCreateFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ChainId: GUID get() = memberAt(52L)
}

class CERT_CHAIN_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val TrustStatus: CERT_TRUST_STATUS get() = memberAt(16L)
    var pRevocationInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pIssuanceUsage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pApplicationUsage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszExtendedErrorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CERT_CHAIN_ENGINE_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hRestrictedRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hRestrictedTrust: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hRestrictedOther: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cAdditionalStore: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rghAdditionalStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwUrlRetrievalTimeout: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaximumCachedCertificates: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CycleDetectionModulus: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var hExclusiveRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hExclusiveTrustedPeople: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwExclusiveFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class CERT_CHAIN_FIND_BY_ISSUER_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszUsageIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwAcquirePrivateKeyFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cIssuer: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgIssuer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnFindCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pvFindArg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CERT_CHAIN_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RequestedUsage: CERT_USAGE_MATCH get() = memberAt(8L)
    val RequestedIssuancePolicy: CERT_USAGE_MATCH get() = memberAt(32L)
    var dwUrlRetrievalTimeout: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fCheckRevocationFreshnessTime: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var dwRevocationFreshnessTime: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pftCacheResync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pStrongSignPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwStrongSignFlags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

typealias CERT_CHAIN_POLICY_FLAGS = UInt

const val CERT_CHAIN_POLICY_IGNORE_NOT_TIME_VALID_FLAG: UInt = 0x1u

const val CERT_CHAIN_POLICY_IGNORE_CTL_NOT_TIME_VALID_FLAG: UInt = 0x2u

const val CERT_CHAIN_POLICY_IGNORE_NOT_TIME_NESTED_FLAG: UInt = 0x4u

const val CERT_CHAIN_POLICY_IGNORE_INVALID_BASIC_CONSTRAINTS_FLAG: UInt = 0x8u

const val CERT_CHAIN_POLICY_IGNORE_ALL_NOT_TIME_VALID_FLAGS: UInt = 0x7u

const val CERT_CHAIN_POLICY_ALLOW_UNKNOWN_CA_FLAG: UInt = 0x10u

const val CERT_CHAIN_POLICY_IGNORE_WRONG_USAGE_FLAG: UInt = 0x20u

const val CERT_CHAIN_POLICY_IGNORE_INVALID_NAME_FLAG: UInt = 0x40u

const val CERT_CHAIN_POLICY_IGNORE_INVALID_POLICY_FLAG: UInt = 0x80u

const val CERT_CHAIN_POLICY_IGNORE_END_REV_UNKNOWN_FLAG: UInt = 0x100u

const val CERT_CHAIN_POLICY_IGNORE_CTL_SIGNER_REV_UNKNOWN_FLAG: UInt = 0x200u

const val CERT_CHAIN_POLICY_IGNORE_CA_REV_UNKNOWN_FLAG: UInt = 0x400u

const val CERT_CHAIN_POLICY_IGNORE_ROOT_REV_UNKNOWN_FLAG: UInt = 0x800u

const val CERT_CHAIN_POLICY_IGNORE_ALL_REV_UNKNOWN_FLAGS: UInt = 0xf00u

const val CERT_CHAIN_POLICY_ALLOW_TESTROOT_FLAG: UInt = 0x8000u

const val CERT_CHAIN_POLICY_TRUST_TESTROOT_FLAG: UInt = 0x4000u

const val CERT_CHAIN_POLICY_IGNORE_NOT_SUPPORTED_CRITICAL_EXT_FLAG: UInt = 0x2000u

const val CERT_CHAIN_POLICY_IGNORE_PEER_TRUST_FLAG: UInt = 0x1000u

const val CERT_CHAIN_POLICY_IGNORE_WEAK_SIGNATURE_FLAG: UInt = 0x8000000u

const val BASIC_CONSTRAINTS_CERT_CHAIN_POLICY_CA_FLAG: UInt = 0x80000000u

const val BASIC_CONSTRAINTS_CERT_CHAIN_POLICY_END_ENTITY_FLAG: UInt = 0x40000000u

const val MICROSOFT_ROOT_CERT_CHAIN_POLICY_ENABLE_TEST_ROOT_FLAG: UInt = 0x10000u

const val MICROSOFT_ROOT_CERT_CHAIN_POLICY_CHECK_APPLICATION_ROOT_FLAG: UInt = 0x20000u

const val MICROSOFT_ROOT_CERT_CHAIN_POLICY_DISABLE_FLIGHT_ROOT_FLAG: UInt = 0x40000u

class CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvExtraPolicyPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lChainIndex: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lElementIndex: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pvExtraPolicyStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwCertEncodingType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCertEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCertEncoded: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCertInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CERT_CONTROL_STORE_FLAGS = UInt

const val CERT_STORE_CTRL_COMMIT_FORCE_FLAG: UInt = 0x1u

const val CERT_STORE_CTRL_COMMIT_CLEAR_FLAG: UInt = 0x2u

const val CERT_STORE_CTRL_INHIBIT_DUPLICATE_HANDLE_FLAG: UInt = 0x1u

class CERT_CREATE_CONTEXT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pvFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnSort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pvSort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CERT_CREATE_SELFSIGN_FLAGS = UInt

const val CERT_CREATE_SELFSIGN_NO_KEY_INFO: UInt = 0x2u

const val CERT_CREATE_SELFSIGN_NO_SIGN: UInt = 0x1u

class CERT_CRL_CONTEXT_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pCertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pCrlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_DH_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val p: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val g: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CERT_DSS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val p: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val q: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    val g: CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class CERT_ECC_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val r: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val s: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CERT_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fCritical: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CERT_EXTENSIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cExtension: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CERT_FIND_CHAIN_IN_STORE_FLAGS = UInt

const val CERT_CHAIN_FIND_BY_ISSUER_COMPARE_KEY_FLAG: UInt = 0x1u

const val CERT_CHAIN_FIND_BY_ISSUER_COMPLEX_CHAIN_FLAG: UInt = 0x2u

const val CERT_CHAIN_FIND_BY_ISSUER_CACHE_ONLY_FLAG: UInt = 0x8000u

const val CERT_CHAIN_FIND_BY_ISSUER_CACHE_ONLY_URL_FLAG: UInt = 0x4u

const val CERT_CHAIN_FIND_BY_ISSUER_LOCAL_MACHINE_FLAG: UInt = 0x8u

const val CERT_CHAIN_FIND_BY_ISSUER_NO_KEY_FLAG: UInt = 0x4000u

typealias CERT_FIND_FLAGS = UInt

const val CERT_FIND_ANY: UInt = 0x0u

const val CERT_FIND_CERT_ID: UInt = 0x100000u

const val CERT_FIND_CTL_USAGE: UInt = 0xa0000u

const val CERT_FIND_ENHKEY_USAGE: UInt = 0xa0000u

const val CERT_FIND_EXISTING: UInt = 0xd0000u

const val CERT_FIND_HASH: UInt = 0x10000u

const val CERT_FIND_HAS_PRIVATE_KEY: UInt = 0x150000u

const val CERT_FIND_ISSUER_ATTR: UInt = 0x30004u

const val CERT_FIND_ISSUER_NAME: UInt = 0x20004u

const val CERT_FIND_ISSUER_OF: UInt = 0xc0000u

const val CERT_FIND_ISSUER_STR: UInt = 0x80004u

const val CERT_FIND_KEY_IDENTIFIER: UInt = 0xf0000u

const val CERT_FIND_KEY_SPEC: UInt = 0x90000u

const val CERT_FIND_MD5_HASH: UInt = 0x40000u

const val CERT_FIND_PROPERTY: UInt = 0x50000u

const val CERT_FIND_PUBLIC_KEY: UInt = 0x60000u

const val CERT_FIND_SHA1_HASH: UInt = 0x10000u

const val CERT_FIND_SIGNATURE_HASH: UInt = 0xe0000u

const val CERT_FIND_SUBJECT_ATTR: UInt = 0x30007u

const val CERT_FIND_SUBJECT_CERT: UInt = 0xb0000u

const val CERT_FIND_SUBJECT_NAME: UInt = 0x20007u

const val CERT_FIND_SUBJECT_STR: UInt = 0x80007u

const val CERT_FIND_CROSS_CERT_DIST_POINTS: UInt = 0x110000u

const val CERT_FIND_PUBKEY_MD5_HASH: UInt = 0x120000u

const val CERT_FIND_SHA256_HASH: UInt = 0x160000u

const val CERT_FIND_SHA1_SHA256_HASH: UInt = 0x170000u

const val CERT_FIND_SUBJECT_STR_A: UInt = 0x70007u

const val CERT_FIND_SUBJECT_STR_W: UInt = 0x80007u

const val CERT_FIND_ISSUER_STR_A: UInt = 0x70004u

const val CERT_FIND_ISSUER_STR_W: UInt = 0x80004u

const val CERT_FIND_SUBJECT_INFO_ACCESS: UInt = 0x130000u

const val CERT_FIND_HASH_STR: UInt = 0x140000u

const val CERT_FIND_OPTIONAL_ENHKEY_USAGE_FLAG: UInt = 0x1u

const val CERT_FIND_EXT_ONLY_ENHKEY_USAGE_FLAG: UInt = 0x2u

const val CERT_FIND_PROP_ONLY_ENHKEY_USAGE_FLAG: UInt = 0x4u

const val CERT_FIND_NO_ENHKEY_USAGE_FLAG: UInt = 0x8u

const val CERT_FIND_OR_ENHKEY_USAGE_FLAG: UInt = 0x10u

const val CERT_FIND_VALID_ENHKEY_USAGE_FLAG: UInt = 0x20u

const val CERT_FIND_OPTIONAL_CTL_USAGE_FLAG: UInt = 0x1u

const val CERT_FIND_EXT_ONLY_CTL_USAGE_FLAG: UInt = 0x2u

const val CERT_FIND_PROP_ONLY_CTL_USAGE_FLAG: UInt = 0x4u

const val CERT_FIND_NO_CTL_USAGE_FLAG: UInt = 0x8u

const val CERT_FIND_OR_CTL_USAGE_FLAG: UInt = 0x10u

const val CERT_FIND_VALID_CTL_USAGE_FLAG: UInt = 0x20u

typealias CERT_FIND_TYPE = UInt

const val CTL_FIND_ANY: UInt = 0x0u

const val CTL_FIND_SHA1_HASH: UInt = 0x1u

const val CTL_FIND_MD5_HASH: UInt = 0x2u

const val CTL_FIND_USAGE: UInt = 0x3u

const val CTL_FIND_SAME_USAGE_FLAG: UInt = 0x1u

const val CTL_FIND_EXISTING: UInt = 0x5u

const val CTL_FIND_SUBJECT: UInt = 0x4u

class CERT_FORTEZZA_DATA_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val SerialNumber: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var CertIndex: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val CertLabel: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class CERT_GENERAL_SUBTREE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: CERT_ALT_NAME_ENTRY get() = memberAt(0L)
    var dwMinimum: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fMaximum: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwMaximum: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class CERT_HASHED_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val Hash: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    var pwszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CERT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val IssuerSerialNumber: CERT_ISSUER_SERIAL_NUMBER get() = memberAt(0L)
        val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
        val HashId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    }

    var dwIdChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CERT_ID_OPTION = UInt

const val CERT_ID_ISSUER_SERIAL_NUMBER: UInt = 0x1u

const val CERT_ID_KEY_IDENTIFIER: UInt = 0x2u

const val CERT_ID_SHA1_HASH: UInt = 0x3u

class CERT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    val SignatureAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(24L)
    val Issuer: CRYPT_INTEGER_BLOB get() = memberAt(48L)
    val NotBefore: platform.windows.FILETIME get() = memberAt(64L)
    val NotAfter: platform.windows.FILETIME get() = memberAt(72L)
    val Subject: CRYPT_INTEGER_BLOB get() = memberAt(80L)
    val SubjectPublicKeyInfo: CERT_PUBLIC_KEY_INFO get() = memberAt(96L)
    val IssuerUniqueId: CRYPT_BIT_BLOB get() = memberAt(144L)
    val SubjectUniqueId: CRYPT_BIT_BLOB get() = memberAt(168L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
}

class CERT_ISSUER_SERIAL_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Issuer: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CERT_KEYGEN_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SubjectPublicKeyInfo: CERT_PUBLIC_KEY_INFO get() = memberAt(8L)
    var pwszChallengeString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CERT_KEY_ATTRIBUTES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val IntendedKeyUsage: CRYPT_BIT_BLOB get() = memberAt(16L)
    var pPrivateKeyUsagePeriod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CERT_KEY_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias CERT_KEY_SPEC = UInt

const val AT_KEYEXCHANGE: UInt = 0x1u

const val AT_SIGNATURE: UInt = 0x2u

const val CERT_NCRYPT_KEY_SPEC: UInt = 0xffffffffu

class CERT_KEY_USAGE_RESTRICTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cCertPolicyId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgCertPolicyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val RestrictedKeyUsage: CRYPT_BIT_BLOB get() = memberAt(16L)
}

class CERT_LDAP_STORE_OPENED_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pvLdapSessionHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszLdapUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_LOGOTYPE_AUDIO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val LogotypeDetails: CERT_LOGOTYPE_DETAILS get() = memberAt(0L)
    var pLogotypeAudioInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CERT_LOGOTYPE_AUDIO_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwFileSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPlayTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwChannels: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSampleRate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwszLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CERT_LOGOTYPE_CHOICE = UInt

const val CERT_LOGOTYPE_NO_IMAGE_RESOLUTION_CHOICE: UInt = 0x0u

const val CERT_LOGOTYPE_BITS_IMAGE_RESOLUTION_CHOICE: UInt = 0x1u

const val CERT_LOGOTYPE_TABLE_SIZE_IMAGE_RESOLUTION_CHOICE: UInt = 0x2u

class CERT_LOGOTYPE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cLogotypeImage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgLogotypeImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cLogotypeAudio: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgLogotypeAudio: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CERT_LOGOTYPE_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszMimeType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cHashedUrl: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgHashedUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_LOGOTYPE_EXT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cCommunityLogo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgCommunityLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pIssuerLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pSubjectLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cOtherLogo: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgOtherLogo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CERT_LOGOTYPE_IMAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val LogotypeDetails: CERT_LOGOTYPE_DETAILS get() = memberAt(0L)
    var pLogotypeImageInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CERT_LOGOTYPE_IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwNumBits: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwTableSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var dwLogotypeImageInfoChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFileSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwXSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwYSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwLogotypeImageResolutionChoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    var pwszLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias CERT_LOGOTYPE_IMAGE_INFO_TYPE = UInt

const val CERT_LOGOTYPE_GRAY_SCALE_IMAGE_INFO_CHOICE: UInt = 0x1u

const val CERT_LOGOTYPE_COLOR_IMAGE_INFO_CHOICE: UInt = 0x2u

class CERT_LOGOTYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pLogotypeDirectInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pLogotypeIndirectInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwLogotypeInfoChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CERT_LOGOTYPE_OPTION = UInt

const val CERT_LOGOTYPE_DIRECT_INFO_CHOICE: UInt = 0x1u

const val CERT_LOGOTYPE_INDIRECT_INFO_CHOICE: UInt = 0x2u

class CERT_LOGOTYPE_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cHashedUrl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgHashedUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_NAME_CONSTRAINTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cPermittedSubtree: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgPermittedSubtree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cExcludedSubtree: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgExcludedSubtree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CERT_NAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cRDN: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgRDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_NAME_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwValueType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

typealias CERT_OPEN_STORE_FLAGS = UInt

const val CERT_STORE_BACKUP_RESTORE_FLAG: UInt = 0x800u

const val CERT_STORE_CREATE_NEW_FLAG: UInt = 0x2000u

const val CERT_STORE_DEFER_CLOSE_UNTIL_LAST_FREE_FLAG: UInt = 0x4u

const val CERT_STORE_DELETE_FLAG: UInt = 0x10u

const val CERT_STORE_ENUM_ARCHIVED_FLAG: UInt = 0x200u

const val CERT_STORE_MAXIMUM_ALLOWED_FLAG: UInt = 0x1000u

const val CERT_STORE_NO_CRYPT_RELEASE_FLAG: UInt = 0x1u

const val CERT_STORE_OPEN_EXISTING_FLAG: UInt = 0x4000u

const val CERT_STORE_READONLY_FLAG: UInt = 0x8000u

const val CERT_STORE_SET_LOCALIZED_NAME_FLAG: UInt = 0x2u

const val CERT_STORE_SHARE_CONTEXT_FLAG: UInt = 0x80u

const val CERT_STORE_UPDATE_KEYID_FLAG: UInt = 0x400u

class CERT_OR_CRL_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbEncoded: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_OR_CRL_BUNDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cItem: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_OTHER_LOGOTYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val LogotypeInfo: CERT_LOGOTYPE_INFO get() = memberAt(8L)
}

class CERT_OTHER_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CERT_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Forward: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val Reverse: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CERT_PHYSICAL_STORE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszOpenStoreProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwOpenEncodingType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOpenFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val OpenParameters: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwPriority: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class CERT_POLICIES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cPolicyInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgPolicyInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_POLICY95_QUALIFIER1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszPracticesReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszNoticeIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszNSINoticeIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cCPSURLs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgCPSURLs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CERT_POLICY_CONSTRAINTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var fRequireExplicitPolicy: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwRequireExplicitPolicySkipCerts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fInhibitPolicyMapping: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwInhibitPolicyMappingSkipCerts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CERT_POLICY_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCertPolicyElementId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszCertPolicyElementId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_POLICY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszPolicyIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cPolicyQualifier: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgPolicyQualifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_POLICY_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszIssuerDomainPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSubjectDomainPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_POLICY_MAPPINGS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cPolicyMapping: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgPolicyMapping: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_POLICY_QUALIFIER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszPolicyQualifierId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Qualifier: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CERT_POLICY_QUALIFIER_NOTICE_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszOrganization: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cNoticeNumbers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgNoticeNumbers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_POLICY_QUALIFIER_USER_NOTICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNoticeReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDisplayText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_PRIVATE_KEY_VALIDITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val NotBefore: platform.windows.FILETIME get() = memberAt(0L)
    val NotAfter: platform.windows.FILETIME get() = memberAt(8L)
}

class CERT_PUBLIC_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Algorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val PublicKey: CRYPT_BIT_BLOB get() = memberAt(24L)
}

class CERT_QC_STATEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszStatementId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val StatementInfo: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CERT_QC_STATEMENTS_EXT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cStatement: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgStatement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CERT_QUERY_CONTENT_TYPE = UInt

const val CERT_QUERY_CONTENT_CERT: UInt = 0x1u

const val CERT_QUERY_CONTENT_CTL: UInt = 0x2u

const val CERT_QUERY_CONTENT_CRL: UInt = 0x3u

const val CERT_QUERY_CONTENT_SERIALIZED_STORE: UInt = 0x4u

const val CERT_QUERY_CONTENT_SERIALIZED_CERT: UInt = 0x5u

const val CERT_QUERY_CONTENT_SERIALIZED_CTL: UInt = 0x6u

const val CERT_QUERY_CONTENT_SERIALIZED_CRL: UInt = 0x7u

const val CERT_QUERY_CONTENT_PKCS7_SIGNED: UInt = 0x8u

const val CERT_QUERY_CONTENT_PKCS7_UNSIGNED: UInt = 0x9u

const val CERT_QUERY_CONTENT_PKCS7_SIGNED_EMBED: UInt = 0xau

const val CERT_QUERY_CONTENT_PKCS10: UInt = 0xbu

const val CERT_QUERY_CONTENT_PFX: UInt = 0xcu

const val CERT_QUERY_CONTENT_CERT_PAIR: UInt = 0xdu

const val CERT_QUERY_CONTENT_PFX_AND_LOAD: UInt = 0xeu

typealias CERT_QUERY_CONTENT_TYPE_FLAGS = UInt

const val CERT_QUERY_CONTENT_FLAG_CERT: UInt = 0x2u

const val CERT_QUERY_CONTENT_FLAG_CTL: UInt = 0x4u

const val CERT_QUERY_CONTENT_FLAG_CRL: UInt = 0x8u

const val CERT_QUERY_CONTENT_FLAG_SERIALIZED_STORE: UInt = 0x10u

const val CERT_QUERY_CONTENT_FLAG_SERIALIZED_CERT: UInt = 0x20u

const val CERT_QUERY_CONTENT_FLAG_SERIALIZED_CTL: UInt = 0x40u

const val CERT_QUERY_CONTENT_FLAG_SERIALIZED_CRL: UInt = 0x80u

const val CERT_QUERY_CONTENT_FLAG_PKCS7_SIGNED: UInt = 0x100u

const val CERT_QUERY_CONTENT_FLAG_PKCS7_UNSIGNED: UInt = 0x200u

const val CERT_QUERY_CONTENT_FLAG_PKCS7_SIGNED_EMBED: UInt = 0x400u

const val CERT_QUERY_CONTENT_FLAG_PKCS10: UInt = 0x800u

const val CERT_QUERY_CONTENT_FLAG_PFX: UInt = 0x1000u

const val CERT_QUERY_CONTENT_FLAG_CERT_PAIR: UInt = 0x2000u

const val CERT_QUERY_CONTENT_FLAG_PFX_AND_LOAD: UInt = 0x4000u

const val CERT_QUERY_CONTENT_FLAG_ALL: UInt = 0x3ffeu

const val CERT_QUERY_CONTENT_FLAG_ALL_ISSUER_CERT: UInt = 0x332u

typealias CERT_QUERY_ENCODING_TYPE = UInt

const val X509_ASN_ENCODING: UInt = 0x1u

const val PKCS_7_ASN_ENCODING: UInt = 0x10000u

typealias CERT_QUERY_FORMAT_TYPE = UInt

const val CERT_QUERY_FORMAT_BINARY: UInt = 0x1u

const val CERT_QUERY_FORMAT_BASE64_ENCODED: UInt = 0x2u

const val CERT_QUERY_FORMAT_ASN_ASCII_HEX_ENCODED: UInt = 0x3u

typealias CERT_QUERY_FORMAT_TYPE_FLAGS = UInt

const val CERT_QUERY_FORMAT_FLAG_BINARY: UInt = 0x2u

const val CERT_QUERY_FORMAT_FLAG_BASE64_ENCODED: UInt = 0x4u

const val CERT_QUERY_FORMAT_FLAG_ASN_ASCII_HEX_ENCODED: UInt = 0x8u

const val CERT_QUERY_FORMAT_FLAG_ALL: UInt = 0xeu

typealias CERT_QUERY_OBJECT_TYPE = UInt

const val CERT_QUERY_OBJECT_FILE: UInt = 0x1u

const val CERT_QUERY_OBJECT_BLOB: UInt = 0x2u

class CERT_RDN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cRDNAttr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgRDNAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_RDN_ATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

typealias CERT_RDN_ATTR_VALUE_TYPE = Int

const val CERT_RDN_ANY_TYPE: Int = 0

const val CERT_RDN_NUMERIC_STRING: Int = 3

const val CERT_RDN_PRINTABLE_STRING: Int = 4

const val CERT_RDN_T61_STRING: Int = 5

const val CERT_RDN_VIDEOTEX_STRING: Int = 6

const val CERT_RDN_IA5_STRING: Int = 7

const val CERT_RDN_GRAPHIC_STRING: Int = 8

const val CERT_RDN_ISO646_STRING: Int = 9

const val CERT_RDN_GENERAL_STRING: Int = 10

const val CERT_RDN_INT4_STRING: Int = 11

const val CERT_RDN_UNICODE_STRING: Int = 12

const val CERT_RDN_BMP_STRING: Int = 12

const val CERT_RDN_ENCODED_BLOB: Int = 1

const val CERT_RDN_OCTET_STRING: Int = 2

const val CERT_RDN_TELETEX_STRING: Int = 5

const val CERT_RDN_UNIVERSAL_STRING: Int = 11

const val CERT_RDN_UTF8_STRING: Int = 13

const val CERT_RDN_VISIBLE_STRING: Int = 9

class CERT_REGISTRY_STORE_CLIENT_GPT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hKeyBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszRegPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_REGISTRY_STORE_ROAMING_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszStoreDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CERT_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Subject: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    val SubjectPublicKeyInfo: CERT_PUBLIC_KEY_INFO get() = memberAt(24L)
    var cAttribute: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var rgAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CERT_REVOCATION_CHAIN_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hChainEngine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hAdditionalStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwChainFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwUrlRetrievalTimeout: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pftCurrentTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pftCacheResync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbMaxUrlRetrievalByteCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class CERT_REVOCATION_CRL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pBaseCrlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDeltaCrlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pCrlEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fDeltaCrlEntry: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class CERT_REVOCATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRevocationResult: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszRevocationOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pvOidSpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fHasFreshnessTime: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwFreshnessTime: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pCrlInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CERT_REVOCATION_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pIssuerCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cCertStore: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hCrlStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pftTimeToUse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CERT_REVOCATION_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReason: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fHasFreshnessTime: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwFreshnessTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias CERT_REVOCATION_STATUS_REASON = UInt

const val CRL_REASON_UNSPECIFIED: UInt = 0x0u

const val CRL_REASON_KEY_COMPROMISE: UInt = 0x1u

const val CRL_REASON_CA_COMPROMISE: UInt = 0x2u

const val CRL_REASON_AFFILIATION_CHANGED: UInt = 0x3u

const val CRL_REASON_SUPERSEDED: UInt = 0x4u

const val CRL_REASON_CESSATION_OF_OPERATION: UInt = 0x5u

const val CRL_REASON_CERTIFICATE_HOLD: UInt = 0x6u

const val CRL_REASON_REMOVE_FROM_CRL: UInt = 0x8u

typealias CERT_ROOT_PROGRAM_FLAGS = UInt

const val CERT_ROOT_PROGRAM_FLAG_LSC: UInt = 0x40u

const val CERT_ROOT_PROGRAM_FLAG_ORG: UInt = 0x80u

const val CERT_ROOT_PROGRAM_FLAG_SUBJECT_LOGO: UInt = 0x20u

class CERT_SELECT_CHAIN_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hChainEngine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hAdditionalStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pChainPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class CERT_SELECT_CRITERIA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cPara: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ppPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CERT_SELECT_CRITERIA_TYPE = UInt

const val CERT_SELECT_BY_ENHKEY_USAGE: UInt = 0x1u

const val CERT_SELECT_BY_KEY_USAGE: UInt = 0x2u

const val CERT_SELECT_BY_POLICY_OID: UInt = 0x3u

const val CERT_SELECT_BY_PROV_NAME: UInt = 0x4u

const val CERT_SELECT_BY_EXTENSION: UInt = 0x5u

const val CERT_SELECT_BY_SUBJECT_HOST_NAME: UInt = 0x6u

const val CERT_SELECT_BY_ISSUER_ATTR: UInt = 0x7u

const val CERT_SELECT_BY_SUBJECT_ATTR: UInt = 0x8u

const val CERT_SELECT_BY_ISSUER_NAME: UInt = 0x9u

const val CERT_SELECT_BY_PUBLIC_KEY: UInt = 0xau

const val CERT_SELECT_BY_TLS_SIGNATURES: UInt = 0xbu

class CERT_SERVER_OCSP_RESPONSE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbEncodedOcspResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbEncodedOcspResponse: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CERT_SERVER_OCSP_RESPONSE_OPEN_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pcbUsedSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszOcspDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnUpdateCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pvUpdateCallbackArg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CERT_SIGNED_CONTENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val ToBeSigned: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val SignatureAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    val Signature: CRYPT_BIT_BLOB get() = memberAt(40L)
}

class CERT_SIMPLE_CHAIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TrustStatus: CERT_TRUST_STATUS get() = memberAt(4L)
    var cElement: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var rgpElement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pTrustListInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fHasRevocationFreshnessTime: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var dwRevocationFreshnessTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class CERT_STORE_PROV_FIND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgAndCertEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFindFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFindType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pvFindPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CERT_STORE_PROV_FLAGS = UInt

const val CERT_STORE_PROV_EXTERNAL_FLAG: UInt = 0x1u

const val CERT_STORE_PROV_DELETED_FLAG: UInt = 0x2u

const val CERT_STORE_PROV_NO_PERSIST_FLAG: UInt = 0x4u

const val CERT_STORE_PROV_SYSTEM_STORE_FLAG: UInt = 0x8u

const val CERT_STORE_PROV_LM_SYSTEM_STORE_FLAG: UInt = 0x10u

class CERT_STORE_PROV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cStoreProvFunc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgpvStoreProvFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hStoreProv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwStoreProvFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hStoreProvFuncAddr2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CERT_STORE_SAVE_AS = UInt

const val CERT_STORE_SAVE_AS_PKCS7: UInt = 0x2u

const val CERT_STORE_SAVE_AS_STORE: UInt = 0x1u

typealias CERT_STORE_SAVE_TO = UInt

const val CERT_STORE_SAVE_TO_FILE: UInt = 0x1u

const val CERT_STORE_SAVE_TO_FILENAME: UInt = 0x4u

const val CERT_STORE_SAVE_TO_FILENAME_A: UInt = 0x3u

const val CERT_STORE_SAVE_TO_FILENAME_W: UInt = 0x4u

const val CERT_STORE_SAVE_TO_MEMORY: UInt = 0x2u

typealias CERT_STRING_TYPE = UInt

const val CERT_SIMPLE_NAME_STR: UInt = 0x1u

const val CERT_OID_NAME_STR: UInt = 0x2u

const val CERT_X500_NAME_STR: UInt = 0x3u

typealias CERT_STRONG_SIGN_FLAGS = UInt

const val CERT_STRONG_SIGN_ENABLE_CRL_CHECK: UInt = 0x1u

const val CERT_STRONG_SIGN_ENABLE_OCSP_CHECK: UInt = 0x2u

class CERT_STRONG_SIGN_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pvInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSerializedInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszOID: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwInfoChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CERT_STRONG_SIGN_SERIALIZED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszCNGSignHashAlgids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszCNGPubKeyMinBitLengths: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_SUPPORTED_ALGORITHM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Algorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val IntendedKeyUsage: CRYPT_BIT_BLOB get() = memberAt(24L)
    val IntendedCertPolicies: CERT_POLICIES_INFO get() = memberAt(48L)
}

typealias CERT_SYSTEM_STORE_FLAGS = UInt

const val CERT_SYSTEM_STORE_LOCATION_MASK: UInt = 0xff0000u

const val CERT_SYSTEM_STORE_RELOCATE_FLAG: UInt = 0x80000000u

class CERT_SYSTEM_STORE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class CERT_SYSTEM_STORE_RELOCATE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hKeyBase: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pvBase: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pvSystemStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszSystemStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwszSystemStore: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(8L)
}

class CERT_TEMPLATE_EXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fMinorVersion: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CERT_TPM_SPECIFICATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszFamily: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwLevel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRevision: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CERT_TRUST_LIST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCtlEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pCtlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CERT_TRUST_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwErrorStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwInfoStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CERT_USAGE_MATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Usage: CTL_USAGE get() = memberAt(8L)
}

class CERT_X942_DH_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val p: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val g: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    val q: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    val j: CRYPT_INTEGER_BLOB get() = memberAt(48L)
    var pValidationParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CERT_X942_DH_VALIDATION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val seed: CRYPT_BIT_BLOB get() = memberAt(0L)
    var pgenCounter: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias CESSetupProperty = Int

const val ENUM_CESSETUPPROP_USE_IISAPPPOOLIDENTITY: Int = 0

const val ENUM_CESSETUPPROP_CACONFIG: Int = 1

const val ENUM_CESSETUPPROP_AUTHENTICATION: Int = 2

const val ENUM_CESSETUPPROP_SSLCERTHASH: Int = 3

const val ENUM_CESSETUPPROP_URL: Int = 4

const val ENUM_CESSETUPPROP_RENEWALONLY: Int = 5

const val ENUM_CESSETUPPROP_ALLOW_KEYBASED_RENEWAL: Int = 6

class CLAIMLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var claims: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CLMD_PIV_CERT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCertTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCert: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CLMD_PIV_GENERATE_ASYMMETRIC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bAlgorithmId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bKeyId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var pbKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CLMD_PIV_PUBLIC_KEY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bKeyId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var pbPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbPublicKey: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CMC_ADD_ATTRIBUTES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwCmcDataReference: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCertReference: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgdwCertReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cAttribute: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CMC_ADD_EXTENSIONS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwCmcDataReference: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCertReference: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgdwCertReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CMC_DATA_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cTaggedAttribute: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgTaggedAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cTaggedRequest: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgTaggedRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cTaggedContentInfo: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgTaggedContentInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cTaggedOtherMsg: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgTaggedOtherMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CMC_PEND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val PendToken: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val PendTime: platform.windows.FILETIME get() = memberAt(16L)
}

class CMC_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cTaggedAttribute: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgTaggedAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cTaggedContentInfo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgTaggedContentInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cTaggedOtherMsg: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgTaggedOtherMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CMC_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var dwFailInfo: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pPendInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cBodyList: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgdwBodyList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszStatusString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwOtherInfoChoice: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class CMC_TAGGED_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwBodyPartID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Attribute: CRYPT_ATTRIBUTE get() = memberAt(8L)
}

class CMC_TAGGED_CERT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwBodyPartID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SignedCertRequest: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CMC_TAGGED_CONTENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwBodyPartID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EncodedContentInfo: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CMC_TAGGED_OTHER_MSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwBodyPartID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CMC_TAGGED_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pTaggedCertRequest: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwTaggedRequestChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

val CMSCEPSetup: CValue<GUID> get() = guidOf(0xaa4f5c02u, 0x8e7cu, 0x49c4u, 0x94fa67a5cc5eadb4uL)

class CMSG_CMS_RECIPIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pKeyTrans: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pKeyAgree: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pMailList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwRecipientChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CMSG_CMS_SIGNER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SignerId: CERT_ID get() = memberAt(8L)
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(48L)
    val HashEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(72L)
    val EncryptedHash: CRYPT_INTEGER_BLOB get() = memberAt(96L)
    val AuthAttrs: CRYPT_ATTRIBUTES get() = memberAt(112L)
    val UnauthAttrs: CRYPT_ATTRIBUTES get() = memberAt(128L)
}

class CMSG_CNG_CONTENT_DECRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ContentEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hNCryptKey: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var pbContentEncryptKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbContentEncryptKey: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var hCNGContentEncryptKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pbCNGContentEncryptKeyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CMSG_CONTENT_ENCRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hContentEncryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hCNGContentEncryptKey: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val ContentEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cRecipients: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgCmsRecipients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwEncryptFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(88L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var fCNG: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var pbCNGContentEncryptKeyObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pbContentEncryptKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var cbContentEncryptKey: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

class CMSG_CTRL_ADD_SIGNER_UNAUTH_ATTR_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSignerIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val blob: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CMSG_CTRL_DECRYPT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class CMSG_CTRL_DEL_SIGNER_UNAUTH_ATTR_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSignerIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUnauthAttrIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CMSG_CTRL_KEY_AGREE_DECRYPT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pKeyAgree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwRecipientEncryptedKeyIndex: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val OriginatorPublicKey: CRYPT_BIT_BLOB get() = memberAt(40L)
}

class CMSG_CTRL_KEY_TRANS_DECRYPT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pKeyTrans: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class CMSG_CTRL_MAIL_LIST_DECRYPT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hKeyEncryptionKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var pvKeyEncryptionKey: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pMailList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwKeyChoice: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class CMSG_CTRL_VERIFY_SIGNATURE_EX_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwSignerIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSignerType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pvSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CMSG_ENCRYPTED_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ContentEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    var pvEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CMSG_ENVELOPED_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val ContentEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cRecipients: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgpRecipients: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CMSG_HASHED_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvHashAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CMSG_KEY_AGREE_ENCRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        val OriginatorCertId: CERT_ID get() = memberAt(0L)
        val OriginatorPublicKeyInfo: CERT_PUBLIC_KEY_INFO get() = memberAt(0L)
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val UserKeyingMaterial: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwOriginatorChoice: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
    var cKeyAgreeKeyEncryptInfo: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var rgpKeyAgreeKeyEncryptInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

class CMSG_KEY_AGREE_KEY_ENCRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

typealias CMSG_KEY_AGREE_OPTION = UInt

const val CMSG_KEY_AGREE_EPHEMERAL_KEY_CHOICE: UInt = 0x1u

const val CMSG_KEY_AGREE_STATIC_KEY_CHOICE: UInt = 0x2u

typealias CMSG_KEY_AGREE_ORIGINATOR = UInt

const val CMSG_KEY_AGREE_ORIGINATOR_CERT: UInt = 0x1u

const val CMSG_KEY_AGREE_ORIGINATOR_PUBLIC_KEY: UInt = 0x2u

class CMSG_KEY_AGREE_RECIPIENT_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pEphemeralAlgorithm: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSenderId: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    var pvKeyEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val KeyWrapAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(40L)
    var pvKeyWrapAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwKeyChoice: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(88L)
    val UserKeyingMaterial: CRYPT_INTEGER_BLOB get() = memberAt(96L)
    var cRecipientEncryptedKeys: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var rgpRecipientEncryptedKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class CMSG_KEY_AGREE_RECIPIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        val OriginatorCertId: CERT_ID get() = memberAt(0L)
        val OriginatorPublicKeyInfo: CERT_PUBLIC_KEY_INFO get() = memberAt(0L)
    }

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOriginatorChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    val UserKeyingMaterial: CRYPT_INTEGER_BLOB get() = memberAt(56L)
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(72L)
    var cRecipientEncryptedKeys: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var rgpRecipientEncryptedKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class CMSG_KEY_TRANS_ENCRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class CMSG_KEY_TRANS_RECIPIENT_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    var pvKeyEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    val RecipientPublicKey: CRYPT_BIT_BLOB get() = memberAt(48L)
    val RecipientId: CERT_ID get() = memberAt(72L)
}

class CMSG_KEY_TRANS_RECIPIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RecipientId: CERT_ID get() = memberAt(8L)
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(48L)
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(72L)
}

class CMSG_MAIL_LIST_ENCRYPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRecipientIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class CMSG_MAIL_LIST_RECIPIENT_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hKeyEncryptionKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var pvKeyEncryptionKey: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    var pvKeyEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var dwKeyChoice: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
    val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(64L)
    val Date: platform.windows.FILETIME get() = memberAt(80L)
    var pOtherAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class CMSG_MAIL_LIST_RECIPIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val KeyId: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    val KeyEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(24L)
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(48L)
    val Date: platform.windows.FILETIME get() = memberAt(64L)
    var pOtherAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class CMSG_RC2_AUX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBitLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CMSG_RC4_AUX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBitLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CMSG_RECIPIENT_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pKeyTrans: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pKeyAgree: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pMailList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwRecipientChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CMSG_RECIPIENT_ENCRYPTED_KEY_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RecipientPublicKey: CRYPT_BIT_BLOB get() = memberAt(8L)
    val RecipientId: CERT_ID get() = memberAt(32L)
    val Date: platform.windows.FILETIME get() = memberAt(72L)
    var pOtherAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CMSG_RECIPIENT_ENCRYPTED_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val RecipientId: CERT_ID get() = memberAt(0L)
    val EncryptedKey: CRYPT_INTEGER_BLOB get() = memberAt(40L)
    val Date: platform.windows.FILETIME get() = memberAt(56L)
    var pOtherAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CMSG_SIGNED_AND_ENVELOPED_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SignedInfo: CMSG_SIGNED_ENCODE_INFO get() = memberAt(8L)
    val EnvelopedInfo: CMSG_ENVELOPED_ENCODE_INFO get() = memberAt(56L)
}

class CMSG_SIGNED_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cSigners: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgSigners: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cCertEncoded: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgCertEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cCrlEncoded: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgCrlEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CMSG_SIGNER_ENCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCertInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(32L)
    var pvHashAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cAuthAttr: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var rgAuthAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cUnauthAttr: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var rgUnauthAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class CMSG_SIGNER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Issuer: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(40L)
    val HashEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(64L)
    val EncryptedHash: CRYPT_INTEGER_BLOB get() = memberAt(88L)
    val AuthAttrs: CRYPT_ATTRIBUTES get() = memberAt(104L)
    val UnauthAttrs: CRYPT_ATTRIBUTES get() = memberAt(120L)
}

class CMSG_SP3_COMPATIBLE_AUX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CMSG_STREAM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbContent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnStreamOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pvArg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CMS_DH_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Algid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszContentEncObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val PubInfo: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CMS_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Algid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbOID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CONTAINER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbSigPublicKey: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pbSigPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKeyExPublicKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbKeyExPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CONTAINER_MAP_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(86, 2)

    val wszGuid: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var bFlags: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(81L).value
        set(value) {
            memberAt<UByteVar>(81L).value = value
        }
    var wSigKeySizeBits: UShort
        get() = memberAt<UShortVar>(82L).value
        set(value) {
            memberAt<UShortVar>(82L).value = value
        }
    var wKeyExchangeKeySizeBits: UShort
        get() = memberAt<UShortVar>(84L).value
        set(value) {
            memberAt<UShortVar>(84L).value = value
        }
}

class CPS_URLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDigest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRL_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwCertEncodingType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCrlEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCrlEncoded: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCrlInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRL_DIST_POINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val DistPointName: CRL_DIST_POINT_NAME get() = memberAt(0L)
    val ReasonFlags: CRYPT_BIT_BLOB get() = memberAt(24L)
    val CRLIssuer: CERT_ALT_NAME_INFO get() = memberAt(48L)
}

class CRL_DIST_POINTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cDistPoint: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgDistPoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRL_DIST_POINT_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val FullName: CERT_ALT_NAME_INFO get() = memberAt(0L)
    }

    var dwDistPointNameChoice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CRL_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val RevocationDate: platform.windows.FILETIME get() = memberAt(16L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRL_FIND_ISSUED_FOR_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pSubjectCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pIssuerCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SignatureAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val Issuer: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    val ThisUpdate: platform.windows.FILETIME get() = memberAt(48L)
    val NextUpdate: platform.windows.FILETIME get() = memberAt(56L)
    var cCRLEntry: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var rgCRLEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class CRL_ISSUING_DIST_POINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val DistPointName: CRL_DIST_POINT_NAME get() = memberAt(0L)
    var fOnlyContainsUserCerts: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fOnlyContainsCACerts: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val OnlySomeReasonFlags: CRYPT_BIT_BLOB get() = memberAt(32L)
    var fIndirectCRL: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class CRL_REVOCATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pCrlEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pCrlContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pCrlIssuerChain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CROSS_CERT_DIST_POINTS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSyncDeltaTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cDistPoint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgDistPoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPTNET_URL_CACHE_FLUSH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwExemptSeconds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ExpireTime: platform.windows.FILETIME get() = memberAt(8L)
}

class CRYPTNET_URL_CACHE_PRE_FETCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwObjectType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ThisUpdateTime: platform.windows.FILETIME get() = memberAt(16L)
    val NextUpdateTime: platform.windows.FILETIME get() = memberAt(24L)
    val PublishTime: platform.windows.FILETIME get() = memberAt(32L)
}

class CRYPTNET_URL_CACHE_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wResponseType: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wResponseFlags: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val LastModifiedTime: platform.windows.FILETIME get() = memberAt(8L)
    var dwMaxAge: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pwszETag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwProxyId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class CRYPTPROTECT_PROMPTSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPromptFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndApp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szPrompt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_3DES_KEY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val Key: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val IV: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val Feedback: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

typealias CRYPT_ACQUIRE_FLAGS = UInt

const val CRYPT_ACQUIRE_CACHE_FLAG: UInt = 0x1u

const val CRYPT_ACQUIRE_USE_PROV_INFO_FLAG: UInt = 0x2u

const val CRYPT_ACQUIRE_COMPARE_KEY_FLAG: UInt = 0x4u

const val CRYPT_ACQUIRE_NO_HEALING: UInt = 0x8u

const val CRYPT_ACQUIRE_SILENT_FLAG: UInt = 0x40u

const val CRYPT_ACQUIRE_WINDOW_HANDLE_FLAG: UInt = 0x80u

const val CRYPT_ACQUIRE_NCRYPT_KEY_FLAGS_MASK: UInt = 0x70000u

const val CRYPT_ACQUIRE_ALLOW_NCRYPT_KEY_FLAG: UInt = 0x10000u

const val CRYPT_ACQUIRE_PREFER_NCRYPT_KEY_FLAG: UInt = 0x20000u

const val CRYPT_ACQUIRE_ONLY_NCRYPT_KEY_FLAG: UInt = 0x40000u

class CRYPT_AES_128_KEY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(400, 1)

    val Key: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val IV: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val EncryptionState: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val DecryptionState: CPointer<UByteVar> get() = arrayMemberAt(208L)
    val Feedback: CPointer<UByteVar> get() = arrayMemberAt(384L)
}

class CRYPT_AES_256_KEY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 1)

    val Key: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val IV: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val EncryptionState: CPointer<UByteVar> get() = arrayMemberAt(48L)
    val DecryptionState: CPointer<UByteVar> get() = arrayMemberAt(288L)
    val Feedback: CPointer<UByteVar> get() = arrayMemberAt(528L)
}

class CRYPT_ALGORITHM_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Parameters: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CRYPT_ASYNC_RETRIEVAL_COMPLETION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pfnCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cAttr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_ATTRIBUTE_TYPE_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CRYPT_BIT_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cUnusedBits: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CRYPT_BLOB_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cBlob: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_CONTENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Content: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CRYPT_CONTENT_INFO_SEQUENCE_OF_ANY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_CONTEXTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cContexts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszContexts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_CONTEXT_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias CRYPT_CONTEXT_CONFIG_FLAGS = UInt

const val CRYPT_EXCLUSIVE: UInt = 0x1u

const val CRYPT_OVERRIDE: UInt = 0x10000u

class CRYPT_CONTEXT_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cFunctions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszFunctions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_CONTEXT_FUNCTION_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CRYPT_CONTEXT_FUNCTION_PROVIDERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cProviders: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszProviders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_CREDENTIALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszCredentialsOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pvCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_CSP_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Signature: CRYPT_BIT_BLOB get() = memberAt(16L)
}

class CRYPT_DECODE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_DECRYPT_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgAndCertEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cCertStore: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rghCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CRYPT_DEFAULT_CONTEXT_FLAGS = UInt

const val CRYPT_DEFAULT_CONTEXT_AUTO_RELEASE_FLAG: UInt = 0x1u

const val CRYPT_DEFAULT_CONTEXT_PROCESS_FLAG: UInt = 0x2u

class CRYPT_DEFAULT_CONTEXT_MULTI_OID_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cOID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPT_DEFAULT_CONTEXT_TYPE = UInt

const val CRYPT_DEFAULT_CONTEXT_CERT_SIGN_OID: UInt = 0x1u

const val CRYPT_DEFAULT_CONTEXT_MULTI_CERT_SIGN_OID: UInt = 0x2u

class CRYPT_DES_KEY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val Key: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val IV: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val Feedback: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class CRYPT_ECC_CMS_SHARED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Algorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val EntityUInfo: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    val rgbSuppPubInfo: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class CRYPT_ECC_PRIVATE_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PrivateKey: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    var szCurveOid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val PublicKey: CRYPT_BIT_BLOB get() = memberAt(32L)
}

typealias CRYPT_ENCODE_OBJECT_FLAGS = UInt

const val CRYPT_ENCODE_ALLOC_FLAG: UInt = 0x8000u

const val CRYPT_ENCODE_ENABLE_PUNYCODE_FLAG: UInt = 0x20000u

const val CRYPT_UNICODE_NAME_ENCODE_DISABLE_CHECK_TYPE_FLAG: UInt = 0x40000000u

const val CRYPT_UNICODE_NAME_ENCODE_ENABLE_T61_UNICODE_FLAG: UInt = 0x80000000u

const val CRYPT_UNICODE_NAME_ENCODE_ENABLE_UTF8_UNICODE_FLAG: UInt = 0x20000000u

class CRYPT_ENCODE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_ENCRYPTED_PRIVATE_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val EncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val EncryptedPrivateKey: CRYPT_INTEGER_BLOB get() = memberAt(24L)
}

class CRYPT_ENCRYPT_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val ContentEncryptionAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvEncryptionAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwInnerContentType: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class CRYPT_ENROLLMENT_NAME_VALUE_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPT_FIND_FLAGS = UInt

const val CRYPT_FIND_USER_KEYSET_FLAG: UInt = 0x1u

const val CRYPT_FIND_MACHINE_KEYSET_FLAG: UInt = 0x2u

const val CRYPT_FIND_SILENT_KEYSET_FLAG: UInt = 0x40u

class CRYPT_GET_TIME_VALID_OBJECT_EXTRA_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iDeltaCrlIndicator: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pftCacheResync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pLastSyncTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMaxAgeTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pChainPara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDeltaCrlIndicator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias CRYPT_GET_URL_FLAGS = UInt

const val CRYPT_GET_URL_FROM_PROPERTY: UInt = 0x1u

const val CRYPT_GET_URL_FROM_EXTENSION: UInt = 0x2u

const val CRYPT_GET_URL_FROM_UNAUTH_ATTRIBUTE: UInt = 0x4u

const val CRYPT_GET_URL_FROM_AUTH_ATTRIBUTE: UInt = 0x8u

class CRYPT_HASH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val Hash: CRYPT_INTEGER_BLOB get() = memberAt(24L)
}

class CRYPT_HASH_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvHashAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPT_IMAGE_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CRYPT_IMAGE_REF_FLAGS = UInt

const val CRYPT_MIN_DEPENDENCIES: UInt = 0x1u

const val CRYPT_PROCESS_ISOLATE: UInt = 0x10000u

class CRYPT_IMAGE_REG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cInterfaces: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgpInterfaces: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CRYPT_IMPORT_PUBLIC_KEY_FLAGS = UInt

const val CRYPT_OID_INFO_PUBKEY_SIGN_KEY_FLAG: UInt = 0x80000000u

const val CRYPT_OID_INFO_PUBKEY_ENCRYPT_KEY_FLAG: UInt = 0x40000000u

class CRYPT_INTEGER_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_INTERFACE_REG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwInterface: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cFunctions: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgpszFunctions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CRYPT_KEY_FLAGS = UInt

const val CRYPT_EXPORTABLE: UInt = 0x1u

const val CRYPT_USER_PROTECTED: UInt = 0x2u

const val CRYPT_ARCHIVABLE: UInt = 0x4000u

const val CRYPT_CREATE_IV: UInt = 0x200u

const val CRYPT_CREATE_SALT: UInt = 0x4u

const val CRYPT_DATA_KEY: UInt = 0x800u

const val CRYPT_FORCE_KEY_PROTECTION_HIGH: UInt = 0x8000u

const val CRYPT_KEK: UInt = 0x400u

const val CRYPT_INITIATOR: UInt = 0x40u

const val CRYPT_NO_SALT: UInt = 0x10u

const val CRYPT_ONLINE: UInt = 0x80u

const val CRYPT_PREGEN: UInt = 0x40u

const val CRYPT_RECIPIENT: UInt = 0x10u

const val CRYPT_SF: UInt = 0x100u

const val CRYPT_SGCKEY: UInt = 0x2000u

const val CRYPT_VOLATILE: UInt = 0x1000u

const val CRYPT_MACHINE_KEYSET: UInt = 0x20u

const val CRYPT_USER_KEYSET: UInt = 0x1000u

const val PKCS12_PREFER_CNG_KSP: UInt = 0x100u

const val PKCS12_ALWAYS_CNG_KSP: UInt = 0x200u

const val PKCS12_ALLOW_OVERWRITE_KEY: UInt = 0x4000u

const val PKCS12_NO_PERSIST_KEY: UInt = 0x8000u

const val PKCS12_INCLUDE_EXTENDED_PROPERTIES: UInt = 0x10u

const val CRYPT_OAEP: UInt = 0x40u

const val CRYPT_BLOB_VER3: UInt = 0x80u

const val CRYPT_DESTROYKEY: UInt = 0x4u

const val CRYPT_SSL2_FALLBACK: UInt = 0x2u

const val CRYPT_Y_ONLY: UInt = 0x1u

const val CRYPT_IPSEC_HMAC_KEY: UInt = 0x100u

const val CERT_SET_KEY_PROV_HANDLE_PROP_ID: UInt = 0x1u

const val CERT_SET_KEY_CONTEXT_PROP_ID: UInt = 0x1u

typealias CRYPT_KEY_PARAM_ID = UInt

const val KP_ALGID: UInt = 0x7u

const val KP_CERTIFICATE: UInt = 0x1au

const val KP_PERMISSIONS: UInt = 0x6u

const val KP_SALT: UInt = 0x2u

const val KP_SALT_EX: UInt = 0xau

const val KP_BLOCKLEN: UInt = 0x8u

const val KP_GET_USE_COUNT: UInt = 0x2au

const val KP_KEYLEN: UInt = 0x9u

class CRYPT_KEY_PROV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwszContainerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszProvName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwProvType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cProvParam: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgProvParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class CRYPT_KEY_PROV_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwParam: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class CRYPT_KEY_SIGN_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hCryptProv: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var hNCryptKey: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgAndCertEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(24L)
    var pvHashAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val PubKeyAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(56L)
}

class CRYPT_KEY_VERIFY_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class CRYPT_MASK_GEN_ALGORITHM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
}

typealias CRYPT_MSG_TYPE = UInt

const val CMSG_DATA: UInt = 0x1u

const val CMSG_SIGNED: UInt = 0x2u

const val CMSG_ENVELOPED: UInt = 0x3u

const val CMSG_SIGNED_AND_ENVELOPED: UInt = 0x4u

const val CMSG_HASHED: UInt = 0x5u

class CRYPT_OBJECT_LOCATOR_PROVIDER_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnGet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnRelease: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnFreePassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnFreeIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias CRYPT_OBJECT_LOCATOR_RELEASE_REASON = UInt

const val CRYPT_OBJECT_LOCATOR_RELEASE_SYSTEM_SHUTDOWN: UInt = 0x1u

const val CRYPT_OBJECT_LOCATOR_RELEASE_SERVICE_STOP: UInt = 0x2u

const val CRYPT_OBJECT_LOCATOR_RELEASE_PROCESS_EXIT: UInt = 0x3u

const val CRYPT_OBJECT_LOCATOR_RELEASE_DLL_UNLOAD: UInt = 0x4u

class CRYPT_OBJID_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwAlgId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_OID_FUNC_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvFuncAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_OID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwValue: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Algid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwLength: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszOID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwGroupId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(28L)
    val ExtraInfo: CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class CRYPT_PASSWORD_CREDENTIALSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszUsername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_PASSWORD_CREDENTIALSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszUsername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_PKCS12_PBE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iIterations: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbSalt: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CRYPT_PKCS8_EXPORT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hCryptProv: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszPrivateKeyObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pEncryptPrivateKeyFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pVoidEncryptFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRYPT_PKCS8_IMPORT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val PrivateKey: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    var pResolvehCryptProvFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pVoidResolveFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDecryptPrivateKeyFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pVoidDecryptFunc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPT_PRIVATE_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Algorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val PrivateKey: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var pAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CRYPT_PROPERTY_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pbValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_PROVIDERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cProviders: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszProviders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_PROVIDER_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwInterface: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cProperties: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgpProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pUM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pKM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CRYPT_PROVIDER_REFS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cProviders: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpProviders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_PROVIDER_REG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cAliases: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszAliases: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pKM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_PSOURCE_ALGORITHM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val EncodingParameters: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class CRYPT_RC2_CBC_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fIV: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val rgbIV: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CRYPT_RC4_KEY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(274, 1)

    val Key: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val SBox: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var i: UByte
        get() = memberAt<UByteVar>(272L).value
        set(value) {
            memberAt<UByteVar>(272L).value = value
        }
    var j: UByte
        get() = memberAt<UByteVar>(273L).value
        set(value) {
            memberAt<UByteVar>(273L).value = value
        }
}

class CRYPT_RETRIEVE_AUX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pLastSyncTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwMaxUrlRetrievalByteCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pPreFetchInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pFlushInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ppResponseInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwszCacheFileNamePrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pftCacheResync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fProxyCacheRetrieval: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dwHttpStatusCode: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ppwszErrorResponseHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ppErrorContentBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CRYPT_RSAES_OAEP_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val MaskGenAlgorithm: CRYPT_MASK_GEN_ALGORITHM get() = memberAt(24L)
    val PSourceAlgorithm: CRYPT_PSOURCE_ALGORITHM get() = memberAt(56L)
}

class CRYPT_RSA_SSA_PSS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val MaskGenAlgorithm: CRYPT_MASK_GEN_ALGORITHM get() = memberAt(24L)
    var dwSaltLength: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwTrailerField: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class CRYPT_SEQUENCE_OF_ANY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPT_SET_HASH_PARAM = UInt

const val HP_HMAC_INFO: UInt = 0x5u

const val HP_HASHVAL: UInt = 0x2u

typealias CRYPT_SET_PROV_PARAM_ID = UInt

const val PP_CLIENT_HWND: UInt = 0x1u

const val PP_DELETEKEY: UInt = 0x18u

const val PP_KEYEXCHANGE_ALG: UInt = 0xeu

const val PP_KEYEXCHANGE_PIN: UInt = 0x20u

const val PP_KEYEXCHANGE_KEYSIZE: UInt = 0xcu

const val PP_KEYSET_SEC_DESCR: UInt = 0x8u

const val PP_PIN_PROMPT_STRING: UInt = 0x2cu

const val PP_ROOT_CERTSTORE: UInt = 0x2eu

const val PP_SIGNATURE_ALG: UInt = 0xfu

const val PP_SIGNATURE_PIN: UInt = 0x21u

const val PP_SIGNATURE_KEYSIZE: UInt = 0xdu

const val PP_UI_PROMPT: UInt = 0x15u

const val PP_USE_HARDWARE_RNG: UInt = 0x26u

const val PP_USER_CERTSTORE: UInt = 0x2au

const val PP_SECURE_KEYEXCHANGE_PIN: UInt = 0x2fu

const val PP_SECURE_SIGNATURE_PIN: UInt = 0x30u

const val PP_SMARTCARD_READER: UInt = 0x2bu

class CRYPT_SIGN_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pSigningCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    var pvHashAuxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cMsgCert: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgpMsgCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cMsgCrl: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var rgpMsgCrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cAuthAttr: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var rgAuthAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cUnauthAttr: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var rgUnauthAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var dwInnerContentType: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
}

class CRYPT_SMART_CARD_ROOT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val rgbCardID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val luid: ROOT_INFO_LUID get() = memberAt(16L)
}

class CRYPT_SMIME_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCapability: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgCapability: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_SMIME_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Parameters: CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

typealias CRYPT_STRING = UInt

const val CRYPT_STRING_BASE64HEADER: UInt = 0x0u

const val CRYPT_STRING_BASE64: UInt = 0x1u

const val CRYPT_STRING_BINARY: UInt = 0x2u

const val CRYPT_STRING_BASE64REQUESTHEADER: UInt = 0x3u

const val CRYPT_STRING_HEX: UInt = 0x4u

const val CRYPT_STRING_HEXASCII: UInt = 0x5u

const val CRYPT_STRING_BASE64X509CRLHEADER: UInt = 0x9u

const val CRYPT_STRING_HEXADDR: UInt = 0xau

const val CRYPT_STRING_HEXASCIIADDR: UInt = 0xbu

const val CRYPT_STRING_HEXRAW: UInt = 0xcu

const val CRYPT_STRING_STRICT: UInt = 0x20000000u

const val CRYPT_STRING_BASE64_ANY: UInt = 0x6u

const val CRYPT_STRING_ANY: UInt = 0x7u

const val CRYPT_STRING_HEX_ANY: UInt = 0x8u

class CRYPT_TIMESTAMP_ACCURACY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSeconds: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMillis: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMicros: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CRYPT_TIMESTAMP_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbEncoded: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pTimeStamp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class CRYPT_TIMESTAMP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszTSAPolicyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(16L)
    val HashedMessage: CRYPT_INTEGER_BLOB get() = memberAt(40L)
    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(56L)
    val ftTime: platform.windows.FILETIME get() = memberAt(72L)
    var pvAccuracy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var fOrdering: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    val Nonce: CRYPT_INTEGER_BLOB get() = memberAt(96L)
    val Tsa: CRYPT_INTEGER_BLOB get() = memberAt(112L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

class CRYPT_TIMESTAMP_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszTSAPolicyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fRequestCerts: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Nonce: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPT_TIMESTAMP_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(8L)
    val HashedMessage: CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var pszTSAPolicyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Nonce: CRYPT_INTEGER_BLOB get() = memberAt(56L)
    var fCertReq: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CRYPT_TIMESTAMP_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cFreeText: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgFreeText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val FailureInfo: CRYPT_BIT_BLOB get() = memberAt(16L)
    val ContentInfo: CRYPT_INTEGER_BLOB get() = memberAt(40L)
}

typealias CRYPT_TIMESTAMP_RESPONSE_STATUS = UInt

const val TIMESTAMP_STATUS_GRANTED: UInt = 0x0u

const val TIMESTAMP_STATUS_GRANTED_WITH_MODS: UInt = 0x1u

const val TIMESTAMP_STATUS_REJECTED: UInt = 0x2u

const val TIMESTAMP_STATUS_WAITING: UInt = 0x3u

const val TIMESTAMP_STATUS_REVOCATION_WARNING: UInt = 0x4u

const val TIMESTAMP_STATUS_REVOKED: UInt = 0x5u

typealias CRYPT_TIMESTAMP_VERSION = UInt

const val TIMESTAMP_VERSION: UInt = 0x1u

class CRYPT_TIME_STAMP_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszTimeStampAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Content: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    var cAttribute: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPT_URL_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cUrl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgwszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_URL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSyncDeltaTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cGroup: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgcGroupEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias CRYPT_VERIFY_CERT_FLAGS = UInt

const val CRYPT_VERIFY_CERT_SIGN_DISABLE_MD2_MD4_FLAG: UInt = 0x1u

const val CRYPT_VERIFY_CERT_SIGN_SET_STRONG_PROPERTIES_FLAG: UInt = 0x2u

const val CRYPT_VERIFY_CERT_SIGN_RETURN_STRONG_PROPERTIES_FLAG: UInt = 0x4u

class CRYPT_VERIFY_CERT_SIGN_STRONG_PROPERTIES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val CertSignHashCNGAlgPropData: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val CertIssuerPubKeyBitLengthPropData: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CRYPT_VERIFY_CERT_SIGN_WEAK_HASH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cCNGHashAlgid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpwszCNGHashAlgid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwWeakIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CRYPT_VERIFY_MESSAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMsgAndCertEncodingType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hCryptProv: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pfnGetSignerCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvGetArg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_X942_OTHER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszContentEncryptionObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val rgbCounter: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val rgbKeyLength: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val PubInfo: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class CRYPT_XML_ALGORITHM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Encoded: CRYPT_XML_BLOB get() = memberAt(16L)
}

class CRYPT_XML_ALGORITHM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszAlgorithmURI: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwGroupId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wszCNGAlgid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var wszCNGExtraAlgid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwSignFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwVerifyFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pvPaddingInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pvExtraInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CRYPT_XML_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwCharset: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPT_XML_CHARSET = Int

const val CRYPT_XML_CHARSET_AUTO: Int = 0

const val CRYPT_XML_CHARSET_UTF8: Int = 1

const val CRYPT_XML_CHARSET_UTF16LE: Int = 2

const val CRYPT_XML_CHARSET_UTF16BE: Int = 3

class CRYPT_XML_CRYPTOGRAPHIC_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fpCryptXmlEncodeAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fpCryptXmlCreateDigest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fpCryptXmlDigestData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fpCryptXmlFinalizeDigest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var fpCryptXmlCloseDigest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var fpCryptXmlSignData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fpCryptXmlVerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fpCryptXmlGetAlgorithmInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CRYPT_XML_DATA_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_XML_DATA_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pvCallbackState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbBufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pfnRead: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnClose: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_XML_DOC_CTXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hDocCtxt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pTransformsConfig: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cSignature: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rgpSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CRYPT_XML_FLAGS = UInt

const val CRYPT_XML_FLAG_DISABLE_EXTENSIONS: UInt = 0x10000000u

const val CRYPT_XML_FLAG_NO_SERIALIZE: UInt = 0x80000000u

const val CRYPT_XML_SIGN_ADD_KEYVALUE: UInt = 0x1u

typealias CRYPT_XML_GROUP_ID = UInt

const val CRYPT_XML_GROUP_ID_HASH: UInt = 0x1u

const val CRYPT_XML_GROUP_ID_SIGN: UInt = 0x2u

class CRYPT_XML_ISSUER_SERIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var wszIssuer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wszSerial: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_XML_KEYINFO_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wszKeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val SKI: CRYPT_INTEGER_BLOB get() = memberAt(16L)
    var wszSubjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cCertificate: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cCRL: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var rgCRL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias CRYPT_XML_KEYINFO_SPEC = Int

const val CRYPT_XML_KEYINFO_SPEC_NONE: Int = 0

const val CRYPT_XML_KEYINFO_SPEC_ENCODED: Int = 1

const val CRYPT_XML_KEYINFO_SPEC_PARAM: Int = 2

typealias CRYPT_XML_KEYINFO_TYPE = UInt

const val CRYPT_XML_KEYINFO_TYPE_KEYNAME: UInt = 0x1u

const val CRYPT_XML_KEYINFO_TYPE_KEYVALUE: UInt = 0x2u

const val CRYPT_XML_KEYINFO_TYPE_RETRIEVAL: UInt = 0x3u

const val CRYPT_XML_KEYINFO_TYPE_X509DATA: UInt = 0x4u

const val CRYPT_XML_KEYINFO_TYPE_CUSTOM: UInt = 0x5u

class CRYPT_XML_KEY_DSA_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val P: CRYPT_XML_DATA_BLOB get() = memberAt(0L)
    val Q: CRYPT_XML_DATA_BLOB get() = memberAt(16L)
    val G: CRYPT_XML_DATA_BLOB get() = memberAt(32L)
    val Y: CRYPT_XML_DATA_BLOB get() = memberAt(48L)
    val J: CRYPT_XML_DATA_BLOB get() = memberAt(64L)
    val Seed: CRYPT_XML_DATA_BLOB get() = memberAt(80L)
    val Counter: CRYPT_XML_DATA_BLOB get() = memberAt(96L)
}

class CRYPT_XML_KEY_ECDSA_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var wszNamedCurve: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val X: CRYPT_XML_DATA_BLOB get() = memberAt(8L)
    val Y: CRYPT_XML_DATA_BLOB get() = memberAt(24L)
    val ExplicitPara: CRYPT_XML_BLOB get() = memberAt(40L)
}

class CRYPT_XML_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cKeyInfo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgKeyInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hVerifyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CRYPT_XML_KEY_INFO_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(120, 8)

        var wszKeyName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val KeyValue: CRYPT_XML_KEY_VALUE get() = memberAt(0L)
        val RetrievalMethod: CRYPT_XML_BLOB get() = memberAt(0L)
        val X509Data: CRYPT_XML_X509DATA get() = memberAt(0L)
        val Custom: CRYPT_XML_BLOB get() = memberAt(0L)
    }

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CRYPT_XML_KEY_RSA_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Modulus: CRYPT_XML_DATA_BLOB get() = memberAt(0L)
    val Exponent: CRYPT_XML_DATA_BLOB get() = memberAt(16L)
}

class CRYPT_XML_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(112, 8)

        val DSAKeyValue: CRYPT_XML_KEY_DSA_KEY_VALUE get() = memberAt(0L)
        val RSAKeyValue: CRYPT_XML_KEY_RSA_KEY_VALUE get() = memberAt(0L)
        val ECDSAKeyValue: CRYPT_XML_KEY_ECDSA_KEY_VALUE get() = memberAt(0L)
        val Custom: CRYPT_XML_BLOB get() = memberAt(0L)
    }

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CRYPT_XML_KEY_VALUE_TYPE = UInt

const val CRYPT_XML_KEY_VALUE_TYPE_DSA: UInt = 0x1u

const val CRYPT_XML_KEY_VALUE_TYPE_RSA: UInt = 0x2u

const val CRYPT_XML_KEY_VALUE_TYPE_ECDSA: UInt = 0x3u

const val CRYPT_XML_KEY_VALUE_TYPE_CUSTOM: UInt = 0x4u

class CRYPT_XML_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wszMimeType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wszEncoding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Manifest: CRYPT_XML_REFERENCES get() = memberAt(40L)
    val Encoded: CRYPT_XML_BLOB get() = memberAt(56L)
}

class CRYPT_XML_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwPropId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pvValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbValue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias CRYPT_XML_PROPERTY_ID = Int

const val CRYPT_XML_PROPERTY_MAX_HEAP_SIZE: Int = 1

const val CRYPT_XML_PROPERTY_SIGNATURE_LOCATION: Int = 2

const val CRYPT_XML_PROPERTY_MAX_SIGNATURES: Int = 3

const val CRYPT_XML_PROPERTY_DOC_DECLARATION: Int = 4

const val CRYPT_XML_PROPERTY_XML_OUTPUT_CHARSET: Int = 5

class CRYPT_XML_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wszUri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wszType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val DigestMethod: CRYPT_XML_ALGORITHM get() = memberAt(40L)
    val DigestValue: CRYPT_INTEGER_BLOB get() = memberAt(72L)
    var cTransform: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var rgTransform: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class CRYPT_XML_REFERENCES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cReference: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_XML_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val SignedInfo: CRYPT_XML_SIGNED_INFO get() = memberAt(24L)
    val SignatureValue: CRYPT_INTEGER_BLOB get() = memberAt(136L)
    var pKeyInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var cObject: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var rgpObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class CRYPT_XML_SIGNED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Canonicalization: CRYPT_XML_ALGORITHM get() = memberAt(16L)
    val SignatureMethod: CRYPT_XML_ALGORITHM get() = memberAt(48L)
    var cReference: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var rgpReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    val Encoded: CRYPT_XML_BLOB get() = memberAt(96L)
}

class CRYPT_XML_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwErrorStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInfoStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CRYPT_XML_STATUS_ERROR_STATUS = UInt

const val CRYPT_XML_STATUS_ERROR_NOT_RESOLVED: UInt = 0x1u

const val CRYPT_XML_STATUS_ERROR_DIGEST_INVALID: UInt = 0x2u

const val CRYPT_XML_STATUS_ERROR_NOT_SUPPORTED_ALGORITHM: UInt = 0x5u

const val CRYPT_XML_STATUS_ERROR_NOT_SUPPORTED_TRANSFORM: UInt = 0x8u

const val CRYPT_XML_STATUS_ERROR_SIGNATURE_INVALID: UInt = 0x10000u

const val CRYPT_XML_STATUS_ERROR_KEYINFO_NOT_PARSED: UInt = 0x20000u

typealias CRYPT_XML_STATUS_INFO_STATUS = UInt

const val CRYPT_XML_STATUS_INTERNAL_REFERENCE: UInt = 0x1u

const val CRYPT_XML_STATUS_KEY_AVAILABLE: UInt = 0x2u

const val CRYPT_XML_STATUS_DIGESTING: UInt = 0x4u

const val CRYPT_XML_STATUS_DIGEST_VALID: UInt = 0x8u

const val CRYPT_XML_STATUS_SIGNATURE_VALID: UInt = 0x10000u

const val CRYPT_XML_STATUS_OPENED_TO_ENCODE: UInt = 0x80000000u

class CRYPT_XML_TRANSFORM_CHAIN_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cTransformInfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgpTransformInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CRYPT_XML_TRANSFORM_FLAGS = UInt

const val CRYPT_XML_TRANSFORM_ON_STREAM: UInt = 0x1u

const val CRYPT_XML_TRANSFORM_ON_NODESET: UInt = 0x2u

const val CRYPT_XML_TRANSFORM_URI_QUERY_STRING: UInt = 0x3u

class CRYPT_XML_TRANSFORM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbBufferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pfnCreateTransform: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CRYPT_XML_X509DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cX509Data: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgX509Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CRYPT_XML_X509DATA_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val IssuerSerial: CRYPT_XML_ISSUER_SERIAL get() = memberAt(0L)
        val SKI: CRYPT_XML_DATA_BLOB get() = memberAt(0L)
        var wszSubjectName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Certificate: CRYPT_XML_DATA_BLOB get() = memberAt(0L)
        val CRL: CRYPT_XML_DATA_BLOB get() = memberAt(0L)
        val Custom: CRYPT_XML_BLOB get() = memberAt(0L)
    }

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CRYPT_XML_X509DATA_TYPE = UInt

const val CRYPT_XML_X509DATA_TYPE_ISSUER_SERIAL: UInt = 0x1u

const val CRYPT_XML_X509DATA_TYPE_SKI: UInt = 0x2u

const val CRYPT_XML_X509DATA_TYPE_SUBJECT_NAME: UInt = 0x3u

const val CRYPT_XML_X509DATA_TYPE_CERTIFICATE: UInt = 0x4u

const val CRYPT_XML_X509DATA_TYPE_CRL: UInt = 0x5u

const val CRYPT_XML_X509DATA_TYPE_CUSTOM: UInt = 0x6u

class CTL_ANY_SUBJECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val SubjectAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val SubjectIdentifier: CRYPT_INTEGER_BLOB get() = memberAt(24L)
}

class CTL_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwMsgAndCertEncodingType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCtlEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCtlEncoded: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pCtlInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCryptMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pbCtlContent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cbCtlContent: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class CTL_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val SubjectIdentifier: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    var cAttribute: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CTL_FIND_SUBJECT_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUsagePara: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSubjectType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pvSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CTL_FIND_USAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SubjectUsage: CTL_USAGE get() = memberAt(8L)
    val ListIdentifier: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    var pSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CTL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SubjectUsage: CTL_USAGE get() = memberAt(8L)
    val ListIdentifier: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    val SequenceNumber: CRYPT_INTEGER_BLOB get() = memberAt(40L)
    val ThisUpdate: platform.windows.FILETIME get() = memberAt(56L)
    val NextUpdate: platform.windows.FILETIME get() = memberAt(64L)
    val SubjectAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(72L)
    var cCTLEntry: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var rgCTLEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class CTL_USAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cUsageIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgpszUsageIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CTL_USAGE_MATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Usage: CTL_USAGE get() = memberAt(8L)
}

class CTL_VERIFY_USAGE_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ListIdentifier: CRYPT_INTEGER_BLOB get() = memberAt(8L)
    var cCtlStore: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rghCtlStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cSignerStore: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rghSignerStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class CTL_VERIFY_USAGE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ppCtl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwCtlEntryIndex: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ppSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwSignerIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class CT_EXTRA_CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lErrorStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lErrorSubStatus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cEntries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cValidated: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias CertKeyType = UInt

const val KeyTypeOther: UInt = 0x0u

const val KeyTypeVirtualSmartCard: UInt = 0x1u

const val KeyTypePhysicalSmartCard: UInt = 0x2u

const val KeyTypePassport: UInt = 0x3u

const val KeyTypePassportRemote: UInt = 0x4u

const val KeyTypePassportSmartCard: UInt = 0x5u

const val KeyTypeHardware: UInt = 0x6u

const val KeyTypeSoftware: UInt = 0x7u

const val KeyTypeSelfSigned: UInt = 0x8u

typealias DSAFIPSVERSION_ENUM = Int

const val DSA_FIPS186_2: Int = 0

const val DSA_FIPS186_3: Int = 1

class DSSSEED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var counter: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val seed: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias Direction = Int

const val DirectionEncrypt: Int = 1

const val DirectionDecrypt: Int = 2

typealias ECC_CURVE_ALG_ID_ENUM = Int

const val BCRYPT_NO_CURVE_GENERATION_ALG_ID: Int = 0

typealias ECC_CURVE_TYPE_ENUM = Int

const val BCRYPT_ECC_PRIME_SHORT_WEIERSTRASS_CURVE: Int = 1

const val BCRYPT_ECC_PRIME_TWISTED_EDWARDS_CURVE: Int = 2

const val BCRYPT_ECC_PRIME_MONTGOMERY_CURVE: Int = 3

class ENDPOINTADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var serviceUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var policyUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rawCertificate: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class ENDPOINTADDRESS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var serviceUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var policyUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var identityType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var identityBytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class EV_EXTRA_CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRootProgramQualifierFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class EV_EXTRA_CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwQualifiers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwIssuanceUsageIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class GENERIC_XML_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val createDate: platform.windows.FILETIME get() = memberAt(0L)
    val expiryDate: platform.windows.FILETIME get() = memberAt(8L)
    var xmlToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var internalTokenReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var externalTokenReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias HASHALGORITHM_ENUM = Int

const val DSA_HASH_ALGORITHM_SHA1: Int = 0

const val DSA_HASH_ALGORITHM_SHA256: Int = 1

const val DSA_HASH_ALGORITHM_SHA512: Int = 2

typealias HCERTCHAINENGINE = COpaquePointer?

typealias HCERTSTORE = COpaquePointer?

typealias HCERTSTOREPROV = COpaquePointer?

typealias HCRYPTASYNC = Long

typealias HCRYPTPROV_LEGACY = ULong

typealias HCRYPTPROV_OR_NCRYPT_KEY_HANDLE = ULong

class HMAC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var HashAlgid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbInnerString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbInnerString: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbOuterString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbOuterString: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias HTTPSPOLICY_CALLBACK_DATA_AUTH_TYPE = UInt

const val AUTHTYPE_CLIENT: UInt = 0x1u

const val AUTHTYPE_SERVER: UInt = 0x2u

class HTTPSPolicyCallbackData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var cbStruct: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var cbSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var dwAuthType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fdwChecks: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pwszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias HandleType = Int

const val Asymmetric: Int = 1

const val Symmetric: Int = 2

const val Transform: Int = 3

const val Hash: Int = 4

private fun abiICertSrvSetup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_9(self: COpaquePointer?, a0: Short, a1: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICertSrvSetup_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertSrvSetup_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertSrvSetup_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertSrvSetup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertSrvSetup_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertSrvSetup_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertSrvSetup_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiICertSrvSetup_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: Short, a3: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiICertSrvSetup_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiICertSrvSetup_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetup_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICertSrvSetup_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertSrvSetup_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICertSrvSetup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CAErrorId(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_7(ptr, pVal))
    fun get_CAErrorId(pVal: CValuesRef<*>?): Int = memScoped { get_CAErrorId(pVal?.getPointer(this)) }
    fun get_CAErrorString(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_8(ptr, pVal))
    fun get_CAErrorString(pVal: CValuesRef<*>?): Int = memScoped { get_CAErrorString(pVal?.getPointer(this)) }
    fun InitializeDefaults(bServer: Short, bClient: Short): Int = checkHresult(abiICertSrvSetup_9(ptr, bServer, bClient))
    fun GetCASetupProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_10(ptr, propertyId, pPropertyValue))
    fun GetCASetupProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { GetCASetupProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun SetCASetupProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_11(ptr, propertyId, pPropertyValue))
    fun SetCASetupProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { SetCASetupProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun IsPropertyEditable(propertyId: Int, pbEditable: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_12(ptr, propertyId, pbEditable))
    fun IsPropertyEditable(propertyId: Int, pbEditable: CValuesRef<*>?): Int = memScoped { IsPropertyEditable(propertyId, pbEditable?.getPointer(this)) }
    fun GetSupportedCATypes(pCATypes: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_13(ptr, pCATypes))
    fun GetSupportedCATypes(pCATypes: CValuesRef<*>?): Int = memScoped { GetSupportedCATypes(pCATypes?.getPointer(this)) }
    fun GetProviderNameList(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_14(ptr, pVal))
    fun GetProviderNameList(pVal: CValuesRef<*>?): Int = memScoped { GetProviderNameList(pVal?.getPointer(this)) }
    fun GetKeyLengthList(bstrProviderName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_15(ptr, bstrProviderName, pVal))
    fun GetKeyLengthList(bstrProviderName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { GetKeyLengthList(bstrProviderName?.getPointer(this), pVal?.getPointer(this)) }
    fun GetHashAlgorithmList(bstrProviderName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_16(ptr, bstrProviderName, pVal))
    fun GetHashAlgorithmList(bstrProviderName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { GetHashAlgorithmList(bstrProviderName?.getPointer(this), pVal?.getPointer(this)) }
    fun GetPrivateKeyContainerList(bstrProviderName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_17(ptr, bstrProviderName, pVal))
    fun GetPrivateKeyContainerList(bstrProviderName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { GetPrivateKeyContainerList(bstrProviderName?.getPointer(this), pVal?.getPointer(this)) }
    fun GetExistingCACertificates(ppVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_18(ptr, ppVal))
    fun GetExistingCACertificates(ppVal: CValuesRef<*>?): Int = memScoped { GetExistingCACertificates(ppVal?.getPointer(this)) }
    fun CAImportPFX(bstrFileName: CPointer<*>?, bstrPasswd: CPointer<*>?, bOverwriteExistingKey: Short, ppVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_19(ptr, bstrFileName, bstrPasswd, bOverwriteExistingKey, ppVal))
    fun CAImportPFX(bstrFileName: CValuesRef<*>?, bstrPasswd: CValuesRef<*>?, bOverwriteExistingKey: Short, ppVal: CValuesRef<*>?): Int = memScoped { CAImportPFX(bstrFileName?.getPointer(this), bstrPasswd?.getPointer(this), bOverwriteExistingKey, ppVal?.getPointer(this)) }
    fun SetCADistinguishedName(bstrCADN: CPointer<*>?, bIgnoreUnicode: Short, bOverwriteExistingKey: Short, bOverwriteExistingCAInDS: Short): Int = checkHresult(abiICertSrvSetup_20(ptr, bstrCADN, bIgnoreUnicode, bOverwriteExistingKey, bOverwriteExistingCAInDS))
    fun SetCADistinguishedName(bstrCADN: CValuesRef<*>?, bIgnoreUnicode: Short, bOverwriteExistingKey: Short, bOverwriteExistingCAInDS: Short): Int = memScoped { SetCADistinguishedName(bstrCADN?.getPointer(this), bIgnoreUnicode, bOverwriteExistingKey, bOverwriteExistingCAInDS) }
    fun SetDatabaseInformation(bstrDBDirectory: CPointer<*>?, bstrLogDirectory: CPointer<*>?, bstrSharedFolder: CPointer<*>?, bForceOverwrite: Short): Int = checkHresult(abiICertSrvSetup_21(ptr, bstrDBDirectory, bstrLogDirectory, bstrSharedFolder, bForceOverwrite))
    fun SetDatabaseInformation(bstrDBDirectory: CValuesRef<*>?, bstrLogDirectory: CValuesRef<*>?, bstrSharedFolder: CValuesRef<*>?, bForceOverwrite: Short): Int = memScoped { SetDatabaseInformation(bstrDBDirectory?.getPointer(this), bstrLogDirectory?.getPointer(this), bstrSharedFolder?.getPointer(this), bForceOverwrite) }
    fun SetParentCAInformation(bstrCAConfiguration: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_22(ptr, bstrCAConfiguration))
    fun SetParentCAInformation(bstrCAConfiguration: CValuesRef<*>?): Int = memScoped { SetParentCAInformation(bstrCAConfiguration?.getPointer(this)) }
    fun SetWebCAInformation(bstrCAConfiguration: CPointer<*>?): Int = checkHresult(abiICertSrvSetup_23(ptr, bstrCAConfiguration))
    fun SetWebCAInformation(bstrCAConfiguration: CValuesRef<*>?): Int = memScoped { SetWebCAInformation(bstrCAConfiguration?.getPointer(this)) }
    fun Install(): Int = checkHresult(abiICertSrvSetup_24(ptr))
    fun PreUnInstall(bClientOnly: Short): Int = checkHresult(abiICertSrvSetup_25(ptr, bClientOnly))
    fun PostUnInstall(): Int = checkHresult(abiICertSrvSetup_26(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb760a1bbu, 0x4784u, 0x44c0u, 0x8f12555f0780ff25uL)
    }
}

interface ICertSrvSetupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CAErrorId(pVal: COpaquePointer?): Int
    fun get_CAErrorString(pVal: COpaquePointer?): Int
    fun InitializeDefaults(bServer: Short, bClient: Short): Int
    fun GetCASetupProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun SetCASetupProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun IsPropertyEditable(propertyId: Int, pbEditable: COpaquePointer?): Int
    fun GetSupportedCATypes(pCATypes: COpaquePointer?): Int
    fun GetProviderNameList(pVal: COpaquePointer?): Int
    fun GetKeyLengthList(bstrProviderName: COpaquePointer?, pVal: COpaquePointer?): Int
    fun GetHashAlgorithmList(bstrProviderName: COpaquePointer?, pVal: COpaquePointer?): Int
    fun GetPrivateKeyContainerList(bstrProviderName: COpaquePointer?, pVal: COpaquePointer?): Int
    fun GetExistingCACertificates(ppVal: COpaquePointer?): Int
    fun CAImportPFX(bstrFileName: COpaquePointer?, bstrPasswd: COpaquePointer?, bOverwriteExistingKey: Short, ppVal: COpaquePointer?): Int
    fun SetCADistinguishedName(bstrCADN: COpaquePointer?, bIgnoreUnicode: Short, bOverwriteExistingKey: Short, bOverwriteExistingCAInDS: Short): Int
    fun SetDatabaseInformation(bstrDBDirectory: COpaquePointer?, bstrLogDirectory: COpaquePointer?, bstrSharedFolder: COpaquePointer?, bForceOverwrite: Short): Int
    fun SetParentCAInformation(bstrCAConfiguration: COpaquePointer?): Int
    fun SetWebCAInformation(bstrCAConfiguration: COpaquePointer?): Int
    fun Install(): Int
    fun PreUnInstall(bClientOnly: Short): Int
    fun PostUnInstall(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb760a1bbu, 0x4784u, 0x44c0u, 0x8f12555f0780ff25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb760a1bbu, 0x4784u, 0x44c0u, 0x8f12555f0780ff25uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).get_CAErrorId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).get_CAErrorString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short -> implemented(self) { (it as ICertSrvSetupImpl).InitializeDefaults(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetCASetupProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).SetCASetupProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).IsPropertyEditable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetSupportedCATypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetProviderNameList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetKeyLengthList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetHashAlgorithmList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetPrivateKeyContainerList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).GetExistingCACertificates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).CAImportPFX(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: Short, a3: Short -> implemented(self) { (it as ICertSrvSetupImpl).SetCADistinguishedName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short -> implemented(self) { (it as ICertSrvSetupImpl).SetDatabaseInformation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).SetParentCAInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).SetWebCAInformation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).Install() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICertSrvSetupImpl).PreUnInstall(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupImpl).PostUnInstall() } },
            ))
        }
    }
}

private fun abiICertSrvSetupKeyInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICertSrvSetupKeyInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICertSrvSetupKeyInformation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformation_18(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ICertSrvSetupKeyInformation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ProviderName(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_7(ptr, pVal))
    fun get_ProviderName(pVal: CValuesRef<*>?): Int = memScoped { get_ProviderName(pVal?.getPointer(this)) }
    fun put_ProviderName(bstrVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_8(ptr, bstrVal))
    fun put_ProviderName(bstrVal: CValuesRef<*>?): Int = memScoped { put_ProviderName(bstrVal?.getPointer(this)) }
    fun get_Length(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_9(ptr, pVal))
    fun get_Length(pVal: CValuesRef<*>?): Int = memScoped { get_Length(pVal?.getPointer(this)) }
    fun put_Length(lVal: Int): Int = checkHresult(abiICertSrvSetupKeyInformation_10(ptr, lVal))
    fun get_Existing(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_11(ptr, pVal))
    fun get_Existing(pVal: CValuesRef<*>?): Int = memScoped { get_Existing(pVal?.getPointer(this)) }
    fun put_Existing(bVal: Short): Int = checkHresult(abiICertSrvSetupKeyInformation_12(ptr, bVal))
    fun get_ContainerName(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_13(ptr, pVal))
    fun get_ContainerName(pVal: CValuesRef<*>?): Int = memScoped { get_ContainerName(pVal?.getPointer(this)) }
    fun put_ContainerName(bstrVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_14(ptr, bstrVal))
    fun put_ContainerName(bstrVal: CValuesRef<*>?): Int = memScoped { put_ContainerName(bstrVal?.getPointer(this)) }
    fun get_HashAlgorithm(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_15(ptr, pVal))
    fun get_HashAlgorithm(pVal: CValuesRef<*>?): Int = memScoped { get_HashAlgorithm(pVal?.getPointer(this)) }
    fun put_HashAlgorithm(bstrVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_16(ptr, bstrVal))
    fun put_HashAlgorithm(bstrVal: CValuesRef<*>?): Int = memScoped { put_HashAlgorithm(bstrVal?.getPointer(this)) }
    fun get_ExistingCACertificate(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformation_17(ptr, pVal))
    fun get_ExistingCACertificate(pVal: CValuesRef<*>?): Int = memScoped { get_ExistingCACertificate(pVal?.getPointer(this)) }
    fun put_ExistingCACertificate(varVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiICertSrvSetupKeyInformation_18(ptr, varVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba73778u, 0x36dau, 0x4c39u, 0x8a85bcfa7d000793uL)
    }
}

interface ICertSrvSetupKeyInformationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ProviderName(pVal: COpaquePointer?): Int
    fun put_ProviderName(bstrVal: COpaquePointer?): Int
    fun get_Length(pVal: COpaquePointer?): Int
    fun put_Length(lVal: Int): Int
    fun get_Existing(pVal: COpaquePointer?): Int
    fun put_Existing(bVal: Short): Int
    fun get_ContainerName(pVal: COpaquePointer?): Int
    fun put_ContainerName(bstrVal: COpaquePointer?): Int
    fun get_HashAlgorithm(pVal: COpaquePointer?): Int
    fun put_HashAlgorithm(bstrVal: COpaquePointer?): Int
    fun get_ExistingCACertificate(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba73778u, 0x36dau, 0x4c39u, 0x8a85bcfa7d000793uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ba73778u, 0x36dau, 0x4c39u, 0x8a85bcfa7d000793uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_ProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).put_ProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).put_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_Existing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).put_Existing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_ContainerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).put_ContainerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).put_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationImpl).get_ExistingCACertificate(a0) } },
                null,
            ))
        }
    }
}

private fun abiICertSrvSetupKeyInformationCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformationCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertSrvSetupKeyInformationCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertSrvSetupKeyInformationCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICertSrvSetupKeyInformationCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformationCollection_7(ptr, ppVal))
    fun get__NewEnum(ppVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppVal?.getPointer(this)) }
    fun get_Item(Index: Int, pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformationCollection_8(ptr, Index, pVal))
    fun get_Item(Index: Int, pVal: CValuesRef<*>?): Int = memScoped { get_Item(Index, pVal?.getPointer(this)) }
    fun get_Count(pVal: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformationCollection_9(ptr, pVal))
    fun get_Count(pVal: CValuesRef<*>?): Int = memScoped { get_Count(pVal?.getPointer(this)) }
    fun Add(pIKeyInformation: CPointer<*>?): Int = checkHresult(abiICertSrvSetupKeyInformationCollection_10(ptr, pIKeyInformation))
    fun Add(pIKeyInformation: CValuesRef<*>?): Int = memScoped { Add(pIKeyInformation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe65c8b00u, 0xe58fu, 0x41f9u, 0xa9eca28d7427c844uL)
    }
}

interface ICertSrvSetupKeyInformationCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppVal: COpaquePointer?): Int
    fun get_Item(Index: Int, pVal: COpaquePointer?): Int
    fun get_Count(pVal: COpaquePointer?): Int
    fun Add(pIKeyInformation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe65c8b00u, 0xe58fu, 0x41f9u, 0xa9eca28d7427c844uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe65c8b00u, 0xe58fu, 0x41f9u, 0xa9eca28d7427c844uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertSrvSetupKeyInformationCollectionImpl).Add(a0) } },
            ))
        }
    }
}

private fun abiICertificateEnrollmentPolicyServerSetup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateEnrollmentPolicyServerSetup_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICertificateEnrollmentPolicyServerSetup_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertificateEnrollmentPolicyServerSetup_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertificateEnrollmentPolicyServerSetup_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICertificateEnrollmentPolicyServerSetup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICertificateEnrollmentPolicyServerSetup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ErrorString(pVal: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_7(ptr, pVal))
    fun get_ErrorString(pVal: CValuesRef<*>?): Int = memScoped { get_ErrorString(pVal?.getPointer(this)) }
    fun InitializeInstallDefaults(): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_8(ptr))
    fun GetProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_9(ptr, propertyId, pPropertyValue))
    fun GetProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { GetProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun SetProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_10(ptr, propertyId, pPropertyValue))
    fun SetProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { SetProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun Install(): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_11(ptr))
    fun UnInstall(pAuthKeyBasedRenewal: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentPolicyServerSetup_12(ptr, pAuthKeyBasedRenewal))
    fun UnInstall(pAuthKeyBasedRenewal: CValuesRef<*>?): Int = memScoped { UnInstall(pAuthKeyBasedRenewal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x859252ccu, 0x238cu, 0x4a88u, 0xb8fda37e7d04e68buL)
    }
}

interface ICertificateEnrollmentPolicyServerSetupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ErrorString(pVal: COpaquePointer?): Int
    fun InitializeInstallDefaults(): Int
    fun GetProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun SetProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun Install(): Int
    fun UnInstall(pAuthKeyBasedRenewal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x859252ccu, 0x238cu, 0x4a88u, 0xb8fda37e7d04e68buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x859252ccu, 0x238cu, 0x4a88u, 0xb8fda37e7d04e68buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).get_ErrorString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).InitializeInstallDefaults() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).Install() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentPolicyServerSetupImpl).UnInstall(a0) } },
            ))
        }
    }
}

private fun abiICertificateEnrollmentServerSetup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICertificateEnrollmentServerSetup_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICertificateEnrollmentServerSetup_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertificateEnrollmentServerSetup_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICertificateEnrollmentServerSetup_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICertificateEnrollmentServerSetup_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICertificateEnrollmentServerSetup_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICertificateEnrollmentServerSetup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ErrorString(pVal: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentServerSetup_7(ptr, pVal))
    fun get_ErrorString(pVal: CValuesRef<*>?): Int = memScoped { get_ErrorString(pVal?.getPointer(this)) }
    fun InitializeInstallDefaults(): Int = checkHresult(abiICertificateEnrollmentServerSetup_8(ptr))
    fun GetProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentServerSetup_9(ptr, propertyId, pPropertyValue))
    fun GetProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { GetProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun SetProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentServerSetup_10(ptr, propertyId, pPropertyValue))
    fun SetProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { SetProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun SetApplicationPoolCredentials(bstrUsername: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentServerSetup_11(ptr, bstrUsername, bstrPassword))
    fun SetApplicationPoolCredentials(bstrUsername: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { SetApplicationPoolCredentials(bstrUsername?.getPointer(this), bstrPassword?.getPointer(this)) }
    fun Install(): Int = checkHresult(abiICertificateEnrollmentServerSetup_12(ptr))
    fun UnInstall(pCAConfig: CPointer<*>?, pAuthentication: CPointer<*>?): Int = checkHresult(abiICertificateEnrollmentServerSetup_13(ptr, pCAConfig, pAuthentication))
    fun UnInstall(pCAConfig: CValuesRef<*>?, pAuthentication: CValuesRef<*>?): Int = memScoped { UnInstall(pCAConfig?.getPointer(this), pAuthentication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70027fdbu, 0x9dd9u, 0x4921u, 0x8944b35cb31bd2ecuL)
    }
}

interface ICertificateEnrollmentServerSetupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ErrorString(pVal: COpaquePointer?): Int
    fun InitializeInstallDefaults(): Int
    fun GetProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun SetProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun SetApplicationPoolCredentials(bstrUsername: COpaquePointer?, bstrPassword: COpaquePointer?): Int
    fun Install(): Int
    fun UnInstall(pCAConfig: COpaquePointer?, pAuthentication: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70027fdbu, 0x9dd9u, 0x4921u, 0x8944b35cb31bd2ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70027fdbu, 0x9dd9u, 0x4921u, 0x8944b35cb31bd2ecuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).get_ErrorString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).InitializeInstallDefaults() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).SetApplicationPoolCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).Install() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICertificateEnrollmentServerSetupImpl).UnInstall(a0, a1) } },
            ))
        }
    }
}

private fun abiIMSCEPSetup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSCEPSetup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSCEPSetup_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSCEPSetup_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMSCEPSetup_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMSCEPSetup_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSCEPSetup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSCEPSetup_14(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMSCEPSetup_15(self: COpaquePointer?, a0: Short, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMSCEPSetup_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSCEPSetup_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSCEPSetup_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSCEPSetup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_MSCEPErrorId(pVal: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_7(ptr, pVal))
    fun get_MSCEPErrorId(pVal: CValuesRef<*>?): Int = memScoped { get_MSCEPErrorId(pVal?.getPointer(this)) }
    fun get_MSCEPErrorString(pVal: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_8(ptr, pVal))
    fun get_MSCEPErrorString(pVal: CValuesRef<*>?): Int = memScoped { get_MSCEPErrorString(pVal?.getPointer(this)) }
    fun InitializeDefaults(): Int = checkHresult(abiIMSCEPSetup_9(ptr))
    fun GetMSCEPSetupProperty(propertyId: Int, pVal: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_10(ptr, propertyId, pVal))
    fun GetMSCEPSetupProperty(propertyId: Int, pVal: CValuesRef<*>?): Int = memScoped { GetMSCEPSetupProperty(propertyId, pVal?.getPointer(this)) }
    fun SetMSCEPSetupProperty(propertyId: Int, pPropertyValue: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_11(ptr, propertyId, pPropertyValue))
    fun SetMSCEPSetupProperty(propertyId: Int, pPropertyValue: CValuesRef<*>?): Int = memScoped { SetMSCEPSetupProperty(propertyId, pPropertyValue?.getPointer(this)) }
    fun SetAccountInformation(bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_12(ptr, bstrUserName, bstrPassword))
    fun SetAccountInformation(bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { SetAccountInformation(bstrUserName?.getPointer(this), bstrPassword?.getPointer(this)) }
    fun IsMSCEPStoreEmpty(pbEmpty: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_13(ptr, pbEmpty))
    fun IsMSCEPStoreEmpty(pbEmpty: CValuesRef<*>?): Int = memScoped { IsMSCEPStoreEmpty(pbEmpty?.getPointer(this)) }
    fun GetProviderNameList(bExchange: Short, pVal: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_14(ptr, bExchange, pVal))
    fun GetProviderNameList(bExchange: Short, pVal: CValuesRef<*>?): Int = memScoped { GetProviderNameList(bExchange, pVal?.getPointer(this)) }
    fun GetKeyLengthList(bExchange: Short, bstrProviderName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiIMSCEPSetup_15(ptr, bExchange, bstrProviderName, pVal))
    fun GetKeyLengthList(bExchange: Short, bstrProviderName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { GetKeyLengthList(bExchange, bstrProviderName?.getPointer(this), pVal?.getPointer(this)) }
    fun Install(): Int = checkHresult(abiIMSCEPSetup_16(ptr))
    fun PreUnInstall(): Int = checkHresult(abiIMSCEPSetup_17(ptr))
    fun PostUnInstall(): Int = checkHresult(abiIMSCEPSetup_18(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f7761bbu, 0x9f3bu, 0x4592u, 0x9ee09a73259c313euL)
    }
}

interface IMSCEPSetupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_MSCEPErrorId(pVal: COpaquePointer?): Int
    fun get_MSCEPErrorString(pVal: COpaquePointer?): Int
    fun InitializeDefaults(): Int
    fun GetMSCEPSetupProperty(propertyId: Int, pVal: COpaquePointer?): Int
    fun SetMSCEPSetupProperty(propertyId: Int, pPropertyValue: COpaquePointer?): Int
    fun SetAccountInformation(bstrUserName: COpaquePointer?, bstrPassword: COpaquePointer?): Int
    fun IsMSCEPStoreEmpty(pbEmpty: COpaquePointer?): Int
    fun GetProviderNameList(bExchange: Short, pVal: COpaquePointer?): Int
    fun GetKeyLengthList(bExchange: Short, bstrProviderName: COpaquePointer?, pVal: COpaquePointer?): Int
    fun Install(): Int
    fun PreUnInstall(): Int
    fun PostUnInstall(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f7761bbu, 0x9f3bu, 0x4592u, 0x9ee09a73259c313euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f7761bbu, 0x9f3bu, 0x4592u, 0x9ee09a73259c313euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).get_MSCEPErrorId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).get_MSCEPErrorString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).InitializeDefaults() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetMSCEPSetupProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).SetMSCEPSetupProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).SetAccountInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).IsMSCEPStoreEmpty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetProviderNameList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).GetKeyLengthList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).Install() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).PreUnInstall() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSCEPSetupImpl).PostUnInstall() } },
            ))
        }
    }
}

class INFORMATIONCARD_ASYMMETRIC_CRYPTO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var keySize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var keyExchangeAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var signatureAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class INFORMATIONCARD_CRYPTO_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var expiration: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var cryptoParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class INFORMATIONCARD_HASH_CRYPTO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var hashSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val transform: INFORMATIONCARD_TRANSFORM_CRYPTO_PARAMETERS get() = memberAt(4L)
}

class INFORMATIONCARD_SYMMETRIC_CRYPTO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var keySize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var blockSize: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var feedbackSize: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class INFORMATIONCARD_TRANSFORM_CRYPTO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var inputBlockSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var outputBlockSize: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var canTransformMultipleBlocks: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var canReuseTransform: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class InFileSignatureResource(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCrcOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgbSignature: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class KEY_TYPE_SUBTYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Type: GUID get() = memberAt(4L)
    val Subtype: GUID get() = memberAt(20L)
}

typealias MSCEPSetupProperty = Int

const val ENUM_CEPSETUPPROP_USELOCALSYSTEM: Int = 0

const val ENUM_CEPSETUPPROP_USECHALLENGE: Int = 1

const val ENUM_CEPSETUPPROP_RANAME_CN: Int = 2

const val ENUM_CEPSETUPPROP_RANAME_EMAIL: Int = 3

const val ENUM_CEPSETUPPROP_RANAME_COMPANY: Int = 4

const val ENUM_CEPSETUPPROP_RANAME_DEPT: Int = 5

const val ENUM_CEPSETUPPROP_RANAME_CITY: Int = 6

const val ENUM_CEPSETUPPROP_RANAME_STATE: Int = 7

const val ENUM_CEPSETUPPROP_RANAME_COUNTRY: Int = 8

const val ENUM_CEPSETUPPROP_SIGNINGKEYINFORMATION: Int = 9

const val ENUM_CEPSETUPPROP_EXCHANGEKEYINFORMATION: Int = 10

const val ENUM_CEPSETUPPROP_CAINFORMATION: Int = 11

const val ENUM_CEPSETUPPROP_MSCEPURL: Int = 12

const val ENUM_CEPSETUPPROP_CHALLENGEURL: Int = 13

typealias NCRYPT_ALGORITHM_NAME_CLASS = UInt

const val NCRYPT_ASYMMETRIC_ENCRYPTION_INTERFACE: UInt = 0x3u

const val NCRYPT_SECRET_AGREEMENT_INTERFACE: UInt = 0x4u

const val NCRYPT_SIGNATURE_INTERFACE: UInt = 0x5u

class NCRYPT_ALLOC_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAlloc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class NCRYPT_CIPHER_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbIV: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbIV: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbOtherInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbOtherInfo: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NCRYPT_EXPORTED_ISOLATED_KEY_ENVELOPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Header: NCRYPT_EXPORTED_ISOLATED_KEY_HEADER get() = memberAt(0L)
}

class NCRYPT_EXPORTED_ISOLATED_KEY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var KeyUsage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbAlgName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbNonce: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbAuthTag: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbWrappingKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbIsolatedKey: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias NCRYPT_FLAGS = UInt

const val NCRYPT_SILENT_FLAG: UInt = 0x40u

const val NCRYPT_NO_PADDING_FLAG: UInt = 0x1u

const val NCRYPT_PAD_OAEP_FLAG: UInt = 0x4u

const val NCRYPT_PAD_PKCS1_FLAG: UInt = 0x2u

const val NCRYPT_REGISTER_NOTIFY_FLAG: UInt = 0x1u

const val NCRYPT_UNREGISTER_NOTIFY_FLAG: UInt = 0x2u

const val NCRYPT_MACHINE_KEY_FLAG: UInt = 0x20u

const val NCRYPT_UNPROTECT_NO_DECRYPT: UInt = 0x1u

const val NCRYPT_OVERWRITE_KEY_FLAG: UInt = 0x80u

const val NCRYPT_NO_KEY_VALIDATION: UInt = 0x8u

const val NCRYPT_WRITE_KEY_TO_LEGACY_STORE_FLAG: UInt = 0x200u

const val NCRYPT_PAD_PSS_FLAG: UInt = 0x8u

const val NCRYPT_PERSIST_FLAG: UInt = 0x80000000u

const val NCRYPT_PERSIST_ONLY_FLAG: UInt = 0x40000000u

typealias NCRYPT_HANDLE = ULong

typealias NCRYPT_HASH_HANDLE = ULong

class NCRYPT_ISOLATED_KEY_ATTESTED_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbPublicKeyBlob: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class NCRYPT_KEY_ACCESS_POLICY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPolicyFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbUserSid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbApplicationSid: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NCRYPT_KEY_ATTEST_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbKeyBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbKeyBlob: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbKeyAuth: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbKeyAuth: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NCRYPT_KEY_BLOB_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMagic: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbAlgName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbKeyData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias NCRYPT_KEY_HANDLE = ULong

class NCRYPT_KEY_STORAGE_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var OpenProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OpenKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CreatePersistedKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var GetProviderProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GetKeyProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SetProviderProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SetKeyProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var FinalizeKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DeleteKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var FreeProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var FreeKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var FreeBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Encrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var Decrypt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var IsAlgSupported: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var EnumAlgorithms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var EnumKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var ImportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var SignHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var PromptUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var NotifyChangeKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var SecretAgreement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var DeriveKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var FreeSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var KeyDerivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var CreateClaim: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var VerifyClaim: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
}

typealias NCRYPT_OPERATION = UInt

const val NCRYPT_CIPHER_OPERATION: UInt = 0x1u

const val NCRYPT_HASH_OPERATION: UInt = 0x2u

const val NCRYPT_ASYMMETRIC_ENCRYPTION_OPERATION: UInt = 0x4u

const val NCRYPT_SECRET_AGREEMENT_OPERATION: UInt = 0x8u

const val NCRYPT_SIGNATURE_OPERATION: UInt = 0x10u

class NCRYPT_PCP_HMAC_AUTH_SIGNATURE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iExpiration: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val pabNonce: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val pabPolicyRef: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val pabHMAC: CPointer<UByteVar> get() = arrayMemberAt(72L)
}

class NCRYPT_PCP_RAW_POLICYDIGEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbDigest: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NCRYPT_PCP_TPM_FW_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var major1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var major2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var minor1: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var minor2: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class NCRYPT_PCP_TPM_WEB_AUTHN_ATTESTATION_STATEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HeaderSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbCertifyInfo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbTpmPublic: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NCRYPT_PLATFORM_ATTEST_PADDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pcrMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NCRYPT_PQ_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbBCryptType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbBCryptBlob: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class NCRYPT_PROTECT_STREAM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pfnStreamOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvCallbackCtxt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NCRYPT_PROTECT_STREAM_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pfnStreamOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvCallbackCtxt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NCRYPT_PROV_HANDLE = ULong

typealias NCRYPT_SECRET_HANDLE = ULong

class NCRYPT_SSL_CIPHER_LENGTHS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHeaderLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFixedTrailerLen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxVariableTrailerLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NCRYPT_SSL_CIPHER_SUITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(676, 4)

    var dwProtocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCipherSuite: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwBaseCipherSuite: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szCipherSuite: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val szCipher: CPointer<UShortVar> get() = arrayMemberAt(140L)
    var dwCipherLen: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var dwCipherBlockLen: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    val szHash: CPointer<UShortVar> get() = arrayMemberAt(276L)
    var dwHashLen: UInt
        get() = memberAt<UIntVar>(404L).value
        set(value) {
            memberAt<UIntVar>(404L).value = value
        }
    val szExchange: CPointer<UShortVar> get() = arrayMemberAt(408L)
    var dwMinExchangeLen: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
    var dwMaxExchangeLen: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    val szCertificate: CPointer<UShortVar> get() = arrayMemberAt(544L)
    var dwKeyType: UInt
        get() = memberAt<UIntVar>(672L).value
        set(value) {
            memberAt<UIntVar>(672L).value = value
        }
}

class NCRYPT_SSL_CIPHER_SUITE_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(808, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCipherSuite: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBaseCipherSuite: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val szCipherSuite: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val szCipher: CPointer<UShortVar> get() = arrayMemberAt(144L)
    var dwCipherLen: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var dwCipherBlockLen: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    val szHash: CPointer<UShortVar> get() = arrayMemberAt(280L)
    var dwHashLen: UInt
        get() = memberAt<UIntVar>(408L).value
        set(value) {
            memberAt<UIntVar>(408L).value = value
        }
    val szExchange: CPointer<UShortVar> get() = arrayMemberAt(412L)
    var dwMinExchangeLen: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwMaxExchangeLen: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
    val szCertificate: CPointer<UShortVar> get() = arrayMemberAt(548L)
    var dwKeyType: UInt
        get() = memberAt<UIntVar>(676L).value
        set(value) {
            memberAt<UIntVar>(676L).value = value
        }
    val szCipherMode: CPointer<UShortVar> get() = arrayMemberAt(680L)
}

class NCRYPT_SSL_ECC_CURVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(780, 4)

    val szCurveName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szOID: CPointer<ByteVar> get() = arrayMemberAt(510L)
    var dwPublicKeyLength: UInt
        get() = memberAt<UIntVar>(768L).value
        set(value) {
            memberAt<UIntVar>(768L).value = value
        }
    var dwCurveType: UInt
        get() = memberAt<UIntVar>(772L).value
        set(value) {
            memberAt<UIntVar>(772L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(776L).value
        set(value) {
            memberAt<UIntVar>(776L).value = value
        }
}

class NCRYPT_SSL_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(336, 8)

    val Version: BCRYPT_INTERFACE_VERSION get() = memberAt(0L)
    var ComputeClientAuthHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ComputeEapKeyBlock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ComputeFinishedHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CreateEphemeralKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CreateHandshakeHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DecryptPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EncryptPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var EnumCipherSuites: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ExportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var FreeBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var FreeObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var GenerateMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var GenerateSessionKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var GetKeyProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var GetProviderProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var HashHandshake: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ImportMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var ImportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var LookupCipherSuiteInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var OpenPrivateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var OpenProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var SignHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var VerifySignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var LookupCipherLengths: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var CreateClientAuthHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var GetCipherSuitePRFHashAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var ComputeSessionHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var GeneratePreMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var EnumEccCurves: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var ExportKeyingMaterial: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var ExtractEarlyKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var ExtractHandshakeKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var ExtractMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var ExpandTrafficKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var ExpandWriteKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var ExpandExporterMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var EnumCipherSuitesEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var ExpandResumptionMasterKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var DuplicateTranscriptHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var ExpandBinderKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var ExpandPreSharedKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
}

class NCRYPT_SUPPORTED_LENGTHS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwMinLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMaxLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwIncrement: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDefaultLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NCRYPT_TPM_LOADABLE_KEY_BLOB_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbHeader: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbPublic: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbPrivate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NCRYPT_TPM_PERSISTENT_KEY_BLOB_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbHeader: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var tpmHandle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class NCRYPT_TPM_PLATFORM_ATTESTATION_STATEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pcrAlg: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbQuote: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbPcrs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NCRYPT_UI_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszCreationTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class NCRYPT_UI_POLICY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbCreationTitle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFriendlyName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbDescription: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NCRYPT_VBS_IDENTITY_ATTESTATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbAttributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbNonce: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbHashAlg: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbPadding: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbSignatureAlg: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class NCRYPT_VBS_IDENTITY_ATTESTATION_PADDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPaddingScheme: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbHashAlg: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulSalt: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NCRYPT_VBS_IDENTITY_KEY_ATTESTATION_CLAIM_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulKeyFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszSignatureHashAlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulPaddingScheme: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszPaddingHashAlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulPaddingSalt: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NCRYPT_VBS_KEY_ATTESTATION_STATEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ClaimType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class NCRYPT_VBS_ROOT_ATTESTATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbAttributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbNonce: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbReport: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbSignature: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NCRYPT_VBS_ROOT_KEY_ATTESTATION_CLAIM_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulKeyFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullTrustletId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ulTrustletSecurityVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulTrustletDebuggable: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NCryptAlgorithmName(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAlgOperations: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NCryptKeyName(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszAlgid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwLegacyKeySpec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NCryptProviderName(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class OCSP_BASIC_RESPONSE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pRevokedInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val CertId: OCSP_CERT_ID get() = memberAt(0L)
    var dwCertStatus: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(80L)
    val ThisUpdate: platform.windows.FILETIME get() = memberAt(88L)
    val NextUpdate: platform.windows.FILETIME get() = memberAt(96L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class OCSP_BASIC_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val ByNameResponderId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
        val ByKeyResponderId: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    }

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwResponderIdChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    val ProducedAt: platform.windows.FILETIME get() = memberAt(24L)
    var cResponseEntry: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgResponseEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class OCSP_BASIC_REVOKED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val RevocationDate: platform.windows.FILETIME get() = memberAt(0L)
    var dwCrlReasonCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class OCSP_BASIC_SIGNED_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val ToBeSigned: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    val SignatureInfo: OCSP_SIGNATURE_INFO get() = memberAt(16L)
}

class OCSP_CERT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val HashAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val IssuerNameHash: CRYPT_INTEGER_BLOB get() = memberAt(24L)
    val IssuerKeyHash: CRYPT_INTEGER_BLOB get() = memberAt(40L)
    val SerialNumber: CRYPT_INTEGER_BLOB get() = memberAt(56L)
}

class OCSP_REQUEST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val CertId: OCSP_CERT_ID get() = memberAt(0L)
    var cExtension: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class OCSP_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pRequestorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cRequestEntry: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rgRequestEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cExtension: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rgExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class OCSP_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszObjId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Value: CRYPT_INTEGER_BLOB get() = memberAt(16L)
}

class OCSP_SIGNATURE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val SignatureAlgorithm: CRYPT_ALGORITHM_IDENTIFIER get() = memberAt(0L)
    val Signature: CRYPT_BIT_BLOB get() = memberAt(24L)
    var cCertEncoded: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rgCertEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class OCSP_SIGNED_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ToBeSigned: CRYPT_INTEGER_BLOB get() = memberAt(0L)
    var pOptionalSignatureInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class OFFLOAD_PRIVATE_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbPrime1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbPrime2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pbPrime1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pbPrime2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PIN_CACHE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PinCachePolicyType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwPinCachePolicyInfo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias PIN_CACHE_POLICY_TYPE = Int

const val PinCacheNormal: Int = 0

const val PinCacheTimed: Int = 1

const val PinCacheNone: Int = 2

const val PinCacheAlwaysPrompt: Int = 3

class PIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PinType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PinPurpose: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwChangePermission: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwUnblockPermission: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val PinCachePolicy: PIN_CACHE_POLICY get() = memberAt(20L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class PKCS12_PBES2_EXPORT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hNcryptDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPbes2Alg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class POLICY_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var targetEndpointAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var issuerEndpointAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var issuedTokenParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var privacyNoticeLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var privacyNoticeVersion: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var useManagedPresentation: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class PRIVKEYVER3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bitlenP: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bitlenQ: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bitlenJ: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bitlenX: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val DSSSeed: DSSSEED get() = memberAt(20L)
}

class PROV_ENUMALGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var aiAlgid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBitLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNameLen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class PROV_ENUMALGS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    var aiAlgid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDefaultLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinLen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwProtocols: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNameLen: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var dwLongNameLen: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val szLongName: CPointer<ByteVar> get() = arrayMemberAt(48L)
}

class PUBKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bitlen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PUBKEYVER3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bitlenP: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bitlenQ: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bitlenJ: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val DSSSeed: DSSSEED get() = memberAt(16L)
}

class PUBLICKEYSTRUC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var bType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var aiKeyAlg: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias PaddingMode = Int

const val None: Int = 1

const val PKCS7: Int = 2

const val Zeros: Int = 3

const val ANSIX923: Int = 4

const val ISO10126: Int = 5

class RECIPIENTPOLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val recipient: ENDPOINTADDRESS get() = memberAt(0L)
    val issuer: ENDPOINTADDRESS get() = memberAt(32L)
    var tokenType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val requiredClaims: CLAIMLIST get() = memberAt(72L)
    val optionalClaims: CLAIMLIST get() = memberAt(88L)
    var privacyUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var privacyVersion: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class RECIPIENTPOLICY2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val recipient: ENDPOINTADDRESS2 get() = memberAt(0L)
    val issuer: ENDPOINTADDRESS2 get() = memberAt(32L)
    var tokenType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val requiredClaims: CLAIMLIST get() = memberAt(72L)
    val optionalClaims: CLAIMLIST get() = memberAt(88L)
    var privacyUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var privacyVersion: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class ROOT_INFO_LUID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var LowPart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HighPart: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class RSAPUBKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bitlen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pubexp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SCHANNEL_ALG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwUse: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Algid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cBits: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias SECRET_PURPOSE = Int

const val AuthenticationPin: Int = 0

const val DigitalSignaturePin: Int = 1

const val EncryptionPin: Int = 2

const val NonRepudiationPin: Int = 3

const val AdministratorPin: Int = 4

const val PrimaryCardPin: Int = 5

const val UnblockOnlyPin: Int = 6

typealias SECRET_TYPE = Int

const val AlphaNumericPinType: Int = 0

const val ExternalPinType: Int = 1

const val ChallengeResponsePinType: Int = 2

const val EmptyPinType: Int = 3

class SIGNER_ATTR_AUTHCODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fCommercial: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fIndividual: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SIGNER_BLOB_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pGuidSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbBlob: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SIGNER_CERT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pwszSpcFile: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pCertStoreInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSpcChainInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCertChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SIGNER_CERT_CHOICE = UInt

const val SIGNER_CERT_SPC_FILE: UInt = 0x1u

const val SIGNER_CERT_STORE: UInt = 0x2u

const val SIGNER_CERT_SPC_CHAIN: UInt = 0x3u

typealias SIGNER_CERT_POLICY = UInt

const val SIGNER_CERT_POLICY_STORE: UInt = 0x1u

const val SIGNER_CERT_POLICY_CHAIN: UInt = 0x2u

const val SIGNER_CERT_POLICY_SPC: UInt = 0x4u

const val SIGNER_CERT_POLICY_CHAIN_NO_ROOT: UInt = 0x8u

class SIGNER_CERT_STORE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSigningCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCertPolicy: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SIGNER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbBlob: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SIGNER_DIGEST_SIGN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pfnAuthenticodeDigestSign: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pfnAuthenticodeDigestSignWithFileHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pfnAuthenticodeDigestSignEx: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pfnAuthenticodeDigestSignExWithFileHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDigestSignChoice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var pMetadataBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwReserved3: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SIGNER_DIGEST_SIGN_INFO_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAuthenticodeDigestSign: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMetadataBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SIGNER_DIGEST_SIGN_INFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAuthenticodeDigestSign: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnAuthenticodeDigestSignEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMetadataBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SIGNER_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SIGNER_PRIVATE_KEY_CHOICE = UInt

const val PVK_TYPE_FILE_NAME: UInt = 0x1u

const val PVK_TYPE_KEYCONTAINER: UInt = 0x2u

class SIGNER_PROVIDER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pwszPvkFileName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwszKeyContainer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwProviderType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwKeySpec: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwPvkChoice: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

typealias SIGNER_SIGNATURE_ATTRIBUTE_CHOICE = UInt

const val SIGNER_NO_ATTR: UInt = 0x0u

const val SIGNER_AUTHCODE_ATTR: UInt = 0x1u

class SIGNER_SIGNATURE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pAttrAuthcode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var algidHash: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAttrChoice: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var psAuthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var psUnauthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias SIGNER_SIGN_FLAGS = UInt

const val SIG_APPEND: UInt = 0x1000u

const val SPC_INC_PE_RESOURCES_FLAG: UInt = 0x80u

const val SPC_INC_PE_DEBUG_INFO_FLAG: UInt = 0x40u

const val SPC_INC_PE_IMPORT_ADDR_TABLE_FLAG: UInt = 0x20u

const val SPC_EXC_PE_PAGE_HASHES_FLAG: UInt = 0x10u

const val SPC_INC_PE_PAGE_HASHES_FLAG: UInt = 0x100u

const val SPC_DIGEST_GENERATE_FLAG: UInt = 0x200u

const val SPC_DIGEST_SIGN_FLAG: UInt = 0x400u

const val SPC_DIGEST_SIGN_EX_FLAG: UInt = 0x4000u

class SIGNER_SPC_CHAIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszSpcFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCertPolicy: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias SIGNER_SUBJECT_CHOICE = UInt

const val SIGNER_SUBJECT_FILE: UInt = 0x1u

const val SIGNER_SUBJECT_BLOB: UInt = 0x2u

class SIGNER_SUBJECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pSignerFileInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pSignerBlobInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pdwIndex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSubjectChoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

typealias SIGNER_TIMESTAMP_FLAGS = UInt

const val SIGNER_TIMESTAMP_AUTHENTICODE: UInt = 0x1u

const val SIGNER_TIMESTAMP_RFC3161: UInt = 0x2u

class SSL_ECCKEY_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwCurveType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SSL_F12_EXTRA_CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwErrorLevel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwErrorCategory: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val wszErrorText: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

class SSL_HPKP_HEADER_EXTRA_CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rgpszHpkpValue: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
}

class SSL_KEY_PIN_EXTRA_CERT_CHAIN_POLICY_PARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SSL_KEY_PIN_EXTRA_CERT_CHAIN_POLICY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1032, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lError: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val wszErrorText: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class TLS_HYBRID_KEYEXCHANGE_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwKeyType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumBlobs: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val rgwszBlobTypes: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
    val rgbBlobs: CPointer<COpaquePointerVar> get() = arrayMemberAt(48L)
}

class TLS_KEM_CIPHERTEXT_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class VTableProvStruc(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FuncVerifyImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FuncReturnhWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwProvType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbContextInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbContextInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszProvName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class VTableProvStrucW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FuncVerifyImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FuncReturnhWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwProvType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbContextInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbContextInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pszProvName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

