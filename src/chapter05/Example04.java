package chapter05;

public class Example04 {

	//총점을 구한후 평균을 구하여 평균을 리턴하기
	
	public int calculateAverage(int [] a) {
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum += a[i];
		}
		System.out.println("배열의 총합: "+sum);
		return sum/a.length;
	}
	public static void main(String[] args) {
		
		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);

	}

}
