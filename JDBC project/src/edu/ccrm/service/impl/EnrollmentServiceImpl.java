package edu.ccrm.service.impl;

import java.util.ArrayList;
import java.util.List;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;
import edu.ccrm.service.EnrollmentService;

public class EnrollmentServiceImpl implements EnrollmentService {
	private final DataStore store = DataStore.getInstance();

	@Override
	public Enrollment enroll(String studentId, String courseCode, Semester semester) {
		Student s = store.students().get(studentId);
		Course c = store.courses().get(courseCode);
		if (s == null || c == null || !c.isActive() || s.getStatus() != Student.Status.ACTIVE) {
			throw new IllegalArgumentException("Invalid student/course or inactive");
		}
		String key = key(studentId, courseCode, semester);
		Enrollment e = new Enrollment(studentId, courseCode, semester);
		store.enrollments().put(key, e);
		s.getEnrolledCourseCodes().add(courseCode);
		return e;
	}

	@Override
	public void unenroll(String studentId, String courseCode, Semester semester) {
		String key = key(studentId, courseCode, semester);
		store.enrollments().remove(key);
		Student s = store.students().get(studentId);
		if (s != null) s.getEnrolledCourseCodes().remove(courseCode);
	}

	@Override
	public void recordGrade(String studentId, String courseCode, Semester semester, Grade grade) {
		String key = key(studentId, courseCode, semester);
		Enrollment e = store.enrollments().get(key);
		if (e == null) throw new IllegalArgumentException("Enrollment not found");
		e.setGrade(grade);
	}

	@Override
	public List<Enrollment> listByStudent(String studentId) {
		List<Enrollment> list = new ArrayList<>();
		for (Enrollment e : store.enrollments().values()) {
			if (e.getStudentId().equals(studentId)) list.add(e);
		}
		return list;
	}

	private String key(String studentId, String courseCode, Semester semester) {
		return studentId + "|" + courseCode + "|" + semester.name();
	}
}


