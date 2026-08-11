package com.example.structure.idrequest

import android.content.Context
import android.content.Intent
import com.example.structure.utils.Constants.BASE_URL
import com.example.structure.ui.activity.LanguageActivity
import com.example.structure.utils.Pref
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object IDRequestBuilder {

    const val NETWORK_CALL_TIMEOUT = 60
    private const val API_URL = "$BASE_URL/api/"

    const val LANGUAGE_LIST_API: String = "common/get-languages"
    const val LANGUAGE_LABEL_API: String = "common/get-language-labels"
    const val SEND_OTP_API: String = "auth/send-otp"
    const val VERIFY_OTP_API: String = "auth/verify-otp"
    const val SIGN_UP_API: String = "auth/signup"
    const val COUNTRY_LIST_API: String = "common/country"
    const val PROVINCE_LIST_API: String = "common/province"
    const val DELETE_NOTIFICATION_API: String = "customer/notification-delete"
    const val UPLOAD_FILE_API: String = "common/upload"


    private var idRequestService: IDRequestService? = null

    fun getInstance(context: Context): IDRequestService {
        if (idRequestService == null) {
            val httpClientBuilder = OkHttpClient.Builder()
                .readTimeout(NETWORK_CALL_TIMEOUT.toLong(), TimeUnit.SECONDS)
                .writeTimeout(NETWORK_CALL_TIMEOUT.toLong(), TimeUnit.SECONDS)

            if (true) {
                val loggingInterceptor = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
                httpClientBuilder.addInterceptor(loggingInterceptor)
            }

            httpClientBuilder.addInterceptor(UnauthorizedInterceptor(context))

            httpClientBuilder.addInterceptor(Interceptor { chain: Interceptor.Chain ->
                val newRequest = chain.request().newBuilder()
                    .addHeader("code", Pref.getStringValue(Pref.PREF_LANGUAGE_CODE, "EN"))
                    .addHeader("authorization", Pref.getStringValue(Pref.PREF_AUTH_TOKEN, ""))
                    .addHeader("accept", "application/json")
                    .build()
                chain.proceed(newRequest)
            })

            val retrofit = Retrofit.Builder()
                .baseUrl(API_URL)
                .client(httpClientBuilder.build())
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            idRequestService = retrofit.create(IDRequestService::class.java)
        }
        return idRequestService!!
    }


    class UnauthorizedInterceptor(private val context: Context) : Interceptor {
        override fun intercept(chain: Interceptor.Chain): Response {
            val request = chain.request()
            val response = chain.proceed(request)

            if (response.code == 401) {
                // Handle unauthorized error
                handleUnauthorizedResponse(context)
            }

            return response
        }

        private fun handleUnauthorizedResponse(context: Context) {
            // Post a logout event or start login activity directly
//            Util.removeFirebaseUserData()
            Pref.clearAllPref()
            val intent = Intent(context, LanguageActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            context.startActivity(intent)

        }

    }

}