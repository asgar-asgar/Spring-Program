package SpringBasic._17JavaConfigAndAnotation_Autowiring;


import org.springframework.beans.factory.annotation.Autowired;


public class student {

	String name;
	int roll;
	
	@Autowired
	Address address;
	
	@Autowired
	Subject sub;
	
	
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	
	public void display()
	{
		System.out.println(name);
		System.out.println(roll);
		System.out.println(address);
		System.out.println(sub);
	}
}

