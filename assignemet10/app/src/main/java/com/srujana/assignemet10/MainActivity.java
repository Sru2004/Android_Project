package com.srujana.assignemet10;

import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RatingBar ratingBar;
    TextView txtRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ratingBar = findViewById(R.id.ratingBar);
        txtRating = findViewById(R.id.txtRating);

        // ⭐ Event Handler
        ratingBar.setOnRatingBarChangeListener((rb, rating, fromUser) -> {

            txtRating.setText("Your Rating: " + rating);

            // 🎉 Show Toast
            Toast.makeText(
                    MainActivity.this,
                    "You rated: " + rating + " ⭐",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}