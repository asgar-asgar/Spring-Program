package SpringBasic._16AutoWirirng_in_DI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Driver {
	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_16AutoWirirng_in_DI/applicationContext.xml");
		Address address = (Address) container.getBean("addObj");
		student stdStudent = (student) container.getBean("stuObj");
			
	    stdStudent.display();
	}

}
