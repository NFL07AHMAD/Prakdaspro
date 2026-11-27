package pertemuan13;

import java.util.Scanner;

public class Tugas03 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int[][] survei = new int[4][3];
    double rataPertanyaan = 0;
    double rataResponden = 0;
    double rataSeluruh = 0;

    for (int i = 0; i < survei.length; i++) {
      double totalNilaiResponden = 0;
      for (int j = 0; j < survei[i].length; j++) {
        System.out.printf("Nilai responden %d, pertanyaan %d: ", i + 1, j + 1);
        survei[i][j] = sc.nextInt();
        totalNilaiResponden += survei[i][j];
      }
      rataResponden = totalNilaiResponden / survei.length;
      System.out.printf("Rata-rata nilai responden %d : %f\n", i + 1, rataResponden);
    }
    for (int i = 0; i < survei[0].length; i++) {
      double totalNilaiPertanyaan = 0;
      for (int j = 0; j < survei.length; j++) {
        totalNilaiPertanyaan += survei[j][i];

      }
      rataPertanyaan = totalNilaiPertanyaan / survei[0].length;
      System.out.println(rataPertanyaan);
    }
  }
}
