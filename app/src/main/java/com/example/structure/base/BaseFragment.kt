package com.example.structure.base

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment


abstract class BaseFragment : Fragment() {

    var baseActivity: BaseActivity? = null
        private set
    val TAG: String = "CoreFragment"

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.e(TAG, "onAttach: ")

        if (context is BaseActivity) {
            val activity = context as BaseActivity?
            this.baseActivity = activity
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.e(TAG, "onViewCreated: ")

    }

    override fun onResume() {
        super.onResume()
        Log.e(TAG, "onResume: ")
    }

    override fun onStart() {
        super.onStart()
        Log.e(TAG, "onStart: ")
    }

    override fun onStop() {
        super.onStop()
        Log.e(TAG, "onStop: ")
    }

    override fun onPause() {
        super.onPause()
        Log.e(TAG, "onPause: ")
    }

    fun Fragment.applyTopMarginWithStatusBar(view: View, extraMarginDp: Float = 0f) {
        val baseActivity = activity as? BaseActivity ?: return

        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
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

}