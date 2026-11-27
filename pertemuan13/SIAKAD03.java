package pertemuan13;

import java.util.Scanner;

public class SIAKAD03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] nilai = new int[4][3];
		double totalPerSiswa = 0;

		for (int i = 0; i < nilai.length; i++) {
			System.out.println("Input nilai mahasiswa ke-" + (i + 1));

			for (int j = 0; j < nilai[i].length; j++) {
				System.out.print("Nilai mata kuliah " + (j + 1 + ": "));
				nilai[i][j] = sc.nextInt();
				totalPerSiswa += nilai[i][j];
			}
			System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
		}
		System.out.println("\n============================");
		System.out.println("Rata-rata nilai setiap mata kuliah:");

		for (int i = 0; i < nilai[0].length; i++) {
			double totalPerMatkul = 0;
			for (int j = 0; j < nilai.length; j++) {
				totalPerMatkul += nilai[j][i];
			}
			System.out.println("Mata kuliah " + (i + 1) + ": " + totalPerMatkul / nilai.length);
		}
		sc.close();
	}
}
