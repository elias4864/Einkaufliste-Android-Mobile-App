package com.example.smartdrinks;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends ArrayAdapter<Produkt> {

    public ProductAdapter(Context context, List<Produkt> produkte) {
        super(context, 0, produkte);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }

        Produkt produkt = getItem(position);

        TextView tvName = convertView.findViewById(R.id.tvProduktName);
        TextView tvDetails = convertView.findViewById(R.id.tvProduktDetails);
        TextView tvMeta = convertView.findViewById(R.id.tvMetaInfo);
        TextView tvPreis = convertView.findViewById(R.id.tvProduktPreis);

        if (produkt != null) {
            tvName.setText(produkt.getName());
            tvDetails.setText(produkt.getDetails());
            tvPreis.setText(String.format(Locale.getDefault(), "%.2f €", produkt.getPrice()));
            tvPreis.setVisibility(View.VISIBLE);


            String store = produkt.getStore() != null ? produkt.getStore() : "";
            String location = produkt.getLocation() != null ? produkt.getLocation() : "";
            String date = produkt.getAblaufdatum() != null ? produkt.getAblaufdatum() : "";

            String metaText = store + "   " + location + "   " + date;
            tvMeta.setText(metaText.trim());
        }

        return convertView;
    }
}
