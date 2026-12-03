package com.example.demo3.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.DAO.StudentDAO;
import com.example.demo3.Model.StudentEntity;

@Service

public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student){
        dao.saveStudent(student);
        return student;
    }

     public List<StudentEntity>getAllStud(){
        return dao.getAllStudents();
    }
    
    public StudentEntity getStudById(int id){
        return dao.getStudentById(id);
    }

    public void deleteStudById(int id){
         dao.deleteStudent(id);
    }

    public StudentEntity updateStud(int id, StudentEntity student){
        return dao.updateStudent(id, student);
    }
}
