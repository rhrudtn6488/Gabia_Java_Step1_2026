package chapter06;

public class StdInfo {
	
	//맴버변수=필드
	public String studentName;
	public int grade;
	public int money;
	
	//생성자
	
	
	//생성자 오버로딩(studentName, money)
	public StdInfo(String studentName, int money) {
		this.studentName = studentName;
		this.money = money;
	}
	
	public void takeBus(Bus bus) {
		bus.take(1400); //버스회사 수입
		this.money -= 1400; //학생지출
	}
	public void takeSubway(Subway subway) {
		subway.take(1800); // 버스회사 수입
		this.money -= 1800; // 학생지출
	}
	
	//잔액
	public void showinfo() {
		System.out.println(studentName+"\t"+money);
	}
}
