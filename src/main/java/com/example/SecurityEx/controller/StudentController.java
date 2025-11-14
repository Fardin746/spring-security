package com.example.SecurityEx.controller;

import com.example.SecurityEx.entity.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>(
            List.of(new Student(1,"Navin",60),
                    new Student(2,"Fardin",55)
            )
    );

    @GetMapping("/csrf-token")
    public Object getcsrfToken(HttpServletRequest request){
        return request.getParameter("_csrf");
    }

    @GetMapping("/student")
    public List<Student> getStudent(){
        return students;
    }

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
