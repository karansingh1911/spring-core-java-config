package org.example.config;

import org.example.Computer;
import org.example.Desktop;
import org.example.Laptop;
import org.example.Student;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("org.example") // means scan this package and look out for the @Component to create beans and map them
public class AppConfig {


//    @Bean //(name = "desktop1")
//    public Desktop desktop(){  // default bean name = methodName , beanType is method type
//        return new Desktop();
//    }
//
//
//    // creating one bean of type laptop for 2 different objects in app.java file ; prototype implementation
//    @Bean
////    @Scope("prototype")
//    public Laptop laptop(){  // ⬇️
//        return new Laptop();
//    }
//
//
//    @Bean
//    public Student student(@Qualifier("laptop") Computer com){
//        // @Qualifier <-> ref= "" from xml : since there are two beans laptop and desktop and spring will get confused which one to pick
//        // alternate way is to use @Primary above either laptop or the desktop bean
//        Student s= new Student();
//        s.setStudentId(1); // setter injection
//        s.setCom(com); // sprig will look in IOC container for any bean which is instance like laptop ⬆️
//        return s;
//    }

}
