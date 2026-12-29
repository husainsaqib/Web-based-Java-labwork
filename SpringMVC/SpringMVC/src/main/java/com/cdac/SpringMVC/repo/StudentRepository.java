package com.cdac.SpringMVC.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cdac.SpringMVC.entities.Student;

@Repository
public interface StudentRepository extends
CrudRepository<Student, Integer>{

}
