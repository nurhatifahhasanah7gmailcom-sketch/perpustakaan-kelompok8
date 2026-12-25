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

---

## BAGIAN 2 – SHELL SORT

**Nama Anggota:** Tasya Maharani Savitri

### 1. Implementasi Algoritma

Algoritma Shell Sort merupakan pengembangan dari Insertion Sort yang menggunakan konsep gap (jarak) untuk membandingkan dan memindahkan elemen dalam array.

Pada proyek ini, Shell Sort diimplementasikan menggunakan bahasa pemrograman Java dengan dua metode pengurutan:

- Ascending: mengurutkan data dari nilai terkecil ke terbesar.
- Descending: mengurutkan data dari nilai terbesar ke terkecil.

Urutan gap dimulai dari setengah ukuran array (n/2), kemudian dibagi dua secara berulang hingga mencapai 1.

### 2. Dataset Pengujian

Dataset yang digunakan berasal dari Data Generator dengan atribut tahun terbit buku pada rentang 1990–2026.

Ukuran dataset:
- 100 data.
- 1.000 data.
- 5.000 data.
- 10.000 data.

Kondisi pengujian:
- Random.
- Ascending.
- Descending.

Setiap kombinasi pengujian dilakukan sebanyak lima kali.

### 3. Hasil Pengujian Shell Sort

| Ukuran Data | Kondisi | Waktu Rata-rata (ns) | Perbandingan |
|---:|---|---:|---:|
| 100 | Random | 180480 | 808 |
| 100 | Ascending | 15740 | 503 |
| 100 | Descending | 16920 | 642 |
| 1000 | Random | 283480 | 12070 |
| 1000 | Ascending | 32940 | 8006 |
| 1000 | Descending | 24500 | 10007 |
| 5000 | Random | 358640 | 82172 |
| 5000 | Ascending | 95680 | 55005 |
| 5000 | Descending | 44580 | 65298 |
| 10000 | Random | 433160 | 183923 |
| 10000 | Ascending | 68340 | 120005 |
| 10000 | Descending | 87920 | 140899 |

### 4. Analisis Hasil Pengujian

Berdasarkan hasil pengujian, kondisi Random menghasilkan jumlah perbandingan paling banyak, sedangkan kondisi Ascending menghasilkan jumlah perbandingan paling sedikit pada seluruh ukuran dataset.

Jumlah perbandingan cenderung meningkat seiring bertambahnya ukuran dataset. Waktu eksekusi juga dipengaruhi oleh ukuran data, kondisi awal data, serta kondisi sistem komputer.

### 5. Analisis Big-O

Shell Sort menggunakan urutan gap pembagian dua.

- Best Case: bergantung pada urutan gap dan kondisi data.
- Average Case: bergantung pada urutan gap dan distribusi data.
- Worst Case: O(n²).
- Space Complexity: O(1).

Pengurutan dilakukan langsung pada array sehingga tidak membutuhkan ruang tambahan yang sebanding dengan jumlah elemen.

### 6. File Program

File program bagian Tasya berada di folder `src`:

- `ShellSort.java`
- `ShellSortExperiment.java`

### 7. Kesimpulan

Berdasarkan pengujian, Shell Sort berhasil mengurutkan dataset dengan berbagai ukuran dan kondisi awal. Algoritma ini menghitung jumlah perbandingan serta mengukur waktu eksekusi untuk mengetahui performanya.

Hasil pengujian dapat digunakan untuk membandingkan performa Shell Sort dengan algoritma Insertion Sort pada proyek ini.
