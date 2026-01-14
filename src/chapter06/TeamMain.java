package chapter06;

public class TeamMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TeamGroup team = new TeamGroup();
		
		team.init();
		team.Disp();
		
		System.out.println();
		TeamMember_05 t = new TeamMember_05();
		
		t.setName("고경수");
		System.out.println("팀장이름: "+t.getName());
		t.setmPhone("010-4680-6489");
		System.out.println("전화번호: "+t.getmPhone());
	
	
	}

}
