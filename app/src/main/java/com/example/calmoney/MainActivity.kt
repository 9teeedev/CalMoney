package com.example.calmoney

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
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

        val type1 = findViewById<RadioButton>(R.id.radioButton01)
        val type2 = findViewById<RadioButton>(R.id.radioButton02)
        val type3 = findViewById<RadioButton>(R.id.radioButton03)
        val inputHour = findViewById<EditText>(R.id.totalHour)
        val btnCal = findViewById<Button>(R.id.btnCal)
        val txtShow = findViewById<TextView>(R.id.txtShow)

        var sumMoney = 0.0
        btnCal.setOnClickListener {
            var hour = inputHour.text.toString().toDouble()
            if (type1.isChecked){
                val rate = 50.0
                val maxHour = 5.0
                val otRate = 40.0

                var tempHour = 0.0
                if (hour>maxHour){ tempHour = maxHour} else { tempHour = hour}
                hour -= tempHour
                sumMoney = (tempHour*rate)+(hour*otRate)
            }else if(type2.isChecked){
                val rate = 60.0
                val maxHour = 6.0
                val otRate = 50.0

                var tempHour = 0.0
                if (hour>maxHour){ tempHour = maxHour} else { tempHour = hour}
                hour -= tempHour
                sumMoney = (tempHour*rate)+(hour*otRate)
            }else if(type3.isChecked){
                val rate = 70.0
                val maxHour = 7.0
                val otRate = 60.0

                var tempHour = 0.0
                if (hour>maxHour){ tempHour = maxHour} else { tempHour = hour}
                hour -= tempHour
                sumMoney = (tempHour*rate)+(hour*otRate)
            }
            txtShow.text = "รายได้พนักงาน = " + String.format("%.2f", sumMoney) + " บาท"
        }
    }
}