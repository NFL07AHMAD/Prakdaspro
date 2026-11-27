import java.util.Scanner;

public class CuboidCalculator03 {

	public static int calculateArea(int length, int width) {
		int area = length * width;
		return area;
	}

	public static int calculateVolume(int height, int a, int b) {
		int volume = calculateArea(a, b) * height;
		return volume;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int length, width, height, area, volume;

		System.out.println("Enter the length");
		length = sc.nextInt();

		System.out.println("Enter the width");
		width = sc.nextInt();

		System.out.println("Enter the height");
		height = sc.nextInt();

		area = calculateArea(length, width);
		System.out.println("The area of the rectangle is " + area);
		volume = calculateVolume(height, length, width);
		System.out.println("The volume of the cuboid " + volume);

		sc.close();
	}
}
