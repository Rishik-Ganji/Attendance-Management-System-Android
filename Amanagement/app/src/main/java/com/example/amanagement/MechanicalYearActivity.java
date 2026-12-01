package com.example.amanagement;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MechanicalYearActivity extends AppCompatActivity {

    private Button btnSecondYear, btnThirdYear, btnFourthYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mechanical_year);

        btnSecondYear = findViewById(R.id.btnSecondYear);
        btnThirdYear = findViewById(R.id.btnThirdYear);
        btnFourthYear = findViewById(R.id.btnFourthYear);

        btnSecondYear.setOnClickListener(v -> startActivity(new Intent(this, MechanicalSecondYearActivity.class)));
        btnThirdYear.setOnClickListener(v -> startActivity(new Intent(this, MechanicalThirdYearActivity.class)));
        btnFourthYear.setOnClickListener(v -> startActivity(new Intent(this, MechanicalFourthYearActivity.class)));
    }
}
