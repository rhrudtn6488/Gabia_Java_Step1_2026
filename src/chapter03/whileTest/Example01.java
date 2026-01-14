package chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* 사용자가 "no"를 입력하기 전까지 
		계속해서 메시지를 입력받고, 출력하는 프로그램을 만들어보세요.
		(do-while사용)*/
		Scanner sc = new Scanner(System.in);
		System.out.print("메시지를 입력하세요: ");
		System.out.print("종료하려면 no를 입력하세요: ");
		
		String inputString;
		
		do {

			inputString = sc.next();{
				System.out.println(inputString);
			}
		}while(!inputString.equals("no"));
		
		System.out.println();
		System.out.println("프로그램을 종료합니다");
	}

}
