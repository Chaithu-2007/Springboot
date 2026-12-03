package com.example.demo3.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo3.Model.StudentEntity;
import com.example.demo3.Service.StudentService;
@CrossOrigin (origins="*")
@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
     
    @GetMapping
    public String name(){
        return "chaithuu";
    }

    @PostMapping("/students")
    public StudentEntity addStudent(@RequestBody StudentEntity student){
            return service.addStudent(student);
    }

    @GetMapping ("/getstud")
    public List<StudentEntity>getStud(){
        return service.getAllStud();
    }

    @GetMapping ("/getid/{id}")
    public StudentEntity getbyid(@PathVariable int id){
        return service.getStudById(id);
    }

    @DeleteMapping ("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
    
        //try{
        service.deleteStudById(id);
        return "deleted successfully";
        //}
        //catch (Exception e) {
          //  return "Error";
       // }
    }

    @PutMapping ("/update/{id}")
    public StudentEntity updateStud(@PathVariable int id,@RequestBody StudentEntity student){
        return service.updateStud(id,student);
    }
}
