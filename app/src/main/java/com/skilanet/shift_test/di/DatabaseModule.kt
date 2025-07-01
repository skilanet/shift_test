package com.skilanet.shift_test.di

import android.content.Context
import androidx.room.Room
import com.skilanet.shift_test.data.db.UsersDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): UsersDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = UsersDatabase::class.java,
            name = "users_database"
        ).fallbackToDestructiveMigration(true).build()
    }

    @Provides
    @Singleton
    fun provideDao(database: UsersDatabase) = database.usersDao()
}