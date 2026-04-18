package SpringBasic._13DI_achievedbyConstructor;


public class student {
	
	String name;
	int roll;
	Address address;
	
	
	public student(String name, int roll, Address address) {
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
