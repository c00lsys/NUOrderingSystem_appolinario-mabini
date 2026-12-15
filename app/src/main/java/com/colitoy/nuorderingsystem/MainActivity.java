package com.colitoy.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setContentView(R.layout.activity_main);

        EditText edtName = findViewById(R.id.edtName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        Button btnRegister = findViewById(R.id.btnRegister);


        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirm = edtConfirmPassword.getText().toString();

            if (name.isEmpty() || address.isEmpty() ||
                    !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ||
                    !contact.matches("09[0-9]{9}") ||
                    !password.equals(confirm) || password.length() < 6) {

                Toast.makeText(this, "Check all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Bundle b = new Bundle();
            b.putString("name", name);
            b.putString("address", address);
            b.putString("email", email);
            b.putString("contact", contact);

            Intent i = new Intent(this, ProfileActivity.class);
            i.putExtras(b);
            startActivity(i);
        });





    }
}