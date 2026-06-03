package id.indrasudirman.setoranmurojaahapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PixelFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

public class SplashScreen extends Activity {

    private static final int SPLASH_SCREEN_DELAY = 1600;
    private static final String SHARED_PREF_NAME = "sharedPrefLogin";
    private static final String KEY_EMAIL = "email";

    private AppCompatTextView setoran, murojaah;

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        window.setFormat(PixelFormat.RGBA_8888);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        setoran = findViewById(R.id.setoran);
        murojaah = findViewById(R.id.murojaah);

        startAnimationStyle();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREF_NAME, MODE_PRIVATE);
            String email = sharedPreferences.getString(KEY_EMAIL, null);
            Intent intent = new Intent(SplashScreen.this, email == null ? MainActivity.class : MainMenu.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
            finish();
        }, SPLASH_SCREEN_DELAY);
    }

    private void startAnimationStyle() {
        Animation topAnimation = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        Animation bottomAnimation = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);
        setoran.setAnimation(topAnimation);
        murojaah.setAnimation(bottomAnimation);
    }
}
