package com.example.demo.service;

import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.dto.StudentReqDTO;
import com.example.demo.dto.StudentResDTO;
import com.example.demo.dto.StudentUpdateReq;
import com.example.demo.dto.StudentUpdateRes;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentResDTO create(StudentReqDTO req) {
        Student s = new Student();
        s.setName(req.name());
        s.setEmail(req.email());
        s.setAge(req.age());
        return toRes(repo.save(s));
    }

    public List<StudentResDTO> getAll() {
        return repo.findAll().stream().map(this::toRes).toList();
    }

    public StudentResDTO getById(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
        return toRes(s);
    }

    public StudentUpdateRes update(Long id, StudentUpdateReq req) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        if (req.name() != null) {
            s.setName(req.name());
        }
        if (req.email() != null) {
            s.setEmail(req.email());
        }
        if (req.age() != null) {
            s.setAge(req.age());
        }
        return toUpdateRes(repo.save(s));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    private StudentResDTO toRes(Student s) {

        return new StudentResDTO(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }

    private StudentUpdateRes toUpdateRes(Student s) {
        return new StudentUpdateRes(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }
}