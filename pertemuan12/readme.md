# JOBSHEET - ARRAY 1

**Identitas Mahasiswa:**

- **Nama:** Ahmad Naufal Febriansyah
- **NIM:** 264107020071
- **Kelas / No. Presensi:** TI-1D / 03

---

## 1: TUJUAN PRAKTIKUM

1. Mahasiswa mampu memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi,
   dan mengakses elemennya dalam bahasa pemrograman Java.
2. Mahasiswa mampu membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan
   mengolah data, termasuk menggunakan perulangan for dan foreach.
3. Mahasiswa mampu menerapkan operasi aritmatika pada elemen array, seperti menghitung total,
   rata-rata, nilai tertinggi, dan nilai terendah.
4. Mahasiswa mampu menerapkan algoritma pencarian (searching) dan pengurutan (sorting) sederhana
   pada array 1 dimensi.
5. Mahasiswa mampu menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan
   dengan kehidupan kampus dan sehari-hari

## 2: HASIL PERCOBAAN DAN ANALISIS

### 2.1. Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

#### 2.1.1. Kode Program

[ArrayBilangan01](./ArrayBilangan03.java)

#### 2.1.2. Hasil Running

![ArrayBilangan](rec/ArrayBilangan03.gif)

#### 2.1.3. Pertanyaan

1. **Pertanyaan**: Jika isi masing-masing elemen array bil diubah dengan angka 5.0, 12867, 7.5, 2000000, apa yang
terjadi? Mengapa bisa demikian?  
**Jawab**: Akan terjadi error karena nilai dari array bersifat tunggal dan tetap.
2. **Pertanyaan**: Modifikasi kode program di atas dengan melakukan inisialisasi elemen array sekaligus pada saat
deklarasi array (tanpa new int[4] dan pengisian satu per satu).  
**Jawab**:

   ```java
   int[] bil = {5, 13, -7, 17};
   ```

2. **Pertanyaan**: Ubah statement penampilan pada langkah ke-4 menjadi seperti berikut: System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2)); Apa keluaran dari program? Jelaskan maksud dari statement
tersebut.   
**Jawab**: Output dari program tersebut adalah menyebutkan nilai dari setiap index array dan juga menampilkan nilai dari setiap array dikali 2.

2. **Pertanyaan**: Jika kondisi pada statement for-loop di atas diubah menjadi i <= 4, apa keluaran dari program?
Mengapa demikian?  
**Jawab**: Saat loop yang terakhir akan terjadi error IndexOutOfBounds
2. **Pertanyaan**: Apa perbedaan antara menampilkan array menggunakan for loop, foreach loop, dan Arrays.toString()
pada langkah ke-5? Kapan sebaiknya masing-masing digunakan?  
**Jawab**: For loop digunakan ketika ingin melakukan operasi kompleks pada nilai array, for each digunakan ketika ingin menampilkan array ke dalam bentuk/format tertentu, Array.toString() digunakan 

### 2.2 Percobaan 2: Studi Kasus SIAKAD — Input Nilai Mahasiswa dan Status Kelulusan

#### 2.2.1. Kode Program

[ArrayNilai03](./ArrayNilai03.java)

#### 2.2.2. Hasil Running

![ArrayNilai](rec/ArrayNilai03.gif)

#### 2.2.3. Pertanyaan

1. **Pertanyaan**: Apa yang dimaksud dengan kondisi i < nilaiAkhir.length pada perulangan di atas?  
**Jawab**: Kondisi tersebut berfungsi untuk membuat loop berhenti tepat pada index terakhir.
1. **Pertanyaan**: Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus saja (nilai > 70), tanpa menampilkan yang tidak lulus. Jelaskan alur programnya!  
**Jawab**: 
1. **Pertanyaan**: Ubah perulangan pada langkah ke-4 dan ke-5 dari for loop menjadi foreach loop. Apakah seluruh
bagian program dapat diubah menjadi foreach? Jelaskan bagian mana yang bisa dan tidak bisa,
beserta alasannya.  
**Jawab**: Hanya foreach kedua karena foreach pertama berfungsi untuk menginput nilai ke setiap index array.
1. **Pertanyaan**: Modifikasi program agar turut menghitung dan menampilkan jumlah mahasiswa yang lulus dan
jumlah mahasiswa yang tidak lulus di akhir program.  
**Jawab**: 

### 2.3. Percobaan 3: Operasi Aritmatika pada Array — Total, Rata-rata, Nilai Tertinggi dan Terendah

#### 2.3.1 Kode Program

[ArrayRataNilai03](./ArrayRataNilai03.java)

#### 2.3.2 Hasil Running

![ArrayRataNilai](rec/ArrayRataNilai03.gif)

#### 2.3.3 Pertanyaan

1. **Pertanyaan**: Modifikasi kode program di atas agar dapat menampilkan banyaknya mahasiswa yang lulus, yaitu
mahasiswa yang memiliki nilai lebih besar dari 70 (> 70).  
**Jawab**: 
1. **Pertanyaan**: Modifikasi program di atas sehingga program menerima jumlah elemen array berdasarkan input dari
pengguna (tidak selalu 10), lalu tetap dapat menghitung total, rata-rata, nilai tertinggi, dan nilai
terendah dengan benar.  
**Jawab**: 
1. **Pertanyaan**: Mengapa pada perhitungan rata-rata digunakan (double) total / nilaiMhs.length, bukan langsung total
/ nilaiMhs.length? Jelaskan!  
**Jawab**: Karena variable rata-rata bertipe double, jika total tidak dicasting yang mana jika integer dan integer dioperasikan akan menghasilkan integer juga, maka akan terjadi error pada variable rata-rata.

### 2.4. Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

#### 2.4.1. Kode Program

1. [SearchNilai03](./SearchNilai03.java)
2. [SortNilai03](./SortNilai03.java)

#### 2.4.2. Hasil Running

![SearchNilai](rec/SearchNilai.gif)

#### 2.4.3. Pertanyaan

1. **Pertanyaan**: Jelaskan maksud dari statement break; pada kode program Bagian A di atas!  
**Jawab**: statement break berfungsi untuk menghentikan loop ketika nilai yang dicari ditemukan. 
1. **Pertanyaan**: Modifikasi kode program Bagian A sehingga program dapat menerima input berupa banyaknya
elemen array nilai, isi array, dan sebuah nilai (key) yang ingin dicari dari pengguna, lalu mencetak
indeks posisi elemen dari nilai (key) tersebut.
**Jawab**:
1. **Pertanyaan**: Modifikasi program Bagian A agar menampilkan pesan "Nilai yang dicari tidak ditemukan" dengan
format pesan yang lebih informatif apabila nilai yang dicari (key) tidak ada di dalam array.  
**Jawab**: 
1. **Pertanyaan**: Jelaskan langkah demi langkah cara kerja algoritma bubble sort pada Bagian B menggunakan data
ujicoba yang tersedia!  
**Jawab**:
1. **Pertanyaan**: Modifikasi program Bagian B agar mengurutkan array dari nilai terbesar ke terkecil (descending),
bukan dari terkecil ke terbesar.  
**Jawab**:


## 3: TUGAS

### 3.1 Tugas 1 — Pengelolaan Nilai Mahasiswa

#### 3.1.1. Kode Program

[Tugas103](./Tugas103.java)

#### 3.1.2. Hasil Running

### 3.2 Tugas 2 — Aplikasi Pemesanan Kafe Kampus

#### 3.2.1. Kode Program

[Tugas203](./Tugas203.java)

#### 3.2.2. Hasil Running
