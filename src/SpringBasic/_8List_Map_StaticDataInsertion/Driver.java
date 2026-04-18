package SpringBasic._8List_Map_StaticDataInsertion;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("/SpringBasic/_8List_Map_StaticDataInsertion/applicationContext.xml");
		student stdsStudent = (student) container.getBean("stuObj");
		stdsStudent.dispaly();
	}

}
