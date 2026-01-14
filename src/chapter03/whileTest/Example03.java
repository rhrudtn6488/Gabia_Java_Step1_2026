package chapter03.whileTest;

import java.util.Scanner;

public class Example03 {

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
			//nextLine()으로 받으면 엔터로 발생되는 줄을 무시
			int a = Integer.parseInt(scan.nextLine());
			//nextInt()로 받으면 정수만 menuNum에 입력되고 엔터를 입력하는 순간 할줄이 버퍼에 담김
			//이후 scan.nextLine()를 사용하면 버퍼의 한줄을 가져와서 에러 발생
			switch (a) {
			case 1: {
				System.out.print("예금액> ");
				balance = Integer.parseInt(scan.nextLine());
				money += balance;
				break;
			}
			case 2: {
				System.out.print("출금액> ");
				out = Integer.parseInt(scan.nextLine());
				money -= out;
				break;
			}
			case 3: {
				System.out.println("잔고> ");
				System.out.println(money);
				break;
			}
			case 4: {
				System.out.println("프로그램 종료");
				run = false;
				break;
			}
			default: {
				System.out.println("번호를 다시 선택해주세요");
			}
			}

		}
	}

}
