/**
 * Assignment2
 */
public class Assignment2 {

	static double diskon(double harga, int tahapan) {
		if (tahapan <= 0) {
			return harga;
		}

		double hasil = diskon(harga, tahapan - 1) * 0.9;

		System.out.println("Harga setelah tahap " + tahapan + " : " + hasil);

		return hasil;
	}

	public static void main(String[] args) {
		diskon(100000, 3);
	}
}
