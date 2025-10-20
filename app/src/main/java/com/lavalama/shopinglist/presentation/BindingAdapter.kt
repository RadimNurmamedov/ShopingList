package com.lavalama.shopinglist.presentation

import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.lavalama.shopinglist.R

interface TextChangeListener{
    fun onTextChange()
}

@BindingAdapter("textChange")
fun bindAddTextChangeListener(
    textInputEditText: TextInputEditText,
    textChangeListener: TextChangeListener
){
    textInputEditText.addTextChangedListener(object : TextWatcher {
        override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
        override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            textChangeListener.onTextChange()
        }
        override fun afterTextChanged(p0: Editable?) {}
    })
}

@BindingAdapter("errorCountMessage")
fun bindSetErrorCountMessage(textInputLayout: TextInputLayout, isErrorInput: Boolean){
    textInputLayout.error = if (isErrorInput) {
        textInputLayout.context.getString(R.string.error_input_count)
    }
    else {
        null
    }
}

@BindingAdapter("errorNameMessage")
fun bindSetErrorNameMessage(textInputLayout: TextInputLayout, isErrorInput: Boolean){
    textInputLayout.error = if (isErrorInput) {
        textInputLayout.context.getString(R.string.error_input_name)
    }
    else {
        null
    }
}
@BindingAdapter("numberAsText")
fun bindNumberAsText(textInputEditText: TextInputEditText, number: Int){
    textInputEditText.setText(number.toString())
}