package SpringBasic._11propertyInitializationUsingConstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_11propertyInitializationUsingConstructor/applicationContext.xml");
		student std12 =  (student) container.getBean("stuObj");
		std12.display();		
	}

}
