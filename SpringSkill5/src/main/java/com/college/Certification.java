package com.college;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {

    @Value("1")
    private int id;

    @Value("Full Stack Application Development")
    private String name;

    @Value("2024-03-15")
    private String dateOfCompletion;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfCompletion() { return dateOfCompletion; }
    public void setDateOfCompletion(String dateOfCompletion) { this.dateOfCompletion = dateOfCompletion; }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
               ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
