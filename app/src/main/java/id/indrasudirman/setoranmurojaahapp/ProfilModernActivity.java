package id.indrasudirman.setoranmurojaahapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfilModernActivity extends AppCompatActivity {
    private static final String SHARED_PREF_NAME = "sharedPrefLogin";
    private static final String KEY_EMAIL = "email";
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_profil_modern); SharedPreferences sp=getSharedPreferences(SHARED_PREF_NAME,MODE_PRIVATE); ((TextView)findViewById(R.id.tvEmailProfil)).setText(sp.getString(KEY_EMAIL,"Pengguna")); findViewById(R.id.btnLogoutProfil).setOnClickListener(v->{sp.edit().clear().apply(); Intent i=new Intent(this,MainActivity.class); i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK); startActivity(i);}); }
}
