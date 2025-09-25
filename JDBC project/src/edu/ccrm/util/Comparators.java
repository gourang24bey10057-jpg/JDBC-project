package edu.ccrm.util;

import java.util.Comparator;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Student;

public final class Comparators {
	private Comparators() {}

	public static final Comparator<Student> BY_REGNO = (a, b) -> a.getRegNo().compareToIgnoreCase(b.getRegNo());
	public static final Comparator<Course> BY_CODE = (a, b) -> a.getCode().compareToIgnoreCase(b.getCode());
}


