package com.example.myproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InfoSettingsActivity extends AppCompatActivity {

    private EditText etCarModel, etLicensePlate;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_settings);

        etCarModel = findViewById(R.id.et_car_model);
        etLicensePlate = findViewById(R.id.et_license_plate);
        btnSave = findViewById(R.id.btn_save);

        // 기존 저장된 정보 불러오기
        SharedPreferences pref = getSharedPreferences("CarInfo", MODE_PRIVATE);
        etCarModel.setText(pref.getString("model", ""));
        etLicensePlate.setText(pref.getString("plate", ""));

        btnSave.setOnClickListener(v -> {
            String model = etCarModel.getText().toString();
            String plate = etLicensePlate.getText().toString();

            if (model.isEmpty() || plate.isEmpty()) {
                Toast.makeText(this, "모든 정보를 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 정보 저장
            SharedPreferences.Editor editor = pref.edit();
            editor.putString("model", model);
            editor.putString("plate", plate);
            editor.apply();

            Toast.makeText(this, "저장되었습니다.", Toast.LENGTH_SHORT).show();
            finish(); // 저장 후 이전 화면으로 돌아감
        });

        Button btnBack = findViewById(R.id.btn_back_settings);
        btnBack.setOnClickListener(v -> finish());
    }
}