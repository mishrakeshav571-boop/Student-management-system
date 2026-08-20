
package com.ducat.studentManagementSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ducat.studentManagementSystem.Model.Student;
import com.ducat.studentManagementSystem.Service.StudentService;
@RestController
public class StudentController {
private StudentService studentService;

public StudentController(StudentService studentService) {
    this.studentService = studentService;
}
@PostMapping("/add-student")
public String addStudentController(@RequestBody Student student){
    studentService.addStudentService(student);
    return "Data added !";
}
@GetMapping("/get-student")
public List<Student> getStudentController(){
     return studentService.getStudentService();
}
@PutMapping("/update-student/{id}")
public String updateStudentController(@PathVariable int id ,@RequestBody Student updatedData){
    studentService.updateStudentService(id, updatedData);
    return "Updated Sucessfully !";
}
@DeleteMapping("/delete-student/{id}")
public String deleteStudentController(@PathVariable int id){
    studentService.deleteStudentService(id);
    return "Deleted sucessfully";
}
}
