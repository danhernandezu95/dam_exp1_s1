package com.dhpackage.myrrss.data

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.net.Uri

class PaisDatabaseHelper(
    context: Context
) : SQLiteOpenHelper(
    context,
    "paises.db",
    null,
    1
) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE paises (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT UNIQUE,
                capital TEXT,
                region TEXT,
                poblacion INTEGER,
                dato_interesante TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS paises")
        onCreate(db)
    }
}

class PaisContentProvider : ContentProvider() {

    companion object {

        const val AUTHORITY =
            "com.dhpackage.myrrss.paisprovider"

        val CONTENT_URI: Uri =
            Uri.parse("content://$AUTHORITY/paises")
    }

    private lateinit var database: SQLiteDatabase

    override fun onCreate(): Boolean {

        val context = context ?: return false

        database = PaisDatabaseHelper(context)
            .writableDatabase

        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor? {

        return database.query(
            "paises",
            projection,
            selection,
            selectionArgs,
            null,
            null,
            sortOrder
        )
    }

    override fun insert(
        uri: Uri,
        values: ContentValues?
    ): Uri? {

        if (values == null) {
            return null
        }

        val id = database.insertWithOnConflict(
            "paises",
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )

        return Uri.withAppendedPath(
            CONTENT_URI,
            id.toString()
        )
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int {

        if (values == null) {
            return 0
        }

        return database.update(
            "paises",
            values,
            selection,
            selectionArgs
        )
    }

    override fun delete(
        uri: Uri,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int {

        return database.delete(
            "paises",
            selection,
            selectionArgs
        )
    }

    override fun getType(uri: Uri): String? {

        return "vnd.android.cursor.dir/vnd.com.dhpackage.myrrss.pais"
    }
}