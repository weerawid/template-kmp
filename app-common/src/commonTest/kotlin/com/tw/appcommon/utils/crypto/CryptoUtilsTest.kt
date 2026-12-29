package com.tw.appcommon.utils.crypto

import kotlinx.coroutines.test.runTest
import kotlin.io.encoding.Base64
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals

class CryptoUtilsTest {
  @Test
  fun sha256ReturnsLowercaseHex() = runTest {
    assertEquals(
      "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
      CryptoUtils.sha256("abc")
    )
  }

  @Test
  fun aesUsesFreshNonceAndAuthenticatesCiphertext() = runTest {
    val key = CryptoUtils.generateAES256Key()
    assertEquals(32, key.size)
    val message = "ภาษาไทย 🔒"
    val encrypted = CryptoUtils.encryptAES256(message, key)
    assertNotEquals(encrypted, CryptoUtils.encryptAES256(message, key))
    assertEquals(message, CryptoUtils.decryptAES256(encrypted, key))
    val modified = Base64.decode(encrypted)
    modified[modified.lastIndex] = (modified.last().toInt() xor 1).toByte()
    assertFails { CryptoUtils.decryptAES256(Base64.encode(modified), key) }
    assertFailsWith<IllegalArgumentException> { CryptoUtils.encryptAES256(message, ByteArray(16)) }
  }

  @Test
  fun rsaOaepRoundTripWithPemKeys() = runTest {
    val keys = CryptoUtils.generateRSAKeyPair()
    val message = "KMP 🔒"
    val encrypted = CryptoUtils.encryptRSA(message, keys.publicKeyPem)
    assertEquals(384, Base64.decode(encrypted).size)
    assertEquals(message, CryptoUtils.decryptRSA(encrypted, keys.privateKeyPem))
  }
}
