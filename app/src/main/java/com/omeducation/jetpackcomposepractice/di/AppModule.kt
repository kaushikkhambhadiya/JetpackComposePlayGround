package com.omeducation.jetpackcomposepractice.di

import android.app.Application
import com.omeducation.jetpackcomposepractice.data.remote.MyAPI
import com.omeducation.jetpackcomposepractice.data.remote.repository.MyRepositoryImp
import com.omeducation.jetpackcomposepractice.domain.repository.MyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMyAPI(): MyAPI {
        return Retrofit.Builder()
            .baseUrl("https://test.com")
            .build()
            .create(MyAPI::class.java)

    }

    @Provides
    @Singleton
    fun provideMyRepository(
        api: MyAPI,
        appContext : Application
    ): MyRepository {
        return MyRepositoryImp(api, appContext)
    }

}