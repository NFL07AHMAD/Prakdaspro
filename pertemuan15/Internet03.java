import java.util.Scanner;

/**
 * Internet03
 */
public class Internet03 {

	public static double calculateAverage(double[] testResults, int failedCount) {
		int successCount = testResults.length - failedCount;
		double total = 0;

		for (double d : testResults) {
			total += d;
		}

		if (successCount == 0) {
			return 0;
		}

		return total / successCount;
	}

	public static String determineStatus(double averageSuccess) {
		if (averageSuccess < 20) return "NOT ACCEPTABLE";
		else return "ACCEPTABLE";
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double testResults[] = new double[5];
		int failedCount = 0;

		for (int i = 0; i < 5; i++) {
			System.out.print("Test #" + (i + 1) + " : ");
			testResults[i] = sc.nextDouble();
			if (testResults[i] == 0) {
				failedCount++;
			}
		}

		System.out.println("Failed tests: " + failedCount);
		double averageSuccess = calculateAverage(testResults, failedCount);
		System.out.println("Success test average: " + averageSuccess);
		String status = determineStatus(averageSuccess);
		System.out.println("Status: " + status);
		sc.close();
	}
}
