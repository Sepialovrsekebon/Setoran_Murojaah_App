VERSI V9 - GRADLE PROJECT FIX

Perbaikan:
1. Mengembalikan file build.gradle root yang hilang pada V8.
2. Mengembalikan file app/build.gradle yang hilang pada V8.
3. Mengembalikan file settings.gradle yang hilang pada V8.
4. Menambahkan namespace pada app/build.gradle.
5. Release minify dimatikan agar tidak rawan error R8/ProGuard dulu.

Cara buka:
1. Extract ZIP ke folder baru.
2. Buka folder utama project, bukan folder app.
3. Pastikan Gradle JDK = jbr-17.
4. Sync Project with Gradle Files.
5. Run ke HP.
