package fourth_year_subjects_javafiles;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

import java.util.Calendar;

public class ForeignLanguageStudiesActivity extends AppCompatActivity {

    private Button[] studentButtons = new Button[80];
    private boolean[] isPresent = new boolean[80];
    private TextView txtSelectedDate;
    private Button btnSubmit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_foreign_language_studies);

        // Initialize the TextView for date selection
        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        txtSelectedDate.setOnClickListener(v -> showDatePicker());

        // Initialize Submit Button
        btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> submitData());

        // Initialize student buttons
        for (int i = 0; i < 80; i++) {
            String buttonID = "student" + (i + 1);  // student1, student2, ... student80
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());

            if (resID != 0) {
                studentButtons[i] = findViewById(resID);
                isPresent[i] = false; // default to Absent
                studentButtons[i].setBackgroundColor(Color.RED);  // Initially Red (Absent)

                int finalI = i;
                studentButtons[i].setOnClickListener(v -> toggleAttendance(finalI));  // Toggle attendance
            }
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year1, month1, dayOfMonth) -> {
            String selectedDate = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
            txtSelectedDate.setText(selectedDate);
        }, year, month, day);

        datePickerDialog.show();
    }

    private void toggleAttendance(int index) {
        if (isPresent[index]) {
            studentButtons[index].setBackgroundColor(Color.RED);  // Absent
        } else {
            studentButtons[index].setBackgroundColor(Color.GREEN);  // Present
        }
        isPresent[index] = !isPresent[index];
    }

    private void submitData() {
        // For now, we show a simple Toast. Replace it with your data submission logic (e.g., to Firebase, or Excel)
        Toast.makeText(this, "Student data has been uploaded", Toast.LENGTH_SHORT).show();
    }
}
