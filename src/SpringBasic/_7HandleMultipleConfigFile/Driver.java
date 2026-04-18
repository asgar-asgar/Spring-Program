package SpringBasic._7HandleMultipleConfigFile;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {	
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(employeeConfigFile.class, studentConfigFile.class);
		student std = (student)  context.getBean("stuObj");
		employee emp = (employee) context.getBean("empObj");
		
		std.display();
		emp.display();		
	}	
}
