package com.srujana.assignment11;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);

        // Safe check to avoid crash
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_new) {
            Toast.makeText(this, "✨ New File", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.menu_open) {
            Toast.makeText(this, "📂 Open File", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.menu_share) {
            Toast.makeText(this, "🔗 Share", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.menu_exit) {
            finish();
        }

        return true;
    }
}