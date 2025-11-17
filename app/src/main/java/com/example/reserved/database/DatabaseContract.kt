package com.example.reserved.database

import android.provider.BaseColumns

object DatabaseContract {
    // --- CONSTANTES GLOBALES FALTANTES ---
    const val DATABASE_NAME = "ReservedDB.db"
    const val DATABASE_VERSION = 1
    // -------------------------------------

    // Clase interna para la tabla "users"
    object UserEntry : BaseColumns {
        const val TABLE_NAME = "users"
        const val COLUMN_NAME_FULLNAME = "full_name"
        const val COLUMN_NAME_EMAIL = "email" // Usaremos el email como dato único o para login
        const val COLUMN_NAME_PASSWORD = "password" // Contraseña (en una app real, debe estar hasheada)
    }

    // Sentencia SQL para crear la tabla
    const val SQL_CREATE_ENTRIES =
        "CREATE TABLE ${UserEntry.TABLE_NAME} (" +
                "${BaseColumns._ID} INTEGER PRIMARY KEY," +
                "${UserEntry.COLUMN_NAME_FULLNAME} TEXT," +
                "${UserEntry.COLUMN_NAME_EMAIL} TEXT UNIQUE," + // UNIQUE asegura que no haya emails duplicados
                "${UserEntry.COLUMN_NAME_PASSWORD} TEXT)"

    // Sentencia SQL para eliminar la tabla
    const val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS ${UserEntry.TABLE_NAME}"
}
