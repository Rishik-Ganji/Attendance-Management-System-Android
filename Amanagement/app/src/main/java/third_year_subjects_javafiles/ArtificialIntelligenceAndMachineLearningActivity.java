package third_year_subjects_javafiles;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.amanagement.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;

public class ArtificialIntelligenceAndMachineLearningActivity extends AppCompatActivity {

    private Button[] studentButtons = new Button[80];
    private boolean[] isPresent = new boolean[80];
    private TextView txtSelectedDate;
    private Button btnSubmit;

    private SharedPreferences sharedPreferences;
    private static final String SUBJECT_KEY = "ArtificialIntelligenceAndMachineLearning"; // Unique subject key

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artificial_intelligence_and_machine_learning);

        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        txtSelectedDate.setOnClickListener(v -> showDatePicker());

        btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> submitData());

        sharedPreferences = getSharedPreferences("StudentPrefs_" + SUBJECT_KEY, MODE_PRIVATE);

        // Initialize 80 student buttons
        for (int i = 0; i < 80; i++) {
            String buttonID = "student" + (i + 1);
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());

            if (resID != 0) {
                int finalI = i;
                studentButtons[i] = findViewById(resID);

                // Set button text to roll number only
                studentButtons[i].setText(String.valueOf(i + 1));

                isPresent[i] = false; // Default to Absent
                studentButtons[i].setBackgroundColor(Color.RED); // Initial color: Absent

                studentButtons[i].setOnClickListener(v -> toggleAttendance(finalI));
                studentButtons[i].setOnLongClickListener(v -> {
                    showEditNamePopup(finalI);
                    return true;
                });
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
        isPresent[index] = !isPresent[index]; // Toggle status
    }

    private void showEditNamePopup(int index) {
        View popupView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_name, null);
        PopupWindow popupWindow = new PopupWindow(popupView, 600, 400, true);

        EditText edtName = popupView.findViewById(R.id.edtStudentName);
        Button btnSave = popupView.findViewById(R.id.btnSaveName);

        String existingName = sharedPreferences.getString("student_" + index, "");
        edtName.setText(existingName);

        btnSave.setOnClickListener(v -> {
            String newName = edtName.getText().toString().trim();
            if (!newName.isEmpty()) {
                sharedPreferences.edit().putString("student_" + index, newName).apply();
                Toast.makeText(this, "Name saved for student " + (index + 1), Toast.LENGTH_SHORT).show();
                popupWindow.dismiss();
            }
        });

        popupWindow.showAsDropDown(studentButtons[index]);
    }

    private void submitData() {
        String date = txtSelectedDate.getText().toString();
        if (date.isEmpty()) {
            Toast.makeText(this, "Please select a date first", Toast.LENGTH_SHORT).show();
            return;
        }

        JSONArray dataArray = new JSONArray();

        for (int i = 0; i < 80; i++) {
            try {
                JSONObject student = new JSONObject();
                student.put("date", date);
                student.put("roll", String.valueOf(i + 1));

                // Roll number is used for storing the name
                String studentName = sharedPreferences.getString("student_" + i, "");
                student.put("name", studentName.isEmpty() ? "N/A" : studentName); // Use "N/A" if no name is set
                student.put("status", isPresent[i] ? "Present" : "Absent");

                dataArray.put(student);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        sendDataToSheet(dataArray);
    }

    private void sendDataToSheet(JSONArray dataArray) {
        String scriptUrl = "https://script.google.com/macros/s/AKfycbz5zA0_KMwobfRzX5yy2z7XHyRvNCZTN_1ZXi3-mbP4qJ4W6vttnE4RHTk7wP2qq9SNDQ/exec";

        // Implementing Volley request to send the data
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.POST, scriptUrl, dataArray,
                response -> Toast.makeText(this, "Data uploaded successfully!", Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(this, "Upload failed: " + error.toString(), Toast.LENGTH_LONG).show()
        );

        jsonArrayRequest.setRetryPolicy(new DefaultRetryPolicy(
                100000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        queue.add(jsonArrayRequest);
    }
}
