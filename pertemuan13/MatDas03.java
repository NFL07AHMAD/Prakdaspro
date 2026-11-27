package pertemuan13;

public class MatDas03 {
  // fungsi faktorial
  public static long faktorial(int angka) {
    long hasil = angka;
    for (int i = angka - 1; i > 0; i--) {
      hasil *= i;
    }
    return hasil;
  }

  public static void main(String[] args) {
    int n = 6;
    int A = 2;
    int B = 2;
    int C = 2;

    double p = faktorial(n) / (faktorial(A) * faktorial(B) * faktorial(C));
    System.out.println("Banyaknya cara menyusun kata dari huruf AABBCC adalah " + p);
  }
}
