package chapter04;

public class EnhancedForLoop_10 {

	public static void main(String[] args) {

		int numbers[] = {10, 20, 30, 40, 50 };
		
		//EnhancedFor
		for(int i=0; i<numbers.length;i++) {
			System.out.print(numbers[i]+" ");
		}
		System.out.println();
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		for(int i=0; i<num.length;i++) {
			sum +=num[i];
			System.out.print(num[i]+" ");
		}

		System.out.println();
		System.out.println(sum);
	}

}
