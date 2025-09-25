package edu.ccrm.service;

import java.util.List;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Semester;

public interface EnrollmentService {
	Enrollment enroll(String studentId, String courseCode, Semester semester);
	void unenroll(String studentId, String courseCode, Semester semester);
	void recordGrade(String studentId, String courseCode, Semester semester, Grade grade);
	List<Enrollment> listByStudent(String studentId);
}


