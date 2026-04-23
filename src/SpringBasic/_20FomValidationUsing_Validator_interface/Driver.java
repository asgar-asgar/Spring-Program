package SpringBasic._20FomValidationUsing_Validator_interface;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.validation.DataBinder;
import org.springframework.validation.ObjectError;

public class Driver {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(javaConfigFile.class);
		student stdStudent = (student) context.getBean("stuObj");
		
		
		DataBinder dataBinder = new DataBinder(stdStudent);
		dataBinder.addValidators(new studentValidator());
		dataBinder.validate();
		
		List<ObjectError> list =  dataBinder.getBindingResult().getAllErrors();		
		
		
		if(list.isEmpty())
		{
			stdStudent.display();
		}
		else {
			for(ObjectError oe: list)
			{
				System.out.println(oe.getDefaultMessage());
			}
		}
	}
}
