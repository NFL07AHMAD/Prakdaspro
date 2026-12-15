import java.util.Scanner;

/**
 * Assignment1
 */
public class Assignment1 {

	static int sumOddRecursive(int n) {
		if (n <= 1) {
			System.out.print(1);
			return 1;
		} else {
			return n * 2 - 1 + sumOddRecursive(n - 1);
		}
	}

	static int sumOddIterative(int n) {
		int sum = 1;
		System.out.print("1 + ");
		for (int i = 1; i < n; i++) {
			sum += 2;
			System.out.print(sum + " + ");
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Masukkan jumlah bilangan: ");
		int n = sc.nextInt();
	}
}
