package edu.ccrm.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Student;
import edu.ccrm.service.StudentService;

public class StudentServiceImpl implements StudentService {
	private final DataStore store = DataStore.getInstance();

	@Override
	public Student addStudent(String regNo, String fullName, String email) {
		String id = UUID.randomUUID().toString();
		Student s = new Student(id, regNo, fullName, email);
		store.students().put(id, s);
		return s;
	}

	@Override
	public List<Student> listStudents() {
		return new ArrayList<>(store.students().values());
	}

	@Override
	public Student findById(String id) {
		return store.students().get(id);
	}

	@Override
	public void deactivate(String id) {
		Student s = store.students().get(id);
		if (s != null) {
			s.setStatus(Student.Status.INACTIVE);
			s.touch();
		}
	}
}


