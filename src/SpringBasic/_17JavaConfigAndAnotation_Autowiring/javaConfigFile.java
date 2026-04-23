package SpringBasic._17JavaConfigAndAnotation_Autowiring;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class javaConfigFile {
	
	
	@Bean
	public Address createaddObj()
	{
		Address add = new Address();
		add.setHouseNo(32);
		add.setCity("Bhopal");
		add.setPincode(462022);
		
		return add;
	}
	
	
	@Bean
	public Subject creabsubObj()
	{
		Subject subject = new Subject();
		List<String> list = new ArrayList<String>();
		list.add("c");
		list.add("c++");
		list.add("java");
		
		subject.setSubject(list);
		
		return subject;

	}
	
	

	@Bean
	public student createStuObj()
	{
		student stdStudent = new student();
		stdStudent.setName("Asgar");
		stdStudent.setRoll(39);
	
		return stdStudent;
	}
	
	
}
