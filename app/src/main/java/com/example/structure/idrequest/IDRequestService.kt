package com.example.structure.idrequest


import com.example.structure.model.UserModel
import com.example.structure.model.SignUpRequest
import com.example.structure.model.VerifyOTPRequest
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Query


interface IDRequestService {


    @GET(IDRequestBuilder.LANGUAGE_LIST_API)
    suspend fun getLanguageListApi(
    ): Response<ResponseArrayModel<UserModel>>

    @GET(IDRequestBuilder.LANGUAGE_LABEL_API)
    suspend fun getLanguageLabelApi(
    ): Response<ResponseArrayModel<UserModel>>

    @Multipart
    @PUT(IDRequestBuilder.SEND_OTP_API)
    suspend fun getSendOTPApi(
        @Part mobile: MultipartBody.Part,
        @Part countryCode: MultipartBody.Part,
        @Part type: MultipartBody.Part
    ): Response<ResponseModel<UserModel>>

    @POST(IDRequestBuilder.VERIFY_OTP_API)
    suspend fun getVerifyOTPApi(@Body body: VerifyOTPRequest): Response<ResponseModel<UserModel>>

    @PUT(IDRequestBuilder.SIGN_UP_API)
    suspend fun getSignUpApi(@Body body: SignUpRequest): Response<ResponseModel<UserModel>>

    @GET(IDRequestBuilder.COUNTRY_LIST_API)
    suspend fun getCountryListApi(@Query("userType") userType: String): Response<ResponseArrayModel<UserModel>>

    @GET(IDRequestBuilder.PROVINCE_LIST_API)
    suspend fun getProvinceListApi(@Query("countryID") countryID: String): Response<ResponseArrayModel<UserModel>>

    @HTTP(method = "DELETE", path = IDRequestBuilder.DELETE_NOTIFICATION_API, hasBody = true)
    suspend fun deleteNotificationApi(@Query("_id") id: String): Response<ResponseModel<UserModel>>


    @Multipart
    @PUT(IDRequestBuilder.UPLOAD_FILE_API)
    suspend fun uploadFileApi(
        @Part file: MultipartBody.Part, @Part bucketName: MultipartBody.Part
    ): Response<ResponseModel<UserModel>>


}