package com.example.smartdrinks;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton; // Oder normaler Button
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ProductAdapter adapter;
    private List<Produkt> alleProdukte;       // Hält immer ALLE Produkte im Speicher
    private List<Produkt> gefilterteListe;   // Die Liste, die aktuell angezeigt wird
    private ImageButton btnFilterOeffnen;    // Der Button, um das Filter-Layout zu starten

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Views initialisieren
        listView = findViewById(R.id.listView);
        btnFilterOeffnen = findViewById(R.id.btnFilterOeffnen); // Stelle sicher, dass die ID in activity_main.xml existiert

        alleProdukte = new ArrayList<>();
        gefilterteListe = new ArrayList<>();

        // 2. Deine Testdaten hinzufügen
        alleProdukte.add(new Produkt("Frische Vollmilch", "2 Packungen, 1.5% Fett", 2, "Lidl", "Gang 4", "12 10 2023"));
        alleProdukte.add(new Produkt("Bio-Bananen", "1 Staude, Fairtrade", 3, "Rewe", "Obst & Gemüse", "05 10 2023"));
        alleProdukte.add(new Produkt("Gouda Jung & Mild", "400g, Scheiben", 4, "Edeka", "Kühlregal", "20 11 2023"));

// 3. Am Anfang alle Produkte in der Liste anzeigen
        gefilterteListe.addAll(alleProdukte);

        listView.setAdapter(adapter);

// 4. Klick-Listener: Öffnet deine FilterActivity
        btnFilterOeffnen.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, com.example.smartdrinks.FilterActivity.class);
            startActivityForResult(intent, 100); // 100 ist der RequestCode für den Filter
        });
    } // Ende von onCreate

    // Hier kommen die Filterergebnisse aus der FilterActivity an
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            ArrayList<String> erlaubteLaeden = data.getStringArrayListExtra("KEY_LAEDEN");
            float maxPreis = data.getFloatExtra("KEY_MAX_PREIS", 150f);

            // Abfangen, falls der Standort-String null sein sollte
            String gesuchterStandort = data.getStringExtra("KEY_STANDORT");
            if (gesuchterStandort == null) {
                gesuchterStandort = "";
            }
            gesuchterStandort = gesuchterStandort.toLowerCase().trim();

            // Gefilterte Liste leeren, um sie basierend auf den neuen Kriterien neu zu befüllen
            gefilterteListe.clear();

            // Jedes Produkt mit den Gettern überprüfen
            for (Produkt p : alleProdukte) {

                // 1. Filter: Laden (nur filtern, wenn der Nutzer Läden ausgewählt hat)
                if (erlaubteLaeden != null && !erlaubteLaeden.isEmpty()) {
                    // KORREKTUR: p.getLaden() aufgerufen
                    if (!erlaubteLaeden.contains(p.getStore())) {
                        continue; // Passt nicht -> Produkt überspringen
                    }
                }

                // 2. Filter: Maximaler Preis
                // KORREKTUR: p.getPreis() (oder getPrice()) als Methode aufgerufen
                if (p.getPrice()> maxPreis) {
                    continue; // Zu teuer -> Produkt überspringen
                }

                // 3. Filter: Standort / Gang
                // KORREKTUR: Überprüft, ob der gesuchte Standort eingegeben wurde UND im Produkt-Standort vorkommt
                if (!gesuchterStandort.isEmpty()) {
                    if (p.getLocation() == null || !p.getLocation().toLowerCase().contains(gesuchterStandort)) {
                        continue; // Standort passt nicht -> Produkt überspringen
                    }
                }

                // Wenn kein Filter abgebrochen ("continue") hat, landet das Produkt in der Anzeige
                gefilterteListe.add(p);
            }

            // Dem Adapter mitteilen, dass sich das Dataset geändert hat -> Die ListView zeichnet sich neu
            adapter.notifyDataSetChanged();
        }

    }
}