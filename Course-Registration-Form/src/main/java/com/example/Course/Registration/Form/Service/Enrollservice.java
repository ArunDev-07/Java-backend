package com.example.Course.Registration.Form.Service;


import com.example.Course.Registration.Form.Model.Enrollment;
import com.example.Course.Registration.Form.Repository.Enrollrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Enrollservice {

    @Autowired
    Enrollrepo repo ;

    public List<Enrollment> getallenroll(){
        return repo.findAll() ;
    }

    public void addenroll( String name , String email , String course_name){
        Enrollment enroll = new Enrollment(name , email , course_name) ;
        repo.save(enroll) ;
    }
}
