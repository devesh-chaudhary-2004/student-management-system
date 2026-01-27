package com.example.studentms.service;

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
    public StudentModel addStudent(StudentModel student){
        return repo.save(student);
    }

    // display students
    public List<StudentModel> getStudents(){
        return repo.findAll();
    }

    //update
    public StudentModel updateStudent(String id,StudentModel student){
        StudentModel existingStudent = repo.findById(id)
        .orElseThrow(() -> new RuntimeException("No Student found"));

        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());

        return repo.save(existingStudent);
    }

    //delete
    public void deleteStudent(String id){
        repo.deleteById(id);
    }
}
