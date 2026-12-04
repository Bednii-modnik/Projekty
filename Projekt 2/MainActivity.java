package com.example.projekt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.Gravity;
import java.util.*;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    EditText liczbaKostek;
    Button losuj, rosnaco, malejaco;
    TextView wyniki;
    GridLayout grid;
    ArrayList<Integer> kostki = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        liczbaKostek = findViewById(R.id.editTextLiczbaKostek);
        losuj = findViewById(R.id.buttonLosuj);
        rosnaco = findViewById(R.id.buttonRosnaco);
        malejaco = findViewById(R.id.buttonMalejaco);
        wyniki = findViewById(R.id.textViewWyniki);
        grid = findViewById(R.id.gridKostki);

        losuj.setOnClickListener(v -> {
            kostki.clear();
            grid.removeAllViews();
            int ile = Integer.parseInt(liczbaKostek.getText().toString());
            Random r = new Random();

            for (int i = 0; i < ile; i++) {
                int liczba = r.nextInt(6) + 1;
                kostki.add(liczba);
            }
            pokazWyniki();
        });

        rosnaco.setOnClickListener(v -> {
            Collections.sort(kostki);
            pokazWyniki();
        });

        malejaco.setOnClickListener(v -> {
            Collections.sort(kostki, Collections.reverseOrder());
            pokazWyniki();
        });
    }

    void pokazWyniki() {
        grid.removeAllViews();
        grid.setColumnCount(kostki.size());
        String tekst = "";

        for (int i = 0; i < kostki.size(); i++) {
            int liczba = kostki.get(i);
            TextView kostka = new TextView(this);
            kostka.setText(String.valueOf(liczba));
            kostka.setTextSize(40);
            kostka.setGravity(Gravity.CENTER);
            grid.addView(kostka);
            tekst += liczba + " ";
        }
        wyniki.setText(tekst);
    }
}
