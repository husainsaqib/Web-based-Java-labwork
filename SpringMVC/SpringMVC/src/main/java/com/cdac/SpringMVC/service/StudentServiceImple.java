package com.cdac.SpringMVC.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.SpringMVC.entities.Student;
import com.cdac.SpringMVC.repo.StudentRepository;
@Service
public class StudentServiceImple implements StudentService{
	final StudentRepository studentRepository;

	StudentServiceImple(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	@Override
	public Student insert(Student e) {
		// TODO Auto-generated method stub
		return studentRepository.save(e);
	}

	@Override
	public Iterable<Student> findAll() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public Student getbyId(int id) {
		Optional<Student> opt=studentRepository.findById(id);
		
		return opt.isPresent()?opt.get():null;
	}

	@Override
	public void deletebyId(int id) {
		// TODO Auto-generated method stub
		studentRepository.deleteById(id);
	}

	@Override
	public Student update(Student s) {
		Optional<Student> opt=studentRepository.findById(s.getStudentId());
		Student s2=opt.isPresent()?opt.get():null;
		s2.setCourse(s.getCourse());
		s2.setName(s.getName());
		
		return studentRepository.save(s2);
	}

}
