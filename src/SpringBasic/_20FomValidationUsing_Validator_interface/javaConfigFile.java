package SpringBasic._20FomValidationUsing_Validator_interface;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class javaConfigFile {

	@Bean("stuObj")
	public student creaStudent()
	{
		student stdStudent = new student();
		
		stdStudent.setName("Name");
		stdStudent.setRoll(3);
		stdStudent.setMob("4353433452");
		
		return stdStudent;
	}
}
