package com.example.structure.viewmodel

import android.app.Dialog
import android.content.Context
import android.net.Uri
import android.os.CountDownTimer
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.structure.idrequest.ResponseArrayModel
import com.example.structure.idrequest.ResponseModel
import com.example.structure.model.UserModel
import com.example.structure.R
import com.example.structure.databinding.DialogValidationMessageBinding
import com.example.structure.idrequest.ApiRepository
import com.example.structure.model.ErrorResponse
import com.example.structure.model.SignUpRequest
import com.example.structure.model.VerifyOTPRequest
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class UserViewModel(private val apiRepository: ApiRepository) : ViewModel() {

    private var job: Job? = null
    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        onError("Exception handled: ${throwable.localizedMessage}")
    }


    // Language List
    val getLanguageListApiResponse = MutableLiveData<ResponseArrayModel<UserModel>>()
    fun getLanguageListApi(context: Context) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getLanguageListApi()
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getLanguageListApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Language label
    val getLanguageLabelApiResponse = MutableLiveData<ResponseArrayModel<UserModel>>()
    fun getLanguageLabelApi(context: Context) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getLanguageLabelApi()
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getLanguageLabelApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Send-Otp
    val getSendOTPApiResponse = MutableLiveData<ResponseModel<UserModel>>()
    fun getSendOTPApi(
        context: Context,
        mobile: MultipartBody.Part,
        countryCode: MultipartBody.Part,
        type: MultipartBody.Part
    ) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getSendOTPApi(
                    mobile, countryCode, type
                )
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getSendOTPApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Verify-Otp
    val getVerifyOTPApiResponse = MutableLiveData<ResponseModel<UserModel>>()
    fun getVerifyOTPApi(
        context: Context, verifyOTPRequest: VerifyOTPRequest
    ) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getVerifyOTPApi(
                    verifyOTPRequest
                )
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getVerifyOTPApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Sign-Up
    val getSignupApiResponse = MutableLiveData<ResponseModel<UserModel>>()
    fun getSignUpApi(
        context: Context, signUpRequest: SignUpRequest
    ) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getSignUpApi(
                    signUpRequest
                )
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getSignupApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Country
    val getCountryListApiResponse = MutableLiveData<ResponseArrayModel<UserModel>>()
    fun getCountryListApi(context: Context) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getCountryListApi("customer")
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getCountryListApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Province
    val getProvinceListApiResponse = MutableLiveData<ResponseArrayModel<UserModel>>()
    fun getProvinceListApi(context: Context, countryID: String) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.getProvinceListApi(countryID)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        getProvinceListApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Delete Notification
    val deleteNotificationApiResponse = MutableLiveData<ResponseModel<UserModel>>()
    fun deleteNotificationApi(context: Context, notificationID: String) {
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.deleteNotificationApi(notificationID)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        deleteNotificationApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                        msgDialog(context, errorResponse.error.message)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }

    // Upload File API
    val uploadFileApiResponse = MutableLiveData<ResponseModel<UserModel>>()
    fun uploadFileApi(
        context: Context, uploadFile: String,
        bucketName: MultipartBody.Part
    ) {
        val file = File(uploadFile)
        val filePart = MultipartBody.Part.createFormData(
            "file", file.name, file.asRequestBody(
                context.contentResolver.getType(Uri.fromFile(file)).toString().toMediaTypeOrNull()
            )
        )
        com.example.structure.utils.Util.showProgress(context)
        job = CoroutineScope(Dispatchers.IO + exceptionHandler).launch {
            try {
                val response = apiRepository.uploadFileApi(filePart, bucketName)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        uploadFileApiResponse.postValue(response.body())
                        com.example.structure.utils.Util.dismissProgress()
                    } else {
                        val type = object : TypeToken<ErrorResponse>() {}.type
                        val errorResponse: ErrorResponse =
                            Gson().fromJson(response.errorBody()!!.charStream(), type)
                        onError("Error : ${errorResponse.error.message} ")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    com.example.structure.utils.Util.dismissProgress()
                    onError("Error: ${e.message}")
                    msgDialog(context, "Error: ${e.message}")
                }
            }
        }
    }


    private fun onError(message: String) {
        Log.d("TAG", "onError: MESSAGE :: >> $message")
        com.example.structure.utils.Util.dismissProgress()
    }

    var timer: CountDownTimer? = null

    fun msgDialog(context: Context, msg: String, msgType: String = "error") {
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val dialogValidationMessageBinding = DialogValidationMessageBinding.inflate(
                    LayoutInflater.from(context)
                )
                val messageDialog = Dialog(context)

                messageDialog.setContentView(dialogValidationMessageBinding.root)

                messageDialog.window!!.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                messageDialog.window!!.setGravity(Gravity.TOP)
                messageDialog.window!!.setWindowAnimations(R.style.DialogMessageAnimation)
                messageDialog.setCancelable(true)

                dialogValidationMessageBinding.tvMessage.text = msg


                messageDialog.show()

                timer = object : CountDownTimer(3000, 1000) {
                    override fun onTick(millisUntilFinished: Long) {
                        //No operation required
                    }

                    override fun onFinish() {
                        timer?.cancel()

                        try {
                            if (messageDialog.isShowing) messageDialog.dismiss()
                        } catch (e: java.lang.Exception) {
                            e.printStackTrace()
                        }

                    }
                }.start()

            } catch (e: NullPointerException) {
                e.printStackTrace()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        job?.cancel()
        timer?.cancel()
    }

}