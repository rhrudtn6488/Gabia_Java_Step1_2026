package chapter06;

public class StudentInfo_06 {
	//맴버변수=필드
	int studentID;
	private String studentName;
	int grade;
	String address;
		
	//생성자
	public StudentInfo_06() {
		
	}
	//생성자 오버로딩(studentID,studentName,grade,address)
	//우클릭 -> source -> 밑에서 3번쨰 클릭
	public StudentInfo_06(int studentID, String studentName, int grade, String address) {
		super();
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}
	// 우클릭 -> source -> 4번째 박스 2번쨰 클릭
	public int getStudentID() {
		return studentID;
	}
	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public int getGrade() {
		return grade;
	}
	public void setGrade(int grade) {
		this.grade = grade;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	} 
	
}
