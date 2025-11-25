package myjavaprograms;

import java.util.Scanner;

public class efe {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		boolean sart = true;
		do {
			printMenu();
			int choice = input.nextInt();
			switch (choice) {
			case 0:
				sart = false;
				break;
			case 1:
				System.out.print("Give a radius for calculate your circle area: ");
				double radius = input.nextDouble();
				System.out.println("Your area is: " + circleArea(radius));
				System.out.println("-----------------------------------------------------------------------");
				break;
			case 2:
				System.out.print("Give width and length for calculate your rectangle area: ");
				System.out.print("Width: ");
				double width = input.nextDouble();
				System.out.print("Length: ");
				double length = input.nextDouble();
				System.out.println("Your area is:" + rectangleArea(width, length));
				System.out.println("-----------------------------------------------------------------------");
				break;
			case 3:
				System.out.println("Give base and length for calculate your triangle area ");
				System.out.print("Base: ");
				double base = input.nextDouble();
				System.out.print("Length: ");
				double height = input.nextDouble();
				System.out.println("Your area is:" + triangleArea(base, height));
				System.out.println("-----------------------------------------------------------------------");
				break;
			default:
				System.out.println("Lütfen istenen sayılardan girin!");

			}
		}

		while (sart == false);

	}

	public static double circleArea(double radius) {
		double area = radius * radius * Math.PI;
		return area;
	}

	public static double rectangleArea(double width, double length) {
		double rect = width * length;
		return rect;
	}

	public static double triangleArea(double base, double height) {
		double area = base * height / 2;
		return area;
	}

	public static void printMenu() {
		System.out.println("1.Circle: ");
		System.out.println("2.Rectangle: ");
		System.out.println("3.Triangle: ");
		System.out.println("0.Exit: ");
		System.out.print("Select a number for calculate area: ");
	}

}
