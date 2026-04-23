package SpringBasic._19CarAndEngineAutowiring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class javaConfigFile {

	@Bean
	public Engine createEngineObj()
	{
		Engine engine = new Engine();
		engine.setModelString("V6");
		return engine;
}
	
	@Bean
	public Car createCarObj()
	{
		Car car = new Car();
		car.setNameString("BMW M6");
		
		return car;
	}	
}
