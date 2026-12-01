package third_year_subjects_javafiles;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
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
import java.util.HashSet;
import java.util.Set;
public class ComputerNetworksActivity extends AppCompatActivity {

    private Button[] studentButtons = new Button[80];
    private boolean[] isPresent = new boolean[80];
    private TextView txtSelectedDate;
    private Button btnSubmit;

    private SharedPreferences sharedPreferences;
    private SharedPreferences attendancePreferences;
    private SharedPreferences editedStudentsPreferences;
    private static final String SUBJECT_KEY = "ComputerNetworks"; // Unique subject key

    private String selectedDate = "";

    private Set<Integer> editedStudents = new HashSet<>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_computer_networks);

        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        txtSelectedDate.setOnClickListener(v -> showDatePicker());

        btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> {
            saveAttendanceLocally();
            submitData();
        });

        sharedPreferences = getSharedPreferences("StudentPrefs_" + SUBJECT_KEY, MODE_PRIVATE);
        attendancePreferences = getSharedPreferences("AttendancePrefs_" + SUBJECT_KEY, MODE_PRIVATE);
        editedStudentsPreferences = getSharedPreferences("EditedPrefs_" + SUBJECT_KEY, MODE_PRIVATE);

        for (int i = 0; i < 80; i++) {
            String buttonID = "student" + (i + 1);
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());

            if (resID != 0) {
                int index = i;
                studentButtons[i] = findViewById(resID);

                studentButtons[i].setText(String.valueOf(i + 1));
                isPresent[i] = false;
                studentButtons[i].setBackgroundColor(Color.RED);

                studentButtons[i].setOnClickListener(v -> {
                    toggleAttendance(index);
                    markEdited(index);
                });
                studentButtons[i].setOnLongClickListener(v -> {
                    showEditNamePopup(index);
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
            selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, month1 + 1, year1);
            txtSelectedDate.setText(selectedDate);
            loadAttendanceForDate();
            loadEditedStudentsForDate();
        }, year, month, day);
        datePickerDialog.show();
    }

    private void toggleAttendance(int index) {
        if (isPresent[index]) {
            studentButtons[index].setBackgroundColor(Color.RED);
        } else {
            studentButtons[index].setBackgroundColor(Color.GREEN);
        }
        isPresent[index] = !isPresent[index];
    }

    private void markEdited(int index) {
        editedStudents.add(index);
        saveEditedStudentsForDate();
    }

    private void saveEditedStudentsForDate() {
        SharedPreferences.Editor editor = editedStudentsPreferences.edit();
        Set<String> set = new HashSet<>();
        for (Integer idx : editedStudents) {
            set.add(String.valueOf(idx));
        }
        editor.putStringSet(selectedDate + "_edited", set);
        editor.apply();
    }

    private void loadEditedStudentsForDate() {
        editedStudents.clear();
        Set<String> set = editedStudentsPreferences.getStringSet(selectedDate + "_edited", new HashSet<>());
        if (set != null) {
            for (String s : set) {
                editedStudents.add(Integer.parseInt(s));
            }
        }
    }

    private void showEditNamePopup(int index) {
        View popupView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_name, null);
        PopupWindow popupWindow = new PopupWindow(popupView, 650, 650, true);

        EditText edtName = popupView.findViewById(R.id.edtStudentName);
        EditText edtCA1 = popupView.findViewById(R.id.edtCA1);
        EditText edtCA2 = popupView.findViewById(R.id.edtCA2);
        EditText edtMidSem = popupView.findViewById(R.id.edtMidSem);
        Button btnSave = popupView.findViewById(R.id.btnSaveName);

        // Load existing values
        edtName.setText(sharedPreferences.getString("student_" + index, ""));
        edtCA1.setText(sharedPreferences.getString("ca1_" + index, ""));
        edtCA2.setText(sharedPreferences.getString("ca2_" + index, ""));
        edtMidSem.setText(sharedPreferences.getString("midsem_" + index, ""));

        btnSave.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String ca1 = edtCA1.getText().toString().trim();
            String ca2 = edtCA2.getText().toString().trim();
            String mid = edtMidSem.getText().toString().trim();

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("student_" + index, name);
            editor.putString("ca1_" + index, ca1);
            editor.putString("ca2_" + index, ca2);
            editor.putString("midsem_" + index, mid);
            editor.apply();

            markEdited(index);
            Toast.makeText(this, "Saved for student " + (index + 1), Toast.LENGTH_SHORT).show();
            popupWindow.dismiss();
        });

        popupWindow.showAtLocation(studentButtons[index], Gravity.CENTER, 0, 0);
    }


    private void saveAttendanceLocally() {
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select a date first", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = attendancePreferences.edit();
        for (int i = 0; i < 80; i++) {
            editor.putBoolean(selectedDate + "_student_" + i, isPresent[i]);
        }
        editor.apply();
    }

    private void loadAttendanceForDate() {
        if (selectedDate.isEmpty()) return;

        for (int i = 0; i < 80; i++) {
            boolean present = attendancePreferences.getBoolean(selectedDate + "_student_" + i, false);
            isPresent[i] = present;

            if (present) {
                studentButtons[i].setBackgroundColor(Color.GREEN);
            } else {
                studentButtons[i].setBackgroundColor(Color.RED);
            }
        }
    }
    private void submitData() {
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select a date first", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isFirstTimeForDate = attendancePreferences.getBoolean(selectedDate + "_saved", false) == false;

        JSONArray dataArray = new JSONArray();

        if (isFirstTimeForDate) {
            // 🔥 First time submission for this date: send all 80 students
            for (int i = 0; i < 80; i++) {
                try {
                    JSONObject student = new JSONObject();
                    student.put("date", selectedDate);
                    student.put("roll", String.valueOf(i + 1));

                    // Load stored data
                    String studentName = sharedPreferences.getString("student_" + i, "");
                    String ca1 = sharedPreferences.getString("ca1_" + i, "");
                    String ca2 = sharedPreferences.getString("ca2_" + i, "");
                    String midsem = sharedPreferences.getString("midsem_" + i, "");

                    student.put("name", studentName.isEmpty() ? "N/A" : studentName);
                    student.put("status", isPresent[i] ? "Present" : "Absent");
                    student.put("ca1", ca1.isEmpty() ? "0" : ca1);
                    student.put("ca2", ca2.isEmpty() ? "0" : ca2);
                    student.put("midsem", midsem.isEmpty() ? "0" : midsem);

                    dataArray.put(student);

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } else {
            // ✅ Subsequent edits for this date: send only edited students
            if (editedStudents.isEmpty()) {
                Toast.makeText(this, "No changes to submit", Toast.LENGTH_SHORT).show();
                return;
            }

            for (Integer index : editedStudents) {
                try {
                    JSONObject student = new JSONObject();
                    student.put("date", selectedDate);
                    student.put("roll", String.valueOf(index + 1));

                    String studentName = sharedPreferences.getString("student_" + index, "");
                    String ca1 = sharedPreferences.getString("ca1_" + index, "");
                    String ca2 = sharedPreferences.getString("ca2_" + index, "");
                    String midsem = sharedPreferences.getString("midsem_" + index, "");

                    student.put("name", studentName.isEmpty() ? "N/A" : studentName);
                    student.put("status", isPresent[index] ? "Present" : "Absent");
                    student.put("ca1", ca1.isEmpty() ? "0" : ca1);
                    student.put("ca2", ca2.isEmpty() ? "0" : ca2);
                    student.put("midsem", midsem.isEmpty() ? "0" : midsem);

                    dataArray.put(student);

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        sendDataToSheet(dataArray, isFirstTimeForDate);
    }


    // 🔥 Updated function with an extra argument
    private void sendDataToSheet(JSONArray dataArray, boolean isFirstTime) {
        String scriptUrl = "https://script.google.com/macros/s/AKfycbyOS6hValyBmpHGMLBHGX8zvK2jbF0vgXtSIXPxRdcFMTnt2AKLmxonMy_vK9bWh3Dv/exec";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.POST, scriptUrl, dataArray,
                response -> {
                    Toast.makeText(this, "Data uploaded successfully!", Toast.LENGTH_SHORT).show();
                    editedStudents.clear(); // Clear edits after successful upload
                    saveEditedStudentsForDate();
                    if (isFirstTime) {
                        // 🔥 Mark this date as saved now
                        attendancePreferences.edit().putBoolean(selectedDate + "_saved", true).apply();
                    }
                },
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
