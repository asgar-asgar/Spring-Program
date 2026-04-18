package SpringBasic._4_AnnotationConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext();
		container.register(student.class);
		container.refresh();
		
		student std = (student)container.getBean("stuObj");
		std.display();
	
		}

}
