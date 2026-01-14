package chapter06;

import java.util.Scanner;


public class CanMain_09 {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int money = 0;
		
		//음료 준비
		Vending ven = new Vending();
		//음료 준비 완료
		ven.init();
		
		//돈 투입
		System.out.print("투입할 돈을 입력해주세요: ");
		money = Integer.parseInt(scan.nextLine());
		//사용 가능한 음료만 출력
		ven.showCans(money);
		System.out.println("------------------------------");
		
		//선택한 음료만 출력
		System.out.print("음료를 선택해주세요: ");
		String b = scan.nextLine();
		ven.outcan(b);
	}

}
