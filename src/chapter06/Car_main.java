package chapter06;

public class Car_main {
	
	public static void main(String[] args) {
		
		Car_04 mycar = new Car_04();
		
		System.out.println("제작회사: "+mycar.company);
		System.out.println("모델명: "+mycar.model);
		System.out.println("색상: "+mycar.color);
		System.out.println("최대속도: "+mycar.maxSpeed);
		System.out.println("현재속도: "+mycar.speed);
		
		mycar.speed=60;
		System.out.println("현재속도: "+mycar.speed);
	}

}
