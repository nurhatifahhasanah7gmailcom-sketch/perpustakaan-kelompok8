# Tugas Besar Perpustakaan — Bagian Nur

## Cakupan
- Data Generator: 10.000 data tahun terbit buku, rentang 1990–2026, `Random(42)`.
- Ukuran eksperimen: 100, 1.000, 5.000, dan 10.000.
- Insertion Sort: ascending, menghitung perbandingan antar-elemen.
- Eksperimen Insertion Sort: kondisi random, ascending, descending; 5 pengulangan; waktu memakai `System.nanoTime()`.

## Menjalankan
Pastikan ketiga file Java berada di folder `src` dan gunakan JDK.

```bash
javac DataGenerator.java InsertionSort.java InsertionSortExperiment.java
java DataGenerator
java InsertionSortExperiment
```

Output eksperimen ditampilkan dalam format CSV di terminal. Salin hasilnya ke tabel laporan.

## Catatan
- Waktu pengukuran hanya mencakup pemanggilan algoritma sorting, bukan penyalinan array atau pencetakan.
- Setiap pengulangan menggunakan salinan array awal agar kondisi data tetap sama.
- Angka waktu dapat berbeda antar-komputer dan setiap proses eksekusi.
- Bagian ini belum mencakup Shell Sort, Fibonacci Search, Interpolation Search, empat grafik akhir, dan integrasi program kelompok.
