package com.example.studentms.service;

import com.example.studentms.model.StudentModel;
import com.example.studentms.repository.StudentRepository;
import org.springframework.stereotype.Service;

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
}
