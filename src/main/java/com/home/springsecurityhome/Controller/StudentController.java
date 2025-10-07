package com.home.springsecurityhome.Controller;

import com.home.springsecurityhome.Dto.StudentDTO;
import com.home.springsecurityhome.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public String addStudent(@RequestBody StudentDTO dto) {
        return studentService.addStudent(dto);
    }

    @GetMapping
    public Object getAllStudents() {
        return studentService.getAllStudents();
    }
}
