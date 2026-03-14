package com.college;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        System.out.println("========== XML CONFIG - AUTOWIRING DEMO ==========");

        Student student = context.getBean(Student.class);

        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID     : " + student.getId());
        System.out.println("Name           : " + student.getName());
        System.out.println("Gender         : " + student.getGender());

        System.out.println("\n--- Certification Details (Autowired) ---");
        System.out.println("Cert ID        : " + student.getCertification().getId());
        System.out.println("Cert Name      : " + student.getCertification().getName());
        System.out.println("Date Completed : " + student.getCertification().getDateOfCompletion());

        System.out.println("\n--- Full Object ---");
        System.out.println(student);

        System.out.println("\n========== XML AUTOWIRING COMPLETED ==========");

        ((ClassPathXmlApplicationContext) context).close();
    }
}
