package com.example.ekranopcji;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "UserSettings";
    private static final String NAME_KEY = "UserName";
    private static final String NOTIFY_KEY = "Notifications";

    private TextView welcomeText;
    private Button settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        welcomeText = findViewById(R.id.welcomeText);
        settingsButton = findViewById(R.id.settingsButton);

        settingsButton.setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String name = prefs.getString(NAME_KEY, "gościu");
        boolean notify = prefs.getBoolean(NOTIFY_KEY, false);

        String text = "Witaj, " + name + "!";
        if (notify) text += " 🔔 Powiadomienia włączone.";
        welcomeText.setText(text);
    }
}
