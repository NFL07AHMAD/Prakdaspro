import java.util.Scanner;

/**
 * RekapLaundry03
 */
public class RekapLaundry03 {

	public static void inputData(int[][] data) {
		data[0] = new int[]{12, 15, 10, 18, 20, 25};
		data[1] = new int[]{20, 28, 22, 15, 30, 35};
		data[2] = new int[]{8, 5, 10, 7, 6, 12};
		data[3] = new int[]{3, 6, 2, 5, 8, 10};
	}

	public static int totalPerLayanan(int[][] data, int idxLayanan) {
		int total = 0;
		for (int i = 0; i < data[idxLayanan].length; i++) {
			total += data[idxLayanan][i];
		}
		return total;
	}

	public static void cucianTertinggi(int[][] data, String[] namaLayanan) {
		int totalTertinggi = data[0][0];
		int indexTertinggi = 0;
		for (int i = 0; i < data.length; i++) {
			int total = 0;
			for (int j = 0; j < data[i].length; j++) {
				total += data[i][j];
			}
			if (total > totalTertinggi) {
				totalTertinggi = total;
				indexTertinggi = i;
			}
		}
		System.out.printf("Total cucian tertinggi adalah %d\n", totalTertinggi);
		System.out.printf("Layanan dgn total tertinggi adalah %s\n", namaLayanan[indexTertinggi]);
	}

	public static int hariTersibuk(int[][] data) {
		int totalTertinggi = 0;
		int indexTertinggi = 0;
		for (int i = 0; i < data[0].length; i++) {
			int total = 0;
			for (int j = 0; j < data.length; j++) {
				total = data[j][i];
			}
			if (total > totalTertinggi) {
				totalTertinggi = total;
				indexTertinggi = i;
			}
		}
		return indexTertinggi;
	}

	public static void pendapatan(int[][] data, int[] tarif, String[] namaLayanan) {
		for (int i = 0; i < data.length; i++) {
			int total = 0;
			for (int j = 0; j < data[i].length; j++) {
				total += data[i][j];
			}
			System.out.printf("Total pendapatan pada layanan %s adalah Rp%,d\n", namaLayanan[i], total * tarif[i]);
		}
	}

	public static void main(String[] args) {
		int[][] dataLaundry = new int[4][6];
		String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jum'at", "Sabtu" };
		String[] jenisCucian = {
			"cuci kering",
			"cuci setrika",
			"setrika saja",
			"express",
		};
		int[] tarif = {
			6000,
			8000,
			5000,
			12000
		};

		inputData(dataLaundry);
		cucianTertinggi(dataLaundry, jenisCucian);
		for (int i = 0; i < jenisCucian.length; i++) {
			System.out.printf("Total berat pada layanan %s adalah %d\n", jenisCucian[i], totalPerLayanan(dataLaundry, i));
		}
		System.out.println("Hari tersibuk berada pada hari " + hari[hariTersibuk(dataLaundry)]);
		pendapatan(dataLaundry, tarif, jenisCucian);
	}
}
