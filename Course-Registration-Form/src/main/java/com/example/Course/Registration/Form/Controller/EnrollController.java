package com.example.Course.Registration.Form.Controller;


import com.example.Course.Registration.Form.Model.Enrollment;
import com.example.Course.Registration.Form.Service.Enrollservice;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("http://localhost:5173")
@RestController
public class EnrollController {

    @Autowired
    Enrollservice service ;
     @GetMapping("/enrollments")
    public List<Enrollment> getallenroll() {
        return service.getallenroll();
    }
    @PostMapping("/course/addenrollment")
    public String addenroll( @RequestParam("name") String name ,@RequestParam("email") String email , @RequestParam("course_name")  String course_name){
          service.addenroll(name,email,course_name);
          return "Congratulations" + " "  + name + " " +"Your Enrollment for " +  " " + course_name  + " " +" has been successfully completed" ;
    }
}
