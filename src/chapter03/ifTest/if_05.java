package chapter03.ifTest;

import javax.swing.JOptionPane;

public class if_05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1, num2;
		
		num1=Integer.parseInt(JOptionPane.showInputDialog("값1: "));
		num2=Integer.parseInt(JOptionPane.showInputDialog("값2: "));
		
		if (num1 > num2) {
			System.out.println("num1이 큽니다");
		}
		else if (num1 < num2) {
			System.out.println("num2이 큽니다");
		}
		else if (num1 == num2) {
			System.out.println("두 수가 같습니다");
		}
		else {
			System.out.println("다시 입력해주세요");
		}
	}

}
