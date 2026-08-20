package com.ducat.studentManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ducat.studentManagementSystem.Model.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>{
    
}
