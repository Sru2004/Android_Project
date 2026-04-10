package com.srujana.assignment14;



import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etRoll;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    TextView tvResult;

    MyDatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // connect XML
        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);

        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        db = new MyDatabaseHelper(this);

        // INSERT
        btnInsert.setOnClickListener(v -> {
            boolean result = db.insertData(
                    etName.getText().toString(),
                    etRoll.getText().toString()
            );

            Toast.makeText(this,
                    result ? "Inserted Successfully" : "Insert Failed",
                    Toast.LENGTH_SHORT).show();
        });

        // VIEW
        btnView.setOnClickListener(v -> {
            Cursor cursor = db.getAllData();
            StringBuilder sb = new StringBuilder();

            if (cursor.getCount() == 0) {
                tvResult.setText("No Data Found");
                return;
            }

            while (cursor.moveToNext()) {
                sb.append("ID: ").append(cursor.getString(0)).append("\n");
                sb.append("Name: ").append(cursor.getString(1)).append("\n");
                sb.append("Roll: ").append(cursor.getString(2)).append("\n\n");
            }

            tvResult.setText(sb.toString());
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {
            boolean result = db.updateData(
                    etId.getText().toString(),
                    etName.getText().toString(),
                    etRoll.getText().toString()
            );

            Toast.makeText(this,
                    result ? "Updated Successfully" : "Update Failed",
                    Toast.LENGTH_SHORT).show();
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {
            boolean result = db.deleteData(etId.getText().toString());

            Toast.makeText(this,
                    result ? "Deleted Successfully" : "Delete Failed",
                    Toast.LENGTH_SHORT).show();
        });
    }
}