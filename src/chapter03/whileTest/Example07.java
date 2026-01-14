package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		String a="";
		String b="";
		int totalPrice = 0;
		int Price = 0;
		int dessertPrice = 0;
		String emoji ="";
		
		while (run) {
            System.out.println("1. 커피주문 2. 디저트 주문 3. 영수증 출력 4. 종료");
            System.out.print("선택>>");
            choice = Integer.parseInt(scan.nextLine());
            
            /*if(choice == 1) { //커피주문
            	System.out.println("주문 수량: ");
            	count = Integer.parseInt(scan.nextLine());
            }*/
            switch (choice) {
			case 1: {
				System.out.print("주문 수량: ");
            	count = Integer.parseInt(scan.nextLine());
            	System.out.print("온도 선택 (1.HOT) / 2.ICE): ");
            	temperature = Integer.parseInt(scan.nextLine());
            	System.out.print("사이즈 (1.Regular / 2.Large): ");
            	size = Integer.parseInt(scan.nextLine());
        		if (temperature == 1) {
        			a = "HOT";
        		}
        		else if(temperature == 2) {
        			a = "ICE";
        		}
        		else {
        			System.out.println("없는 번호입니다");
        			continue;
        		}
        		if (size == 1) {
        			b = "Regular";
        			for (int i=1; i<= count; i++ ) {
        				Price = 4500;
        			}
        		}
        		else if(size == 2) {
        			b = "Large";
        			for (int i=1; i<= count; i++ ) {
        				Price = 5000;
               		}
        		}
        		else {
        			System.out.println("없는 번호입니다");
        			continue;
        		}
        		for (int i=1; i<= count; i++ ) {
            		System.out.println(i+". "+a+"아메리카노 ("+b+") - "+Price+"원");
            		totalPrice += Price;
           		}
        		System.out.println("총 금액"+totalPrice);
			}
			case 2:{
				System.out.print("주문 수량: ");
            	count = Integer.parseInt(scan.nextLine());
            	System.out.print("디저트 종류(케이크/쿠키/마카롱): ");
            	menu = scan.nextLine();
            	if(menu.equals("케이크")) {
            		Price = 6000;
            		emoji = "🍰";
            	}
            	else if(menu.equals("쿠키")){
            		Price = 1500;
            		emoji = "🍪";
            	}
            	else if(menu.equals("마카롱")){
            		Price = 2500;
            		emoji = "🧁";
            	}
            	else {
            		System.out.println("없는메뉴입니다\n");
            	}
            	
            	for(int i = 1; i<=count; i++) {
            		System.out.println((i) + ". "+emoji+" "+menu+" - "+ Price );
            	}
            	totalPrice = Price * count;
            	
            	if(count >= 3) {
            		int discount = (int)(totalPrice * 0.1); //10%할인
            		System.out.println("3개 이상 구매 할인! -"+discount+"원");
            		totalPrice -= discount;
            	}
            	System.out.println("총 금액: " + totalPrice + "원\n");
            	
				break;
			}
			case 3:{
				System.out.println("\n╔═════════════════════════════════════════╗");
                System.out.println("║            📜 영 수 증 📜            	  ║");
                System.out.println("╠═════════════════════════════════════════╣");
                System.out.println("║  스마트 카페에서 구매해주셔서        	          ║");
                System.out.println("║  감사합니다!                               ║");
                System.out.println("╚═════════════════════════════════════════╝\n");
				break;
			}
			case 4:{
				System.out.println("프로그램을 종료합니다");
				run = false;
				break;
			}
			default:
				System.out.println("번호를 다시 선택해주세요");
            }
		}
	}

}
