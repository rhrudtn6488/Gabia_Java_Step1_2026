package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		while (true) {
			System.out.print("Java 교과목 점수 입력 : ");
			int score = scan.nextInt();
			
			if (score < 0 || score > 100) {
				System.out.println("0~100까지의 점수만 입력 가능");
			}
			else if (score >= 60) {
				System.out.println("합격");
				break;
			}
			else {
				System.out.println("불합격");
			}
		}
		System.out.println("종료");
	}

}
