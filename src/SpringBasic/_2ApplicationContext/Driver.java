package SpringBasic._2ApplicationContext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_2ApplicationContext/applicationContext.xml");
		student std = (student)container.getBean("stuObj");
		std.display();
	}
	
}
