# JOBSHEET - ARRAY 2

**Identitas Mahasiswa:**

- **Nama:** Ahmad Naufal Febriansyah
- **NIM:** 264107020071
- **Kelas / No. Presensi:** TI-1D / 03

---

## TUJUAN

1. Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.
2. Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.
3. Memproses array 2 dimensi dengan nested loop, baik for maupun foreach.
4. Membuat array 2 dimensi dengan panjang baris yang berbeda (_jagged array_).
5. Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata

## Percobaan

### Percobaan 1.

#### Kode Program

[Percobaan1](./Bioskop03.java)

#### Hasil Running

![exp1](rec/exp1.gif)

#### Pertanyaan dan Jawaban

1. Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
   **Jawab**: Tidak. Pengisian elemen array tidak harus dilakukan secara berurutan mulai dari indeks ke-0. Setiap elemen array dapat diakses secara langsung menggunakan indeks baris dan kolom. Selama indeks yang digunakan masih berada dalam batas ukuran array, elemen dapat diisi secara bebas.

2. Mengapa terdapat null pada daftar nama penonton? Jelaskan dari sisi nilai default array.
   **Jawab**: Karena array bertipe String secara otomatis memberikan nilai default null pada setiap elemen yang belum diisi.

3. Jelaskan fungsi dari penonton.length dan penonton[0].length!
   **Jawab**:
   - penonton.length digunakan untuk mengetahui jumlah baris pada array dua dimensi.
   - penonton[0].length digunakan untuk mengetahui jumlah kolom pada baris pertama.

4. Apakah penonton[0].length, penonton[1].length, penonton[2].length, dan penonton[3].length memiliki nilai yang sama? Mengapa?
   **Jawab**: Ya, semuanya memiliki nilai yang sama, yaitu 2. Karena array dideklarasikan langsung setiap baris memiliki 2 baris

5. Menurut Anda, apa kekurangan dan kelebihan foreach loop dibandingkan for loop?
   **Jawab**: Penulisan kode lebih sederhana, Tidak perlu mengatur indeks secara manual, Mengurangi kemungkinan kesalahan indeks, Cocok untuk membaca seluruh elemen array.

6. Berapa indeks baris maksimal untuk array penonton? Dari mana nilai itu diperoleh?
   **Jawab**: Nilai tersebut diperoleh dari jumlah baris dikurangi 1, karena indeks array dimulai dari 0.

7. Berapa indeks kolom maksimal untuk array penonton? Apakah nilainya sama untuk setiap baris?
   **Jawab**: Indeks kolom maksimal adalah 1. Ya, nilainya sama untuk setiap baris karena semua baris memiliki 2 kolom.

8. Apa fungsi dari String.join()? Jelaskan parameter yang diterimanya.
   **Jawab**: String.join() merupakan metode Java yang digunakan untuk menggabungkan beberapa teks menjadi satu String dengan pemisah tertentu. Parameter yang diterima adalah delimiter: karakter atau teks yang digunakan sebagai pemisah.
   elements: kumpulan String yang akan digabungkan.

### Percobaan 2.

#### Kode Program

[Percobaan2](./BioskopWithScanner03.java)

#### Hasil Running

![exp2](rec/exp2.gif)

#### Pertanyaan dan Jawaban

1. Apa yang terjadi jika penonton[1] = null; lalu memanggil penonton[1].length?
   **Jawab**: Program akan mengalami NullPointerException karena baris kedua tidak lagi menunjuk ke sebuah array.

### Percobaan 3.

#### Kode Program

[Percobaan3](./Numbers03.java)

#### Hasil Running

![exp3](rec/exp3.gif)

#### Pertanyaan dan Jawaban

1. Apa fungsi dari Arrays.toString()?
   **Jawab**: Arrays.toString() merupakan metode dari library java.util.Arrays yang digunakan untuk mengubah isi array satu dimensi menjadi representasi String agar mudah ditampilkan.

2. Apa nilai default untuk elemen array dengan tipe data int?
   **Jawab**: Nilai default untuk elemen array bertipe int adalah 0.

### Percobaan 4.

#### Kode Program

[Percobaan 4](./SIAKAD03.java)

#### Hasil Running

![exp4](rec/exp4.gif)

#### Pertanyaan dan Jawaban

1. Bagaimana jika jumlah mahasiswa dan jumlah mata kuliah berubah? Modifikasi program SIAKAD agar jumlah mahasiswa dan mata kuliah dapat ditentukan saat program berjalan.
   **Jawab**: Program harus dimodifikasi agar jumlah mahasiswa dan mata kuliah tidak lagi ditentukan secara tetap menggunakan angka 4 dan 3.

## TUGAS

[Tugas03.java](Tugas03.java)
