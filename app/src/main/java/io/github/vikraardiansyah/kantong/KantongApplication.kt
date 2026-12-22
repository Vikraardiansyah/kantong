package io.github.vikraardiansyah.kantong

import android.app.Application
import androidx.room.Room
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import io.github.vikraardiansyah.kantong.data.KantongDatabase
import io.github.vikraardiansyah.kantong.data.RoomExpenseRepository

class KantongApplication : Application() {
    private val database: KantongDatabase by lazy {
        Room.databaseBuilder(this, KantongDatabase::class.java, "kantong.db").build()
    }

    val repository: ExpenseRepository by lazy {
        RoomExpenseRepository(database.expenseDao())
    }
}