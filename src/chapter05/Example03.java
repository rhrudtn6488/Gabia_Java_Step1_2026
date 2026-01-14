package chapter05;

public class Example03 {

	public static int findMax(int[] arr) {
		int max = 0;

		/*
		 * for (int i = 0; i < arr.length; i++) {
		
			if(max<arr[i]) {
				max=arr[i];
				}
				}
		 */	
			
		
		for(int a:arr) {
			if(max<a) {
				max=a;	
			}
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] numbers = {1,2,3,4,5};
		int maxnum=findMax(numbers);
		System.out.println("최대값: "+maxnum);
		
	}

}
