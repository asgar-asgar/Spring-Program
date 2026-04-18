package SpringBasic._4_AnnotationConfiguration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component("stuObj")
public class student {
	
	@Value("Asgar")
	String name;
	
	@Value("39")
	String roll;
	
	public void display()
	{
		  System.out.println("Name: "+name);
	      System.out.println("Roll no: "+roll);
	}
}
