package chapter01;

public class BinaryTest_06 {

	public static void main(String[] args) {

		// 정수와 실수중 크기가 같다면 정밀한 타입으로 자동 형변환
		int aVal = 10;
		float bVal = 10.5123123f;

		// int result1 = aVal + bVal ;
		// 정수와 실수중 크기가 같다면 정밀한 타입으로 자동 형변환
		// 타입확인
		System.out.println(((Object) (aVal + bVal)).getClass().getName());
		float result2 = aVal + bVal;
		System.out.println("bVal : " + result2);

	}

}