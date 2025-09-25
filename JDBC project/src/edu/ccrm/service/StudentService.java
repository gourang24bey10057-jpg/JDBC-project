package edu.ccrm.service;

import java.util.List;

import edu.ccrm.domain.Student;

public interface StudentService {
	Student addStudent(String regNo, String fullName, String email);
	List<Student> listStudents();
	Student findById(String id);
	void deactivate(String id);
}


