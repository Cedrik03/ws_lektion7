package org.example.ws_lekiton_7.services;

import org.example.ws_lekiton_7.model.Student;
import org.example.ws_lekiton_7.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void printStudentById(Long id) {
        Optional<Student> student = studentRepository.findStudentById(id);

        if (student.isPresent()) {
            System.out.println("Student: " + student.get().getFirstName() + " " + student.get().getLastName());
        } else {
            System.out.println("Student med ID " + id + " finns inte.");
        }
    }
}
