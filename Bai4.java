package baitapbuoi8;

import java.util.Scanner;

public class Bai4 {
	public static void main(String[] args) {
		tinhToan();
	}
	public static void tinhToan() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập lựa chọn phép tính. (1 là + ; 2 là - ; 3 là * ; 4 là /)");
		int luaChon = scanner.nextInt();
		System.out.println("Nhập số nguyên khác 0 thứ nhất");
		int a = scanner.nextInt();
		System.out.println("Nhập số nguyên khác 0 thứ hai");
		int b = scanner.nextInt();
		switch(luaChon) {
			case 1:
				System.out.println("Bạn đã chọn phép cộng");
				System.out.println("Kết quả phép cộng 2 số là: " + (a+b));
				break;
			case 2:
				System.out.println("Bạn đã chọn phép trừ");
				System.out.println("Kết quả phép trừ 2 số là: " + (a-b));
				break;
			case 3:	
				System.out.println("Bạn đã chọn phép nhân");
				System.out.println("Kết quả phép nhân 2 số là: " + (a*b));
				break;
			case 4:
				System.out.println("Bạn đã chọn phép chia");
				System.out.println("Kết quả phép chia 2 số là: " + (a/b));
				break;
			default:
				System.out.println("Lựa chọn không hợp lệ");
		}
	}
}
