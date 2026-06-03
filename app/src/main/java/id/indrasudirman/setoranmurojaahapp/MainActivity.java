package id.indrasudirman.setoranmurojaahapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import id.indrasudirman.setoranmurojaahapp.databinding.ActivityMainBinding;
import id.indrasudirman.setoranmurojaahapp.helper.SQLiteHelper;

import static id.indrasudirman.setoranmurojaahapp.tools.PasswordMD5WithSalt.digest;
import static id.indrasudirman.setoranmurojaahapp.tools.PasswordMD5WithSalt.hexStringToByteArray;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;
    private SharedPreferences sharedPreferences;
    private SQLiteHelper sqLiteHelper;

    private static final String SHARED_PREF_NAME = "sharedPrefLogin";
    private static final String KEY_EMAIL = "email";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = mainBinding.getRoot();
        setContentView(view);

        sharedPreferences = getSharedPreferences(SHARED_PREF_NAME, MODE_PRIVATE);
        sqLiteHelper = new SQLiteHelper(this);

        String emailSharedPref = sharedPreferences.getString(KEY_EMAIL, null);
        if (emailSharedPref != null && !emailSharedPref.trim().isEmpty()) {
            openDashboard();
            return;
        }

        mainBinding.appCompatTextViewRegisterLink.setText("Belum punya akun? Daftar di sini");
        mainBinding.appCompatTextViewRegisterLink.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SignUp.class));
            overridePendingTransition(0, 0);
        });

        mainBinding.appCompatButtonLogin.setOnClickListener(v -> loginClick());
    }

    private void loginClick() {
        mainBinding.textInputLayoutEmail.setError(null);
        mainBinding.textInputLayoutPassword.setError(null);

        String email = getText(mainBinding.textInputEditTextEmail);
        String password = getText(mainBinding.textInputEditTextPassword);

        if (email.isEmpty()) {
            mainBinding.textInputLayoutEmail.setError("Email tidak boleh kosong!");
        }
        if (password.isEmpty()) {
            mainBinding.textInputLayoutPassword.setError("Password tidak boleh kosong!");
        }
        if (email.isEmpty() || password.isEmpty()) {
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            mainBinding.textInputLayoutEmail.setError("Masukkan email yang valid!");
            return;
        }

        String salt = sqLiteHelper.getSalt(email);
        if (salt == null || salt.trim().isEmpty()) {
            Snackbar.make(mainBinding.nestedScrollView, "Email belum terdaftar. Silakan daftar terlebih dahulu.", Snackbar.LENGTH_LONG).show();
            return;
        }

        byte[] saltByte = hexStringToByteArray(salt);
        if (saltByte == null) {
            Snackbar.make(mainBinding.nestedScrollView, "Data akun tidak valid. Silakan daftar ulang.", Snackbar.LENGTH_LONG).show();
            return;
        }

        char[] pwd = password.toCharArray();
        try {
            String userPassword = digest(pwd, saltByte);
            String passwordDb = sqLiteHelper.getPwdSalt(email);
            if (userPassword != null && userPassword.equals(passwordDb)) {
                sharedPreferences.edit().putString(KEY_EMAIL, email).apply();
                Arrays.fill(pwd, '0');
                openDashboard();
            } else {
                Snackbar.make(mainBinding.nestedScrollView, "Password salah", Snackbar.LENGTH_LONG).show();
            }
        } catch (NoSuchAlgorithmException e) {
            Snackbar.make(mainBinding.nestedScrollView, "Terjadi kesalahan keamanan password.", Snackbar.LENGTH_LONG).show();
        } finally {
            Arrays.fill(pwd, '0');
        }
    }

    private String getText(com.google.android.material.textfield.TextInputEditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private void openDashboard() {
        Intent intent = new Intent(MainActivity.this, MainMenu.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();
    }
}
