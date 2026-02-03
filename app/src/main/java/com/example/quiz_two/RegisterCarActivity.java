package com.example.quiz_two;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterCarActivity extends AppCompatActivity {

    private EditText editTextPlateNumber;
    private CheckBox checkBoxRed, checkBoxBlue, checkBoxGreen, checkBoxBlack, checkBoxWhite;
    private CheckBox checkBoxToyota, checkBoxHonda, checkBoxFord, checkBoxBMW, checkBoxMercedes;
    private Button buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_car);

        editTextPlateNumber = findViewById(R.id.editTextPlateNumber);
        
        checkBoxRed = findViewById(R.id.checkBoxRed);
        checkBoxBlue = findViewById(R.id.checkBoxBlue);
        checkBoxGreen = findViewById(R.id.checkBoxGreen);
        checkBoxBlack = findViewById(R.id.checkBoxBlack);
        checkBoxWhite = findViewById(R.id.checkBoxWhite);
        
        checkBoxToyota = findViewById(R.id.checkBoxToyota);
        checkBoxHonda = findViewById(R.id.checkBoxHonda);
        checkBoxFord = findViewById(R.id.checkBoxFord);
        checkBoxBMW = findViewById(R.id.checkBoxBMW);
        checkBoxMercedes = findViewById(R.id.checkBoxMercedes);
        
        buttonRegister = findViewById(R.id.buttonRegister);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerCar();
            }
        });
    }

    private void registerCar() {
        String plateNumber = editTextPlateNumber.getText().toString().trim();
        
        if (plateNumber.isEmpty()) {
            Toast.makeText(this, "Please enter plate number", Toast.LENGTH_SHORT).show();
            return;
        }

        String selectedColor = getSelectedColor();
        String selectedBrand = getSelectedBrand();

        if (selectedColor.isEmpty()) {
            Toast.makeText(this, "Please select a color", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedBrand.isEmpty()) {
            Toast.makeText(this, "Please select a brand", Toast.LENGTH_SHORT).show();
            return;
        }

        Car car = new Car(plateNumber, selectedColor, selectedBrand);

        Intent intent = new Intent(RegisterCarActivity.this, CarDetailsActivity.class);
        intent.putExtra("car_plate", car.getPlateNumber());
        intent.putExtra("car_color", car.getColor());
        intent.putExtra("car_brand", car.getBrand());
        startActivity(intent);
    }

    private String getSelectedColor() {
        if (checkBoxRed.isChecked()) return "Red";
        if (checkBoxBlue.isChecked()) return "Blue";
        if (checkBoxGreen.isChecked()) return "Green";
        if (checkBoxBlack.isChecked()) return "Black";
        if (checkBoxWhite.isChecked()) return "White";
        return "";
    }

    private String getSelectedBrand() {
        if (checkBoxToyota.isChecked()) return "Toyota";
        if (checkBoxHonda.isChecked()) return "Honda";
        if (checkBoxFord.isChecked()) return "Ford";
        if (checkBoxBMW.isChecked()) return "BMW";
        if (checkBoxMercedes.isChecked()) return "Mercedes";
        return "";
    }
}
