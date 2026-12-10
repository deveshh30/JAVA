package com.example.demo.controller;

import com.example.demo.dto.StudentReq;
import com.example.demo.dto.StudentRes;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<StudentRes> create(@Valid @RequestBody StudentReq req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<StudentRes> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StudentRes getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public StudentRes update(@PathVariable Long id , @Valid @RequestBody StudentReq req){
        return service.update(id , req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
