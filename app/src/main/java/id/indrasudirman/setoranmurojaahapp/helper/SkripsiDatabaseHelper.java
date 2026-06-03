package id.indrasudirman.setoranmurojaahapp.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SkripsiDatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "murojaah_skripsi.db";
    private static final int DB_VERSION = 1;

    public SkripsiDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS santri (" +
                "id_santri INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nama_santri TEXT NOT NULL," +
                "nis TEXT," +
                "jenis_kelamin TEXT," +
                "alamat TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS surah (" +
                "id_surah INTEGER PRIMARY KEY," +
                "nama_surah TEXT NOT NULL," +
                "jumlah_ayat INTEGER," +
                "juz INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS hafalan (" +
                "id_hafalan INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_santri INTEGER," +
                "id_surah INTEGER," +
                "ayat_mulai INTEGER," +
                "ayat_selesai INTEGER," +
                "tanggal_setor TEXT," +
                "status TEXT," +
                "keterangan TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS murajaah (" +
                "id_murajaah INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_santri INTEGER," +
                "id_surah INTEGER," +
                "ayat_mulai INTEGER," +
                "ayat_selesai INTEGER," +
                "tanggal_murajaah TEXT," +
                "status TEXT," +
                "keterangan TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS notifikasi (" +
                "id_notifikasi INTEGER PRIMARY KEY AUTOINCREMENT," +
                "judul TEXT," +
                "isi TEXT," +
                "tanggal TEXT," +
                "status_baca TEXT)");
        seedSurah(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS santri");
        db.execSQL("DROP TABLE IF EXISTS surah");
        db.execSQL("DROP TABLE IF EXISTS hafalan");
        db.execSQL("DROP TABLE IF EXISTS murajaah");
        db.execSQL("DROP TABLE IF EXISTS notifikasi");
        onCreate(db);
    }

    public void ensureReady() {
        SQLiteDatabase db = getWritableDatabase();
        onCreate(db);
        db.close();
    }

    private void seedSurah(SQLiteDatabase db) {
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM surah", null);
        int count = 0;
        if (c.moveToFirst()) count = c.getInt(0);
        c.close();
        if (count > 0) return;
        String[][] data = {
                {"1","Al-Fatihah","7","1"},{"2","Al-Baqarah","286","1"},{"3","Ali 'Imran","200","3"},
                {"4","An-Nisa","176","4"},{"5","Al-Ma'idah","120","6"},{"6","Al-An'am","165","7"},
                {"7","Al-A'raf","206","8"},{"8","Al-Anfal","75","9"},{"9","At-Taubah","129","10"},
                {"10","Yunus","109","11"},{"11","Hud","123","11"},{"12","Yusuf","111","12"},
                {"13","Ar-Ra'd","43","13"},{"14","Ibrahim","52","13"},{"15","Al-Hijr","99","14"},
                {"16","An-Nahl","128","14"},{"17","Al-Isra","111","15"},{"18","Al-Kahf","110","15"},
                {"19","Maryam","98","16"},{"20","Taha","135","16"},{"21","Al-Anbiya","112","17"},
                {"22","Al-Hajj","78","17"},{"23","Al-Mu'minun","118","18"},{"24","An-Nur","64","18"},
                {"25","Al-Furqan","77","18"},{"26","Asy-Syu'ara","227","19"},{"27","An-Naml","93","19"},
                {"28","Al-Qasas","88","20"},{"29","Al-'Ankabut","69","20"},{"30","Ar-Rum","60","21"},
                {"31","Luqman","34","21"},{"32","As-Sajdah","30","21"},{"33","Al-Ahzab","73","21"},
                {"34","Saba","54","22"},{"35","Fatir","45","22"},{"36","Yasin","83","22"},
                {"37","As-Saffat","182","23"},{"38","Sad","88","23"},{"39","Az-Zumar","75","23"},
                {"40","Gafir","85","24"},{"41","Fussilat","54","24"},{"42","Asy-Syura","53","25"},
                {"43","Az-Zukhruf","89","25"},{"44","Ad-Dukhan","59","25"},{"45","Al-Jasiyah","37","25"},
                {"46","Al-Ahqaf","35","26"},{"47","Muhammad","38","26"},{"48","Al-Fath","29","26"},
                {"49","Al-Hujurat","18","26"},{"50","Qaf","45","26"},{"51","Az-Zariyat","60","27"},
                {"52","At-Tur","49","27"},{"53","An-Najm","62","27"},{"54","Al-Qamar","55","27"},
                {"55","Ar-Rahman","78","27"},{"56","Al-Waqi'ah","96","27"},{"57","Al-Hadid","29","27"},
                {"58","Al-Mujadilah","22","28"},{"59","Al-Hasyr","24","28"},{"60","Al-Mumtahanah","13","28"},
                {"61","As-Saff","14","28"},{"62","Al-Jumu'ah","11","28"},{"63","Al-Munafiqun","11","28"},
                {"64","At-Tagabun","18","28"},{"65","At-Talaq","12","28"},{"66","At-Tahrim","12","28"},
                {"67","Al-Mulk","30","29"},{"68","Al-Qalam","52","29"},{"69","Al-Haqqah","52","29"},
                {"70","Al-Ma'arij","44","29"},{"71","Nuh","28","29"},{"72","Al-Jinn","28","29"},
                {"73","Al-Muzzammil","20","29"},{"74","Al-Muddassir","56","29"},{"75","Al-Qiyamah","40","29"},
                {"76","Al-Insan","31","29"},{"77","Al-Mursalat","50","29"},{"78","An-Naba","40","30"},
                {"79","An-Nazi'at","46","30"},{"80","Abasa","42","30"},{"81","At-Takwir","29","30"},
                {"82","Al-Infitar","19","30"},{"83","Al-Mutaffifin","36","30"},{"84","Al-Insyiqaq","25","30"},
                {"85","Al-Buruj","22","30"},{"86","At-Tariq","17","30"},{"87","Al-A'la","19","30"},
                {"88","Al-Gasyiyah","26","30"},{"89","Al-Fajr","30","30"},{"90","Al-Balad","20","30"},
                {"91","Asy-Syams","15","30"},{"92","Al-Lail","21","30"},{"93","Ad-Duha","11","30"},
                {"94","Al-Insyirah","8","30"},{"95","At-Tin","8","30"},{"96","Al-'Alaq","19","30"},
                {"97","Al-Qadr","5","30"},{"98","Al-Bayyinah","8","30"},{"99","Az-Zalzalah","8","30"},
                {"100","Al-'Adiyat","11","30"},{"101","Al-Qari'ah","11","30"},{"102","At-Takasur","8","30"},
                {"103","Al-'Asr","3","30"},{"104","Al-Humazah","9","30"},{"105","Al-Fil","5","30"},
                {"106","Quraisy","4","30"},{"107","Al-Ma'un","7","30"},{"108","Al-Kausar","3","30"},
                {"109","Al-Kafirun","6","30"},{"110","An-Nasr","3","30"},{"111","Al-Lahab","5","30"},
                {"112","Al-Ikhlas","4","30"},{"113","Al-Falaq","5","30"},{"114","An-Nas","6","30"}
        };
        for (String[] row : data) {
            ContentValues v = new ContentValues();
            v.put("id_surah", Integer.parseInt(row[0]));
            v.put("nama_surah", row[1]);
            v.put("jumlah_ayat", Integer.parseInt(row[2]));
            v.put("juz", Integer.parseInt(row[3]));
            db.insert("surah", null, v);
        }
    }

    public long addSantri(String nama, String nis, String jk, String alamat) {
        ContentValues v = new ContentValues();
        v.put("nama_santri", nama); v.put("nis", nis); v.put("jenis_kelamin", jk); v.put("alamat", alamat);
        return getWritableDatabase().insert("santri", null, v);
    }

    public void deleteSantri(long id) { getWritableDatabase().delete("santri", "id_santri=?", new String[]{String.valueOf(id)}); }

    public long addHafalan(long idSantri, long idSurah, int mulai, int selesai, String tanggal, String status, String ket) {
        ContentValues v = new ContentValues();
        v.put("id_santri", idSantri); v.put("id_surah", idSurah); v.put("ayat_mulai", mulai); v.put("ayat_selesai", selesai);
        v.put("tanggal_setor", tanggal); v.put("status", status); v.put("keterangan", ket);
        return getWritableDatabase().insert("hafalan", null, v);
    }

    public long addMurajaah(long idSantri, long idSurah, int mulai, int selesai, String tanggal, String status, String ket) {
        ContentValues v = new ContentValues();
        v.put("id_santri", idSantri); v.put("id_surah", idSurah); v.put("ayat_mulai", mulai); v.put("ayat_selesai", selesai);
        v.put("tanggal_murajaah", tanggal); v.put("status", status); v.put("keterangan", ket);
        return getWritableDatabase().insert("murajaah", null, v);
    }

    public long addNotifikasi(String judul, String isi, String tanggal) {
        ContentValues v = new ContentValues();
        v.put("judul", judul); v.put("isi", isi); v.put("tanggal", tanggal); v.put("status_baca", "belum");
        return getWritableDatabase().insert("notifikasi", null, v);
    }

    public int count(String table) {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM " + table, null);
        int count = 0; if (c.moveToFirst()) count = c.getInt(0); c.close(); return count;
    }

    public int countTodayHafalan() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM hafalan WHERE tanggal_setor=?", new String[]{today()});
        int count = 0; if (c.moveToFirst()) count = c.getInt(0); c.close(); return count;
    }

    public String today() { return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()); }

    public List<String[]> getSantriList() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT id_santri,nama_santri,nis,jenis_kelamin,alamat FROM santri ORDER BY nama_santri ASC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)});
        c.close(); return list;
    }

    public List<String[]> getSurahList() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT id_surah,nama_surah,jumlah_ayat,juz FROM surah ORDER BY id_surah ASC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1), c.getString(2), c.getString(3)});
        c.close(); return list;
    }

    public List<String[]> getRiwayatHafalan() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT h.id_hafalan,s.nama_santri,su.nama_surah,h.ayat_mulai,h.ayat_selesai,h.tanggal_setor,h.status,h.keterangan FROM hafalan h LEFT JOIN santri s ON h.id_santri=s.id_santri LEFT JOIN surah su ON h.id_surah=su.id_surah ORDER BY h.tanggal_setor DESC,h.id_hafalan DESC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4), c.getString(5), c.getString(6), c.getString(7)});
        c.close(); return list;
    }

    public List<String[]> getRiwayatMurajaah() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT m.id_murajaah,s.nama_santri,su.nama_surah,m.ayat_mulai,m.ayat_selesai,m.tanggal_murajaah,m.status,m.keterangan FROM murajaah m LEFT JOIN santri s ON m.id_santri=s.id_santri LEFT JOIN surah su ON m.id_surah=su.id_surah ORDER BY m.tanggal_murajaah DESC,m.id_murajaah DESC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4), c.getString(5), c.getString(6), c.getString(7)});
        c.close(); return list;
    }

    public List<String[]> getNotifikasiList() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT id_notifikasi,judul,isi,tanggal,status_baca FROM notifikasi ORDER BY id_notifikasi DESC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)});
        c.close(); return list;
    }

    public List<String[]> getGrafikPerSantri() {
        List<String[]> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT s.nama_santri, COALESCE(SUM(h.ayat_selesai-h.ayat_mulai+1),0) total FROM santri s LEFT JOIN hafalan h ON s.id_santri=h.id_santri GROUP BY s.id_santri ORDER BY total DESC", null);
        while (c.moveToNext()) list.add(new String[]{c.getString(0), c.getString(1)});
        c.close(); return list;
    }
}
