package com.example.Course.Registration.Form.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Course {
    @Id
    private int course_id ;
    private String course_name ;
    private int duration_in_weeks ;
    private String trainer ;


}
