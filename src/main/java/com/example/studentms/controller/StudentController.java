package com.example.studentms.controller;

import com.example.studentms.model.StudentModel;
import com.example.studentms.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;
    public StudentController(StudentService service) {
        this.service = service;
    }

    //create
    @PostMapping("/addStudent")
    public StudentModel addStudent(@RequestBody StudentModel student){
        return service.addStudent(student);
    }

    //display students
    @GetMapping("/students")
    public List<StudentModel> getStudents(){
        return service.getStudents();
    }

    //update
    @PutMapping("/update/{id}")
    public StudentModel updateStudent(@PathVariable String id,@RequestBody StudentModel student){
        return service.updateStudent(id, student);
    }

    //delete
    @DeleteMapping("/delete/{id}")
        public void deleteStudent(@PathVariable String id){
            service.deleteStudent(id);
        }
}
