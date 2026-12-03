package com.example.demo3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    
}
