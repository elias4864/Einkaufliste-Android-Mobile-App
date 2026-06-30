package com.example.smartdrinks;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdrinks.R;
import com.google.android.material.slider.Slider; // Falls du den Material Slider nutzt

import java.util.ArrayList;

public class FilterActivity extends AppCompatActivity {

    private CheckBox cbRewe, cbAldi, cbLidl, cbEdeka, cbDm, cbBioMarkt, chCoop;
    private Slider priceSlider;
    private EditText etStandortInput;
    private Button btnApplyFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter);

        // 1. Views initialisieren
        cbRewe = findViewById(R.id.cbRewe);
        cbAldi = findViewById(R.id.cbAldi);
        cbLidl = findViewById(R.id.cbLidl);
        cbEdeka = findViewById(R.id.cbEdeka);
        cbDm = findViewById(R.id.cbDm);
        cbBioMarkt = findViewById(R.id.cbBioMarkt);
        chCoop = findViewById(R.id.chCoop);

        priceSlider = findViewById(R.id.priceSlider);
        etStandortInput = findViewById(R.id.etStandortInput);
        btnApplyFilter = findViewById(R.id.btnApplyFilter);

        // 2. Klick auf "Anwenden"
        btnApplyFilter.setOnClickListener(v -> {
            ArrayList<String> ausgewaehlteLaeden = new ArrayList<>();
            if (cbRewe.isChecked()) ausgewaehlteLaeden.add("Rewe");
            if (cbAldi.isChecked()) ausgewaehlteLaeden.add("Aldi");
            if (cbLidl.isChecked()) ausgewaehlteLaeden.add("Lidl");
            if (cbEdeka.isChecked()) ausgewaehlteLaeden.add("Edeka");
            if (cbDm.isChecked()) ausgewaehlteLaeden.add("DM");
            if (cbBioMarkt.isChecked()) ausgewaehlteLaeden.add("Bio-Markt");
            if (chCoop.isChecked()) ausgewaehlteLaeden.add("Coop");


            float maxPreis = priceSlider.getValue();
            String standortText = etStandortInput.getText().toString().trim();

            // Daten zurück an die MainActivity schicken
            Intent intent = new Intent();
            intent.putStringArrayListExtra("KEY_LAEDEN", ausgewaehlteLaeden);
            intent.putExtra("KEY_MAX_PREIS", maxPreis);
            intent.putExtra("KEY_STANDORT", standortText);
            setResult(RESULT_OK, intent);
            finish(); // Schließt die FilterActivity
        });
    }
}
