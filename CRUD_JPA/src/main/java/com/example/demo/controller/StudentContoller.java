package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/Student")

public class StudentContoller {

    private StudentServices studentServices;


    public StudentContoller(StudentServices studentServices)
    {
        this.studentServices=studentServices;
    }

    @PostMapping("/create")
    public Student createstd(@RequestBody Student std)
    {
        Student stud=studentServices.createStud(std);
        return stud;
    }
    @GetMapping("/getById/{id}")
     public Student getStudent(@PathVariable long id,Student stud)
     {
         Student std=studentServices.getDetails(id);
         return std;
     }

     @GetMapping("/getAll")
    public List<Student> Getalletaiils()
     {
         List<Student> stud=studentServices.getAllD();
         return stud;
     }

     //update
    @PutMapping("/update/{id}")
    public Student update(@RequestBody Student stud,@PathVariable long id)
    {
        return studentServices.updateStud(stud,id);
    }


    //delete
    @DeleteMapping("/Delete/{id}")
    public String delete(@PathVariable long id)
    {
        studentServices.delStud(id);
        return "Record deleted successfully";
    }
}
