package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 1;
    private String name = "Spring Boot";
    private String dateOfCompletion = "2026-01-01";

    public String toString() {
        return id + " " + name + " " + dateOfCompletion;
    }
}
