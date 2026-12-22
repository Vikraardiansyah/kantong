package io.github.vikraardiansyah.kantong.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.github.vikraardiansyah.kantong.data.local.ExpenseDao
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import io.github.vikraardiansyah.kantong.data.local.KantongDatabase
import io.github.vikraardiansyah.kantong.data.RoomExpenseRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KantongDatabase =
        Room.databaseBuilder(context, KantongDatabase::class.java, "kantong.db").build()

    @Provides
    fun provideExpenseDao(database: KantongDatabase): ExpenseDao = database.expenseDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindExpenseRepository(impl: RoomExpenseRepository): ExpenseRepository
}