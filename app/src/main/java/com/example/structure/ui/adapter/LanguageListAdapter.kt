package com.example.structure.ui.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.structure.R
import com.example.structure.databinding.RawLanguageListBinding
import com.example.structure.model.UserModel
import com.example.structure.utils.Pref

class LanguageListAdapter(var context: Context, var clickListener: View.OnClickListener) : RecyclerView.Adapter<LanguageListAdapter.Holder>() {

    var objList: ArrayList<UserModel> = ArrayList()

    inner class Holder(val binding: RawLanguageListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding =
            RawLanguageListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun getItemCount(): Int {
        return objList.size
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = objList[position]
        holder.binding.apply {

            tvLanguage.text = item.title

            tvLanguage.background = if (item.isSelect) ContextCompat.getDrawable(context, R.drawable.dr_black_bg_30) else ContextCompat.getDrawable(context, R.drawable.dr_black_border_30)
            tvLanguage.setTextColor(if (item.isSelect) ContextCompat.getColor(context, R.color.colorWhite) else ContextCompat.getColor(context, R.color.colorBlack))

            rlLanguageView.tag = position
            rlLanguageView.setOnClickListener(clickListener)
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun addData(mObj: ArrayList<UserModel>) {

        val savedLang = Pref.getStringValue(Pref.PREF_LANGUAGE_CODE, "")

        objList.clear()

        for (item in mObj) {
            item.isSelect = item.code.equals(savedLang, true)
            objList.add(item)
        }

        notifyDataSetChanged()
    }


}