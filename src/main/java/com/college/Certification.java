package com.college;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        id = 101;
        name = "Java Programming";
        dateOfCompletion = "2026";
    }

    public String toString() {
        return "Certification [id=" + id + ", name=" + name +
               ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}