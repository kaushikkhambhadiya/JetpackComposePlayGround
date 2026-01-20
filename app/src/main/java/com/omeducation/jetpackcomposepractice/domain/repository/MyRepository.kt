package com.omeducation.jetpackcomposepractice.domain.repository

interface MyRepository {
    suspend fun doNetworkCall()
}