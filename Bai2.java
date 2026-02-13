package baitapbuoi8;

import java.util.Scanner;

public class Bai2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên");
		int n = scanner.nextInt();
		kiemTraChanLe(n);
	}
	public static void kiemTraChanLe(int n) {
		if(n%2==0) System.out.println("Số chẵn");
		else System.out.println("Số lẻ");
	}
}
