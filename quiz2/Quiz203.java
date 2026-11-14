import java.util.Scanner;

public class Quiz203 {
  public static void main(String[] args) {
    String nama = "Ahmad Naufal Febriansyah";
    int noAbsen = 3;
    int k = noAbsen % 5;
    System.out.println("Nama :" + nama);
    System.out.println("Kode personal K = " + k);

    Scanner sc = new Scanner(System.in);

    System.out.print("Jumlah kurir : ");
    int jumlahKurir = sc.nextInt();
    int tertinggi = 0;
    int jumlahTerbesar = 0;
    int kurirTop = 0;

    int i = 1;
    while (i <= jumlahKurir) {
      System.out.println(" Kurir " + i);
      int total = 0;
      System.out.print("  Jumlah paket: ");
      int jumlahPaket = sc.nextInt();
      for (int j = 1; j <= jumlahPaket; j++) {
        double berat;
        System.out.print("   Berat paket " + j + " (kg): ");
        berat = sc.nextInt();
        if (berat <= 1) {
          total += 8000;
        } else if (berat <= 10) {
          total += 20000;
        } else if (berat > 10) {
          total += 40000;
          jumlahTerbesar++;
        }
        total += (k * 500);
        if (total > tertinggi) {
          tertinggi = total;
          kurirTop = i;
        }
      }
      double rata = total / jumlahPaket;
      System.out.printf("  Total ongkir %d | Rata per paket %.2f\n", total, (float) rata);
      i++;
    }
    System.out.println("===========================");
    System.out.println("Kurir terbaik       : " + kurirTop);
    System.out.println("Ongkir tertinggi    : " + tertinggi);
    System.out.println("Jumlah paket besar  : " + jumlahTerbesar);
    sc.close();
  }
}
