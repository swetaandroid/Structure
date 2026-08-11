package com.example.structure.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class VerifyOTPRequest() {

    @Expose
    @SerializedName("otpID")
    var otpID: String = ""

    @Expose
    @SerializedName("otp")
    var otp: String = ""

    @Expose
    @SerializedName("deviceDetails")
    var deviceDetails: DeviceDetails = DeviceDetails()
}

class SignUpRequest() {

    @Expose
    @SerializedName("name")
    var name: String = ""

    @Expose
    @SerializedName("countryCode")
    var countryCode: String = ""

    @Expose
    @SerializedName("mobile")
    var mobile: String = ""

    @Expose
    @SerializedName("email")
    var email: String = ""

    @Expose
    @SerializedName("socialID")
    var socialID: String = ""

    @Expose
    @SerializedName("countryID")
    var countryID: String = ""

    @Expose
    @SerializedName("provinceID")
    var provinceID: String = ""

    @Expose
    @SerializedName("address")
    var address: String = ""

    @Expose
    @SerializedName("postalCode")
    var postalCode: String = ""

    @Expose
    @SerializedName("document")
    var document: String = ""

    @Expose
    @SerializedName("documentType")
    var documentType: String = ""

    @Expose
    @SerializedName("deviceDetails")
    var deviceDetails: DeviceDetails = DeviceDetails()

}

class DeviceDetails() {

    @Expose
    @SerializedName("deviceName")
    var deviceName: String = ""

    @Expose
    @SerializedName("deviceType")
    var deviceType: String = ""

    @Expose
    @SerializedName("deviceToken")
    var deviceToken: String = ""

    @Expose
    @SerializedName("deviceID")
    var deviceID: String = ""

    @Expose
    @SerializedName("appVersion")
    var appVersion: String = ""

}

class UpdateProfileRequest {

    @SerializedName("name")
    @Expose
    var name: String = ""

    @SerializedName("email")
    @Expose
    var email: String = ""

    @SerializedName("avatar")
    @Expose
    var avatar: String = ""   // only file name like "iIb1PqkYm.png"

    @SerializedName("countryCode")
    @Expose
    var countryCode: String = ""

    @SerializedName("mobile")
    @Expose
    var mobile: String = ""

    @SerializedName("languageCode")
    @Expose
    var languageCode: String = ""

    @SerializedName("countryID")
    @Expose
    var countryID: String = ""

    @SerializedName("provinceID")
    @Expose
    var provinceID: String = ""

    @SerializedName("address")
    @Expose
    var address: String = ""

    @SerializedName("postalCode")
    @Expose
    var postalCode: String = ""

    @SerializedName("noticationEnabled")
    @Expose
    var noticationEnabled: Boolean = true
}

