package com.xzit.controller;


import com.xzit.model.Student;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
@Api(tags = {"学生管理"})
public class StudentController {

    @GetMapping()
    @ApiOperation(value = "显示全部学生数据")
    public Object list(){
        List<Student> lists = new ArrayList<>();
        lists.add(new Student(1,"张三",11,"男"));
        lists.add(new Student(2,"李四",22,"男"));
        lists.add(new Student(3,"王五",13,"男"));
        lists.add(new Student(4,"赵六",41,"男"));
        return lists;
    }

    @GetMapping("/{id}")
    @ApiOperation("按给定id查询学生信息")
    public Object selectById(@PathVariable int id){
        Student student = new Student(id, "王某", 23, "男");
        return student;
    }

    @DeleteMapping("/{id}")
    @ApiOperation("按给定id删除学生信息")
    public Object deleteById(@PathVariable int id){
        return "已经删除给定id为"+id+"的学生信息";
    }

    @PostMapping
    @ApiOperation("保存学生")
    public Object saveStu(@ApiParam(name = "student",value = "学生对象" ) @RequestBody Student student){
        return student;

    }
}
