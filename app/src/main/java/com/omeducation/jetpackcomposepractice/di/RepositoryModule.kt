package com.omeducation.jetpackcomposepractice.di

import com.omeducation.jetpackcomposepractice.data.remote.repository.MyRepositoryImp
import com.omeducation.jetpackcomposepractice.domain.repository.MyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMyRepository(
        myRepositoryImp: MyRepositoryImp
    ): MyRepository

}