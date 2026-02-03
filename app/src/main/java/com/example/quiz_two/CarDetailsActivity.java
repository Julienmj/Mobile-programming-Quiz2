package com.example.quiz_two;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CarDetailsActivity extends AppCompatActivity {

    private TextView textViewPlateNumber;
    private TextView textViewColor;
    private TextView textViewBrand;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_details);

        textViewPlateNumber = findViewById(R.id.textViewPlateNumber);
        textViewColor = findViewById(R.id.textViewColor);
        textViewBrand = findViewById(R.id.textViewBrand);

        String plateNumber = getIntent().getStringExtra("car_plate");
        String color = getIntent().getStringExtra("car_color");
        String brand = getIntent().getStringExtra("car_brand");

        textViewPlateNumber.setText("Plate Number: " + plateNumber);
        textViewColor.setText("Color: " + color);
        textViewBrand.setText("Brand: " + brand);
    }
}
