package com.skilanet.shift_test.di

import com.skilanet.shift_test.data.impl.UsersRepositoryImpl
import com.skilanet.shift_test.domain.repository.UsersRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Singleton
    @Binds
    abstract fun bindRepository(
        repositoryImpl: UsersRepositoryImpl
    ): UsersRepository
}