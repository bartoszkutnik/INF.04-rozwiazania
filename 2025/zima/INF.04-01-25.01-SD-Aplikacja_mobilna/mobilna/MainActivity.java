package com.example.mobilna;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Button rzutKoscmiButton;
    Button resetujWynikButton;
    TextView wynikOgolnyText;
    TextView wynikGryText;
    int wynikOgolny = 0;
    int wynikGry = 0;

    ArrayList<Integer> rzutKoscmi = new ArrayList<>();

    ImageView[] obrazyKosci;
    int[] zdjecia = {
            R.drawable.question,
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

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
        rzutKoscmiButton = findViewById(R.id.rzucKoscmiButton);
        resetujWynikButton = findViewById(R.id.resetujWynikButton);
        wynikOgolnyText = findViewById(R.id.wynikOgolnyText);
        wynikGryText = findViewById(R.id.wynikGryText);
        obrazyKosci = new ImageView[]{
                findViewById(R.id.kosc1),
                findViewById(R.id.kosc2),
                findViewById(R.id.kosc3),
                findViewById(R.id.kosc4),
                findViewById(R.id.kosc5)
        };

        rzutKoscmiButton.setOnClickListener(view -> {
            rzutKoscmi = rzucKoscmi(5);

            for (int i = 0; i < 5; i++) {
                int wylosowana = rzutKoscmi.get(i);
                obrazyKosci[i].setImageResource(zdjecia[wylosowana]);
            }
            wynikGry = policzPunkty(rzutKoscmi);
            wynikOgolny += wynikGry;
            zaaktualizujTekst();
        });


        resetujWynikButton.setOnClickListener(view->{
            for (int i = 0; i < 5; i++) {
                obrazyKosci[i].setImageResource(R.drawable.question);
            }
            wynikGry = 0;
            wynikOgolny = 0;
            zaaktualizujTekst();
        });
    }
    public static int policzPunkty(ArrayList<Integer> kosci) {
        ArrayList<Integer> liczbaWystapien = new ArrayList<>(List.of(0, 0, 0, 0, 0, 0, 0));

        for (int i = 0; i < kosci.size(); i++) {
            int oczka = kosci.get(i);
            liczbaWystapien.set(oczka, liczbaWystapien.get(oczka) + 1);
        }

        int punkty = 0;
        for (int i = 1; i < liczbaWystapien.size(); i++) {
            if (liczbaWystapien.get(i) > 1) {
                punkty += i * liczbaWystapien.get(i);
            }
        }

        return punkty;
    }
    public void zaaktualizujTekst(){
        wynikGryText.setText("Wynik tego losowania: " + wynikGry);
        wynikOgolnyText.setText("Wynik gry: " + wynikOgolny);
    }
    public static ArrayList<Integer> rzucKoscmi(int liczbaKostek) {
        Random random = new Random();
        ArrayList<Integer> kosci = new ArrayList<>();

        for (int i = 0; i < liczbaKostek; i++) {
            int wylosowanaLiczba = random.nextInt(6) + 1;
            kosci.add(wylosowanaLiczba);
        }

        return kosci;
    }
}