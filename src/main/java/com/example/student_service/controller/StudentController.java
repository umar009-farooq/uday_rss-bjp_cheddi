package com.example.student_service.controller;

import com.example.student_service.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    @PostMapping("/add")
    public void addStudent(@RequestBody Student student){
        student.setId(UUID.randomUUID().toString());
        students.add(student);
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return students;
    }
    @PutMapping("/update/{studentId}")
    public ResponseEntity<?> updateStudent(@PathVariable String studentId, @RequestBody Student student1) {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                student.setName(student1.getName());
                student.setRollNo(student1.getRollNo());
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Student Present with this id "+ studentId);
    }

    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam String id){
        for(Student student:students){
            if(Objects.equals(student.getId(), id)){
                students.remove(student);
                return "Student with id " + id +" is removed";
            }
        }
        return "No Student Found with that id";
    }
}
