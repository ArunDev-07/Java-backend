package com.example.Course.Registration.Form.Controller;

import com.example.Course.Registration.Form.Model.Course;
import com.example.Course.Registration.Form.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("http://localhost:5500")
@RestController
public class CourseController {
    @Autowired
    CourseService service ;

    @GetMapping("/courses")
    public List<Course> getcourses(){
        return  service.getallcourses() ;
    }
    @PostMapping("/add/courses")
    public void addcourse(@RequestParam("course_id") int course_id , @RequestParam("course_name")  String course_name , @RequestParam("duration_in_weeks") int duration_in_weeks, @RequestParam("trainer") String trainer){
         service.addcourses(course_id , course_name , duration_in_weeks , trainer) ;
    }
    @PutMapping("/update/courses")
    public void updatecourse(@RequestBody Course course){
        service.updatecourse(course) ;
    }
 }
