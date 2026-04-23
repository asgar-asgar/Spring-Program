package SpringBasic._19CarAndEngineAutowiring;


import org.springframework.beans.factory.annotation.Autowired;

public class Car {

	String modelString;
	@Autowired
	Engine engine;

	public String getNameString() {
		return modelString;
	}

	public void setNameString(String nameString) {
		this.modelString = nameString;
	}
	
	
	public void display() {
		
		engine.engineStarts();
		System.out.println("Now "+ modelString + " is starts");
		
	}
	
}
