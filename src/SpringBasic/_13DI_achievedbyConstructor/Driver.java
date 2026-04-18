package SpringBasic._13DI_achievedbyConstructor;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_13DI_achievedbyConstructor/applicationContext.xml");
		Address address =(Address) container.getBean("addObj");
		student stdStudent  =(student) container.getBean("stuObj");
		stdStudent.display();
		
	}
}
