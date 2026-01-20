package com.omeducation.jetpackcomposepractice

import androidx.lifecycle.ViewModel
import com.omeducation.jetpackcomposepractice.domain.repository.MyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    private val repository: MyRepository
) : ViewModel() {

}