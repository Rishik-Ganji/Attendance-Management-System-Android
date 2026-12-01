package fourth_year_subjects_javafiles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.amanagement.R;

public class entc_fourth_year_subjects extends AppCompatActivity {

    Button btnMicrowave, btnSatellite, btnMobile, btnEwaste, btnEEFM, btnFLS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_entc_fourth_year_subjects);

        btnMicrowave = findViewById(R.id.btn_microwave);
        btnSatellite = findViewById(R.id.btn_satellite);
        btnMobile = findViewById(R.id.btn_mobile);
        btnEwaste = findViewById(R.id.btn_ewaste);
        btnEEFM = findViewById(R.id.btn_eefm);
        btnFLS = findViewById(R.id.btn_fls);

        btnMicrowave.setOnClickListener(v -> startActivity(new Intent(this, Microwave_Engineering.class)));
        btnSatellite.setOnClickListener(v -> startActivity(new Intent(this, SatelliteCommunicationActivity.class)));
        btnMobile.setOnClickListener(v -> startActivity(new Intent(this, MobileComputingActivity.class)));
        btnEwaste.setOnClickListener(v -> startActivity(new Intent(this, EwasteManagementActivity.class)));
        btnEEFM.setOnClickListener(v -> startActivity(new Intent(this, EngineeringEconomicsAndFinancialMathematicsActivity.class)));
        btnFLS.setOnClickListener(v -> startActivity(new Intent(this, ForeignLanguageStudiesActivity.class)));
    }
}
