package com.bookinfotech.youtube.LearningRESTAPIs.service.impl;

import com.bookinfotech.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.bookinfotech.youtube.LearningRESTAPIs.dto.StudentDto;
import com.bookinfotech.youtube.LearningRESTAPIs.entity.Student;
import com.bookinfotech.youtube.LearningRESTAPIs.repository.StudentRepository;
import com.bookinfotech.youtube.LearningRESTAPIs.service.StudentService;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto>getAllStudents(){
        List<Student> students= studentRepository.findAll();
        return (List<StudentDto>) students.stream()
                .map(student -> modelMapper.map(student,StudentDto.class)).toList();
//                        new StudentDto(student.getId(),student.getName(),
//                        student.getEmail(),student.getMobileno(),student.getAddress())).toList();

    }
    @Override
    public StudentDto getStudenBytId(Long id){
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found With ID :" + id));
       return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
       Student newstudent = modelMapper.map(addStudentRequestDto,Student.class);
       Student student = studentRepository.save(newstudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deletestuentById(long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exit by id: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updatestudent(long id, AddStudentRequestDto addStudentRequestDto) {
     Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID: " +id));
     modelMapper.map(addStudentRequestDto,student);
     studentRepository.save(student);
     return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(long id, Map<String, Object> update) {
        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID: " +id));
        update.forEach((field, value)->{
            switch (field){
                case "name" :
                    student.setName((String)value);
                    break;
                case "email" :
                    student.setEmail((String)value);
                    break;
                case "address" :
                    student.setAddress((String)value);
                    break;
                case "mobileno"
                        :student.setMobileno((String)value);
                break;
                default:
                    throw new IllegalArgumentException("Field is not supperted");


            }
                }

                );
        Student saveStudent = studentRepository.save(student);

        return modelMapper.map(saveStudent, StudentDto.class);   // assuming you have mapper
    }
}
