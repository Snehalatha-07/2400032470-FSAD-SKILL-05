package com.college;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("========== ANNOTATION CONFIG - AUTOWIRING DEMO ==========");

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

        System.out.println("\n========== ANNOTATION AUTOWIRING COMPLETED ==========");

        ((AnnotationConfigApplicationContext) context).close();
    }
}
