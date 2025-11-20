package com.studentmanage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.studentmanage.entity.Student;
import com.studentmanage.service.StudentService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class StudentController {
	
	private StudentService studentServ;

	public StudentController(StudentService studentServ) {
		super();
		this.studentServ = studentServ;
	}
	
	//handler method to handle list student and return model and view
	
	@GetMapping({"/", "/students"})
	public String listStudent2(Model model) {
		
		model.addAttribute("students", studentServ.getAllStudent());
		return "students";
	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		
		// to Hold student form data
		Student student = new Student();
		model.addAttribute("student", student);
		return "create_student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		studentServ.saveStudent(student);
		return "redirect:/students";
	}
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable Long id, Model model) {
		model.addAttribute("student", studentServ.getStudentById(id));
		return "edit_student";
	}
	
	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id,
			@ModelAttribute("student") Student student,
			Model model) {
		
		Student existingStudent = studentServ.getStudentById(id);
		existingStudent.setId(id);
		existingStudent.setName(student.getName());
		existingStudent.setDob(student.getDob());
		existingStudent.setEmail(student.getEmail());
		
		studentServ.updateStudent(existingStudent);
		return "redirect:/students";
	}
	
	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentServ.deleteStudentById(id);
		return "redirect:/students";
	}
	
	
}