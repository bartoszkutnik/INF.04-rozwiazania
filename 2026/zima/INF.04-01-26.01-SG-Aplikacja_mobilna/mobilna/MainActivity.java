package com.example.mobilna;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Button button;
    TextView wynikTekst;
    ImageView[] imageViews;
    ArrayList<Kosc> kosci = new ArrayList<>();
    Kosc kosc1 = new Kosc(0);
    Kosc kosc2 = new Kosc(0);
    Kosc kosc3 = new Kosc(0);
    Kosc kosc4 = new Kosc(0);
    Kosc kosc5 = new Kosc(0);
    int suma;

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
        button = findViewById(R.id.button);
        wynikTekst = findViewById(R.id.wynik);
        imageViews = new ImageView[]{
                findViewById(R.id.kosc1),
                findViewById(R.id.kosc2),
                findViewById(R.id.kosc3),
                findViewById(R.id.kosc4),
                findViewById(R.id.kosc5),
        };
        kosci.add(kosc1);
        kosci.add(kosc2);
        kosci.add(kosc3);
        kosci.add(kosc4);
        kosci.add(kosc5);

        button.setOnClickListener(v->{
            suma = 0;
            for(Kosc kosc : kosci){
                if (kosc.czyKoscDostepna) {
                    kosc.rzutKoscia();
                    suma += kosc.liczbaOczek;
                }
            }
            zaaktualizujZdjecia();
            wynikTekst.setText(String.valueOf(suma));
        });

        for (int i = 0; i < imageViews.length; i++) {
            final int index = i;
            imageViews[i].setOnClickListener(v->{
                Kosc kliknietaKosc = kosci.get(index);
                if(kliknietaKosc.czyKoscDostepna){
                    kliknietaKosc.zablokujKosc();
                    imageViews[index].setAlpha(0.5f);
                }else{
                    kliknietaKosc.odblokujKosc();
                    imageViews[index].setAlpha(1f);
                }

            });
        }

    }
    public void zaaktualizujZdjecia(){
        for (int i = 0; i < imageViews.length; i++) {
            imageViews[i].setImageResource(kosci.get(i).zdjeciaPliki[kosci.get(i).IdPlikuGraficznego]);
        }
    }
}