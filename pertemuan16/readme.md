# JOBSHEET 14 - FUNGSI 2

**Identitas Mahasiswa:**

- **Nama:** Ahmad Naufal Febriansyah
- **NIM:** 264107020071
- **Kelas / No. Presensi:** TI-1D / 03

---

## TUJUAN

1. Mahasiswa memahami konsep fungsi rekursif
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program

## Percobaan

### Percobaan 1.

#### Kode Program

[Percobaan 1](./Experiment1.java)

#### Hasil Running

![alt](rec/exp1.gif)

#### Pertanyaan

1. Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian Base Case dan Recursion Call pada fungsi faktorialRekursif() serta jelaskan kegunaan masing-masing.  
   **Jawab**: Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk menyelesaikan suatu permasalahan secara bertahap hingga mencapai kondisi tertentu.
   Base case:

   ```java
   if (n == 0) {
   return 1;
   }
   ```

   Recursion call:

   ```java
   return (n * faktorialRekursif(n - 1));
   ```

2. Jalankan program dengan nilai n = 0, 1, dan 5. Bandingkan hasil dari fungsi faktorialRekursif() dan faktorialIteratif(). Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.  
   **Jawab**: Kedua fungsi menghasilkan nilai yang sama karena menggunakan konsep perhitungan faktorial yang sama.

3. Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan faktorialRekursif(4). Kemudian jalankan program untuk memeriksa hasilnya.  
   **Jawab**:  
   faktorial(4)  
   =4 * faktorial(3)  
   =4 * 3 * faktorial(2)  
   =4 * 3 * 2 * faktorial(1)  
   =4 * 3 * 2 * 1 * faktorial(0)

4. Ubah Recursion Call dari faktorialRekursif(n-1) menjadi faktorialRekursif(n+1), lalu jalankan program dengan n = 5. Jelaskan mengapa terjadi StackOverflowError dan perbaiki kode program tersebut.  
   **Jawab**: Muncul error StackOverError karena fungsi tidak pernah mencapai base case sehingga stack pada memori penuh dengan panggilan fungsi terus menerus

### Percobaan 2
#### Kode Program

[Percobaan 2](./Experiment2.java)

#### Hasil Running

![alt](rec/exp2.gif)


#### Pertanyaan dan Jawaban

1. Pada Percobaan 2, jelaskan kapan pemanggilan fungsi rekursif hitungPangkat() berhenti. Tunjukkan bagian Base Case dan Recursion Call pada fungsi tersebut.  
   **Jawab**:
   Base case:

   ```java
   if (y == 0) {
   return 1;
   }
   ```

   Recursion call

   ```java
   return (x * hitungPangkat(x, y - 1));
   ```

2. Prediksi hasil pemanggilan hitungPangkat(5,0) dan hitungPangkat(0,5), kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.  
   **Jawab**:  
   Pada hitugPangkat(5,0) karena pangkat bernilai 0, fungsi langsung memenuhi Base Case dan menghasilkan nilai 1.
   Pada hitungPangkat(0,5) hasilnya 0 karena 0 pangkat 5 = 0

### Percobaan 3

#### Kode Program

[Percobaan 3](./Experiment3.java)

#### Hasil Running

![alt](rec/exp3.gif)


#### Pertanyaan dan Jawaban

1. Pada Percobaan 3, tunjukkan bagian Base Case dan Recursion Call pada fungsi hitungLaba() serta jelaskan kegunaan masing-masing.  
   **Jawab**:  
   Base case:

   ```java
   if (tahun == 0) {
   return saldo;
   }
   ```

   Pada kondisi tersebut, fungsi mengembalikan saldo awal karena belum ada penambahan laba dari tahun investasi.  
   Recursion call:

   ```java
   return (1.11 * hitungLaba(saldo, tahun - 1));
   ```

   Setiap pemanggilan akan mengalikan saldo dengan 1,11 untuk menambahkan laba sebesar 11%

2. Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan hitungLaba(100000,3), kemudian jalankan program untuk memeriksa hasilnya.  
   **Jawab**:  
   Fase ekspansi:  
   hitungLaba(100000,3)  
   =1,11 * hitungLaba(100000,2)  
   =1,11 * 1,11 * hitungLaba(100000,1)  
   =1,11 * 1,11 * 1,11 * hitungLaba(100000,0)

   Fase substitusi:  
   Tahun ke-0: Saldo=100.000  
   Tahun ke-1: 100.000 * 1,11=111.000  
   Tahun ke-2: 111.000 * 1,11=123.210  
   Tahun ke-3: 123.210 * 1,11=136.763,10

3. Prediksi hasil pemanggilan hitungLaba(100000,0) dan hitungLaba(100000,1), kemudian buktikan dengan menjalankan program.  
   **Jawab**:  
   hitungLaba(100000, 0) -> 100000, karena fungsi langsung memenuhi base case.  
   hitungLaba(100000, 1) -> 111000

## TUGAS

1. [Tugas1](./Assignment1.java)
1. [Tugas2](./Assignment2.java)
1. [Tugas3](./Assignment3.java)
