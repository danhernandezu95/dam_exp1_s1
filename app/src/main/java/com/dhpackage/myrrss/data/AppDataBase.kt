package com.dhpackage.myrrss.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UsuarioEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
}