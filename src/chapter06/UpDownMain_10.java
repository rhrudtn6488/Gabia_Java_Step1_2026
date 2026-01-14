package chapter06;

import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		int select;
		int a = 0;
		boolean c;
		// 객체생성
		UpDown updown = new UpDown();
		Scanner scan = new Scanner(System.in);

		while (true) {
			System.out.print("숫자를 입력해주세요(1~50): ");
			select = scan.nextInt();
			c = updown.show(select);
			a++;
			if (c == true) {
				break;
			}
		}
		System.out.println(a + "회 만에 정답!!");
	}

}
