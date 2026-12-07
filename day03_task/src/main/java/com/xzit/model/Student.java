package com.xzit.model;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.Map;


@Data
public class Student {
    private String name;
    private int age;
    private String gender;
    private Map<String,Integer> map;
}
