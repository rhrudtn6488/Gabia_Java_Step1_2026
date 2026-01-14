package chapter03.forTest;

public class For02 {

	public static void main(String[] args) {
		System.out.println("==1부터 100까지의 합을 출력===");
		
		int i; //인덱스
		int sum=0;
		for (i=0; i<=100; ++i) {
			sum += i;
			
		}
		System.out.println();
		System.out.println("1부터 100까지의 합: "+sum);

	}

}
