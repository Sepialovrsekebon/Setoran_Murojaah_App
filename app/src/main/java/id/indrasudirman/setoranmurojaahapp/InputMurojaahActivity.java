package id.indrasudirman.setoranmurojaahapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.QuranRepository;
import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class InputMurojaahActivity extends AppCompatActivity {
    private SkripsiDatabaseHelper db;
    private QuranRepository quranRepository;
    private Spinner spSantri, spSurah, spAyatMulai, spAyatSelesai, spStatus;
    private EditText etTanggal, etKet;
    private TextView tvInfoAyat;
    private List<String[]> santri = new ArrayList<>(), surah = new ArrayList<>();
    private List<QuranRepository.AyahOption> ayatOptions = new ArrayList<>();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_input_murojaah);
        init();
        findViewById(R.id.btnSimpanMurojaah).setOnClickListener(v -> simpan());
    }

    private void init() {
        db = new SkripsiDatabaseHelper(this);
        db.ensureReady();
        quranRepository = QuranRepository.getInstance(this);

        spSantri = findViewById(R.id.spSantri);
        spSurah = findViewById(R.id.spSurah);
        spAyatMulai = findViewById(R.id.spAyatMulai);
        spAyatSelesai = findViewById(R.id.spAyatSelesai);
        spStatus = findViewById(R.id.spStatus);
        etTanggal = findViewById(R.id.etTanggal);
        etKet = findViewById(R.id.etKeterangan);
        tvInfoAyat = findViewById(R.id.tvInfoAyat);
        etTanggal.setText(db.today());
        loadSpinner();
    }

    private void loadSpinner() {
        santri = db.getSantriList();
        surah = db.getSurahList();

        ArrayList<String> daftarSantri = new ArrayList<>();
        ArrayList<String> daftarSurah = new ArrayList<>();
        for (String[] r : santri) daftarSantri.add(r[1]);
        for (String[] r : surah) daftarSurah.add(r[0] + ". " + r[1] + " (" + r[2] + " ayat)");

        spSantri.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, daftarSantri));
        spSurah.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, daftarSurah));
        spStatus.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, new String[]{"Lancar", "Mengulang", "Perlu Bimbingan"}));

        spSurah.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadAyatBySelectedSurah();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        if (!surah.isEmpty()) loadAyatBySelectedSurah();
    }

    private void loadAyatBySelectedSurah() {
        if (surah.isEmpty()) return;
        int position = spSurah.getSelectedItemPosition();
        if (position < 0 || position >= surah.size()) position = 0;

        String[] selected = surah.get(position);
        int idSurah = Integer.parseInt(selected[0]);
        int jumlahAyat = Integer.parseInt(selected[2]);
        ayatOptions = quranRepository.getAyahs(idSurah, jumlahAyat);

        ArrayAdapter<QuranRepository.AyahOption> adapterMulai = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ayatOptions);
        adapterMulai.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ArrayAdapter<QuranRepository.AyahOption> adapterSelesai = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<>(ayatOptions));
        adapterSelesai.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAyatMulai.setAdapter(adapterMulai);
        spAyatSelesai.setAdapter(adapterSelesai);

        if (!ayatOptions.isEmpty()) {
            spAyatMulai.setSelection(0);
            spAyatSelesai.setSelection(ayatOptions.size() - 1);
            if (tvInfoAyat != null) {
                tvInfoAyat.setText("Ayat tersedia: 1 sampai " + ayatOptions.size() + ". Pilih ayat murajaah dari teks Al-Qur'an.");
            }
        }
    }

    private int getSelectedAyatNumber(Spinner spinner) {
        Object item = spinner.getSelectedItem();
        if (item instanceof QuranRepository.AyahOption) {
            return ((QuranRepository.AyahOption) item).getNumber();
        }
        return 0;
    }

    private void simpan() {
        if (santri.isEmpty()) {
            Toast.makeText(this, "Isi data santri dulu", Toast.LENGTH_SHORT).show();
            return;
        }
        if (surah.isEmpty() || ayatOptions.isEmpty()) {
            Toast.makeText(this, "Data surah/ayat belum tersedia", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            long idSantri = Long.parseLong(santri.get(spSantri.getSelectedItemPosition())[0]);
            long idSurah = Long.parseLong(surah.get(spSurah.getSelectedItemPosition())[0]);
            int mulai = getSelectedAyatNumber(spAyatMulai);
            int selesai = getSelectedAyatNumber(spAyatSelesai);

            if (mulai <= 0 || selesai <= 0) {
                Toast.makeText(this, "Pilih ayat mulai dan ayat selesai", Toast.LENGTH_SHORT).show();
                return;
            }
            if (selesai < mulai) {
                Toast.makeText(this, "Ayat selesai tidak boleh lebih kecil dari ayat mulai", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addMurajaah(idSantri, idSurah, mulai, selesai, etTanggal.getText().toString().trim(), spStatus.getSelectedItem().toString(), etKet.getText().toString().trim());
            db.addNotifikasi("Murajaah tersimpan", "Data murajaah santri berhasil ditambahkan", db.today());
            Toast.makeText(this, "Murajaah disimpan", Toast.LENGTH_SHORT).show();
            etKet.setText("");
        } catch (Exception e) {
            Toast.makeText(this, "Lengkapi data dengan benar", Toast.LENGTH_SHORT).show();
        }
    }
}
