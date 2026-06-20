package com.example.core_ai_offline.core.security


import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import java.security.SecureRandom
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PassphraseManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private companion object {
        const val PREFS_FILE = "core_ai_secure_prefs"
        const val KEY_DB_PASSPHRASE = "db_passphrase_hex"
        const val PASSPHRASE_BYTE_LENGTH = 32
    }

    private val prefs by lazy {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        EncryptedSharedPreferences.create(
            context,
            PREFS_FILE,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    /**
     * Returns the stable DB passphrase as a ByteArray.
     * Generates and persists a new random one on first call.
     * Caller is responsible for zeroing the array after use.
     */
    fun getOrCreatePassphrase(): ByteArray {
        val existing = prefs.getString(KEY_DB_PASSPHRASE, null)
        if (existing != null) return hexToBytes(existing)

        val random = ByteArray(PASSPHRASE_BYTE_LENGTH)
        SecureRandom().nextBytes(random)
        prefs.edit().putString(KEY_DB_PASSPHRASE, bytesToHex(random)).apply()
        return random
    }

    private fun bytesToHex(bytes: ByteArray): String =
        bytes.joinToString("") { "%02x".format(it) }

    private fun hexToBytes(hex: String): ByteArray =
        ByteArray(hex.length / 2) { hex.substring(it * 2, it * 2 + 2).toInt(16).toByte() }
}