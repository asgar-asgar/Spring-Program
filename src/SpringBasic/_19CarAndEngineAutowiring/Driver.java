package SpringBasic._19CarAndEngineAutowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(javaConfigFile.class);
		Car car = (Car) context.getBean("createCarObj");
		car.display();
		
	}
}
