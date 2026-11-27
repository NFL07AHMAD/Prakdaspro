import java.util.Scanner;

/**
 * TabungKerucut03
 */
public class TabungKerucut03 {

	public static double luasLingkaran(double r) {
		return 3.14 * r * r;
	}

	public static double volumeTabung(double r, double t) {
		return luasLingkaran(r) * t;
	}

	public static double luasPermukaanTabung(double r, double t) {
		return 2 * luasLingkaran(r) + 2 * 3.14 * r * t;
	}

	public static double volumeKerucut(double r, double t) {
		return volumeTabung(r, t) / 3;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int opsiPilihan;
		do {
			System.out.println(
				"Pilih salah satu fungsi:\n1: Luas lingkaran\n2: volume tabung\n3: Luas permukaan tabung\n4: Volume kerucut\n0: Keluar"
			);
			System.out.printf("Pilihan: ");
			opsiPilihan = sc.nextInt();
			double r;
			double t;

			switch (opsiPilihan) {
				case 1:
					System.out.print("Masukkan jari-jari: ");
					r = sc.nextDouble();
					System.out.printf(
						"Luas lingkaran dengan jari-jari %.2f adalah %.2f\n",
						r,
						luasLingkaran(r)
					);
					break;
				case 2:
					System.out.print("Masukkan jari-jari: ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi: ");
					t = sc.nextDouble();
					System.out.printf(
						"Volume tabung dengan tinggi %.2f dan jari-jari %.2f adalah %.2f\n",
						t,
						r,
						volumeTabung(r, t)
					);
				case 3:
					System.out.print("Masukkan jari-jari: ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi: ");
					t = sc.nextDouble();
					System.out.printf(
						"Luas permukaan tabung dengan jari-jari %.2f dan tinggi %.2f adalah %.2f",
						r,
						t,
						luasPermukaanTabung(r, t)
					);
				case 4:
					System.out.print("Masukkan jari-jari: ");
					r = sc.nextDouble();
					System.out.print("Masukkan tinggi: ");
					t = sc.nextDouble();
					System.out.printf(
						"Volume kerucut dengan jari-jari %.2f dan tinggi %.2f adalah %.2f",
						r,
						t,
						volumeKerucut(r, t)
					);
				default:
					break;
			}
		} while (opsiPilihan != 0);
	}
}
