package com.example.myproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CarInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_info);

        TextView tvCarModel = findViewById(R.id.tv_car_model);
        TextView tvLicensePlate = findViewById(R.id.tv_license_plate);
        Button btnBack = findViewById(R.id.btn_back);

        // 저장된 정보 불러오기
        SharedPreferences pref = getSharedPreferences("CarInfo", MODE_PRIVATE);
        String model = pref.getString("model", "정보 없음");
        String plate = pref.getString("plate", "정보 없음");

        tvCarModel.setText(model);
        tvLicensePlate.setText(plate);

        btnBack.setOnClickListener(v -> finish());
    }
}