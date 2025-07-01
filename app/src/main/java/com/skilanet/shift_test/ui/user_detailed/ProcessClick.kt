package com.skilanet.shift_test.ui.user_detailed

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.ui.unit.IntRect
import androidx.core.net.toUri
import com.skilanet.shift_test.R

fun processEmail(context: Context, email: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = "mailto:$email".toUri()
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.intent_email, Toast.LENGTH_SHORT).show()
    }
}

fun processPhone(context: Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL).apply {
        data = "tel:$phone".toUri()
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.intent_phone, Toast.LENGTH_SHORT).show()
    }
}

fun processGeo(context: Context, userAddress: String) {
    val uri = "geo:0,0?q=${Uri.encode(userAddress)}".toUri()
    val intent = Intent(Intent.ACTION_VIEW, uri)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.intent_address, Toast.LENGTH_SHORT).show()
    }
}