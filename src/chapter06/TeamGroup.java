package chapter06;

public class TeamGroup {
	TeamMember_05[] member=new TeamMember_05[6];
	//int[] arr=new int[6]
	
	//초기화 메서드
	public void init() {
		member[0]=new TeamMember_05("고경수","남");
		member[1]=new TeamMember_05("부팀장","여");
		member[2]=new TeamMember_05("팀원1","남");
		member[3]=new TeamMember_05("팀원2","여");
		member[4]=new TeamMember_05("팀원3","남");
		member[5]=new TeamMember_05("팀원4","남");
		
		member[0].mPhone="010-4680-6489";
	}
	
	//출력
	public void Disp() {
		
		for(int i=0; i<member.length;i++) {
			System.out.print("성명: "+(member[i].getName()));
			System.out.println(" 성별: "+(member[i].getGender()));
		}
	}
}
