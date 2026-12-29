package com.cdac.SpringMVC.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cdac.SpringMVC.entities.Student;
import com.cdac.SpringMVC.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class Mycontroller {
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/home")
	public String gethome()
	{
		return "welcome";
	}

	@GetMapping("/register")
	public ModelAndView getMethodName() {
		return new ModelAndView("stuform","student",new Student());
	}
	
	@PostMapping("/registration")
	public String requestMethodName(@Valid @ModelAttribute Student student,
			BindingResult result) {
		if(result.hasErrors())
		{
			return "stuform";
		}
		studentService.insert(student);
		
		return "redirect:/home";
	}
	
	@GetMapping("/stulist")
	public ModelAndView showdata() {
		
		return new ModelAndView("slist","studentlist",studentService.findAll());
	}
	
	@GetMapping("/delitem/{id}")
	public String delete(@PathVariable("id") int id)
	{
		studentService.deletebyId(id);
		return "redirect:/stulist";
	}
	
	@GetMapping("/searchitem/{id}")
	public ModelAndView getMethodName1(@PathVariable int id) {
		
		
		return new  ModelAndView("editform","student", studentService.getbyId(id));
		
	}
	
	@PostMapping("/update")
	public String postMethodName(@ModelAttribute Student student) {
		studentService.update(student);
		
		return "redirect:/stulist";
	}
	
}
