package com.example.structure.idrequest

import com.example.structure.model.SignUpRequest
import com.example.structure.model.VerifyOTPRequest
import okhttp3.MultipartBody


class ApiRepository constructor(private val idRequestService: IDRequestService) {


    suspend fun getLanguageListApi() = idRequestService.getLanguageListApi()

    suspend fun getLanguageLabelApi() = idRequestService.getLanguageLabelApi()

    suspend fun getSendOTPApi(
        mobile: MultipartBody.Part,
        countryCode: MultipartBody.Part,
        type: MultipartBody.Part
    ) = idRequestService.getSendOTPApi(mobile, countryCode, type)

    suspend fun getVerifyOTPApi(verifyOTPRequest: VerifyOTPRequest) =
        idRequestService.getVerifyOTPApi(verifyOTPRequest)

    suspend fun getSignUpApi(signupRequest: SignUpRequest) =
        idRequestService.getSignUpApi(signupRequest)

    suspend fun getCountryListApi(userType: String) =
        idRequestService.getCountryListApi(userType)

    suspend fun getProvinceListApi(countryID: String) =
        idRequestService.getProvinceListApi(countryID)

    suspend fun deleteNotificationApi(notificationID: String) =
        idRequestService.deleteNotificationApi(notificationID)

    suspend fun uploadFileApi(file: MultipartBody.Part, bucketName: MultipartBody.Part) =
        idRequestService.uploadFileApi(file, bucketName)

}