package SpringBasic._15JavaConfigUsingSetter;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfigFile.class);
		student stdStudent = context.getBean("stuObj", student.class);
		Address address = context.getBean("addObj", Address.class);
		stdStudent.display();
	}
}
