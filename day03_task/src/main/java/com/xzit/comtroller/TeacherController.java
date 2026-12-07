package com.xzit.comtroller;

import com.xzit.model.Student;
import com.xzit.model.Teacher;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;


@RestController
@RequestMapping("teacher")
public class TeacherController {

    @Resource
    private Teacher teacher;

    @GetMapping
    public Object testTeacher(){
        List<Student> list = teacher.getStudentList();
        for (Student student : list) {
            Map<String,Integer> map =  student.getMap();
            Set<Map.Entry<String, Integer>> entries = map.entrySet();
            int total=0;
            for (Map.Entry<String, Integer> entry : entries) {
                total += entry.getValue();
            }
            int avg = total/3;
            System.out.println("学生姓名为："+student.getName()+"平均成绩为"+avg);
        }
        return teacher;
    }
}
