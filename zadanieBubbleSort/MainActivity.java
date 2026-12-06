package com.example.alphazadanie;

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
    private EditText editLiczby;
    private Button btnSortuj;
    private Button btnWyczysc;
    private TextView txtWynik;
    private TextView txtBlad;

    private int[] tab = new int[10];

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

        editLiczby = findViewById(R.id.editLiczby);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        txtWynik = findViewById(R.id.txtWynik);
        txtBlad = findViewById(R.id.txtBlad);

        btnSortuj.setOnClickListener(v -> {
            txtWynik.setText("");
            txtBlad.setText("");

            String tekst = editLiczby.getText().toString().trim();

            if (tekst.isEmpty()) {
                txtBlad.setText("Pole jest puste. Wpisz 10 liczb.");
            }else{
                tekst = tekst.replace(",", " ");//zamieniamy przecinki na spacje
                String[] czesci = tekst.split("\\s+");//dzielimy po białym znaku (np. spacji czy enterze)

                if (czesci.length != 10) {
                    txtBlad.setText("Podaj dokładnie 10 liczb. Podano: " + czesci.length);
                }else{
                    try {
                        for (int i = 0; i < tab.length; i++) {
                            tab[i] = Integer.parseInt(czesci[i]);
                        }
                        bubbleSort(tab);
                    } catch (NumberFormatException e) {
                        txtBlad.setText("Błąd: wszystkie wartości muszą być liczbami całkowitymi.");
                    }
                }
            }
        });

        btnWyczysc.setOnClickListener(v -> {
            editLiczby.setText("");
            txtWynik.setText("");
            txtBlad.setText("");
        });
    }

    public void wyswietl(int[] tab){
        String wynik = "";
        for(int i=0;i<tab.length-1;i++){
            wynik += tab[i] + ", ";
        }
        wynik += tab[tab.length-1];
        txtWynik.setText(wynik);
    }
    public void bubbleSort(int[] tab){
        for(int i=0;i<tab.length-1;i++){
            for(int j=0;j<tab.length-1;j++){
                int smaller = tab[j];

                if(smaller < tab[j+1]){
                    tab[j] = tab[j+1];
                    tab[j+1] = smaller;
                }
            }
        }
        wyswietl(tab);
    }
}
