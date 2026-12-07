package com.xzit.controller;

import com.xzit.model.Teacher;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("teacher")
@RestController
public class TeacherController {

    @Resource
    private Teacher teacher;

    @GetMapping
    public Object getTeacher(){
        return teacher;
    }

}
