package SpringBasic._3JavaClassConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(JavaConfigFile.class);
		student std = (student)container.getBean("stuObj");
		std.display();
	}
}
