package baitapbuoi8;

import java.util.Scanner;

public class Bai3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số a");
		double a = scanner.nextDouble();
		System.out.println("Nhập số b");
		double b = scanner.nextDouble();
		System.out.println("Nhập số c");
		double c = scanner.nextDouble();
		System.out.println("Tổng 3 số là: " + tinhTong(a, b, c));
	}
	public static double tinhTong(double a, double b, double c) {
		return a + b + c;
	}
}
