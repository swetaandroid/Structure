package com.example.structure.base

import android.app.Dialog
import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.os.CountDownTimer
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.structure.R
import com.example.structure.databinding.DialogValidationMessageBinding
import com.example.structure.idrequest.ApiRepository
import com.example.structure.idrequest.IDRequestBuilder
import com.example.structure.utils.LocaleHelper
import com.example.structure.utils.Pref

open class BaseActivity : AppCompatActivity() {

    // Message Dialog
    private lateinit var dialogValidationMessageBinding: DialogValidationMessageBinding
    private lateinit var messageDialog: Dialog
    private var timer: CountDownTimer? = null

    private val retrofitService = IDRequestBuilder.getInstance(this)
    val mainRepository = ApiRepository(retrofitService)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        adjustFontScale(this@BaseActivity, resources.configuration)

    }

    // Message Dialog
    fun msgDialog(msg: String) {
        try {
            dialogValidationMessageBinding = DialogValidationMessageBinding.inflate(layoutInflater)

            messageDialog = Dialog(this)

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

            timer = object : CountDownTimer(2500, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //No operation required
                }

                override fun onFinish() {
                    if (timer != null) {
                        timer!!.cancel()
                    }
                    try {
                        if (messageDialog.isShowing)
                            messageDialog.dismiss()
                    } catch (e: java.lang.Exception) {
                        e.printStackTrace()
                    }

                }
            }.start()

        } catch (e: NullPointerException) {
            e.printStackTrace()
        }
    }


    fun View.applyTopMarginWithStatusBar(extraMarginDp: Float = 0f) {
        ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            val extraMargin = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                extraMarginDp,
                v.resources.displayMetrics
            ).toInt()

            val params = v.layoutParams as? ViewGroup.MarginLayoutParams
            params?.topMargin = statusBarHeight + extraMargin
            v.layoutParams = params

            insets
        }
    }


    // For Language Label
    override fun attachBaseContext(newBase: Context) {
        val langCode = Pref.getStringValue(Pref.PREF_LANGUAGE_CODE, "EN")
        val context = LocaleHelper.setLocale(newBase, langCode)
        super.attachBaseContext(context)
    }


    //    User sets system font size to Small → Your app still shows normal-sized text.
    //    User sets system font size to Huge → Your app still shows normal-sized text.
    open fun adjustFontScale(context: Context, configuration: Configuration) {
        if (configuration.fontScale != 1f) {
            configuration.fontScale = 1f
            val metrics = context.resources.displayMetrics
            val wm = context.getSystemService(WINDOW_SERVICE) as WindowManager
            wm.defaultDisplay.getMetrics(metrics)
            metrics.scaledDensity = configuration.fontScale * metrics.density
            context.resources.updateConfiguration(configuration, metrics)
        }
    }
}