package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
    //private int studentId=1;
    @Value("21") // this way is better because we can use another file with diff. values to inject here, and it will not be hardcoded!
    private int studentId;
    private int studentName;

    // @Autowired : field injection
    // @Qualifier("laptop") = to tell which beans implementation we want to link here
    private Computer com;  // it's null right now : FIX: use autowiring concept in appConfig to link student and any instance of computer!

    public Student() {
        System.out.println("Student object created");
    }
    public void code(){
        System.out.println("Student is coding...");
        com.compile();
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getStudentName() {
        return studentName;
    }

    public void setStudentName(int studentName) {
        this.studentName = studentName;
    }



    public Computer getCom() {
        return com;
    }
    @Autowired // setter injection
    public void setCom(Computer com) {
        this.com = com;
    }


}
