package chapter03.ifTest;

import javax.swing.JOptionPane;

public class if_03 {

	public static void main(String[] args) {
		
		char grade=0;
		int jumsu;
		
		jumsu = Integer.parseInt(JOptionPane.showInputDialog("Java 점수"));
		
		
		//#1
		if(jumsu > 100) {
			System.out.println("없는 점수입니다");
		}
		
		else if(jumsu >= 90) {
			grade = 'A';
			System.out.println("성적은 A 입니다");
		}
		else if(jumsu >= 80) {
			System.out.println("성적은 B 입니다");
		}
		else if(jumsu >= 70) {
			System.out.println("성적은 C 입니다");
		}
		else if(jumsu >= 60) {
			System.out.println("성적은 D 입니다");
		}
		else {
			System.out.println("성적은 F 입니다");
			
		}
		
		//#2
		if(jumsu > 100) {
			System.out.println("없는 점수입니다");
		}
		
		else if(jumsu >= 90) {
			grade = 'A';
		}
		else if(jumsu >= 80) {
			grade = 'B';
		}
		else if(jumsu >= 70) {
			grade = 'C';
		}
		else if(jumsu >= 60) {
			grade = 'D';
		}
		else {
			grade = 'F';
			
		}

		System.out.println("성적은 "+grade+" 입니다");
	}

}
