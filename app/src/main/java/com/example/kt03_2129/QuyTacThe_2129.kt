package com.example.kt03_2129

fun String.chuanHoaTen_2129(): String = this.trim()

fun String.vietTatTen_2129(): String {
    val trimmed = this.trim()
    if (trimmed.isEmpty()) return ""
    return trimmed.split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") { tu -> tu.first().uppercaseChar().toString() }
}
object QuyTacThe_2129 {
    fun taoMaThe_2129(soThuTu: Int): String = "T$soThuTu"

    fun phanLoai_2129(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Ít lượt"
        in 4..6 -> "Vừa lượt"
        in 7..9 -> "Nhiều lượt"
        else -> "Không hợp lệ"
    }
}