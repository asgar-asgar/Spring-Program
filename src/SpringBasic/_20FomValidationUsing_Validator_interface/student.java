package SpringBasic._20FomValidationUsing_Validator_interface;

public class student {

	String name;
	int roll;
	String mob;
	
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

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public void display() {
		System.out.println(name);
		System.out.println(roll);
		System.out.println(mob);
	}
	
	

	
	
}
