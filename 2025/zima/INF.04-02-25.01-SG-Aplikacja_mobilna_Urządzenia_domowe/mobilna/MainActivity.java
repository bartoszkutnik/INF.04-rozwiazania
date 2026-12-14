package com.example.mobilna;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    Button zatwierdzButton;
    Button przelaczButton;
    TextView numerPraniaText;
    TextView stanOdkurzaczaText;
    boolean stanOdkurzacza = false;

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
        editText = findViewById(R.id.editText);
        zatwierdzButton = findViewById(R.id.zatwierdzButton);
        przelaczButton = findViewById(R.id.przelaczButton);
        numerPraniaText = findViewById(R.id.numerPraniaTekst);
        stanOdkurzaczaText = findViewById(R.id.stanOdkurzaczaTekst);


        zatwierdzButton.setOnClickListener(v->{
            String tekst = editText.getText().toString().trim();
            int numerPrania = Integer.parseInt(tekst);

            if(numerPrania >= 1 && numerPrania <= 12){
                numerPraniaText.setText("Numer prania: "+numerPrania);
            }
        });
        przelaczButton.setOnClickListener(v->{
            if(stanOdkurzacza == false){
                przelaczButton.setText("Wyłącz");
                stanOdkurzaczaText.setText("Odkurzacz włączony");
                stanOdkurzacza = true;
            }else{
                przelaczButton.setText("Włącz");
                stanOdkurzaczaText.setText("Odkurzacz wyłączony");
                stanOdkurzacza = false;
            }
        });
    }
}