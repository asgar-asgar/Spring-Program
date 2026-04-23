package SpringBasic._18JavaConfigAndAnotationComponentScan_Autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

public static void main(String[] args) {
	ApplicationContext container = new AnnotationConfigApplicationContext(javaConfigFile.class);
	student stdStudent = container.getBean(student.class);
	stdStudent.display();
}	
}
