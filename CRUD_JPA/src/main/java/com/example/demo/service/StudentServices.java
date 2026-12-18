package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentServices {
    private StudentRepo studRp;

    public  StudentServices (StudentRepo studRp)
    {
        this.studRp=studRp;
    }

    public Student createStud(Student std)
    {
       Student stud=studRp.save(std);
        return stud;
    }

    public Student getDetails(long id)
    {
        Student stud=studRp.findById(id).orElse(null);
        return stud;
    }


    public List<Student> getAllD() {
       List<Student> stud=studRp.findAll();
       return  stud;

    }

     public  String delStud(long id)
     {
         Student del=studRp.findById(id).orElse(null);
         studRp.delete(del);
         return "Record deleted sucessfully";

     }

    public Student updateStud(Student stud,long id) {
        Student student =studRp.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));;

        student.setName(stud.getName());
        student.setRollNo(stud.getRollNo());
        student.setEmail(stud.getEmail());
        student.setCourse(stud.getCourse());

        return studRp.save(stud);

    }
}
