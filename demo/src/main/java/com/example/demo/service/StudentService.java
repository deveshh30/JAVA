package com.example.demo.service;

import com.example.demo.dto.StudentReq;
import com.example.demo.dto.StudentRes;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentRes create(StudentReq req) {
        Student s = new Student();
        s.setName(req.name());
        s.setEmail(req.email());
        s.setAge(req.age());
        return toRes(repo.save(s));
    }

    public List<StudentRes> getAll() {
        return repo.findAll().stream().map(this::toRes).toList();
    }

    public StudentRes getById(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        return toRes(s);
    }

    public StudentRes update(Long id, StudentReq req) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        s.setName(req.name());
        s.setEmail(req.email());
        s.setAge(req.age());
        return toRes(repo.save(s));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    private StudentRes toRes(Student s) {
        return new StudentRes(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }
}