package SpringBasic._9JavaConfig_List_DynamicDataInsertion;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.objenesis.strategy.StdInstantiatorStrategy;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(javaConfigFile.class);
		student stdStudent = container.getBean("obj", student.class);
		stdStudent.display();
		
	}
}
