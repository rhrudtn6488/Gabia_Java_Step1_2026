package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		
		//기본생성자를 이용한 student1 객체 생성
		Student_07 student1 = new Student_07();
		student1.studentName=("고경수1");
		student1.address=("고양시");
		student1.showStydentInfo();
		//생성자를 이용한 이름 주소 초기화 student2
		Student_07 student2 = new Student_07("고경수2", "고양시");
		//출력(showStudentUnfo)
		student2.showStydentInfo();
		//getter/setter를 이용한 초기화 student3
		Student_07 student3 = new Student_07();
		student3.setStudentName("고경수3");
		student3.setAddress("고양시");
		//출력(showStudentInfo)
		student3.showStydentInfo();
		//getStudentName / getAdderss
		System.out.println(student3.getStudentName());
		System.out.println(student3.getAddress());
	}

}
