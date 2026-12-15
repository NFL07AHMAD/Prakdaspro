import java.util.Scanner;

/**
 * Pegawai_3
 */
public class Pegawai_3 {

	public static int findMaxHours(int[] workHoursPerEmployee) {
		int max = workHoursPerEmployee[0];
		for (int i = 1; i < workHoursPerEmployee.length; i++) {
			if (workHoursPerEmployee[i] > max) {
				max = workHoursPerEmployee[i];
			}
		}
		return max;
	}

	static String determineOvertimeStatus(int totalHours) {
		if (totalHours > 40) {
			return "OVERTIME";
		} else {
			return "NO OVERTIME";
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Scanner input = new Scanner(System.in);
		System.out.print("Insert employees count: ");
		int employeeCount = sc.nextInt();
		int[][] workHourPerEmployee = new int[employeeCount][5];
		int[] dayTotal = new int[5];
		int totalHours = 0;

		for (int e = 0; e < employeeCount; e++) {
			System.out.print("Input name: ");
			String name = sc.nextLine();
			for (int d = 0; d < 5; d++) {
				int h = 0;
				while (true) {
					System.out.print("Working hour for day " + (d + 1) + ": ");
					h = sc.nextInt();
					if (h < 0 || h > 12) {
						System.out.println("Invalid hours!");
					} else {
						break;
					}
				}
				workHourPerEmployee[e][d] = h;
				totalHours += h;
				dayTotal[d] += h;
			}

			System.out.println("Total hours: " + totalHours);
			int maxHour = findMaxHours(workHourPerEmployee[e]);
			String status = determineOvertimeStatus(totalHours);
			System.out.println("Max hour: " + maxHour);
			System.out.println("Overtime status: " + status);
		}

		for (int d = 0; d < 5; d++) {
			System.out.println(
				"Total work hours of day " + (d + 1) + ": " + dayTotal[d]
			);
		}

		int max = dayTotal[0];
		int idxMax = 0;
		for (int i = 1; i < dayTotal.length; i++) {
			if (dayTotal[i] > max) {
				max = dayTotal[i];
				idxMax = i;
			}
		}
		System.out.println(
			"Max hourse from all employees: " + max + ", at day " + (idxMax + 1)
		);
	}
}
