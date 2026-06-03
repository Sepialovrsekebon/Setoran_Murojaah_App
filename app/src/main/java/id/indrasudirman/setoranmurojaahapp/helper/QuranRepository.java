package id.indrasudirman.setoranmurojaahapp.helper;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuranRepository {
    private static QuranRepository instance;
    private final Map<Integer, List<AyahOption>> ayahMap = new HashMap<>();

    public static synchronized QuranRepository getInstance(Context context) {
        if (instance == null) {
            instance = new QuranRepository(context.getApplicationContext());
        }
        return instance;
    }

    private QuranRepository(Context context) {
        loadFromAssets(context);
    }

    private void loadFromAssets(Context context) {
        try {
            InputStream inputStream = context.getAssets().open("quran_simple.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
            reader.close();

            JSONArray array = new JSONArray(builder.toString());
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);
                int surah = object.getInt("surah");
                int ayah = object.getInt("ayah");
                String text = object.getString("text");
                List<AyahOption> list = ayahMap.get(surah);
                if (list == null) {
                    list = new ArrayList<>();
                    ayahMap.put(surah, list);
                }
                list.add(new AyahOption(ayah, text));
            }
        } catch (Exception ignored) {
            // Jika asset gagal dibaca, activity akan memakai fallback angka ayat dari jumlah_ayat tabel surah.
        }
    }

    public List<AyahOption> getAyahs(int surahId, int fallbackCount) {
        List<AyahOption> fromAsset = ayahMap.get(surahId);
        if (fromAsset != null && !fromAsset.isEmpty()) {
            return new ArrayList<>(fromAsset);
        }

        // Fallback aman kalau asset belum terbaca. Minimal tetap menampilkan Ayat 1,
        // agar Spinner tidak kosong dan tidak memicu NullPointerException di Activity.
        int safeCount = fallbackCount > 0 ? fallbackCount : 1;
        List<AyahOption> fallback = new ArrayList<>();
        for (int i = 1; i <= safeCount; i++) {
            fallback.add(new AyahOption(i, "Ayat " + i));
        }
        return fallback;
    }

    public static class AyahOption {
        private final int number;
        private final String text;

        public AyahOption(int number, String text) {
            this.number = number;
            this.text = text;
        }

        public int getNumber() {
            return number;
        }

        public String getText() {
            return text;
        }

        @Override
        public String toString() {
            return number + ". " + text;
        }
    }
}
