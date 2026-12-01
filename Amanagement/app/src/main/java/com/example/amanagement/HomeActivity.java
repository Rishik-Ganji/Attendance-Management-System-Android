package com.example.amanagement;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import ENTC_year_javafiles.ENTCYearActivity;

public class HomeActivity extends AppCompatActivity {

    private Button btn1, btn2, btn3, btn4, btnLogout;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btnLogout = findViewById(R.id.btnLogout);

        sharedPreferences = getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);


        btn1.setOnClickListener(v -> startActivity(new Intent(this, CSEYearActivity.class)));
        btn2.setOnClickListener(v -> startActivity(new Intent(this, ENTCYearActivity.class)));
        btn3.setOnClickListener(v -> startActivity(new Intent(this, MechanicalYearActivity.class)));
        btn4.setOnClickListener(v -> startActivity(new Intent(this, CivilYearActivity.class)));


        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isLoggedIn", false); // Clear login state
            editor.apply();


            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
