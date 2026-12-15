package com.colitoy.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_confirmation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtConfirmation = findViewById(R.id.txtConfirmation);
        TextView txtName = findViewById(R.id.txtName);

        String received = getIntent().getStringExtra("name");
        String name = received == null ? "Unknown" : received;

        txtConfirmation.setText("Registration Complete!");
        txtName.setText(name);

        String summary = "Registration Complete: " + name;

        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, summary);

            startActivity(Intent.createChooser(share, "Share summary"));
        });

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(this, MainActivity.class);

            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(home);
            finish();
        });
    }
}