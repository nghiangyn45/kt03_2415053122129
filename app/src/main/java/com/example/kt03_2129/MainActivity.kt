package com.example.kt03_2129

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var btnThem: Button
    private lateinit var rvThe: RecyclerView
    private lateinit var txtDangChon: TextView
    private val danhSachThe = mutableListOf<TheLuot>()
    private lateinit var adapter: TheLuotAdapter
    private var boDemMa = 0
    private var maTheDangChon: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        btnThem = findViewById(R.id.btnThem)
        rvThe = findViewById(R.id.rvThe)
        txtDangChon = findViewById(R.id.txtDangChon)

        adapter = TheLuotAdapter(danhSachThe) { theDuocChon ->
            maTheDangChon = theDuocChon.maThe_2129
            capNhatHienThiDangChon()
            moDialogChiTiet(theDuocChon.maThe_2129)
        }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter

        btnThem.setOnClickListener {
            themThe_2129()
        }
    }
    private fun themThe_2129() {
        val tenChuanHoa = edtHoTen.text.toString().chuanHoaTen_2129()
        val soLuotText = edtSoLuot.text.toString().trim()

        var hopLe = true
        if (tenChuanHoa.length !in 2..40) {
            edtHoTen.error = "Họ tên phải từ 2 đến 40 ký tự"
            hopLe = false
        } else {
            edtHoTen.error = null
        }
        val soLuot = soLuotText.toIntOrNull()
        if (soLuot == null || soLuot !in 1..9) {
            edtSoLuot.error = "Lượt gốc phải là số nguyên từ 1 đến 9"
            hopLe = false
        } else {
            edtSoLuot.error = null
        }
        if (!hopLe || soLuot == null) return

        boDemMa += 1
        val maMoi = QuyTacThe_2129.taoMaThe_2129(boDemMa)
        val vietTat = tenChuanHoa.vietTatTen_2129()
        val nhom = QuyTacThe_2129.phanLoai_2129(soLuot)
        val theMoi = TheLuot(
            maThe_2129 = maMoi,
            hoTen_2129 = tenChuanHoa,
            soLuot_2129 = soLuot,
            tenVietTat_2129 = vietTat,
            nhomLuot_2129 = nhom
        )
        danhSachThe.add(theMoi)
        adapter.notifyItemInserted(danhSachThe.size - 1)

        edtHoTen.text.clear()
        edtSoLuot.text.clear()
        edtHoTen.error = null
        edtSoLuot.error = null
    }
    private fun capNhatHienThiDangChon() {
        val ma = maTheDangChon
        val the = danhSachThe.find { it.maThe_2129 == ma }
        txtDangChon.text = if (the != null) {
            "Đang chọn: ${the.maThe_2129} - ${the.hoTen_2129} (${the.soLuot_2129} lượt)"
        } else {
            "Chưa chọn thẻ nào"
        }
    }
    private fun moDialogChiTiet(maThe: String) {
        val theHienTai = danhSachThe.find { it.maThe_2129 == maThe } ?: return
        val noiDung = """
            Mã thẻ: ${theHienTai.maThe_2129}
            Họ tên đầy đủ: ${theHienTai.hoTen_2129}
            Số lượng ban đầu: ${theHienTai.soLuot_2129}
            Tên viết tắt: ${theHienTai.tenVietTat_2129}
            Nhóm phân loại: ${theHienTai.nhomLuot_2129}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết thẻ lượt")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}