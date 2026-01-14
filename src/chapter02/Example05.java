package chapter02;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Scanner을 사용하여 두개의 불리언(boolean)변수 isSunny와 isWarm을 입력받아, 날씨가 화창하면서 따뜻한지 여부를
		 * 출력하는 프로그램을 작성하세요. (날씨가 화창하면서 따듯한지에 대한 변수 isNiceWeather 으로 작성하세요.)
		 */

		Scanner scanner = new Scanner(System.in);

        System.out.print("날씨가 화창한가요? (true / false): ");
        boolean isSunny = scanner.nextBoolean();
        System.out.print("날씨가 따뜻한가요? (true / false): ");
        boolean isWarm = scanner.nextBoolean();

        boolean isNiceWeather = isSunny && isWarm;
        System.out.println("날씨가 화창하면서 따뜻한가요? " + isNiceWeather);

	}

}
