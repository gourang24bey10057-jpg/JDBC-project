package edu.ccrm.config;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Student;

public final class DataStore {
	private static final DataStore INSTANCE = new DataStore();

	private final Map<String, Student> studentsById = new HashMap<>();
	private final Map<String, Instructor> instructorsById = new HashMap<>();
	private final Map<String, Course> coursesByCode = new HashMap<>();
	private final Map<String, Enrollment> enrollmentsByKey = new HashMap<>();

	private DataStore() {}

	public static DataStore getInstance() { return INSTANCE; }

	public Map<String, Student> students() { return studentsById; }
	public Map<String, Instructor> instructors() { return instructorsById; }
	public Map<String, Course> courses() { return coursesByCode; }
	public Map<String, Enrollment> enrollments() { return enrollmentsByKey; }

	public Collection<Student> allStudents() { return Collections.unmodifiableCollection(studentsById.values()); }
	public Collection<Course> allCourses() { return Collections.unmodifiableCollection(coursesByCode.values()); }
}


