package SpringBasic._20FomValidationUsing_Validator_interface;

import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class studentValidator implements Validator
{

	@Override
	public boolean supports(Class<?> clazz) {
		return student.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		student std = (student) target;
		if(std.getName().equals("") || std.getName().equals(null))
		{
			errors.rejectValue("name", "key_name", "Name is not Valid");
		}
		
		if(std.getRoll()<=0)
		{
			errors.rejectValue("roll", "key_role", "Roll is not valid");	
		}
		
		if(std.getMob().length() < 10 || std.getMob().length() >10)
		{
			errors.rejectValue("mob", "key_mob", "Mobile no is not valid");
		}
		
	}

}
