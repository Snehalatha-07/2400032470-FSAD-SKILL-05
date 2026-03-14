package com.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("101")
    private int id;

    @Value("Snehalatha")
    private String name;

    @Value("Female")
    private String gender;

    @Autowired
    private Certification certification;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Certification getCertification() { return certification; }
    public void setCertification(Certification certification) { this.certification = certification; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name +
               ", gender=" + gender + ", certification=" + certification + "]";
    }
}
