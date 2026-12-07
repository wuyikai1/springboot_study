package com.xzit.model;


import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Student {
    private String name;
    private int age;
}
