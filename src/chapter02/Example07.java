package chapter02;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
		// 큰지 여부를 출력하는 프로그램을 작성하세요.

		Scanner scan = new Scanner(System.in);
		System.out.print("두개의 숫자 입력: ");
		int num1 = scan.nextInt();
		int num2 = scan.nextInt();
		
		// 관계 연산자
		boolean isGreaterThen=num1>num2; // true or false
		System.out.println("첫번쨰 숫자가 두번쨰 숫자보다 큰가요?" + isGreaterThen);
		System.out.println();
		// 삼항 연산자
		String result = num1 > num2   ? "num1이 같거나 큼" : "num2가 같거나 큼";
		System.out.println(result);
	}

}
