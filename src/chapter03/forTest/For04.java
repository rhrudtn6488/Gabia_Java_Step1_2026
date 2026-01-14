package chapter03.forTest;

public class For04 {

	public static void main(String[] args) {
		System.out.println("===0부터 100까지의 수중 홀수의 합을 출력===");
		
		int num;
		int total = 0;
		
		
		for(num = 1; num <= 100; num++) {
			if(num % 2 == 0) {
				continue; //그냥 가세요(무시)
			}
		System.out.println(num+"");
		total+=num; //total=total+num;
		}
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합:" +total);
		
		
		/*for (num = 1; num <= 100; num+=2 ) {
			total += num;
			System.out.println(num);
		}
		System.out.println(total);
		*/
		
		
		System.out.println("-------------------------------------");
		
		int n;
		int sum = 0;
		for(n = 1; n <= 100; n+=2) {
			System.out.println(n+" ");
			
			sum+=n;
		}
		
		System.out.println("0부터 100까지의 수중 홀수의 합: "+sum);
		System.out.println("-------------------------------------");
		
		
		int n2;
		int hap=0;
		for(n2 = 1; n2 <= 100; n2++) {
			if(n2 % 2 == 1) {
				hap+=n2;
			}
		System.out.println(n2+"");
		}
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합:" +hap);
	}

}
