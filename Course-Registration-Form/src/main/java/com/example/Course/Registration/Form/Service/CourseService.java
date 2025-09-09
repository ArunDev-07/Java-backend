package com.example.Course.Registration.Form.Service;


import com.example.Course.Registration.Form.Model.Course;
import com.example.Course.Registration.Form.Repository.Courserepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    Courserepo courserepo ;

    public List<Course> getallcourses(){
        return courserepo.findAll() ;
    }
    public void addcourses(int course_id , String course_name ,  int duration_in_weeks ,String trainer ){
      Course course = new Course(course_id , course_name , duration_in_weeks , trainer) ;
      courserepo.save(course) ;
    }
    public void updatecourse(Course course){
        courserepo.save(course);
    }
}

