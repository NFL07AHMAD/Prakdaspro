import java.util.Scanner;

/**
 * Tugas203
 */
public class Tugas203 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String[] menu = {
			"Nasi Goreng",
			"Mie Goreng",
			"Roti Bakar",
			"Kentang Goreng",
			"Teh Tarik",
			"Cappucino",
			"Chocolate Ice",
		};
		int[] harga = { 15000, 13000, 10000, 12000, 8000, 18000, 20000 };

		boolean ditemukan = false;
		int j = 0;

		System.out.print("Masukkan jumlah pesanan: ");
		int n = sc.nextInt();
		sc.nextLine();
		String[] pesanan = new String[n];
		int total = 0;

		while (j < n) {
			System.out.print("Apa menu yang dipilih: ");
			String cari = sc.nextLine();
			for (int i = 0; i < harga.length; i++) {
				if (menu[i].equalsIgnoreCase(cari)) {
					ditemukan = true;
					System.out.printf("%s harganya %,d", menu[i], harga[i]);
					System.out.println();
					pesanan[j] = menu[i];
					total += harga[i];
					j++;
					break;
				}
			}
			if (ditemukan == false) {
				System.out.println(cari + " Tidak ada di menu, coba lagi!");
				ditemukan = false;
			}
		}
		System.out.println("Berikut pesanan anda:");
		for (String string : pesanan) {
			System.out.println("- " + string);
		}
		System.out.printf("Total harga: %,d", total);
		sc.close();
	}
}
