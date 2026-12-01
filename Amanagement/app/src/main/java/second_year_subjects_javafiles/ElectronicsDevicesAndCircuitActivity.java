package second_year_subjects_javafiles;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

import java.util.Calendar;

public class ElectronicsDevicesAndCircuitActivity extends AppCompatActivity {

    private Button[] studentButtons = new Button[80];
    private boolean[] isPresent = new boolean[80];
    private TextView txtSelectedDate;
    private Button btnSubmit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electronics_devices_and_circuit);

        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        txtSelectedDate.setOnClickListener(v -> showDatePicker());
        btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> submitData());

        // Initialize Buttons
        for (int i = 0; i < 80; i++) {
            String buttonID = "student" + (i + 1);
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());

            if (resID != 0) {
                studentButtons[i] = findViewById(resID);
                isPresent[i] = false; // Default to Absent
                studentButtons[i].setBackgroundColor(Color.RED); // Set initial color

                int finalI = i; // For lambda
                studentButtons[i].setOnClickListener(v -> toggleAttendance(finalI));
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
            studentButtons[index].setBackgroundColor(Color.RED); // Mark Absent
        } else {
            studentButtons[index].setBackgroundColor(Color.GREEN); // Mark Present
        }
        isPresent[index] = !isPresent[index]; // Toggle state
    }

    private void submitData() {
        Toast.makeText(this, "Student data has been uploaded", Toast.LENGTH_SHORT).show();
    }
}
