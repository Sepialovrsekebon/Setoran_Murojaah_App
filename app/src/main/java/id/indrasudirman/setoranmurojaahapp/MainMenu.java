package id.indrasudirman.setoranmurojaahapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.joda.time.Chronology;
import org.joda.time.LocalDate;
import org.joda.time.chrono.IslamicChronology;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class MainMenu extends AppCompatActivity {
    private static final String SHARED_PREF_NAME = "sharedPrefLogin";
    private static final String KEY_EMAIL = "email";

    private SkripsiDatabaseHelper db;
    private TextView tvTotalSantri, tvTotalHafalan, tvSetoranHariIni, tvTotalMurojaah, tvAktivitasTerbaru;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        db = new SkripsiDatabaseHelper(this);
        db.ensureReady();

        TextView tvGreeting = findViewById(R.id.tvGreeting);
        tvTotalSantri = findViewById(R.id.tvTotalSantri);
        tvTotalHafalan = findViewById(R.id.tvTotalHafalan);
        tvSetoranHariIni = findViewById(R.id.tvSetoranHariIni);
        tvTotalMurojaah = findViewById(R.id.tvTotalMurojaah);
        tvAktivitasTerbaru = findViewById(R.id.tvAktivitasTerbaru);

        SharedPreferences sp = getSharedPreferences(SHARED_PREF_NAME, MODE_PRIVATE);
        String email = sp.getString(KEY_EMAIL, "");
        tvGreeting.setText(email.isEmpty() ? "Selamat datang, Ustadz" : "Selamat datang, Ustadz");

        findViewById(R.id.btnDataSantri).setOnClickListener(v -> open(DataSantriActivity.class));
        findViewById(R.id.btnInputHafalan).setOnClickListener(v -> open(InputHafalanActivity.class));
        findViewById(R.id.btnRiwayat).setOnClickListener(v -> open(RiwayatHafalanActivity.class));
        findViewById(R.id.btnGrafik).setOnClickListener(v -> open(GrafikHafalanActivity.class));
        findViewById(R.id.btnMurojaah).setOnClickListener(v -> open(InputMurojaahActivity.class));
        findViewById(R.id.btnNotifikasi).setOnClickListener(v -> open(NotifikasiActivity.class));
        findViewById(R.id.btnProfil).setOnClickListener(v -> open(ProfilModernActivity.class));
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout(sp));

        findViewById(R.id.navSantri).setOnClickListener(v -> open(DataSantriActivity.class));
        findViewById(R.id.navInput).setOnClickListener(v -> open(InputHafalanActivity.class));
        findViewById(R.id.navGrafik).setOnClickListener(v -> open(GrafikHafalanActivity.class));

        updateDashboardData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDashboardData();
    }

    private void updateDashboardData() {
        if (db == null || tvTotalSantri == null) return;

        tvTotalSantri.setText(String.valueOf(db.count("santri")));
        tvTotalHafalan.setText(String.valueOf(db.count("hafalan")));
        tvSetoranHariIni.setText(String.valueOf(db.countTodayHafalan())) ;
        tvTotalMurojaah.setText(String.valueOf(db.count("murajaah")));

        List<String[]> riwayat = db.getRiwayatHafalan();
        if (!riwayat.isEmpty()) {
            String[] last = riwayat.get(0);
            tvAktivitasTerbaru.setText("Setoran terakhir: " + safe(last[1]) + " menyetor " + safe(last[2]) +
                    " ayat " + safe(last[3]) + " - " + safe(last[4]) + " pada " + safe(last[5]) + ".");
        } else {
            tvAktivitasTerbaru.setText("Belum ada aktivitas terbaru. Tambahkan data santri dan setoran hafalan terlebih dahulu.");
        }
    }

    private void open(Class<?> target) {
        startActivity(new Intent(this, target));
        overridePendingTransition(0, 0);
    }

    private void logout(SharedPreferences sp) {
        sp.edit().clear().apply();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();
    }

    private String safe(String s) {
        return s == null || s.trim().isEmpty() ? "-" : s;
    }

    public String[] getTanggalHijriyah() {
        String[] months = {
                "ٱلْمُحَرَّم", "صَفَر", "رَبِيع ٱلْأَوَّل", "رَبِيع ٱلْآخِر",
                "جُمَادَىٰ ٱلْأُولَىٰ", "جُمَادَىٰ ٱلْآخِرَة", "رَجَب", "شَعْبَان",
                "رَمَضَان", "شَوَّال", "ذُو ٱلْقَعْدَة", "ذُو ٱلْحِجَّة"
        };

        Chronology hijri = IslamicChronology.getInstance();
        LocalDate localDate = LocalDate.now();
        LocalDate todayHijri = new LocalDate(localDate.toDateTimeAtStartOfDay(), hijri);
        int monthIndex = Math.max(0, Math.min(11, todayHijri.getMonthOfYear() - 1));

        return new String[]{
                months[monthIndex],
                String.valueOf(todayHijri.getDayOfMonth() + 1),
                String.valueOf(todayHijri.getYear())
        };
    }

    public String[] getTanggalMasehi() {
        String[] months = {
                "Januari", "Februari", "Maret", "April",
                "Mei", "Juni", "Juli", "Agustus",
                "September", "Oktober", "November", "Desember"
        };

        GregorianCalendar calendar = new GregorianCalendar();
        int monthNumber = calendar.get(Calendar.MONTH) + 1;
        String displayDate = calendar.get(Calendar.DATE) + " " + months[calendar.get(Calendar.MONTH)] + " " + calendar.get(Calendar.YEAR);
        String databaseDate = calendar.get(Calendar.YEAR) + "-" + monthNumber + "-" + calendar.get(Calendar.DATE);
        Log.d("Tanggal", displayDate + " / " + databaseDate);
        return new String[]{displayDate, databaseDate};
    }
}
