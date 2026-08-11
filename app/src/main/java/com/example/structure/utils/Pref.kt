package com.example.structure.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.structure.base.MyApplication
import org.json.JSONArray

object Pref {

    private var sharedPreferences: SharedPreferences? = null
    val PREF_FILE: String = "STRUCTURE_DEMO"

    private fun openPreference() {

        sharedPreferences = MyApplication.instance.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE)

    }

    /*Fore String Value Store*/
    fun getStringValue(key: String, defaultValue: String): String {
        openPreference()
        val result = sharedPreferences!!.getString(key, defaultValue).toString()
        sharedPreferences = null
        return result
    }

    fun setStringValue(key: String, value: String) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putString(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }


    /*For Integer Value*/

    fun setIntValue(key: String, value: Int) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putInt(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    fun getIntValue(key: String, defaultValue: Int): Int {
        openPreference()
        val result = sharedPreferences!!.getInt(key, defaultValue)
        sharedPreferences = null
        return result
    }

    /*For Float Value*/

    fun setFloatValue(key: String, value: Float) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putFloat(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    fun getFloatValue(key: String, defaultValue: Float): Float {
        openPreference()
        val result = sharedPreferences!!.getFloat(key, defaultValue)
        sharedPreferences = null
        return result
    }


    /*For boolean Value Store*/
    fun getBooleanValue(key: String, defaultValue: Boolean): Boolean {
        openPreference()
        val result = sharedPreferences!!.getBoolean(key, defaultValue)
        sharedPreferences = null
        return result
    }

    fun setBooleanValue(key: String, value: Boolean) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putBoolean(key, value)
        prefsPrivateEditor.apply()
    }

    /*For Remove variable from pref*/
    private fun remove(key: String) {
        openPreference()
        val prefsPrivateEditor = sharedPreferences!!.edit()
        prefsPrivateEditor.remove(key)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    // TODO : For Language Label
    fun setLabels(jsonArray: JSONArray) {
        openPreference()
        val editor = sharedPreferences!!.edit()

        for (i in 0 until jsonArray.length()) {
            val labelObj = jsonArray.getJSONObject(i)
            val code = labelObj.getString("code")
            val value = labelObj.getString("value")
            editor.putString(code, value)
        }

        editor.apply()
        sharedPreferences = null
    }

    /* Get Label by Code */
    fun getLabel(code: String, default: String = ""): String {
        openPreference()
        val result = sharedPreferences!!.getString(code, default) ?: default
        sharedPreferences = null
        return result
    }


    /*For Remove variable from pref*/
    fun clearAllPref() {
        remove(PREF_CUSTOMER_ID)
        remove(PREF_CUSTOMER_NAME)
        remove(PREF_COUNTRY_CODE)
        remove(PREF_MOBILE_NO)
        remove(PREF_EMAIL)
        remove(PREF_IS_LOGIN)
        remove(PREF_LANGUAGE_CODE)
        remove(PREF_CUSTOMER_PROFILE)
        remove(PREF_AUTH_TOKEN)

    }


    const val PREF_CUSTOMER_ID: String = "PREF_CUSTOMER_ID"
    const val PREF_CUSTOMER_NAME: String = "PREF_CUSTOMER_NAME"
    const val PREF_COUNTRY_CODE: String = "PREF_COUNTRY_CODE"
    const val PREF_MOBILE_NO: String = "PREF_MOBILE_NO"
    const val PREF_EMAIL: String = "PREF_EMAIL"
    const val PREF_CUSTOMER_PROFILE: String = "PREF_CUSTOMER_PROFILE"
    const val PREF_IS_LOGIN: String = "PREF_IS_LOGIN"
    const val PREF_LANGUAGE_CODE: String = "PREF_LANGUAGE_CODE"
    const val PREF_AUTH_TOKEN: String = "PREF_AUTH_TOKEN"

}
