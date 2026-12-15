import java.util.Scanner;

/**
 * StudentGrade
 */
public class StudentGrade {

	public static double calculateFinalGrade(double[] grades) {
		double totalAssignmentGrade = 0;
		for (int i = 3; i < 8; i++) {
			totalAssignmentGrade += grades[i];
		}

		double quiz = grades[0] * 0.35;
		double midterm = grades[1] * 0.15;
		double finalExam = grades[2] + 0.3;
		totalAssignmentGrade *= 0.2;

		return quiz + midterm + finalExam + totalAssignmentGrade;
	}

	public static boolean determineStatus(double finalGrade) {
		if (finalGrade > 50) {
			return true;
		} else {
			return false;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);

		System.out.print("Masukkan jumlah mahasiswa: ");
		int n = sc.nextInt();
		double[][] grades = new double[n][8];
		String[] names = new String[n];
		int numberPassed = 0;
		int numberFailed = 0;

		for (int i = 0; i < n; i++) {
			System.out.print("Masukkan nama mahasiswa-" + (i + 1) + ": ");
			names[i] = sc1.nextLine();

			for (int j = 0; j < grades[0].length; j++) {
				while (true) {
					double temp;
					switch (j) {
						case 0:
							System.out.print("Masukkan nilai kuis: ");
							temp = sc.nextDouble();
							break;
						case 1:
							System.out.print("Masukkan nilai UTS: ");
							temp = sc.nextDouble();
							break;
						case 2:
							System.out.print("Masukkan nilai UAS: ");
							temp = sc.nextDouble();
							break;
						default:
							System.out.print("Masukkan nilai tugas " + (j - 2) + ": ");
							temp = sc.nextDouble();
							break;
					}
					if (temp < 0 || temp > 100) {
						System.out.println("Nilai invalid!");
					} else {
						grades[i][j] = temp;
						break;
					}
				}
			}
		}

		for (int i = 0; i < names.length; i++) {
			if (determineStatus(calculateFinalGrade(grades[i]))) {
				numberPassed++;
				System.out.println("PASSED");
			} else {
				numberFailed++;
				System.out.println("FAILED");
			}
			System.out.println(calculateFinalGrade(grades[i]));
		}

		System.out.println("Jumlah mahasiswa adalah " + n);
		System.out.println("Jumlah mahasiswa lulus " + numberPassed);
		System.out.println("Jumlah mahasiswa gagal " + numberFailed);
	}
}
