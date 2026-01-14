package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		
		//오버로드 생성자
		StudentInfo_06 student = new StudentInfo_06(2003, "고경수", 1, "고양시");
		
		//출력
		System.out.println(student.studentID);
		System.out.println(student.grade);
		System.out.println(student.address);
		System.out.println(student.getStudentName());
		
		//기본생성자
		StudentInfo_06 student2 = new StudentInfo_06();
		student2.setStudentName("고경수");
		System.out.println(student2.getStudentName());
		student2.setAddress("고양시");
		System.out.println(student2.getAddress());
	
	}

}
