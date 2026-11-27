import java.util.Scanner;

/**
 * BankSampah03
 */
public class BankSampah03 {

	public static double[] inputSetoran(int n) {
		Scanner sc = new Scanner(System.in);
		double[] dataSetoran = new double[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Masukkan berat nasabah " + i + " : ");
			dataSetoran[n] = sc.nextDouble();
		}
		sc.close();
		return dataSetoran;
	}

	public static void tampilSetoran(double[] dataSetoran) {
		for (int i = 0; i < dataSetoran.length; i++) {
			System.out.printf("Berat setoran nasabah %d: %.2f", i, dataSetoran[i]);
		}
	}

	public static double totalSetoran(double[] dataSetoran) {
		double total = 0;
		for (double d : dataSetoran) {
			total += d;
		}
		return total;
	}

	public static double hitungSaldo(double berat, int hargaPerKilo) {
		return berat * hargaPerKilo;
	}

	public static int nasabahTerbanyak(double[] dataSetoran) {
		double terbanyak = dataSetoran[0];
		int index = 0;

		for (int i = 0; i < dataSetoran.length; i++) {
			if (dataSetoran[i] > terbanyak) {
				terbanyak = dataSetoran[i];
				index = i;
			}
		}

		return index;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Masukkan jumlah nasabah: ");
		int n = sc.nextInt();
		double[] dataSetoran = inputSetoran(n);

		tampilSetoran(dataSetoran);

		System.out.printf(
			"Total berat seluruh nasabah adalah %.2f\n",
			totalSetoran(dataSetoran)
		);

		for (int i = 0; i < dataSetoran.length; i++) {
			System.out.printf(
				"Saldo nasabah %d adalah Rp%,d\n",
				i + 1,
				hitungSaldo(dataSetoran[i], 3000)
			);
		}

		System.out.printf(
			"Nasabah dengan saldo terbanyak adalah %d\n",
			nasabahTerbanyak(dataSetoran) + 1
		);
	}
}
