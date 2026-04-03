package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DisplayActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.display_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Intent intent = getIntent();

            String name = (intent.getStringExtra("name")).toString();
            String lastName = (intent.getStringExtra("lastName"));
            String gender = (intent.getStringExtra("gender"));
            String optionValue = (intent.getStringExtra("option"));

            TextView nameInput = (TextView) findViewById(R.id.name);

            TextView option = (TextView) findViewById(R.id.option);
            nameInput.setText(gender+ " "+ name +" "+lastName);
            option.setText(optionValue);





            return insets;

        });
    }
}