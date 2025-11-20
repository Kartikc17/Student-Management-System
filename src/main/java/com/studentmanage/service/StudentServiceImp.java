package com.studentmanage.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.studentmanage.controller.StudentController;
import com.studentmanage.entity.Student;
import com.studentmanage.repository.StudentRepository;

@Service
public class StudentServiceImp implements StudentService{

	
	// @autowired not required buzz we have only one constructor
	private StudentRepository studentRepo;

	public StudentServiceImp(StudentRepository studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}

	@Override
	public List<Student> getAllStudent() {
		return studentRepo.findAll();
	}

	@Override
	public Student saveStudent(Student student) {
		return studentRepo.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		return studentRepo.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		
		return studentRepo.save(student);
	}

	@Override
	public void deleteStudentById(Long id) {
		studentRepo.deleteById(id);
	}
}
