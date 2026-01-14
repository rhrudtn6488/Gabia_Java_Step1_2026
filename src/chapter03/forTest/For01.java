package chapter03.forTest;

public class For01 {

	public static void main(String[] args) {
		// 1 ~ 10 까지의 합
		int sum =0;
		//sum = sum+2;
		//sum+=2;
		/*
		int i; //인덱스 변수
		System.out.println("1부터 10까지의 수 출력");
		for (i=0; i<10; i++) {
			sum = sum+1;
			System.out.println(sum + "");
		}
		*/
		
		System.out.println();
		System.out.println("-----------------------");
		
		int k;
		for(k=0; k<=10; ++k) {
			System.out.println((k+1) + " ");
		}
		
		
		System.out.println();
		System.out.println("-----------------------");
		
		int j;
		int hap=0;
		
		for(j=0; j<=10; ++j) {
			hap+=j;	//hap=hap+j;
			System.out.println("Current j:"+j+", hap:"+hap);
			
		}
		System.out.println("1부터 10까지의 합: "+hap);
		
		
	}

}
