package com.bookinfotech.youtube.LearningRESTAPIs.controller;

import com.bookinfotech.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.bookinfotech.youtube.LearningRESTAPIs.dto.StudentDto;
import com.bookinfotech.youtube.LearningRESTAPIs.entity.Student;
import com.bookinfotech.youtube.LearningRESTAPIs.repository.StudentRepository;
import com.bookinfotech.youtube.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentControlller {

    private final StudentService studentService;
//    public StudentControlller( StudentRepository studentRepository) {
//        this.studentRepository=studentRepository;
//    }

    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudents(){
        return ResponseEntity.ok( studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable long id){
        return ResponseEntity.ok(studentService.getStudenBytId(id));      //new StudentDto(4L,"divyanshu","divyanshu@gmail.com","7717784370","patna");
    }
    @PostMapping
    public ResponseEntity<StudentDto>createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id){
        studentService.deletestuentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updasteStudent(@PathVariable long id,@RequestBody AddStudentRequestDto addStudentRequestDto){
        return  ResponseEntity.ok(studentService.updatestudent(id,addStudentRequestDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable long id,@RequestBody Map<String, Object> update){
        return  ResponseEntity.ok(studentService.updatePartialStudent(id,update));
    }


}
