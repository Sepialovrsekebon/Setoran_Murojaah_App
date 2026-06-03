package id.indrasudirman.setoranmurojaahapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import id.indrasudirman.setoranmurojaahapp.databinding.ActivitySignUpBinding;
import id.indrasudirman.setoranmurojaahapp.helper.SQLiteHelper;
import id.indrasudirman.setoranmurojaahapp.model.User;

import static id.indrasudirman.setoranmurojaahapp.tools.PasswordMD5WithSalt.byteArrayToHexString;
import static id.indrasudirman.setoranmurojaahapp.tools.PasswordMD5WithSalt.digest;
import static id.indrasudirman.setoranmurojaahapp.tools.PasswordMD5WithSalt.getSalt;

public class SignUp extends AppCompatActivity {

    private ActivitySignUpBinding activitySignUpBinding;
    private SQLiteHelper sqLiteHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activitySignUpBinding = ActivitySignUpBinding.inflate(getLayoutInflater());
        View view = activitySignUpBinding.getRoot();
        setContentView(view);

        sqLiteHelper = new SQLiteHelper(this);

        activitySignUpBinding.appCompatTextViewLoginLink.setText("Sudah punya akun? Login");
        activitySignUpBinding.appCompatTextViewLoginLink.setOnClickListener(v -> openLogin());
        activitySignUpBinding.appCompatButtonSignUp.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        clearErrors();

        String name = getText(activitySignUpBinding.textInputEditTextName);
        String email = getText(activitySignUpBinding.textInputEditTextEmail);
        String password = getText(activitySignUpBinding.textInputEditTextPassword);
        String confirmPassword = getText(activitySignUpBinding.textInputEditTextPasswordConfirm);

        boolean valid = true;
        if (name.isEmpty()) {
            activitySignUpBinding.textInputLayoutName.setError("Nama tidak boleh kosong!");
            valid = false;
        }
        if (email.isEmpty()) {
            activitySignUpBinding.textInputLayoutEmail.setError("Email tidak boleh kosong!");
            valid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            activitySignUpBinding.textInputLayoutEmail.setError("Masukkan email yang valid!");
            valid = false;
        }
        if (password.isEmpty()) {
            activitySignUpBinding.textInputLayoutPassword.setError("Password tidak boleh kosong!");
            valid = false;
        } else if (password.length() < 6) {
            activitySignUpBinding.textInputLayoutPassword.setError("Password minimal 6 karakter!");
            valid = false;
        }
        if (confirmPassword.isEmpty()) {
            activitySignUpBinding.textInputLayoutPasswordConfirm.setError("Konfirmasi password tidak boleh kosong!");
            valid = false;
        } else if (!password.equals(confirmPassword)) {
            activitySignUpBinding.textInputLayoutPasswordConfirm.setError("Password tidak sama!");
            valid = false;
        }
        if (!valid) return;

        if (sqLiteHelper.checkUser(email)) {
            Snackbar.make(activitySignUpBinding.nestedScrollView, "Email sudah terdaftar", Snackbar.LENGTH_LONG).show();
            return;
        }

        char[] passwordChars = password.toCharArray();
        try {
            byte[] salt = getSalt();
            String saltHex = byteArrayToHexString(salt);
            String saltedPassword = digest(passwordChars, salt);

            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setSalt(saltHex);
            user.setPassword(saltedPassword);
            sqLiteHelper.addUser(user);

            clearForm();
            Snackbar.make(activitySignUpBinding.nestedScrollView, "Registrasi berhasil. Silakan login.", Snackbar.LENGTH_LONG).show();
            activitySignUpBinding.nestedScrollView.postDelayed(this::openLogin, 900);
        } catch (NoSuchAlgorithmException e) {
            Snackbar.make(activitySignUpBinding.nestedScrollView, "Terjadi kesalahan keamanan password.", Snackbar.LENGTH_LONG).show();
        } finally {
            Arrays.fill(passwordChars, '0');
        }
    }

    private void clearErrors() {
        activitySignUpBinding.textInputLayoutName.setError(null);
        activitySignUpBinding.textInputLayoutEmail.setError(null);
        activitySignUpBinding.textInputLayoutPassword.setError(null);
        activitySignUpBinding.textInputLayoutPasswordConfirm.setError(null);
    }

    private void clearForm() {
        activitySignUpBinding.textInputEditTextName.setText("");
        activitySignUpBinding.textInputEditTextEmail.setText("");
        activitySignUpBinding.textInputEditTextPassword.setText("");
        activitySignUpBinding.textInputEditTextPasswordConfirm.setText("");
    }

    private String getText(com.google.android.material.textfield.TextInputEditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private void openLogin() {
        Intent intent = new Intent(SignUp.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();
    }
}
