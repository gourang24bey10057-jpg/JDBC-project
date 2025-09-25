package edu.ccrm.service;

import java.util.List;
import java.util.function.Predicate;

import edu.ccrm.domain.Course;

public interface CourseService {
	Course addCourse(String code, String title, int credits, String instructorId, String department);
	List<Course> listCourses();
	List<Course> search(Predicate<Course> filter);
	Course findByCode(String code);
	void deactivate(String code);
}


