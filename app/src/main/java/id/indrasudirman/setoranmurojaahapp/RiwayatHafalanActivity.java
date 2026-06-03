package id.indrasudirman.setoranmurojaahapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class RiwayatHafalanActivity extends AppCompatActivity {
    private LinearLayout container; private SkripsiDatabaseHelper db;
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_list_simple); ((TextView)findViewById(R.id.tvTitle)).setText("Riwayat Hafalan"); ((TextView)findViewById(R.id.tvSubtitle)).setText("Daftar setoran hafalan santri"); container=findViewById(R.id.containerList); db=new SkripsiDatabaseHelper(this); load(); }
    private void load(){ container.removeAllViews(); List<String[]> list=db.getRiwayatHafalan(); if(list.isEmpty()){ addCard("Belum ada riwayat", "Data akan muncul setelah input hafalan disimpan."); return;} for(String[] r:list){ addCard(safe(r[1])+" - "+safe(r[2]), "Ayat "+safe(r[3])+" - "+safe(r[4])+"\nTanggal: "+safe(r[5])+"\nStatus: "+safe(r[6])+"\nKeterangan: "+safe(r[7])); } }
    private void addCard(String title,String desc){ LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(28,24,28,24); card.setBackgroundResource(R.drawable.bg_card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,18); card.setLayoutParams(lp); TextView t=new TextView(this); t.setText(title); t.setTextSize(17); t.setTypeface(null,1); t.setTextColor(ContextCompat.getColor(this,R.color.text_primary)); TextView d=new TextView(this); d.setText(desc); d.setTextSize(14); d.setTextColor(ContextCompat.getColor(this,R.color.text_secondary)); d.setPadding(0,10,0,0); card.addView(t); card.addView(d); container.addView(card); }
    private String safe(String s){return s==null?"-":s;}
}
