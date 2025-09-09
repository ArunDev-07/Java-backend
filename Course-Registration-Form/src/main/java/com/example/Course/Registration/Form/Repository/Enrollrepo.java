package com.example.Course.Registration.Form.Repository;

import com.example.Course.Registration.Form.Model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface Enrollrepo extends JpaRepository<Enrollment, Integer> {

}
