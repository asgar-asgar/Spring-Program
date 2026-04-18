package SpringBasic._3JavaClassConfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfigFile {
	
	@Bean("stuObj")
	public student createObj()
	{
		student std = new student();
		
		std.setName("Asgar");
		std.setRoll("77");
		
		return std;
	}

}
