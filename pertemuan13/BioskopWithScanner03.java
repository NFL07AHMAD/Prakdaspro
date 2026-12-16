package pertemuan13;

import java.util.Scanner;

/**
 * BioskopWithScanner03
 */
public class BioskopWithScanner03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		int baris, kolom;
		String nama, pilihan;
		String[][] penonton = new String[4][2];

		while (true) {
			System.out.print("Masukkan nama: ");
			nama = sc1.nextLine();
			System.out.print("Masukkan baris: ");
			baris = sc.nextInt();
			System.out.print("Masukkan kolom: ");
			kolom = sc.nextInt();

			penonton[baris - 1][kolom - 1] = nama;

			System.out.print("Input penonton lainnya? (y/n): ");
			pilihan = sc1.nextLine();

			if (pilihan.equalsIgnoreCase("n")) {
				break;
			}
		}
		sc.close();
	}
}
