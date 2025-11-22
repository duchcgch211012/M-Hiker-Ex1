package com.example.lab1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.lab1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Khởi tạo biến binding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Cấu hình Toolbar (Đã đổi ID theo file XML mới)
        // ID trong XML là tb_main_calculator -> Binding là tbMainCalculator
        setSupportActionBar(binding.tbMainCalculator)

        // 2. Set text mặc định cho kết quả (Đã đổi ID)
        // ID trong XML là tv_ket_qua_hien_thi -> Binding là tvKetQuaHienThi
        binding.tvKetQuaHienThi.text = getString(R.string.result_label_formatted, "0")

        // 3. Gọi hàm thiết lập sự kiện (Tách ra cho code khác biệt)
        khoiTaoSuKienClick()
    }

    // Hàm riêng để gán sự kiện click (Giúp thay đổi cấu trúc code)
    private fun khoiTaoSuKienClick() {
        // Sử dụng 'apply' hoặc gọi trực tiếp để code gọn hơn
        binding.apply {
            // Lưu ý: Các ID nút bấm đã đổi tên theo XML mới (btn_cong -> btnCong)
            btnCong.setOnClickListener { xuLyTinhToan("+") }
            btnTru.setOnClickListener  { xuLyTinhToan("-") }
            btnNhan.setOnClickListener { xuLyTinhToan("*") }
            btnChia.setOnClickListener { xuLyTinhToan("/") }
        }
    }

    // Đổi tên hàm từ performCalculation -> xuLyTinhToan
    private fun xuLyTinhToan(phepToan: String) {
        // Lấy dữ liệu từ các EditText mới (et_gia_tri_a -> etGiaTriA)
        val chuoiSoA = binding.etGiaTriA.text.toString()
        val chuoiSoB = binding.etGiaTriB.text.toString()

        // Kiểm tra rỗng
        if (chuoiSoA.isBlank() || chuoiSoB.isBlank()) {
            hienThiThongBao(R.string.error_empty_input)
            return
        }

        try {
            // Đổi tên biến local numA -> soThuNhat
            val soThuNhat = chuoiSoA.toDouble()
            val soThuHai = chuoiSoB.toDouble()
            var ketQuaTinhToan: Double? = null

            // Logic chia cho 0
            if (phepToan == "/" && soThuHai == 0.0) {
                hienThiThongBao(R.string.error_division_by_zero)
                return
            }

            // Thực hiện phép tính
            ketQuaTinhToan = when (phepToan) {
                "+" -> soThuNhat + soThuHai
                "-" -> soThuNhat - soThuHai
                "*" -> soThuNhat * soThuHai
                "/" -> soThuNhat / soThuHai
                else -> 0.0
            }

            // Hiển thị kết quả ra TextView mới
            binding.tvKetQuaHienThi.text = getString(R.string.result_label_formatted, ketQuaTinhToan.toString())

        } catch (ex: NumberFormatException) {
            // Bắt lỗi nhập liệu
            hienThiThongBao(R.string.error_invalid_number)
        }
    }

    // Tách hàm Toast ra để giảm trùng lặp code và đổi cấu trúc
    private fun hienThiThongBao(messageId: Int) {
        Toast.makeText(this, getString(messageId), Toast.LENGTH_SHORT).show()
    }
}