package com.example.hospitrack;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;

public class InfoActivity extends AppCompatActivity {

    TextView markertxt, bed, covid, price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);
        markertxt = findViewById(R.id.textView);
        bed = findViewById(R.id.textView2);
        covid = findViewById(R.id.textView3);
        price = findViewById(R.id.textView4);


        String title = getIntent().getStringExtra("title");
        if (title.equalsIgnoreCase("Mandaluyong City Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 439/603");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱");
        }

        if (title.equalsIgnoreCase("Cardinal Santos Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 547/925");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱₱");
        }

        if (title.equalsIgnoreCase("The Medical City")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 246/523");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱₱₱₱");
        }

        if (title.equalsIgnoreCase("San Juan Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 745/745");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱₱");
        }

        if (title.equalsIgnoreCase("University of the East Ramon Magsaysay")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 626/638");
            covid.setText("COVID Patients: No");
            price.setText("Price Range: ₱₱₱");
        }

        if (title.equalsIgnoreCase("Saint Martin de Porres Charity Hospital")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 135/365");
            covid.setText("COVID Patients: No");
            price.setText("Price Range: ₱₱₱");
        }

        if (title.equalsIgnoreCase("Makati Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 834/834");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱₱₱");
        }

        if (title.equalsIgnoreCase("VRP Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 490/523");
            covid.setText("COVID Patients: No");
            price.setText("Price Range: ₱₱₱₱₱");
        }

        if (title.equalsIgnoreCase("Rizal Medical Center")) {
            markertxt.setText(title);
            bed.setText("Bed Capacity: 231/464");
            covid.setText("COVID Patients: Yes");
            price.setText("Price Range: ₱₱₱");
        }
    }
}