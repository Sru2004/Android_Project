package com.srujana.assignment9;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.widget.PopupMenu;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnAlert, btnPopup, btnToast;

    String[] items = {"Choose Fruit", "Apple 🍎", "Banana 🍌", "Mango 🥭"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        btnAlert = findViewById(R.id.btnAlert);
        btnPopup = findViewById(R.id.btnPopup);
        btnToast = findViewById(R.id.btnToast);

        // 🌟 Spinner Setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                items
        );
        spinner.setAdapter(adapter);

        // 🌟 Spinner Event
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position != 0) {
                    Toast.makeText(MainActivity.this,
                            "You selected " + items[position],
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 🌟 Alert Dialog
        btnAlert.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Confirmation")
                    .setMessage("Do you want to continue?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Yes", (dialog, which) ->
                            Toast.makeText(this, "Proceeding...", Toast.LENGTH_SHORT).show())
                    .setNegativeButton("No", (dialog, which) ->
                            Toast.makeText(this, "Cancelled!", Toast.LENGTH_SHORT).show())
                    .show();
        });

        // 🌟 Popup Menu
        btnPopup.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MainActivity.this, btnPopup);

            popup.getMenu().add("Edit ✏️");
            popup.getMenu().add("Delete 🗑️");
            popup.getMenu().add("Share 📤");

            popup.setOnMenuItemClickListener(item -> {
                Toast.makeText(MainActivity.this,
                        item.getTitle() + " clicked",
                        Toast.LENGTH_SHORT).show();
                return true;
            });

            popup.show();
        });

        // 🌟 Toast
        btnToast.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "✨ This is a stylish Toast!",
                        Toast.LENGTH_LONG).show());
    }
}