package ENTC_year_javafiles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

import fourth_year_subjects_javafiles.entc_fourth_year_subjects;
import second_year_subjects_javafiles.entc_second_year_subjects;
import third_year_subjects_javafiles.entc_third_year_subjects;

public class ENTCYearActivity extends AppCompatActivity {

    private Button btnSecondYear, btnThirdYear, btnFourthYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entcyear);

        btnSecondYear = findViewById(R.id.btnSecondYear);
        btnThirdYear = findViewById(R.id.btnThirdYear);
        btnFourthYear = findViewById(R.id.btnFourthYear);

        btnSecondYear.setOnClickListener(v -> startActivity(new Intent(this, entc_second_year_subjects.class)));
        btnThirdYear.setOnClickListener(v -> startActivity(new Intent(this, entc_third_year_subjects.class)));
        btnFourthYear.setOnClickListener(v -> startActivity(new Intent(this, entc_fourth_year_subjects.class)));
    }
}
