package id.indrasudirman.setoranmurojaahapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class DataSantriActivity extends AppCompatActivity {
    private SkripsiDatabaseHelper db;
    private LinearLayout container;
    private EditText etNama, etNis, etAlamat;
    private Spinner spJk;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_data_santri);
        db = new SkripsiDatabaseHelper(this); db.ensureReady();
        container = findViewById(R.id.containerSantri);
        etNama = findViewById(R.id.etNamaSantri); etNis = findViewById(R.id.etNis); etAlamat = findViewById(R.id.etAlamat); spJk = findViewById(R.id.spJenisKelamin);
        spJk.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Laki-laki", "Perempuan"}));
        findViewById(R.id.btnSimpanSantri).setOnClickListener(v -> simpan());
        loadData();
    }

    private void simpan() {
        String nama = etNama.getText().toString().trim();
        if (TextUtils.isEmpty(nama)) { etNama.setError("Nama wajib diisi"); return; }
        db.addSantri(nama, etNis.getText().toString().trim(), spJk.getSelectedItem().toString(), etAlamat.getText().toString().trim());
        etNama.setText(""); etNis.setText(""); etAlamat.setText("");
        Toast.makeText(this, "Data santri disimpan", Toast.LENGTH_SHORT).show();
        loadData();
    }

    private void loadData() {
        container.removeAllViews();
        List<String[]> data = db.getSantriList();
        if (data.isEmpty()) { addText("Belum ada data santri. Tambahkan data terlebih dahulu."); return; }
        for (String[] r : data) addCard(r[1], "NIS: " + safe(r[2]) + "\nJenis kelamin: " + safe(r[3]) + "\nAlamat: " + safe(r[4]));
    }

    private void addText(String text) { TextView tv = baseText(text); container.addView(tv); }
    private void addCard(String title, String desc) {
        LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(28,24,28,24); card.setBackgroundResource(R.drawable.bg_card);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2); lp.setMargins(0,0,0,18); card.setLayoutParams(lp);
        TextView t = baseText(title); t.setTextSize(17); t.setTextColor(getColorCompat(R.color.text_primary)); t.setTypeface(null,1);
        TextView d = baseText(desc); d.setTextColor(getColorCompat(R.color.text_secondary)); d.setPadding(0,10,0,0);
        card.addView(t); card.addView(d); container.addView(card);
    }
    private TextView baseText(String text) { TextView tv = new TextView(this); tv.setText(text); tv.setTextSize(14); return tv; }
    private String safe(String s) { return s == null ? "-" : s; }
    private int getColorCompat(int id) { return androidx.core.content.ContextCompat.getColor(this, id); }
}
