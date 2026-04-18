package SpringBasic._7HandleMultipleConfigFile;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class employeeConfigFile {
	
	@Bean("empObj")
	public employee createObj()
	{
		employee emp = new employee();
		
		emp.setMarks(34);
		emp.setName("Asgar");
		
		return emp;
	}

}
