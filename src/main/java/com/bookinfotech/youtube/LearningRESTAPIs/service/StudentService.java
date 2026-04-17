package com.bookinfotech.youtube.LearningRESTAPIs.service;

import com.bookinfotech.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.bookinfotech.youtube.LearningRESTAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudenBytId(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deletestuentById(long id);

    StudentDto updatestudent(long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(long id, Map<String, Object> update);
}
