package com.example.mobilna;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    EditText tytulEditText;
    EditText trescEditText;
    Button dodajButton;
    ArrayList<Notatka> notatki = new ArrayList<>(List.of(
        new Notatka("tenis", "Gra z Ewą w poniedziałek")
    ));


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
        tytulEditText = findViewById(R.id.tytulEditText);
        trescEditText = findViewById(R.id.trescEditText);
        dodajButton = findViewById(R.id.dodajButton);

        ArrayAdapter<Notatka> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notatki);
        listView.setAdapter(adapter);

        dodajButton.setOnClickListener(v->{
            String tytul = String.valueOf(tytulEditText.getText());
            String tresc = String.valueOf(trescEditText.getText());
            notatki.add(new Notatka(tytul,tresc));
            adapter.notifyDataSetChanged();
        });




    }
}