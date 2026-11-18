package com.example.mobilna;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    SeekBar slider;
    TextView wiekTekst;
    TextView wynikTekst;
    Button okButton;
    EditText imieINazwiskoEditText;
    EditText celWizytyEditText;
    EditText czasWizytyEditText;
    String gatunek;
    int wiek;
    ArrayList<String> lista = new ArrayList<>(Arrays.asList("Pies", "Kot", "Świnka morska"));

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
        listView = findViewById(R.id.listView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.wiesz_listy, lista);
        listView.setAdapter(adapter);
        slider = findViewById(R.id.slider);
        wiekTekst = findViewById(R.id.wiekZwierzecia);
        okButton = findViewById(R.id.okButton);
        imieINazwiskoEditText = findViewById(R.id.imienazwiskoEditText);
        celWizytyEditText = findViewById(R.id.celWizytyEditText);
        czasWizytyEditText = findViewById(R.id.czasWizytyEditText);
        wynikTekst = findViewById(R.id.wynik);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                if(i==0){
                    slider.setMax(18);
                    gatunek = "Pies";
                }else if(i==1){
                    slider.setMax(20);
                    gatunek = "Kot";
                }else if(i==2){
                    slider.setMax(9);
                    gatunek = "Świnka morska";
                }
            }
        });
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                wiekTekst.setText("Ile ma lat? "+i);
                wiek = i;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        okButton.setOnClickListener(v->{
            String imieInazwiskoTekst = String.valueOf(imieINazwiskoEditText.getText());
            String celWizytyTekst = String.valueOf(celWizytyEditText.getText());
            String czasWizytyTekst = String.valueOf(czasWizytyEditText.getText());

            wynikTekst.setText(imieInazwiskoTekst+", "+gatunek+", "+wiek+", "+celWizytyTekst+", "+czasWizytyTekst);
        });



    }
}