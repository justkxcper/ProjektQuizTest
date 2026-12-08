package com.example.test_wyboru;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

//    ImageView[] zdjecia = {
//            ImageView zdj1 = findViewById(R.id.zdj1);
//            ImageView zdj2 = findViewById(R.id.zdj2);
//            ImageView zdj3 = findViewById(R.id.zdj3);
//    }

//String[] zdj = {
//        ImageView zdj1 = findViewById(R.id.zdj1);
//ImageView zdj2 = findViewById(R.id.zdj1);
//ImageView zdj3 = findViewById(R.id.zdj1);
//
//    }

// siemaco tam u ciebie mordeczko kochana axdddd babuszkababuszka babuszka babauszka as
// dafssgjkdajkdjkdjkdjkdjkdjkdjkdjkdjkdjkdjkdjkdjkdjkdjkdgsdllllllllllllllllllllllllllll
// fsdfewfpsdfoidsfdsfofisdpfsfsdfopsdfspdofisdfposdfpisodfpsodfisdpofisdpfoisdpofisdpfisdp
// ofisdpfoisdpofisdpfoisdpofisdpofisdpoifspodifpsodifpsodifsoidfposdfipsdoifpsodifsdpoifsdpofi
// psodfisdpofisodfisdpiofpsdof

public class MainActivity extends AppCompatActivity {

    private ArrayList<Pytanie> pytanieArrayList;
    private RadioGroup radioGroup;
    private TextView tresc;
    private RadioButton radioButtonA,radioButtonB,radioButtonC,radioButtonD;

    private RadioButton[] radioButtons;
    private Button nastepne;
    private int aktualnePytanie = 0;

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

        tresc = findViewById(R.id.text);
        radioGroup = findViewById(R.id.radioGrup);
        radioButtonA = findViewById(R.id.radioButtonA);
        radioButtonB = findViewById(R.id.radioButtonB);
        radioButtonC = findViewById(R.id.radioButtonC);
        radioButtonD = findViewById(R.id.radioButtonD);
        nastepne = findViewById(R.id.btnNastepne);


          radioButtons = new RadioButton[]{
                radioButtonA,
                radioButtonB,
                radioButtonC,
                radioButtonD
        };
        utworzPytanie();
        wypelnijWidokPytania(aktualnePytanie);

        nastepne.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (radioButtonA.isChecked()||
                                radioButtonB.isChecked()||
                                radioButtonC.isChecked()||
                                radioButtonD.isChecked()){
                            if (aktualnePytanie<pytanieArrayList.size()-1) {
                                aktualnePytanie++;
                                wypelnijWidokPytania(aktualnePytanie);
//                                 Toast.makeText(MainActivity.this,
//                                        ""+radioGroup.getCheckedRadioButtonId()
//                                        +"\n"+R.id.radioButtonA,
//                                        Toast.LENGTH_SHORT)
//                                        .show();
                                aktualnePytanie++;
                                radioGroup.clearCheck();

                            }

                        }
                    }
                }
        );


    }
    private void  utworzPytanie(){
        pytanieArrayList = new ArrayList<>();
        pytanieArrayList.add(
                new Pytanie("Która z poniższych struktur danych w języku Python jest niemutowalna (niezmienna)?",
                        "Lista (list)",
                        "Krotka (tuple)",
                        "Słownik (dict)",
                        "Zbiór (set)",
                        1
                )
        );

        pytanieArrayList.add(
                new Pytanie(
                        "Czym jest pętla while w programowaniu?",
                        "Instrukcją warunkową, która wykonuje kod tylko raz, jeśli warunek jest spełniony.",
                        "Konstrukcją wykonującą dany blok kodu tak długo, jak określony warunek jest prawdziwy.",
                        "Sposobem na jednorazowe zdefiniowanie nowej funkcji matematycznej.",
                        "Zmienną przechowującą wyłącznie liczby całkowite.",
                        1
                )
        );
        pytanieArrayList.add(
                new Pytanie(
                        "Który typ danych w programowaniu najlepiej nadaje się do przechowywania wartości logicznej (prawda lub fałsz)?",
                        "float",
                        "string",
                        "bool",
                        "int",
                        2
                )
        );




    }

    //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //
     //

    //******

    ///
    ///
    ///
    ///              |                 |
    ///              |_________________|
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///                 |           |
    ///        _________|           |________
    ///       /                              \
    ///      /               ||               \
    ///      |               ||               |
    ///       \             /  \             /
    ///        \___________/    \___________/

    private void wypelnijWidokPytanie(int ktorePytanie) {
        Pytanie aktualnePytanie = pytanieArrayList.get(ktorePytanie);
        tresc.setText(aktualnePytanie.getTrescPytania());
        for (int i = 0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }
    }

    private boolean sprawdzOdpowiedz(int ktorePytania) {
        int zaznaczona =-1;
        if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonA) {
            zaznaczona = 0;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonB) {
            zaznaczona = 1;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonC) {
            zaznaczona = 2;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonD) {
            zaznaczona = 3;
        }
        return false;
    }

    public void setPytanieArrayList(ArrayList<Pytanie> pytanieArrayList) {
        this.pytanieArrayList = pytanieArrayList;
    }

    public void setRadioGroup(RadioGroup radioGroup) {
        this.radioGroup = radioGroup;
    }

    public void setTresc(TextView tresc) {
        this.tresc = tresc;
    }

    public void setRadioButtonA(RadioButton radioButtonA) {
        this.radioButtonA = radioButtonA;
    }

    public void setRadioButtonB(RadioButton radioButtonB) {
        this.radioButtonB = radioButtonB;
    }

    public void setRadioButtonC(RadioButton radioButtonC) {
        this.radioButtonC = radioButtonC;
    }

    public void setRadioButtonD(RadioButton radioButtonD) {
        this.radioButtonD = radioButtonD;
    }

    public void setRadioButtons(RadioButton[] radioButtons) {
        this.radioButtons = radioButtons;
    }

    public void setNastepne(Button nastepne) {
        this.nastepne = nastepne;
    }

    public void setAktualnePytanie(int aktualnePytanie) {
        this.aktualnePytanie = aktualnePytanie;
    }

    private void SprawdzOdpowiedz() {

    }

    private void wypelnijWidokPytania(int ktorePytanie){
        Pytanie aktualnePytanie = pytanieArrayList.get(ktorePytanie);
        tresc.setText(aktualnePytanie.getTrescPytania());
        for (int i = 0; i <radioButtons.length; i ++){
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }
    }

    private boolean SprawdzOdpowiedz2(int aktualnePytanie) {
        for (int i = 0; i < radioButtons.length; i++) {
            if (radioButtons[i].isChecked()) {
                pytanieArrayList.get(aktualnePytanie).sprawdzOdpowiedz(i);
            }
        }
        return false;
    }

    public int licznikPoprawnychOdp(int licznik, int liczbaPopr) {

        return 0;
    }

}