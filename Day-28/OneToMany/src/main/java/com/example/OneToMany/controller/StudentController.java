package com.example.OneToMany.controller;

import com.example.OneToMany.entity.Student;
import com.example.OneToMany.entity.Teacher;
import com.example.OneToMany.repository.StudentRepository;
import com.example.OneToMany.repository.TeacherRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public StudentController(StudentRepository studentRepository,
                             TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    @PostMapping("/{teacherId}")
    public Student saveStudent(@PathVariable Long teacherId,
                               @RequestBody Student student) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        student.setTeacher(teacher);

        return studentRepository.save(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}