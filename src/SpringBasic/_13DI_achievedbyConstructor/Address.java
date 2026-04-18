package SpringBasic._13DI_achievedbyConstructor;

public class Address {

	int houseNo;
	String city;
	int pincode;
	
	
	
	public Address(int houseNo, String city, int pincode) {
		this.houseNo = houseNo;
		this.city = city;
		this.pincode = pincode;
	}





	@Override
	public String toString() {
		
		return houseNo+" " + city+" " + pincode;
	}
	
}