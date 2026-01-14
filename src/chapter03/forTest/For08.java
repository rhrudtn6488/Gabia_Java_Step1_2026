package chapter03.forTest;

public class For08 {

	public static void main(String[] args) {
		
		
		for(int i=2; i<=9; i++) {
			System.out.print("["+i+"단]" + "\t");
			
		}
		
		for(int i=1; i<=9; i++) {
			System.out.println();
			for(int j=2; j<=9; j++) {
				System.out.print(j+"x"+i+"="+j*i+"\t");
				
			}
		}
	}

}
