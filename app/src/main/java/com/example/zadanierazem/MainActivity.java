package com.example.zadanierazem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView textViewPunkty;
    private Button ButtonDoGory;

    private int liczbaPunktow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewPunkty = findViewById(R.id.textView3);
        ButtonDoGory = findViewById(R.id.buttonPolub);
        if(savedInstanceState != null) {
            liczbaPunktow = savedInstanceState.getInt("Polubienia");
        }

        ButtonDoGory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                liczbaPunktow++;
                textViewPunkty.setText(Integer.toString(liczbaPunktow)+" polubien");
            }
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("Polunienia", liczbaPunktow);
    }
}