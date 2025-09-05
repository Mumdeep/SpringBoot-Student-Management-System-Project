package com.SpringBootApplicationProject.StudentManagementSystem.Service.Impl;

import com.SpringBootApplicationProject.StudentManagementSystem.Entity.Student;
import com.SpringBootApplicationProject.StudentManagementSystem.Repository.StudentRepository;
import com.SpringBootApplicationProject.StudentManagementSystem.Service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        super();
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
