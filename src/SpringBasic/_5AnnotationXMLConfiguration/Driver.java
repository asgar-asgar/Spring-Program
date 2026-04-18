package SpringBasic._5AnnotationXMLConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_5AnnotationXMLConfiguration/applicationContext.xml");
        student std = (student) container.getBean("student");
        std.display();
	}
}
