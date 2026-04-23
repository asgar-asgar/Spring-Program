package SpringBasic._19CarAndEngineAutowiring;

public class Engine {

	String engineString ;

	public String getModelString() {
		return engineString;
	}

	public void setModelString(String modelString) {
		this.engineString = modelString;
	}
	
	
	public void engineStarts() {
		System.out.println(engineString+" engine is started");
	}
}
