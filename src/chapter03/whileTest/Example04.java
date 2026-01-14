package chapter03.whileTest;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		boolean run = true;
		int balance = 0;
		int money = 0;
		int out;
		Scanner scan = new Scanner(System.in);
		
		while (run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			int a = Integer.parseInt(scan.nextLine());
			
			if (a == 1) {
				System.out.print("예금액> ");
				balance = Integer.parseInt(scan.nextLine());
				money += balance;
			}
			else if(a == 2) {
				System.out.print("출금액> ");
				out = Integer.parseInt(scan.nextLine());
				money -= out;
			}
			else if(a == 3) {
				System.out.println("잔고> "+money);
			}
			else if(a == 4) {
				System.out.println("프로그램을 종료합니다");
				run = false;
			}
			else {
				System.out.println("숫자를 잘못입력하셨씁니다");
			}
		}
	}

}