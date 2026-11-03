# JOBSHEET - PERULANGAN 1

**Identitas Mahasiswa:**
* **Nama:** Ahmad Naufal Febriansyah
* **NIM:** 264107020071
* **Kelas / No. Presensi:** TI-1D / 03

---

## 1: TUJUAN PRAKTIKUM

1. Memahami konsep perulangan bersarang pada algoritma
2. memahami alur perulangan bersarang
3. mengenal sintaks perulangan bersarang
4. mampu menerapkan perulangan bersarang untuk menyelesaikan studi kasus
sederhana.

## 2. hasil percobaan & analisis

### 2.1 percobaan 1: review perulangan 1

#### 2.1.1 kode program

[Star03.java](Star03.java) 

#### 2.1.2 hasil running

![Running](rec/exp1.gif) 

#### 2.1.3 pertanyaan
##### Soal:
1. jika inisialisasi i = 1 diubah menjadi i = 0 tanpa mengubah kondisi, berapa karakter *
yang tercetak ketika n = 5? jelaskan.
2. jika kondisi i <= n diganti menjadi i < n, berapa kali perulangan dijalankan saat n = 5?
mengajavpa hasilnya berbeda?
3. prediksi output potongan kode berikut ketika n = 9, kemudian buktikan dengan mengganti perulangan FOR pada program Anda dan menjalankannya.
      ```java
      for (int i = 2; i <= n; i += 2) {
        system.out.print(i + " ");
      }
      ```
    modifikasi kode tersebut agar mencetak bilangan ganjil positif yang tidak melebihi n.
4. Jelaskan mengapa perubahan increment i++ menjadi i-- (dengan kondisi tetap i <= n)
membuat perulangan berjalan terus-menerus dan tidak berhenti dalam waktu wajar
untuk n positif. Jangan menjalankan versi tersebut; jika terlanjur berjalan, hentikan
program dengan menekan Ctrl + C pada terminal.
##### Jawab:

1. Karakter * yang tercetak adalah 6, karena counter dimulai dari 0 sampai 5 yaitu 6 kali loop
2. Perulangan akan dijalankan sebanyak 4 kali karena pada saat perulangan i = 5 kondisi akan menghasilkan nilai false
3. Kode tersebut tidak akan menghasilkan output karena i dimulai dari 2 dan update dengan ditambah 2 maka hasilnya akan selalu genap padahal output ketika i ganjil
4. Karena nilai i menjauhi nilai n yang diharapkan sehingga i dan n tidak pernah bertemu yang mengakibatkan look berjalan terus menerus


### 2.2 Percobaan 2: Pola Bintang Persegi Panjang (Nested FOR)

#### 2.2.1 Kode Program

[Rectangle03.java](Rectangle03.java) 

#### 2.2.2 Hasil Running

![experiment2](rec/exp2.gif) 

#### 2.2.3 Pertanyaan

##### Soal
1. Tentukan fungsi variabel `i` dan `j` pada program tersebut.
2. Berapa kali outer loop, inner loop, dan perintah `print("*")` dijalankan untuk baris = 4
dan kolom = 7?
3. Apa yang terjadi jika batas perulangan luar dan dalam ditukar (outer menggunakan
kolom, inner menggunakan baris)? Gunakan baris = 3 dan kolom = 6 untuk menjelaskan.
4. Jelaskan akibat penghapusan  `System.out.println();` setelah inner loop.
5. Modifikasi program agar karakter yang dicetak adalah `#`, lalu commit dan push perubahan
ke GitHub.

##### Jawab
1. fungsi variable i adalah sebagai jumlah baris dalam program dan variabel j adalah sebagai jumlah kolom dalam program
2. outer loop akan berjalan sebanyak 4 kali dan inner loop sebanyak 7 kali dan print("*") akan berjalan 7 kali
3. maka outer akan berjalan sebanyak 6 kali dan inner akan berjalan sebanyak 3 kali
4. maka karakter akan output terus dalam satu baris sampai loop selesai

