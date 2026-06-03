VERSI V8 - FIX RUN / LOGIN REGISTER

Perbaikan:
1. Gradle wrapper dinaikkan dari 7.5 ke 7.6.4 agar lebih aman dengan JDK 17.
2. app/build.gradle ditambah namespace.
3. Lint dimatikan abortOnError agar tidak menggagalkan build karena warning lama.
4. MainActivity.java dibuat ulang lebih aman:
   - tidak memakai SpannableString lagi
   - validasi email/password lebih aman
   - tidak mudah NullPointerException
5. SignUp.java dibuat ulang lebih aman:
   - tidak memakai SpannableString lagi
   - validasi form lebih jelas
   - password minimal 6 karakter
   - kembali ke login setelah registrasi berhasil

Cara pakai:
1. Extract ke folder baru.
2. Buka di Android Studio.
3. Gradle JDK pilih jbr-17.
4. Sync.
5. Run.

Kalau pernah login dari versi lama, logout dulu atau clear data aplikasi dari HP.
