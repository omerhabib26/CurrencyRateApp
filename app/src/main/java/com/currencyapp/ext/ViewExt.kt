package com.currencyapp.ext

import android.view.View

fun View.setVisibility(flag: Boolean) {
    this.visibility = if (flag) View.VISIBLE else View.GONE
}
