package SpringBasic._18JavaConfigAndAnotationComponentScan_Autowiring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {

	int houseNo;
	String city;
	int pincode;
	
	
	
	public Address(@Value("46") int houseNo,@Value("Bhopal") String city, @Value("462022") int pincode) {
		this.houseNo = houseNo;
		this.city = city;
		this.pincode = pincode;
	}



	@Override
	public String toString() {
		return houseNo + city + pincode;
	}
}