package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.DialogInterface;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CheckBox cbKofte, cbTavuk, cbAciliKofte, cbAciliTavuk, cbCocuk;
    CheckBox cbBoyBuyuk, cbBoyOrta, cbBoyKucuk;
    CheckBox cbMenuKing, cbMenuBuyuk, cbMenuOrta;

    Spinner spinnerIcecek, spinnerPatates;
    Button button;

    com.example.myapplication.DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new com.example.myapplication.DBHelper(this);

        cbKofte = findViewById(R.id.checkBox);
        cbTavuk = findViewById(R.id.checkBox2);
        cbAciliKofte = findViewById(R.id.checkBox3);
        cbAciliTavuk = findViewById(R.id.checkBox4);
        cbCocuk = findViewById(R.id.checkBox5);

        cbBoyBuyuk = findViewById(R.id.checkBox6);
        cbBoyOrta = findViewById(R.id.checkBox7);
        cbBoyKucuk = findViewById(R.id.checkBox8);

        cbMenuKing = findViewById(R.id.checkBox9);
        cbMenuBuyuk = findViewById(R.id.checkBox10);
        cbMenuOrta = findViewById(R.id.checkBox11);

        spinnerIcecek = findViewById(R.id.spinner);
        spinnerPatates = findViewById(R.id.spinner2);

        button = findViewById(R.id.button);

        tekSecim(cbKofte, cbTavuk, cbAciliKofte, cbAciliTavuk, cbCocuk);
        tekSecim(cbBoyBuyuk, cbBoyOrta, cbBoyKucuk);
        tekSecim(cbMenuKing, cbMenuBuyuk, cbMenuOrta);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                StringBuilder siparis = new StringBuilder();
                int toplamFiyat = 0;

                if (cbKofte.isChecked()) { siparis.append("Köfte Burger (80₺)\n"); toplamFiyat += 80; }
                if (cbTavuk.isChecked()) { siparis.append("Tavuk Burger (70₺)\n"); toplamFiyat += 70; }
                if (cbAciliKofte.isChecked()) { siparis.append("Acılı Köfte Burger (85₺)\n"); toplamFiyat += 85; }
                if (cbAciliTavuk.isChecked()) { siparis.append("Acılı Tavuk Burger (75₺)\n"); toplamFiyat += 75; }
                if (cbCocuk.isChecked()) { siparis.append("Çocuk Burger (50₺)\n"); toplamFiyat += 50; }

                siparis.append("İçecek: ")
                        .append(spinnerIcecek.getSelectedItem().toString())
                        .append(" (15₺)\n");
                toplamFiyat += 15;

                if (cbBoyBuyuk.isChecked()) { siparis.append("Boy: Büyük (+20₺)\n"); toplamFiyat += 20; }
                if (cbBoyOrta.isChecked()) { siparis.append("Boy: Orta (+10₺)\n"); toplamFiyat += 10; }
                if (cbBoyKucuk.isChecked()) { siparis.append("Boy: Küçük (+0₺)\n"); }

                siparis.append("Patates: ")
                        .append(spinnerPatates.getSelectedItem().toString())
                        .append(" (25₺)\n");
                toplamFiyat += 25;

                if (cbMenuKing.isChecked()) { siparis.append("Menü: King (+30₺)\n"); toplamFiyat += 30; }
                if (cbMenuBuyuk.isChecked()) { siparis.append("Menü: Büyük (+20₺)\n"); toplamFiyat += 20; }
                if (cbMenuOrta.isChecked()) { siparis.append("Menü: Orta (+10₺)\n"); toplamFiyat += 10; }

                siparis.append("\nToplam Fiyat: ").append(toplamFiyat).append("₺");

                final String siparisMetni = siparis.toString();
                final int fiyat = toplamFiyat;

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Sipariş Onayı");
                builder.setMessage(siparisMetni);

                builder.setPositiveButton("Onayla", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        dbHelper.siparisEkle(siparisMetni, fiyat);

                        Toast.makeText(
                                MainActivity.this,
                                "Sipariş kaydedildi ✅",
                                Toast.LENGTH_LONG
                        ).show();

                        temizle(); // 🧹 EKRANI TEMİZLE
                    }
                });

                builder.setNegativeButton("İptal", null);
                builder.show();
            }
        });
    }

    private void tekSecim(CheckBox... boxes) {
        for (CheckBox cb : boxes) {
            cb.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox other : boxes) {
                        if (other != cb) other.setChecked(false);
                    }
                }
            });
        }
    }

    // 🧹 FORM TEMİZLEME
    private void temizle() {
        cbKofte.setChecked(false);
        cbTavuk.setChecked(false);
        cbAciliKofte.setChecked(false);
        cbAciliTavuk.setChecked(false);
        cbCocuk.setChecked(false);

        cbBoyBuyuk.setChecked(false);
        cbBoyOrta.setChecked(false);
        cbBoyKucuk.setChecked(false);

        cbMenuKing.setChecked(false);
        cbMenuBuyuk.setChecked(false);
        cbMenuOrta.setChecked(false);

        spinnerIcecek.setSelection(0);
        spinnerPatates.setSelection(0);
    }
}
