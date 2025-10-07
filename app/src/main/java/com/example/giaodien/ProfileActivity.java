package com.example.giaodien;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageView imgSetting;
    TextView tvUsername;
    Button btnViewProfile, btnChangePassword, btnNotifications, btnSupport, btnAbout, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imgSetting = findViewById(R.id.imgSetting);
        tvUsername = findViewById(R.id.tvUsername);
        btnViewProfile = findViewById(R.id.btnViewProfile);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnNotifications = findViewById(R.id.btnNotifications);
        btnSupport = findViewById(R.id.btnSupport);
        btnAbout = findViewById(R.id.btnAbout);
        btnLogout = findViewById(R.id.btnLogout);

        // Lấy tên tài khoản từ LoginActivity
        String username = getIntent().getStringExtra("username");
        if (username != null) {
            tvUsername.setText("Xin chào, " + username);
        }

        // Nút cài đặt quay lại Login
        imgSetting.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        // Chức năng mẫu
        btnViewProfile.setOnClickListener(v -> Toast.makeText(this, "Xem thông tin cá nhân", Toast.LENGTH_SHORT).show());
        btnChangePassword.setOnClickListener(v -> Toast.makeText(this, "Đổi mật khẩu", Toast.LENGTH_SHORT).show());
        btnNotifications.setOnClickListener(v -> Toast.makeText(this, "Xem thông báo", Toast.LENGTH_SHORT).show());
        btnSupport.setOnClickListener(v -> Toast.makeText(this, "Liên hệ hỗ trợ", Toast.LENGTH_SHORT).show());
        btnAbout.setOnClickListener(v -> Toast.makeText(this, "Ứng dụng demo Android", Toast.LENGTH_SHORT).show());

        // Đăng xuất
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Đã đăng xuất!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}