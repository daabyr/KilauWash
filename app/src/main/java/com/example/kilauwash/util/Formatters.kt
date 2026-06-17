package com.kilauwash.membership.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
fun Long.toRupiah(): String {
    val formatted = "%,d".format(this).replace(',', '.')
    return "Rp$formatted"
}
fun Long.toIndoDate(): String {
    val sdf = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
    return sdf.format(Date(this))
}
