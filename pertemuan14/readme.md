# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**

- **Nama:** Ahmad Naufal Febriansyah
- **NIM:** 264107020071
- **Kelas / No. Presensi:** TI-1D / 03

---

## TUJUAN

1. Mahasiswa mampu memahami penggunaan fungsi static pada Java dengan parameter dan mengembalikan nilai.
2. Mahasiswa mampu membuat program menggunakan fungsi static dan mengeksekusi fungsi tersebut.
3. Mahasiswa mampu menggunakan parameter varargs dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi.

## HASIL PERCOBAAN DAN ANALISIS

### Percobaan 1

#### Kode Program

[Percobaan 1 - 3](./Kafe03.java)

#### Hasil Running

![alt](rec/exp1.gif)

#### Pertanyaan

1. Tidak harus, tidak ada hubungan antara parameter dan tipe data. Contoh fungsi tanpa parameter tetapi mempunyai return:
   ```java
   static int jumlahMenu() {
   	return 6;
   }
   ```
2. Banyak baris kode pada cara pertama adalah 3 baris dan cara kedua adalah 24 baris. Keuntungan menggunakan fungsi adalah mempersingkat waktu dan menyederhanakan proses pengerjaan.
3. Muncul error `on-static method Menu(String,boolean) cannot be referenced from a static context`, karena hanya fungsi `static` yang bisa dipanggil dari fungsi main
4. Tidak berubah. Dalam java, saat proses compile, compiler akan mengecek file dari scope terluar terlebih dahulu. Pertama, compiler scanning seluruh definisi fungsi di dalam class, setelah itu baru menjalankan seluruh statement yang ada di dalam fungsi

### Percobaan 2.

#### Kode Program

[Percobaan 1 - 3](./Kafe03.java)

#### Hasil Running

![alt](rec/exp1.gif)

#### Pertanyaan

1. Menerima suatu nilai dari luar atau fungsi lain, Saat memasukkan argumen Andi dan true pada parameter namaPelanggan dan isMember mempengaruhi output
2. namaPelanggan dan isMember adalah parameter. Andi dan true adalah argumen.
3. Error: `method Menu in class Kafe03 cannot be applied to given types`. Argumen yang harus dipenuhi saat memanggil fungsi adalah bertipe `String` dan `boolean`

### Percobaan 3

#### Kode Program

[Percobaan 1 - 3](./Kafe03.java)

#### Hasil Running

![alt](rec/exp1.gif)

#### Pertamyaan

1. Parameternya adalah pilihan menu dan banyak item yang dipilih yang bertipe data integer semua. return juga bernilai int. Suatu fungsi memerlukan return jika fungsi tersebut menghasilkan nilai yang dibutuhkan fungsi main.

### Percobaan 4

#### Pernyataan

1. arti penulisan parameter String... namaPengunjung adalah varargs yang berfungsi untuk menerima argumen yang berjumlah banyak lalu dimasukkan ke dalam array. Jumlah argumen yang bisa diisi tak terhingga. Tidak terjadi error jika fungsi dipanggil tanpa argumen.
2. Parameter berupa varargs sama seperti membuat variable array dengan panjang sejumlah banyaknya argumen.
