package com.home.springsecurityhome.Service;

import com.home.springsecurityhome.Dto.StudentDTO;
import com.home.springsecurityhome.Entity.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public String addStudent(StudentDTO dto) {
        Student s = new Student();
        s.setId((long) (students.size() + 1));
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        students.add(s);
        return "Student added successfully!";
    }

    public List<Student> getAllStudents() {
        return students;
    }
}
