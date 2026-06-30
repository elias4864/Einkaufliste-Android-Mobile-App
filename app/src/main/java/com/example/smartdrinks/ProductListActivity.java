package com.example.smartdrinks;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import android.widget.TextView;
import android.widget.ListView; // Wichtig: Der Import muss da sein!

import com.example.smartdrinks.MainActivity;
import com.example.smartdrinks.R;


import java.util.ArrayList;
import java.util.List;

public class ProductListActivity extends Activity {

    private ListView listView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        // Datenstrukturen basierend auf den Listen-Zuständen im Mockupbefüllen
        List<Produkt> produktListe = new ArrayList<>();

// Argumente: Name, Details, Preis, Laden/Markt, Standort (Markt), Ladengeschäft (Regal)
        produktListe.add(new Produkt("Frische Vollmilch", "2 Packungen · 1,5% Fett", 5, "Lidl", "MOLKEREI", "GANG 4"));
        produktListe.add(new Produkt("Bio-Bananen", "1 Staude · Fairtrade", 4, "Rewe", "OBST & GEMÜSE", "OBSTABTEILUNG"));
        produktListe.add(new Produkt("Gouda Jung & Mild", "400g · Scheiben", 3, "Edeka", "FEINKOST", "KÜHLREGAL"));
        produktListe.add(new Produkt("Vollkornbrot", "500g · Geschnitten", 2, "Bäcker", "BÄCKERSTAND", "THEKE"));
        produktListe.add(new Produkt("Milch", "1000g", 1, "Lidl", "MOLKEREI", "GETRÄNKE / WASSER"));
        // Custom Adapter, um die erweiterten Layout-Felder anzusteuern
        ArrayAdapter<Produkt> adapter = new ArrayAdapter<Produkt>(this, R.layout.list_item, R.id.textView1, produktListe) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                // IDs müssen im eigenen list_item XML entsprechend definiert sein
                TextView tvName = view.findViewById(R.id.textView1);
                TextView tvDetails = view.findViewById(R.id.textView2);
                TextView tvPrice = view.findViewById(R.id.textView3); // Zusätzliche Felder für das Layout
                TextView tvStore = view.findViewById(R.id.textView4);
                TextView tvablaufdatum = view.findViewById(R.id.textViewMenge);

                Produkt aktuellesProdukt = produktListe.get(position);

                tvName.setText(aktuellesProdukt.getName());
                tvDetails.setText(aktuellesProdukt.getDetails());

                if (tvPrice != null) {
                    tvPrice.setText(aktuellesProdukt.getPrice());
                }
                if (tvStore != null) {
                    tvStore.setText(aktuellesProdukt.getStore());
                }

                return view;
            }
        };

        listView.setAdapter(adapter);
    }
}