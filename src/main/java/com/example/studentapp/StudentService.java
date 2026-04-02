package com.example.studentapp;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
	private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo; // repo ni store chesthundi
    }
    
 // Get all students
    public List<StudentEntity> getAll() {
        return repo.findAll();
    }

    // Get student by ID
    public StudentEntity getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Create student
    public StudentEntity create(StudentEntity s) {
        return repo.save(s);
    }

    // Update student
    public StudentEntity update(Long id, StudentEntity s) {
    	StudentEntity existing = repo.findById(id).orElse(null);
        if(existing != null) {	
            existing.setName(s.getName());
            existing.setEmail(s.getEmail());
            existing.setPhone(s.getPhone());
            return repo.save(existing);
        }
        return null;
    }

    // Delete student
    public void delete(Long id) {
        repo.deleteById(id);
    }

}
