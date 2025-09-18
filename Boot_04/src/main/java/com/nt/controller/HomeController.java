package com.nt.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Entitis.Student;
import com.nt.Service.Student_Service;

@RestController
public class HomeController {

	@Autowired
	Student_Service Ss;
	
	@PostMapping("/Hello")
	public String AddStudent( @Valid  @RequestBody List<Student>students) {
 
		 Ss.AddStudent(students);
		return "Add Data";
		
	}
	

	@PutMapping("/Hello/update/id/{id}")
	public String AddStudent( @RequestBody Student st,@PathVariable int id) {
		
		 Ss.UpdateStudent(st,id);
		return "Update";
		
	}
	
	@DeleteMapping("/Hello/id/{id}")
	public String AddStudent(@PathVariable int id) {
		
		 Ss.DeleteStudent(id);
		return "Delete Student";
		
	}
	@GetMapping("/Hello/All")
	public List<Student> AddStudent() {
		List<Student>  list=Ss.SelectAllStudent();
		 return list;
	
		
	}
	
	@GetMapping("/Hello/{id}")
	public Student SelectByStudent( @PathVariable int id) {
		Student  list=Ss.SelectByIdStudent(id);
		 return list;
	
		
	}
	
//	@GetMapping("/Hello/{name}/{id}")
//	public Student SelectByIdStudentbayname(@PathVariable String name, @PathVariable int id) {
//		Student  list=Ss.SelectByIdStudentbayname(id,name);
//		 return list;		
//	}
	
	
	
	@GetMapping("/Hello/{name}/{id}")
	public Student SelectByIdStudentbayname1(@PathVariable String name, @PathVariable int id) {
		Student  list=Ss.SelectByIdStudentByname(id,name);
		 return list;		
	}
}
