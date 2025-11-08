package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class); // using java class for configuration
        // Desktop desk=context.getBean("desktop1",Desktop.class);
        Laptop lap1= context.getBean(Laptop.class);
        Laptop lap2= context.getBean(Laptop.class);
        Student s1= context.getBean(Student.class);
        s1.code();
        int result =s1.getStudentId();
        System.out.println(result);
    }
}
