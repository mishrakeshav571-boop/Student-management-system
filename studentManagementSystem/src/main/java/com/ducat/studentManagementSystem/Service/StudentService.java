package com.ducat.studentManagementSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ducat.studentManagementSystem.Model.Student;
import com.ducat.studentManagementSystem.Repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public String addStudentService(Student student){
         studentRepository.save(student);
         return "Data added sucessfully !";
    }
    public List<Student> getStudentService(){
           return studentRepository.findAll();
    }
    public String updateStudentService(int id,Student updatedStudentData){
      Optional <Student> box=studentRepository.findById(id) ;
      if(box.isPresent()){
       Student oldStudentData=box.get();
       oldStudentData.setName(updatedStudentData.getName());
       oldStudentData.setAge(updatedStudentData.getAge());
       oldStudentData.setEmail(updatedStudentData.getEmail());
       oldStudentData.setCourse(updatedStudentData.getCourse());
       oldStudentData.setAddress(updatedStudentData.getAddress());
       studentRepository.save(oldStudentData);
       return "Updated Sucessfully !";
      }
      return "Id not found";
    }
    public String deleteStudentService(int id){
        Optional <Student> box=studentRepository.findById(id);
        if(box.isPresent()){
            studentRepository.deleteById(id);
            return "Deleted sucessfully !";
        }
        return "Id not found";
    }
}
