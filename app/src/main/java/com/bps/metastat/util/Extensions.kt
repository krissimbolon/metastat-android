package com.bps.metastat.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.toDisplayDate(pattern: String = "yyyy-MM-dd HH:mm"): String {
    val sdf = SimpleDateFormat(pattern, Locale.getDefault())
    return sdf.format(Date(this))
}
