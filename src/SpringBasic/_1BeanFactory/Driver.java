package SpringBasic._1BeanFactory;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;


public class Driver {
	public static void main(String[] args) {
Resource resouce = new ClassPathResource("/SpringBasic/_1BeanFactory/applicationContext.xml");
		
		BeanFactory container = new XmlBeanFactory(resouce);
		
		student st = (student) container.getBean("stuObj");
		st.display();
	}
}
