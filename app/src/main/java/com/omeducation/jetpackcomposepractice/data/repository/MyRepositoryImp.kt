package com.omeducation.jetpackcomposepractice.data.remote.repository

import android.content.Context
import com.omeducation.jetpackcomposepractice.R
import com.omeducation.jetpackcomposepractice.data.remote.MyAPI
import com.omeducation.jetpackcomposepractice.domain.repository.MyRepository
import javax.inject.Inject

class MyRepositoryImp @Inject constructor(
    private val api: MyAPI,
    private val appContext: Context,
) : MyRepository {

    init {
        val appName = appContext.getString(R.string.app_name)
        println("Hello from the repository. The app name is $appName")
    }

    override suspend fun doNetworkCall() {
        TODO("Not yet implemented")
    }
}