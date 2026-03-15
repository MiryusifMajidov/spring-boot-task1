package com.example.demo;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Demo2Application {

    public static void main(String[] args) {

        SpringApplication.run(Demo2Application.class, args);
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Task 1
        StudentService studentService = context.getBean("studentService", StudentService.class);
        studentService.display();

        // Task 2
        Student student = context.getBean("student", Student.class);
        System.out.println("Student adı: " + student.getName());

        context.close();
    }

}
