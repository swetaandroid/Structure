package com.example.structure.ui.activity

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.annotation.RequiresPermission
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.structure.R
import com.example.structure.base.BaseActivity
import com.example.structure.databinding.ActivityLanguageBinding
import com.example.structure.ui.adapter.LanguageListAdapter
import com.example.structure.utils.Constants
import com.example.structure.utils.Pref
import com.example.structure.utils.Util
import com.example.structure.viewmodel.UserViewModel
import com.example.structure.viewmodel.ViewModelFactory
import org.json.JSONArray
import org.json.JSONObject

@SuppressLint("NotifyDataSetChanged")
class LanguageActivity : BaseActivity(), View.OnClickListener {

    private lateinit var binding: ActivityLanguageBinding
    private lateinit var userViewModel: UserViewModel

    private lateinit var languageListAdapter: LanguageListAdapter
    private var lastPos: Int = -1


    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    private fun initView() {

        initViewModel()

        languageListAdapter = LanguageListAdapter(this, this)
        binding.rvLanguageList.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)
        binding.rvLanguageList.adapter = languageListAdapter

        getLanguageListApi()
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun onClick(view: View) {
        when (view.id) {
            R.id.rlLanguageView -> {
                lastPos = Integer.parseInt(view.tag.toString())

                for (i in 0 until languageListAdapter.objList.size) {
                    languageListAdapter.objList[i].isSelect = false
                }

                languageListAdapter.objList[lastPos].isSelect = true
                languageListAdapter.notifyDataSetChanged()

                Pref.setStringValue(Pref.PREF_LANGUAGE_CODE, languageListAdapter.objList[lastPos].code)
                println("SELECTED_LANGUAGE_CODE...." + languageListAdapter.objList[lastPos].code)

                getLanguageLabelApi()

            }
        }
    }

    /*API*/
    private fun initViewModel() {
        userViewModel = ViewModelProvider(this, ViewModelFactory(mainRepository))[UserViewModel::class.java]
        observeViewModel()
    }

    private fun observeViewModel() {

        userViewModel.getLanguageListApiResponse.observe(this) { response ->
            response?.let {
                languageListAdapter.addData(it.payload)
            }
        }

        userViewModel.getLanguageLabelApiResponse.observe(this) { response ->
            response?.let {
                val jsonArray = JSONArray()

                for (item in it.payload) {
                    val jsonObject = JSONObject()
                    jsonObject.put("code", item.code)
                    jsonObject.put("title", item.title)
                    jsonObject.put("value", item.value)
                    jsonArray.put(jsonObject)
                }

                Pref.setLabels(jsonArray)

                msgDialog("Successful...")
//                startActivity(Intent(this@LanguageActivity, MainActivity::class.java))
//                finish()
            }
        }
    }


    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    private fun getLanguageListApi() {
        if (Util.isOnline(this)) {

            userViewModel.getLanguageListApi(this)
        } else {
            msgDialog(Pref.getStringValue(Constants.LanguageLabel.LBL_CHECK_INTERNET,getString(R.string.check_internet)))
        }
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    private fun getLanguageLabelApi() {
        if (Util.isOnline(this)) {

            userViewModel.getLanguageLabelApi(this)
        } else {
            msgDialog(Pref.getStringValue(Constants.LanguageLabel.LBL_CHECK_INTERNET,getString(R.string.check_internet)))
        }
    }

}