package chapter05;

import java.util.Scanner;

public class FuncTest_06 {
	
	public static String EduStep(int edu) {//가 매개변수
		String step="";
				
		switch (edu) {
		case 1: {
			step="초급";
			break;
		}
		case 2: {
			step="중급";
			break;
		}
		case 3: {
			step="상급";
			break;
		}
		default:
			System.out.println("숫자를 잘못 입력하셨습니다.");
			step="";
			break;
		}
		return step;
	}
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.print("숫자를 입력해주세요: ");
		int number = Integer.parseInt(scan.nextLine());
		String step = EduStep(number);// 실제 값이 들어있는 매개변수
		if (step != "") {
			System.out.println("현재 수업 단계는 "+step+"단계입니다.");
		}
	}
}
