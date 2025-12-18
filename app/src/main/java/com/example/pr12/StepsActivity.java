package com.example.pr12;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StepsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_steps);
        LinearLayout informationButton = findViewById(R.id.information_layout);
        if (informationButton != null) {
            informationButton.setOnClickListener(v -> {
                String url = "https://developer.android.com";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            });
        }

        LinearLayout routesButton = findViewById(R.id.routes_layout);
        if (routesButton != null) {
            routesButton.setOnClickListener(v -> {
                Intent intent = new Intent(StepsActivity.this, MapActivity.class);
                startActivity(intent);
            });
        }

        View rootView = findViewById(R.id.steps);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }
}