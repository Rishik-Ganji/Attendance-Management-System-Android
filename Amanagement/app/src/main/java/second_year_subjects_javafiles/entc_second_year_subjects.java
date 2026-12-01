package second_year_subjects_javafiles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

public class entc_second_year_subjects extends AppCompatActivity {

    Button btnM3, btnEDC, btnEME, btnDE, btnSS, btnPython, btnPRP, btnBHR, btnNT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_entc_second_year_subjects);

        // Initialize buttons
        btnM3 = findViewById(R.id.btn_m3);
        btnEDC = findViewById(R.id.btn_edc);
        btnEME = findViewById(R.id.btn_eme);
        btnDE = findViewById(R.id.btn_de);
        btnSS = findViewById(R.id.btn_ss);
        btnPython = findViewById(R.id.btn_python);
        btnPRP = findViewById(R.id.btn_prp);
        btnBHR = findViewById(R.id.btn_bhr);
        btnNT = findViewById(R.id.btn_nt);

        btnM3.setOnClickListener(v -> startActivity(new Intent(this, Mathematics3Activity.class)));
        btnEDC.setOnClickListener(v -> startActivity(new Intent(this, ElectronicsDevicesAndCircuitActivity.class)));
        btnEME.setOnClickListener(v -> startActivity(new Intent(this, ElectronicsMachineEngineeringActivity.class)));
        btnDE.setOnClickListener(v -> startActivity(new Intent(this, DigitalElectronicsActivity.class)));
        btnSS.setOnClickListener(v -> startActivity(new Intent(this, SignalAndSystemActivity.class)));
        btnPython.setOnClickListener(v -> startActivity(new Intent(this, PythonProgrammingActivity.class)));
        btnPRP.setOnClickListener(v -> startActivity(new Intent(this, ProbabilityAndRandomProcessActivity.class)));
        btnBHR.setOnClickListener(v -> startActivity(new Intent(this, BasicHumanRightsActivity.class)));
        btnNT.setOnClickListener(v -> startActivity(new Intent(this, NetworkTheoryActivity.class)));
    }
}
