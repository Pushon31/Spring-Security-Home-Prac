package com.home.springsecurityhome.Service;

import com.home.springsecurityhome.Dto.TeacherDTO;
import com.home.springsecurityhome.Entity.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeacherService {
    private final List<Teacher> teachers = new ArrayList<>();

    public String addTeacher(TeacherDTO dto) {
        Teacher t = new Teacher();
        t.setId((long) (teachers.size() + 1));
        t.setName(dto.getName());
        t.setSubject(dto.getSubject());
        teachers.add(t);
        return "Teacher added successfully!";
    }

    public List<Teacher> getAllTeachers() {
        return teachers;
    }
}
