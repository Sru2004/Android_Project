package com.srujana.assignment8;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    RadioGroup radioGroup;
    CheckBox cbJava, cbPython, cbAndroid;
    ToggleButton toggleNotify;
    Button btnRegister;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        radioGroup = findViewById(R.id.radioGroup);
        cbJava = findViewById(R.id.cbJava);
        cbPython = findViewById(R.id.cbPython);
        cbAndroid = findViewById(R.id.cbAndroid);
        toggleNotify = findViewById(R.id.toggleNotify);
        btnRegister = findViewById(R.id.btnRegister);
        tvResult = findViewById(R.id.tvResult);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = radioGroup.getCheckedRadioButtonId();
            String gender = "Not Selected";

            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                gender = rb.getText().toString();
            }

            String skills = "";
            if (cbJava.isChecked()) skills += "Java ";
            if (cbPython.isChecked()) skills += "Python ";
            if (cbAndroid.isChecked()) skills += "Android ";

            if (skills.isEmpty()) skills = "None";

            String notify = toggleNotify.isChecked() ? "Enabled" : "Disabled";

            String result = "👤 Name: " + name +
                    "\n📧 Email: " + email +
                    "\n⚧ Gender: " + gender +
                    "\n💻 Skills: " + skills +
                    "\n🔔 Notifications: " + notify;

            tvResult.setText(result);

            Toast.makeText(this, "Registration Successful 🎉", Toast.LENGTH_SHORT).show();
        });
    }
}