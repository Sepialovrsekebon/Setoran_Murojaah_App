package id.indrasudirman.setoranmurojaahapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.List;

import id.indrasudirman.setoranmurojaahapp.helper.SkripsiDatabaseHelper;

public class GrafikHafalanActivity extends AppCompatActivity {
    private LinearLayout container; private SkripsiDatabaseHelper db;
    @Override protected void onCreate(Bundle b){ super.onCreate(b); setContentView(R.layout.activity_list_simple); ((TextView)findViewById(R.id.tvTitle)).setText("Grafik Hafalan"); ((TextView)findViewById(R.id.tvSubtitle)).setText("Visual sederhana jumlah ayat hafalan per santri"); container=findViewById(R.id.containerList); db=new SkripsiDatabaseHelper(this); load(); }
    private void load(){ container.removeAllViews(); List<String[]> list=db.getGrafikPerSantri(); if(list.isEmpty()){ addBar("Belum ada data",0,1); return;} int max=1; for(String[] r:list){ try{max=Math.max(max,Integer.parseInt(r[1]));}catch(Exception ignored){} } for(String[] r:list){ int total=0; try{total=Integer.parseInt(r[1]);}catch(Exception ignored){} addBar(r[0]+" ("+total+" ayat)", total, max); } }
    private void addBar(String label,int total,int max){ LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(28,24,28,24); card.setBackgroundResource(R.drawable.bg_card); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,0,0,18); card.setLayoutParams(lp); TextView t=new TextView(this); t.setText(label); t.setTextColor(ContextCompat.getColor(this,R.color.text_primary)); t.setTypeface(null,1); TextView bar=new TextView(this); int width=Math.max(40,(int)(getResources().getDisplayMetrics().widthPixels*0.72f*total/max)); LinearLayout.LayoutParams blp=new LinearLayout.LayoutParams(width,32); blp.setMargins(0,16,0,0); bar.setLayoutParams(blp); bar.setBackgroundResource(R.drawable.bg_primary_button); card.addView(t); card.addView(bar); container.addView(card); }
}
