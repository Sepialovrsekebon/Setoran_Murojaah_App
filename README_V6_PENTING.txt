Versi v6 dibuat untuk membersihkan project dari file generate/release lama.

Langkah pakai:
1. Extract ZIP ini ke folder baru, jangan ditumpuk dengan folder lama.
2. Buka folder hasil extract di Android Studio.
3. Klik Build > Clean Project.
4. Klik Build > Rebuild Project atau Run.

Catatan:
- Folder app/release dan output build lama sudah dihapus.
- minifyEnabled release dimatikan agar tidak rawan error R8/ProGuard saat membuat APK/AAB.
- Input Hafalan dan Input Murajaah tetap memakai daftar ayat Al-Qur'an dari assets/quran_simple.json.
