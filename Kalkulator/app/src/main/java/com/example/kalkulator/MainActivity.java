package com.example.kalkulator;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "BMIPrefs";
    private static final String WEIGHT_KEY = "Weight";
    private static final String HEIGHT_KEY = "Height";

    private EditText weightInput, heightInput;
    private TextView resultText;
    private Button calcButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        resultText = findViewById(R.id.resultText);
        calcButton = findViewById(R.id.calcButton);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        weightInput.setText(prefs.getString(WEIGHT_KEY, ""));
        heightInput.setText(prefs.getString(HEIGHT_KEY, ""));

        calcButton.setOnClickListener(v -> {
            String wStr = weightInput.getText().toString();
            String hStr = heightInput.getText().toString();
            if (wStr.isEmpty() || hStr.isEmpty()) {
                resultText.setText("Wpisz dane!");
                return;
            }

            double weight = Double.parseDouble(wStr);
            double height = Double.parseDouble(hStr);
            double bmi = weight / (height * height);
            resultText.setText(String.format("Twoje BMI: %.2f", bmi));

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(WEIGHT_KEY, wStr);
            editor.putString(HEIGHT_KEY, hStr);
            editor.apply();
        });
    }
}