### 2.3 Percobaan 3: Debugging Bintang Segitiga – Nested WHILE

#### 2.3.1 Kode Program

[Triangle03.java](Triangle03.java) 

#### 2.3.2 Hasil Running

![experiment3](rec/exp3.gif) 

#### 2.3.3 Pertanyaan

##### Soal

1. Sebutkan ketidaksesuaian output awal dan minimal dua perbaikan yang diperlukan untuk
menghasilkan pola segitiga bertingkat.
2. Jelaskan peran variabel i dan j. Mengapa nilai j harus diinisialisasi kembali ke 0 pada
setiap iterasi outer loop? Apa yang terjadi jika j tidak di-reset?
3. Jelaskan perubahan inisialisasi, kondisi, dan perubahan nilai (update) pada outer loop
yang diperlukan untuk membentuk segitiga terbalik.

###### Jawab
1. Ketidaksesuaian output yang pertama adalah karakter * output dalam satu baris, perbaikan yang diperlukan adalah memasukkan kode `System.out.println()` setelah inner loop selesai. Ketidaksesuaian output kedua adalah terdapat 1 baris kosong di awal setelah input, perbaikannya adalah dengan mengubah inisialisasi variable `i` dan `j` dengan nilai 1 
2. Variabel i berfungsi sebagai jumlah tingkat atau tinggi dari segitiga sedangkan j berfungsi sebagai panjang dari alas. Nilai j diinisialisasi kembali ke 0 agar kondisi pada inner while bisa berjalan jika tidak di reset maka inner while tidak berjalan pada outer loop setelah loop pertama 
3. Inisialisasi yang dirubah adalah variabel j menjadi bernilai n (`j = n`). Kondisi yang diubah adalah kondisi pada inner while menjadi `j >= i`. Update yang diubah adalah variabel j menjadi `j--`

### 2.4 Percobaan 4: Studi Kasus Nilai Tugas Proyek Kelompok

#### 2.4.1 Kode Program

[NilaiKelompok03.java](NilaiKelompok03.java) 

#### 2.4.2 Hasil Running

#### 2.4.3 Pertanyaan

##### Soal

1. Mengapa totalNilai perlu di-reset di dalam outer loop, tetapi rataTertinggi tidak
boleh di-reset pada setiap kelompok?
2. Untuk 3 kelompok dan 2 penilai (tanpa input yang salah), berapa kali badan perulangan
FOR dijalankan secara keseluruhan?
3. Apa yang terjadi jika totalNilai dideklarasikan sebagai int dan rata-rata dihitung
menggunakan pembagian dua bilangan bulat? Berikan contoh nilai.
4. Mengapa rataTertinggi diberi nilai awal -1, bukan 0? Berikan contoh input yang
membuat hasil salah apabila nilai awalnya 0.
5. Program ini memiliki tiga tingkat perulangan. Sebutkan masing-masing jenis perulangan
beserta perannya.

##### Jawab 

1. Karena totalNilai digunakan untuk output rata rata nilai setiap loop kelompok, sedangkan rata tertinggi digunakan untuk membandingkan nilai setiap loop
2. Total jumlah dijalankannya for untuk 3 kelompok dan 2 penilai adalah 6 kali
3. Program akan tetap berjalan, contoh nilai 92 dan 82 akan menghasilkan 87.0
4. Karena rata rata bernilai 0 itu valid. Jika nilai awalnya adalah 0 maka input 0 tidak akan bekerja pada kondisi rataTertinggi
5. Tingkat pertama = WHILE berfungsi untuk melakukan perulangan pada jumlah kelompok.  
    Tingkat kedua = FOR berfungsi untuk melakukan pengulangan input berdasarkan pada jumlah penilai  
    Tingak ketiga = DO-WHILE berfungsi sebagai validator nilai agar nilai positif dan dibawah 100.

## 3: TUGAS

### 3.1 Implementasi Kode Tugas

1. [Tugas103.java](Tugas103.java) 
2. [Tugas203.java](Tugas203.java) 
3. [Tugas303.java](Tugas303.java) 
