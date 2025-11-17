package com.example.reserved.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MiDbHelper(context: Context) : SQLiteOpenHelper(
    context,
    // Referencia corregida a la constante dentro del objeto DatabaseContract
    DatabaseContract.DATABASE_NAME,
    null, // Cursor factory
    // Referencia corregida a la constante dentro del objeto DatabaseContract
    DatabaseContract.DATABASE_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        // Ejecuta el SQL para crear la tabla de usuarios
        db.execSQL(DatabaseContract.SQL_CREATE_ENTRIES)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Borra y recrea las tablas
        db.execSQL(DatabaseContract.SQL_DELETE_ENTRIES)
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onUpgrade(db, oldVersion, newVersion)
    }
}
