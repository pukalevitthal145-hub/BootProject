package com.nt.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Entitis.Student;
import com.nt.Repostry.Student_Repostry;

@Service
public class Student_Service {

	@Autowired
	Student_Repostry Sr;

	public void AddStudent(List<Student> students) {
		
		Sr.saveAll( students);
		
	}


	public void UpdateStudent(Student st, int id) {
		if(Sr.existsById(id)) {
			st.setId(id);
			Sr.save(st);
		}
	}

	public void DeleteStudent(int id) {
		// TODO Auto-generated method stub
		
		Sr.deleteById(id);
	}

	public List<Student> SelectAllStudent() {
		// TODO Auto-generated method stub
		 List<Student> list=Sr.findAll();
		 return list;
		
	}

	public Student SelectByIdStudent( int id) {
		Optional<Student> opt= Sr.findById(id);
		
		return opt.get();
	}

//	public Student SelectByIdStudentbayname (int id, String name) {
//		// TODO Auto-generated method stub
//		Optional<Student> opt= Sr.findBynameAndId(id,name);
//		return opt.get();
//	}


	public Student SelectByIdStudentByname(int id, String name) {
		// TODO Auto-generated method stub
		
		Optional<Student> opt= Sr.findByNameAndId(id,name);
		return opt.get();
		
	}
		
	}

