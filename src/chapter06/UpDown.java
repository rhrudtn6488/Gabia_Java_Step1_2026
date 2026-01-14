package chapter06;

public class UpDown {
	private int num;
	
	public UpDown() {
		num = (int)(Math.random() * 50 )+ 1;
	}
	
	public boolean show(int sum) {
			if(num<sum) {
				System.out.println("Down");
			}
			else if(num>sum) {
				System.out.println("Up");
			}
			else{
				System.out.println("정답입니다");
				return true;
			}
			return false;
	}
}
