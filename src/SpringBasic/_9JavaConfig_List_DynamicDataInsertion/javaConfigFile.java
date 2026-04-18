package SpringBasic._9JavaConfig_List_DynamicDataInsertion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import java.util.List;

@Configuration
@PropertySource("classpath:studentData.properties")
public class javaConfigFile {

    @Value("${student.name}")
    private String name1;

    @Value("${student.marks}")
    private int marks1;


    @Bean("obj")
    public student objCreation()
    {
        student std = new student();

        std.name = name1;
        std.marks = marks1;


        return std;
    }
}