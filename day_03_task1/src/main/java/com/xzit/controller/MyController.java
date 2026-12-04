package com.xzit.controller;


import com.xzit.model.Student;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.Name;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/stu")
@Api(value = "学生类接口")
public class MyController {

    @GetMapping
    @ApiOperation("查询全部学生")
    public Object list(){
        List<Student> lists = new ArrayList<>();
        lists.add(new Student(1,"张三",11,"男"));
        lists.add(new Student(2,"李四",22,"男"));
        lists.add(new Student(3,"王五",13,"男"));
        lists.add(new Student(4,"赵六",41,"男"));
        return lists;
    }
}
