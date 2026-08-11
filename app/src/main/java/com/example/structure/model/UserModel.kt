package com.example.structure.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class UserModel {

    // upload file
    @SerializedName("file")
    @Expose
    val file: String = ""

    @SerializedName("ID")
    val otpID: String = ""

    @SerializedName("otp")
    val otp: String = ""

    @SerializedName("isRegistered")
    val isRegistered: Boolean = false

    @SerializedName("userInfo")
    val userInfo: UserInfo = UserInfo()

    @SerializedName("token")
    val token: String = ""

    @SerializedName("faqs")
    val faqs: ArrayList<Faq> = arrayListOf()

    @SerializedName("data")
    val data: ArrayList<CardListModel> = ArrayList()

    var isSelect: Boolean = false

    @SerializedName("title")
    var title: String = ""

    @SerializedName("code")
    var code: String = ""

    @SerializedName("value")
    @Expose
    val value: String = ""
}

class UserInfo {
    @SerializedName("avatar")
    val avatar: String = ""

    @SerializedName("email")
    val email: String = ""

    @SerializedName("name")
    val name: String = ""

    @SerializedName("_id")
    val id: String = ""

    @SerializedName("Mobile")
    val mobile: String = ""

    @SerializedName("MobileCountryCode")
    val mobileCountryCode: String = ""

    @SerializedName("address")
    val address: String = ""
}

class Faq {
    @SerializedName("link")
    @Expose
    val link: String = ""

    @SerializedName("question")
    @Expose
    val question: String = ""
}

class CardListModel {

    @SerializedName("id")
    val cardId: String = ""
}
