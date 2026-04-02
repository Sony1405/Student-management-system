package com.example.studentapp;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")

public class StudentController {
	
	private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudentEntity> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StudentEntity getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public StudentEntity create(@RequestBody StudentEntity s) {
        return service.create(s);
    }

    @PutMapping("/{id}")
    public StudentEntity update(@PathVariable Long id, @RequestBody StudentEntity s) {
        return service.update(id, s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
