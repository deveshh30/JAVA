package com.example.demo.service;

import com.example.demo.Exception.DuplicateResourceException;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.dto.*;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public CreateStudentResDTO create(CreateStudentReqDTO req) {
        if (repo.existsByEmail(req.email())) {
            throw new DuplicateResourceException(
                    "Student with email " + req.email() + " already exists."
            );
        }

        Student s = new Student();

        s.setName(req.name());
        s.setEmail(req.email());
        s.setAge(req.age());

        return toRes(repo.save(s));
    }

    public List<CreateStudentResDTO> getAll() {
        return repo.findByDeletedIsFalse().stream().map(this::toRes).toList();
    }
    public CreateStudentResDTO getById(Long id) {
        Student s = repo.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
        return toRes(s);
    }

    public StudentUpdateRes update(Long id, StudentUpdateReq req) {

        Student s = repo.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found: " + id));

        if (req.email() != null &&
                !req.email().equals(s.getEmail()) &&
                repo.existsByEmail(req.email())) {

            throw new DuplicateResourceException(
                    "Student with email " + req.email() + " already exists."
            );
        }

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

    public void deleteStudentSoftly(Long id){
        Student studentToBeDeleted = repo.findByIdAndDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student with id "+ id + " not found"));

        studentToBeDeleted.setDeleted(true);
        repo.save(studentToBeDeleted);
    }

    public RestoreStudentResDTO restore(Long id){
        int rowUpdate = repo.restoreByID(id);

        if (rowUpdate == 0 ){
          throw new ResourceNotFoundException(
                  "Student not found with id : " + id
          );
        }

        Student student = repo.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id
                ));

        return new RestoreStudentResDTO(
                student.getId(),
                student.getName(),
                "Student restored successfully"
        );
    }

    private CreateStudentResDTO toRes(Student s) {

        return new CreateStudentResDTO(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }

    private StudentUpdateRes toUpdateRes(Student s) {
        return new StudentUpdateRes(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }

    private boolean emailExists(Student s) {
        return repo.existsByEmail(s.getEmail());
    }
}