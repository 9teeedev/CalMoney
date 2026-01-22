package com.example.calmoney

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("DefaultLocale", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val employeeTypeSpinner = findViewById<Spinner>(R.id.employeeTypeSpinner)
        val startTimeEditText = findViewById<EditText>(R.id.startTime)
        val endTimeEditText = findViewById<EditText>(R.id.endTime)
        val btnCal = findViewById<Button>(R.id.btnCal)
        val txtShow = findViewById<TextView>(R.id.txtShow)
        val txtTotalHours = findViewById<TextView>(R.id.txtTotalHours)

        val employeeTypes = arrayOf("A01", "A02", "A03")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, employeeTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        employeeTypeSpinner.adapter = adapter

        btnCal.setOnClickListener {
            val startTimeString = startTimeEditText.text.toString()
            val endTimeString = endTimeEditText.text.toString()

            // แยกชั่วโมง กับนาที
            val startParts = startTimeString.split(":")
            val startHour = startParts[0].toInt()
            val startMinute = startParts[1].toInt()

            // แยกชั่วโมง กับนาที
            val endParts = endTimeString.split(":")
            val endHour = endParts[0].toInt()
            val endMinute = endParts[1].toInt()

            if (startMinute > 59 || endMinute > 59){
                txtShow.text = "กรุณากรอกเวลาให้ถูกต้อง"
                return@setOnClickListener
            }
            // แปลงเป็นนาทีทั้งหมดเพื่อคำนวณ
            val startTotalMinutes = startHour * 60 + startMinute
            var endTotalMinutes = endHour * 60 + endMinute

            // ทำงานข้ามคืน
            if (endTotalMinutes < startTotalMinutes) {
                endTotalMinutes += 24 * 60 // เพิ่ม 24 ชั่วโมงในหน่วยนาที
            }

            val totalWorkMinutes = endTotalMinutes - startTotalMinutes

            // แสดงผลเป็น ชั่วโมง และ นาที
            val displayHours = totalWorkMinutes / 60
            val displayMinutes = totalWorkMinutes % 60
            txtTotalHours.text = "ชั่วโมงทำงานรวม: $displayHours ชั่วโมง $displayMinutes นาที"

            // แปลงเป็นชั่วโมงทศนิยม
            val totalHoursForCalc = totalWorkMinutes / 60.0

            var money = 0.0
            val selectedEmployeeType = employeeTypeSpinner.selectedItem.toString()

            if (selectedEmployeeType == "A01") {
                money = calculateMoney(totalHoursForCalc, 50.0, 5.0, 40.0)
            } else if (selectedEmployeeType == "A02") {
                money = calculateMoney(totalHoursForCalc, 60.0, 6.0, 50.0)
            } else if (selectedEmployeeType == "A03") {
                money = calculateMoney(totalHoursForCalc, 70.0, 7.0, 60.0)
            }
            txtShow.text = "รายได้พนักงาน = " + String.format("%.2f", money) + " บาท"
        }
    }

    private fun calculateMoney(hour: Double, rate: Double, maxHour: Double, otRate: Double): Double {
        var normalPay = 0.0
        var otPay = 0.0
        var totalHour = hour

        if (totalHour > maxHour) {
            normalPay = maxHour * rate
            otPay = (totalHour - maxHour) * otRate
        } else {
            normalPay = totalHour * rate
        }

        return normalPay + otPay
    }
}
