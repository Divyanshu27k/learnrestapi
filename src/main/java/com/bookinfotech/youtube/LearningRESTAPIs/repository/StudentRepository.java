package com.bookinfotech.youtube.LearningRESTAPIs.repository;

import com.bookinfotech.youtube.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
