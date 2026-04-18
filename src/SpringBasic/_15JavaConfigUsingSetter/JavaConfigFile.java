package SpringBasic._15JavaConfigUsingSetter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfigFile {

	@Bean("stuObj")
	public student createObj()
	{
		student stdStudent = new student() ;
		stdStudent.setName("Asgar");
		stdStudent.setRoll(39);
		stdStudent.setAddress(creAddress());
		
		return stdStudent;
	}
	
	@Bean("addObj")
	public Address creAddress()
	{
		Address address = new Address();
		address.setHouseNo(46);
		address.setCity("Bhopal");
		address.setPincode(462022);
		
		return address;
		
	}
}
