package com.proect.memorylabyrinth.di


import android.content.Context
import androidx.room.Room
import com.proect.memorylabyrinth.data.local.datastore.SettingsDataStore
import com.proect.memorylabyrinth.data.local.db.AppDatabase
import com.proect.memorylabyrinth.data.local.db.dao.StatsDao
import com.proect.memorylabyrinth.data.repository.SettingsRepositoryImpl
import com.proect.memorylabyrinth.data.repository.StatsRepositoryImpl
import com.proect.memorylabyrinth.domain.repository.SettingsRepository
import com.proect.memorylabyrinth.domain.repository.StatsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModuleBinds {

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindStatsRepository(
        impl: StatsRepositoryImpl
    ): StatsRepository
}

@Module
@InstallIn(SingletonComponent::class)
object AppModuleProvides {

    @Provides
    @Singleton
    fun provideSettingsDataStore(
        @ApplicationContext context: Context
    ): SettingsDataStore = SettingsDataStore(context)

    // --- Room (опционально) ---
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "memory_maze.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideStatsDao(db: AppDatabase): StatsDao = db.statsDao()
}