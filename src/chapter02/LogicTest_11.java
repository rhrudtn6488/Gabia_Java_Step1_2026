package chapter02;

public class LogicTest_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 10;
		int num2 = 20;
		
		
		System.out.println("----------AND----------");
		boolean flag1=(num1>10)&&(num2>20);
		System.out.println("false && false : "+flag1);
		
		boolean flag2=(num1>10)&&(num2>0);
		System.out.println("false && True : "+flag2);
		
		boolean flag3=(num1>0)&&(num2>20);
		System.out.println("True && false : "+flag3);

		boolean flag4=(num1>0)&&(num2>0);
		System.out.println("True && True : "+flag4);
		
		System.out.println("----------OR----------");
		boolean flag5=(num1>10)||(num2>20);
		System.out.println("false && false : "+flag5);
		
		boolean flag6=(num1>10)||(num2>0);
		System.out.println("false && True : "+flag6);
		
		boolean flag7=(num1>0)||(num2>20);
		System.out.println("True && false : "+flag7);

		boolean flag8=(num1>0)||(num2>0);
		System.out.println("True && True : "+flag8);
		
		
		// num1과 num2가 같다 또는 같지 않다 
		
		boolean flag9 = (num1 == num2);
		System.out.println(flag9);
		
		boolean flag10 = (num1 != num2);
		System.out.println(flag10);
		
		
	}

}
