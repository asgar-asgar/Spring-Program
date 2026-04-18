package SpringBasic._14_P_namespaceInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_14_P_namespaceInjection/applicationContext.xml");
		
		student std = (student) container.getBean("stuObj");
		Address add =  (Address) container.getBean("addObj");
		std.display();
	}

}
