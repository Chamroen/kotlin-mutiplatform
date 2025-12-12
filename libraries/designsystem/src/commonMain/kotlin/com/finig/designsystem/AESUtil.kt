package com.finig.designsystem

import korlibs.crypto.*
import kotlin.io.encoding.Base64

fun encryptAesCbc(text: String, key: ByteArray, iv: ByteArray): String {
    val encrypted = AES.encryptAesCbc(
        data = text.encodeToByteArray(),
        key = key,
        iv = iv,
        padding = Padding.PKCS7Padding
    )
    return Base64.encode(encrypted)
}

fun decryptAesCbc(data: ByteArray, key: ByteArray, iv: ByteArray): String {
    val decrypted = AES.decryptAesCbc(
        data = data,
        key = key,
        iv = iv,
        padding = Padding.PKCS7Padding
    )
    return decrypted.decodeToString()
}