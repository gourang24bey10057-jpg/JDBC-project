package edu.ccrm.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import edu.ccrm.service.CourseService;

public class CourseServiceImpl implements CourseService {
	private final DataStore store = DataStore.getInstance();

	@Override
	public Course addCourse(String code, String title, int credits, String instructorId, String department) {
		Course c = new Course.Builder()
				.code(code)
				.title(title)
				.credits(credits)
				.instructorId(instructorId)
				.semester(Semester.FALL)
				.department(department)
				.build();
		store.courses().put(code, c);
		return c;
	}

	@Override
	public List<Course> listCourses() {
		return new ArrayList<>(store.courses().values());
	}

	@Override
	public List<Course> search(Predicate<Course> filter) {
		return store.courses().values().stream().filter(filter).toList();
	}

	@Override
	public Course findByCode(String code) {
		return store.courses().get(code);
	}

	@Override
	public void deactivate(String code) {
		Course c = store.courses().get(code);
		if (c != null) c.setActive(false);
	}
}


