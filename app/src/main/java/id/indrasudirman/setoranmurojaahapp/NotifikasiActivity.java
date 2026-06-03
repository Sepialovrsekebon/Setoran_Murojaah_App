package id.indrasudirman.setoranmurojaahapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class NotifikasiActivity extends AppCompatActivity {
    private LinearLayout container; private SkripsiDatabaseHelper db;
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_list_simple); ((TextView)findViewById(R.id.tvTitle)).setText("Notifikasi"); ((TextView)findViewById(R.id.tvSubtitle)).setText("Pengingat dan catatan aktivitas aplikasi"); container=findViewById(R.id.containerList); db=new SkripsiDatabaseHelper(this); if(db.getNotifikasiList().isEmpty()) db.addNotifikasi("Selamat datang","Aplikasi siap digunakan untuk mencatat hafalan dan murajaah.", db.today()); load(); }
    private void load(){ container.removeAllViews(); List<String[]> list=db.getNotifikasiList(); for(String[] r:list){ addCard(r[1], safe(r[2])+"\nTanggal: "+safe(r[3])+"\nStatus: "+safe(r[4])); } }
    private void addCard(String title,String desc){ LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(28,24,28,24); card.setBackgroundResource(R.drawable.bg_card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,18); card.setLayoutParams(lp); TextView t=new TextView(this); t.setText(title); t.setTextSize(17); t.setTypeface(null,1); t.setTextColor(ContextCompat.getColor(this,R.color.text_primary)); TextView d=new TextView(this); d.setText(desc); d.setTextSize(14); d.setTextColor(ContextCompat.getColor(this,R.color.text_secondary)); d.setPadding(0,10,0,0); card.addView(t); card.addView(d); container.addView(card); }
    private String safe(String s){return s==null?"-":s;}
}
