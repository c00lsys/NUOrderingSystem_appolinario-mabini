package com.colitoy.nuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Button btnConfirm = findViewById(R.id.btnConfirm);

        Bundle b = getIntent().getExtras();

        if (b == null) {
            finish();
            return;
        }

        String name = b.getString("name", "");
        String address = b.getString("address", "");
        String email = b.getString("email", "");
        String contact = b.getString("contact", "");

        ((TextView) findViewById(R.id.txtName)).setText(name);
        ((TextView) findViewById(R.id.txtAddress)).setText(address);
        ((TextView) findViewById(R.id.txtEmail)).setText(email);
        ((TextView) findViewById(R.id.txtContact)).setText(contact);

        btnConfirm.setOnClickListener(v -> {
            Intent i = new Intent(this, ConfirmationActivity.class);
            i.putExtra("name", name);
            startActivity(i);
        });



    }
}