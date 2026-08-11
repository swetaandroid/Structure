package com.example.structure.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.structure.idrequest.ApiRepository

@Suppress("UNCHECKED_CAST")
class ViewModelFactory(private val apiRepository: ApiRepository) :
    ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            UserViewModel(this.apiRepository) as T
        } /*else if (modelClass.isAssignableFrom(VehicleViewModel::class.java)) {
            VehicleViewModel(this.apiRepository) as T
        }*/ else {
            throw kotlin.IllegalArgumentException("ViewModel Not Found")
        }
    }

}