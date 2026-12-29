package com.tw.appcommon.utils.crypto

import dev.whyoleg.cryptography.BinarySize.Companion.bits
import dev.whyoleg.cryptography.CryptographyProvider
import dev.whyoleg.cryptography.algorithms.AES
import dev.whyoleg.cryptography.algorithms.RSA
import dev.whyoleg.cryptography.algorithms.SHA256
import kotlin.io.encoding.Base64

/** UTF-8 text, standard Base64 ciphertext and lowercase hexadecimal digests. */
object CryptoUtils {
  private val provider = CryptographyProvider.Default
  private val aes get() = provider.get(AES.GCM)
  private val rsa get() = provider.get(RSA.OAEP)

  suspend fun sha256(value: String): String =
    provider.get(SHA256).hasher().hash(value.encodeToByteArray()).toHexString()

  suspend fun generateAES256Key(): ByteArray =
    aes.keyGenerator(256.bits).generateKey().encodeToByteArray(AES.Key.Format.RAW)

  private suspend fun aesKey(key: ByteArray): AES.GCM.Key {
    require(key.size == 32) { "AES-256 requires a 32-byte key" }
    return aes.keyDecoder().decodeFromByteArray(AES.Key.Format.RAW, key)
  }

  /** The provider generates a fresh nonce and includes it in the authenticated payload. */
  suspend fun encryptAES256(value: String, key: ByteArray): String =
    Base64.encode(aesKey(key).cipher().encrypt(value.encodeToByteArray()))

  suspend fun decryptAES256(value: String, key: ByteArray): String =
    aesKey(key).cipher().decrypt(Base64.decode(value)).decodeToString()

  class RSAKeyPair(val publicKeyPem: String, val privateKeyPem: String)

  suspend fun generateRSAKeyPair(): RSAKeyPair {
    val pair = rsa.keyPairGenerator(3072.bits, SHA256).generateKey()
    return RSAKeyPair(
      pair.publicKey.encodeToByteArray(RSA.PublicKey.Format.PEM).decodeToString(),
      pair.privateKey.encodeToByteArray(RSA.PrivateKey.Format.PEM).decodeToString()
    )
  }

  /** RSA-OAEP with SHA-256. A 3072-bit key accepts up to 318 UTF-8 bytes. */
  suspend fun encryptRSA(value: String, publicKeyPem: String): String {
    val key = rsa.publicKeyDecoder(SHA256)
      .decodeFromByteArray(RSA.PublicKey.Format.PEM, publicKeyPem.encodeToByteArray())
    return Base64.encode(key.encryptor().encrypt(value.encodeToByteArray()))
  }

  suspend fun decryptRSA(value: String, privateKeyPem: String): String {
    val key = rsa.privateKeyDecoder(SHA256)
      .decodeFromByteArray(RSA.PrivateKey.Format.PEM, privateKeyPem.encodeToByteArray())
    return key.decryptor().decrypt(Base64.decode(value)).decodeToString()
  }
}
