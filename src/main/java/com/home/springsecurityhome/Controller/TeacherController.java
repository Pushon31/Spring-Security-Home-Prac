package com.home.springsecurityhome.Controller;

import com.home.springsecurityhome.Dto.TeacherDTO;
import com.home.springsecurityhome.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @PostMapping("/add")
    public String addTeacher(@RequestBody TeacherDTO dto) {
        return teacherService.addTeacher(dto);
    }

    @GetMapping
    public Object getAllTeachers() {
        return teacherService.getAllTeachers();
    }
}
