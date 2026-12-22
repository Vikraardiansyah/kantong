package io.github.vikraardiansyah.kantong.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ExpenseEntity::class], version = 1)
abstract class KantongDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
}