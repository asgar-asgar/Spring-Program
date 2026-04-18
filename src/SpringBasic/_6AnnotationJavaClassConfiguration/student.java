package SpringBasic._6AnnotationJavaClassConfiguration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class student {
	
	@Value("Asgar")
	String name;
	
	@Value("34")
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
