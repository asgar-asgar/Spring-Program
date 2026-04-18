package SpringBasic._2ApplicationContext;

public class student {
	String name;
	int rollno;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	
	public void display()
	{
		System.out.println("Name: "+name);
		System.out.println("Roll: "+rollno);
	}
	
}
