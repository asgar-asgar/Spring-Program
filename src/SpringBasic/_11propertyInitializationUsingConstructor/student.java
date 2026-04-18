package SpringBasic._11propertyInitializationUsingConstructor;

public class student {
	String name;
	int rollno;
	float marks;
	
	public student(String name, int rollno, float marks)
	{
		this.name = name;
		this.rollno = rollno;
		this.marks = marks;
	}
	
	public student(String name, int rollno)
	{
		this.name = name;
		this.rollno = rollno;
	}
	
	
	
	
	
	
	
	public void display()
	{
		System.out.println("Name: "+name);
		System.out.println("Roll: "+rollno);
		System.out.println("marks: "+marks);
	}	
	
}
