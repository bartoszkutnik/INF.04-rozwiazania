package com.example.mobilna;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    TextView pytanieTekst;
    Button dalejButton;
    ImageView imageView;
    RadioButton radioButton1;
    RadioButton radioButton2;
    RadioButton radioButton3;
    RadioGroup radioGroup;
    int indeks = 0;
    int liczbaPunktow = 0;

    ArrayList<PytanieZamkniete> pytania = new ArrayList<>(List.of(
            new PytanieZamkniete(
                    "Które to schronisko?",
                    R.drawable.zad1,
                    "Na Rysiance.",
                    "Na Wielkiej Raczy.",
                    "Na Wielkiej Rycerzowej.",
                    'B'
            ),
            new PytanieZamkniete(
                    "Zwierzę na zdjęciu to",
                    R.drawable.zad2,
                    "owczarek.",
                    "wilk.",
                    "kozica.",
                    'A'
            ),
            new PytanieZamkniete(
                    "W oddali są widoczne",
                    R.drawable.zad3,
                    "Himalaje.",
                    "Alpy.",
                    "Tatry.",
                    'C'
            )
    ));
    public void aktualizujPytanie(){
        radioGroup.clearCheck();
        pytanieTekst.setText(pytania.get(indeks).trescPytania);
        imageView.setImageResource(pytania.get(indeks).plikZdjeciowyPytania);
        radioButton1.setText(pytania.get(indeks).odpowiedzA);
        radioButton2.setText(pytania.get(indeks).odpowiedzB);
        radioButton3.setText(pytania.get(indeks).odpowiedzC);
    }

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
        pytanieTekst = findViewById(R.id.pytanieTekst);
        dalejButton = findViewById(R.id.dalejButton);
        imageView = findViewById(R.id.imageView);
        radioButton1 = findViewById(R.id.radioButton1);
        radioButton2 = findViewById(R.id.radioButton2);
        radioButton3 = findViewById(R.id.radioButton3);
        radioGroup = findViewById(R.id.radioGroup);
        aktualizujPytanie();

        dalejButton.setOnClickListener(v->{
            char zaznaczonaOdpowiedz = 'Z';
            if(radioButton1.isChecked()){
                zaznaczonaOdpowiedz = 'A';
            }else if(radioButton2.isChecked()){
                zaznaczonaOdpowiedz = 'B';
            }else if(radioButton3.isChecked()){
                zaznaczonaOdpowiedz = 'C';
            }

            if(pytania.get(indeks).sprawdzOdpowiedz(zaznaczonaOdpowiedz)){
                liczbaPunktow+=1;
            }
            if(indeks + 1 >= pytania.size()){
                indeks = 0;
            }else{
                indeks += 1;
            }
            aktualizujPytanie();
        });


    }
}