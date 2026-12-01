package third_year_subjects_javafiles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

public class entc_third_year_subjects extends AppCompatActivity {

    Button btnEft, btnDsp, btnPe, btnAiml, btnCse, btnAc, btnAwp, btnDc, btnIot, btnMm, btnCn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entc_third_year_subjects);

        // Initialize buttons after setContentView
        btnEft = findViewById(R.id.btn_eft);
        btnDsp = findViewById(R.id.btn_dsp);
        btnPe = findViewById(R.id.btn_pe);
        btnAiml = findViewById(R.id.btn_aiml);
        btnCse = findViewById(R.id.btn_cse);
        btnAc = findViewById(R.id.btn_ac);
        btnAwp = findViewById(R.id.btn_awp);
        btnDc = findViewById(R.id.dc);
        btnIot = findViewById(R.id.Iot);
        btnMm = findViewById(R.id.btn_mm);
        btnCn = findViewById(R.id.btn_cn);

        // Set click listeners
        btnEft.setOnClickListener(v -> startActivity(new Intent(this, ElectromagneticFieldTheoryActivity.class)));
        btnDsp.setOnClickListener(v -> startActivity(new Intent(this, DigitalSignalProcessingActivity.class)));
        btnPe.setOnClickListener(v -> startActivity(new Intent(this, PowerElectronicsActivity.class)));
        btnAiml.setOnClickListener(v -> startActivity(new Intent(this, ArtificialIntelligenceAndMachineLearningActivity.class)));
        btnCse.setOnClickListener(v -> startActivity(new Intent(this, ControlSystemEngineeringActivity.class)));
        btnAc.setOnClickListener(v -> startActivity(new Intent(this, AnalogCommunicationActivity.class)));
        btnAwp.setOnClickListener(v -> startActivity(new Intent(this, AntennaWavePropagationActivity.class)));
        btnDc.setOnClickListener(v -> startActivity(new Intent(this, DigitalCommunicationActivity.class)));
        btnIot.setOnClickListener(v -> startActivity(new Intent(this, InternetOfThingsActivity.class)));
        btnMm.setOnClickListener(v -> startActivity(new Intent(this, MicrocontrollerAndMicroprocessorActivity.class)));
        btnCn.setOnClickListener(v -> startActivity(new Intent(this, ComputerNetworksActivity.class)));
    }
}
