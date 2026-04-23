package SpringBasic._18JavaConfigAndAnotationComponentScan_Autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class student {

	String name;
	int roll;
	Address address;
	
	
	public student(@Value("Asgar") String name, @Value("30") int roll, Address address) {
		this.name = name;
		this.roll = roll;
		this.address = address;
	}



	public void display()
	{
		System.out.println(name);
		System.out.println(roll);
		System.out.println(address);
	}
}
