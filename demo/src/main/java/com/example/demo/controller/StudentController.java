package com.example.demo.controller;

import com.example.demo.dto.CreateStudentReqDTO;
import com.example.demo.dto.CreateStudentResDTO;
import com.example.demo.dto.StudentUpdateReq;
import com.example.demo.dto.StudentUpdateRes;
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
    public ResponseEntity<CreateStudentResDTO> create(@Valid @RequestBody CreateStudentReqDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<CreateStudentResDTO> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public CreateStudentResDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public StudentUpdateRes update(@PathVariable Long id, @Valid @RequestBody StudentUpdateReq req){
        return service.update(id , req);
    }

    @PatchMapping("/{id}")
    public StudentUpdateRes partialUpdate(@PathVariable Long id, @Valid @RequestBody StudentUpdateReq req){
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<Void> deleteStudentSoftly(@RequestParam Long id) {
        service.deleteStudentSoftly(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/restore")
    public ResponseEntity<Void> restore(@PathVariable Long id) {

        service.restore(id);

        return ResponseEntity.noContent().build();
    }

}
