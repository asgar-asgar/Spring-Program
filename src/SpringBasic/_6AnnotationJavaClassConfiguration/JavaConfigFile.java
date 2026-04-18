package SpringBasic._6AnnotationJavaClassConfiguration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
//@ComponentScan("SpringBasic._6AnnotationJavaClassConfiguration")  //we can use it when student in another package 
//@ComponentScan({"in.sp.Bean", "in.sp.Beans2", ......})if there is more than one Object class
//@ComponentScan(basePackages = {"in.sp.Bean", "in.sp.Beans2\", ......"}) mostly used in industry
public class JavaConfigFile {
	
	

}
