package com.credo.platform.institution.service;

import com.credo.platform.common.exceptions.ResourceAlreadyExistsException;
import com.credo.platform.common.exceptions.ResourceNotFoundException;
import com.credo.platform.institution.entity.Student;
import com.credo.platform.institution.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student enroll(Student student) {
        if (studentRepository.existsByRollNumber(student.getRollNumber())) {
            throw new ResourceAlreadyExistsException("Student already enrolled");
        }
        return studentRepository.save(student);
    }

    public Student getByRoll(String rollNumber) {
        return studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }
}
