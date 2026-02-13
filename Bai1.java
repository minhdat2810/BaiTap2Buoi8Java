package baitapbuoi8;

import java.util.Scanner;

public class Bai1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập vào số a");
		double a = scanner.nextDouble();
		System.out.println("Nhập vào số b");
		double b = scanner.nextDouble();
		System.out.println("Nhập vào số c");
		double c = scanner.nextDouble();
		System.out.println("Số lớn nhất trong 3 số là: " + timMax(a, b, c));
	}
	public static double timMax(double a, double b, double c) {
		double max =a;
		if(b>max) max = b;
		if(c>max) max = c;
		return max;
	}
}
