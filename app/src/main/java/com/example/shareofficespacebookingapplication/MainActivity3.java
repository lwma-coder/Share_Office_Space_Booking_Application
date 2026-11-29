package com.example.shareofficespacebookingapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find the button
        Button btn1 = findViewById(R.id.btn_0301);
        Button btn2 = findViewById(R.id.btn_0302);
        Button btn3 = findViewById(R.id.btn_0303);
        Button btn4 = findViewById(R.id.btn_0304);
        // Set button behavior
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);

    }

    // Select which click
    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_0301) {
            Intent intent = new Intent(this, MainActivity4.class);
            startActivity(intent);
        }
        else if (id == R.id.btn_0302) {
            Intent intent = new Intent(this, MainActivity6.class);
            startActivity(intent);
        }
        else if (id == R.id.btn_0303) {
            Intent intent = new Intent(this, MainActivity7.class);
            startActivity(intent);
        }
        else if (id == R.id.btn_0304) {
            Intent intent = new Intent(this, MainActivity8.class);
            startActivity(intent);
        }
    }
}