package com.example.student_service.service;

import com.example.student_service.entity.Student;
import com.example.student_service.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        Student save = studentRepository.save(student);
        return save;
    }
}
