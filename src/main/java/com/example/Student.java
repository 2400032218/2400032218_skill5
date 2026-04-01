package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "John";
    private int gender = 1;

    @Autowired
    private Certification certification;

    public void display() {
        System.out.println(id + " " + name + " " + gender);
        System.out.println(certification);
    }
}
