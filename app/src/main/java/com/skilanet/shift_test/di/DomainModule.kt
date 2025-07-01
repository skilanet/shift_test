package com.skilanet.shift_test.di

import com.skilanet.shift_test.domain.impl.UsersInteractorImpl
import com.skilanet.shift_test.domain.repository.UsersInteractor
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent

@Module
@InstallIn(ActivityRetainedComponent::class)
abstract class DomainModule {
    @Binds
    abstract fun bindUsersInteractor(
        usersInteractorImpl: UsersInteractorImpl
    ): UsersInteractor
}