package SpringBasic._17JavaConfigAndAnotation_Autowiring;

import java.awt.Container;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext container  = new AnnotationConfigApplicationContext(javaConfigFile.class);
		student std = (student)   container.getBean("createStuObj");
		std.display();
	}
}
