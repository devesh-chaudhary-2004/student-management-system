package com.example.studentms.service;

import com.example.studentms.dto.StudentRequestDto;
import com.example.studentms.dto.StudentResponseDto;
import com.example.studentms.exception.StudentNotFoundException;
import com.example.studentms.model.StudentModel;
import com.example.studentms.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // create
//

    public StudentResponseDto addStudent(StudentRequestDto dto){
        StudentModel student = new StudentModel();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());

        StudentModel saved = repo.save(student);

        return new StudentResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getAge(),
                saved.getEmail()
        );
    }

    // display students
//    public List<StudentModel> getStudents(){
//        return repo.findAll();
//    }
    public List<StudentResponseDto> getStudents(){

        return repo.findAll()
                .stream()
                .map(s -> new StudentResponseDto(
                        s.getId(),
                        s.getName(),
                        s.getAge(),
                        s.getEmail()
                )).toList();
    }

    //update
//    public StudentModel updateStudent(String id,StudentModel student){
//        StudentModel existingStudent = repo.findById(id)
//        .orElseThrow(() -> new RuntimeException("No Student found"));
//
//        existingStudent.setName(student.getName());
//        existingStudent.setAge(student.getAge());
//        existingStudent.setEmail(student.getEmail());
//
//        return repo.save(existingStudent);
//    }


    public StudentResponseDto updateStudent(String id, StudentRequestDto dto) {

        StudentModel existingStudent = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found"));

        existingStudent.setName(dto.getName());
        existingStudent.setAge(dto.getAge());
        existingStudent.setEmail(dto.getEmail());

        StudentModel updated = repo.save(existingStudent);

        return new StudentResponseDto(
                updated.getId(),
                updated.getName(),
                updated.getAge(),
                updated.getEmail()
        );
    }


    //delete
    public void deleteStudent(String id){
        if(!repo.existsById(id)){
            throw new StudentNotFoundException("Student not found");
        }
        repo.deleteById(id);
    }
}
