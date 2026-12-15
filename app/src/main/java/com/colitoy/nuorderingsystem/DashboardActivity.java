package com.colitoy.nuorderingsystem;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        CheckBox cbBurger = findViewById(R.id.cbBurger);
        CheckBox cbFries = findViewById(R.id.cbFries);
        CheckBox cbIcedTea = findViewById(R.id.cbIcedTea);

        Button btnViewOrder = findViewById(R.id.btnShare);
        final String finalUsername = username;

        btnViewOrder.setOnClickListener(v -> showOrderSummaryDialog(finalUsername, cbBurger, cbFries, cbIcedTea));
    }

    private void showOrderSummaryDialog(String username, CheckBox cbBurger, CheckBox cbFries, CheckBox cbIcedTea) {
        List<String> selectedItems = new ArrayList<>();
        double totalPrice = 0.0;

        if (cbBurger.isChecked()) {
            selectedItems.add("Burger");
            totalPrice += 65.00;
        }
        if (cbFries.isChecked()) {
            selectedItems.add("Fries");
            totalPrice += 45.00;
        }
        if (cbIcedTea.isChecked()) {
            selectedItems.add("Iced Tea");
            totalPrice += 15.00;
        }

        String itemsText = selectedItems.isEmpty() ? "No items selected" : String.join(", ", selectedItems);
        String priceText = String.format(Locale.US, "Price: ₱%.2f", totalPrice);
        String customerText = "Customer: " + username;

        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_order_summary);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            int width = (int) (getResources().getDisplayMetrics().widthPixels * 0.85);
            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        TextView txtOrderItems = dialog.findViewById(R.id.txtOrderItems);
        TextView txtOrderPrice = dialog.findViewById(R.id.txtOrderPrice);
        TextView txtOrderCustomer = dialog.findViewById(R.id.txtOrderCustomer);
        Button btnShareOrder = dialog.findViewById(R.id.btnShareOrder);

        txtOrderItems.setText(itemsText);
        txtOrderPrice.setText(priceText);
        txtOrderCustomer.setText(customerText);

        btnShareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            String shareMessage = "Order Summary:\n" +
                    "Items: " + itemsText + "\n" +
                    priceText + "\n" +
                    customerText;
            share.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(share, "Share Order"));
        });

        dialog.show();
    }
}