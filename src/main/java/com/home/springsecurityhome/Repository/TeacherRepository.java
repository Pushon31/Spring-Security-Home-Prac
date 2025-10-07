package com.home.springsecurityhome.Repository;

import com.home.springsecurityhome.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Student,Long> {
}
