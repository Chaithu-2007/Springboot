package com.example.demo3.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo3.Model.StudentEntity;
import com.example.demo3.Repository.StudentRepository;

@Component
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }
    //insert a new row
    public void saveStudent(StudentEntity student) {
        repository.save(student);
    }
    //reading all stydents
    public List<StudentEntity>getAllStudents(){
        return repository.findAll();
    }
    //reading data by id
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    
    //delete data by id
    public void deleteStudent(int id){
         repository.deleteById(id);
    }

    //update
    public StudentEntity updateStudent(int id,StudentEntity student){
        StudentEntity oldData=repository.findById(id).orElseThrow();
        oldData.setName(student.getName());
        oldData.setDepartment(student.getDepartment());
        oldData.setAge(student.getAge());

        return repository.save(oldData);
    }
}
