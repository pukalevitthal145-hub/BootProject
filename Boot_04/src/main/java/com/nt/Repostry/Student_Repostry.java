package com.nt.Repostry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nt.Entitis.Student;

@Repository
public interface Student_Repostry extends JpaRepository<Student, Integer> {
	
	//
	//Jpql Query
//
//	@Query(value="select st from Student st where id=:id and name=:name")
//	Optional<Student> findBynameAndId(@Param("id") int id, @Param("name") String name);

	//Costom Query
	@Query(value="select * from Student where id=:id and name=:name" ,nativeQuery = true)
	Optional<Student> findByNameAndId(int id, String name);



}
