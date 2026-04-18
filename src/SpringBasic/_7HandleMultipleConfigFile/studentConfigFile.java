package SpringBasic._7HandleMultipleConfigFile;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.objenesis.strategy.StdInstantiatorStrategy;

@Configuration
public class studentConfigFile {

	@Bean("stuObj")
	public student createObj() {
		student std = new student();
		std.setMarks(94);
		std.setName("asgar");
		
		return std;
	}
}
