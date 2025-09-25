package edu.ccrm.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.service.TranscriptService;

public class TranscriptServiceImpl implements TranscriptService {
	private final DataStore store = DataStore.getInstance();

	@Override
	public double computeGPA(String studentId) {
		List<Enrollment> list = store.enrollments().values().stream()
				.filter(e -> e.getStudentId().equals(studentId) && e.getGrade() != null)
				.collect(Collectors.toList());
		int totalCredits = 0;
		double totalPoints = 0.0;
		for (Enrollment e : list) {
			Course c = store.courses().get(e.getCourseCode());
			if (c == null) continue;
			int cr = c.getCredits();
			Grade g = e.getGrade();
			totalCredits += cr;
			totalPoints += cr * g.getPoints();
		}
		if (totalCredits == 0) return 0.0;
		return totalPoints / totalCredits;
	}

	@Override
	public String printTranscript(String studentId) {
		Student s = store.students().get(studentId);
		StringBuilder sb = new StringBuilder();
		sb.append("Transcript for ").append(s == null ? studentId : s.getFullName()).append(" (id=").append(studentId).append(")\n");
		sb.append("Course\tCredits\tGrade\n");
		for (Enrollment e : store.enrollments().values()) {
			if (!e.getStudentId().equals(studentId)) continue;
			Course c = store.courses().get(e.getCourseCode());
			String grade = e.getGrade() == null ? "-" : e.getGrade().name();
			sb.append(e.getCourseCode()).append('\t')
					.append(c != null ? c.getCredits() : 0).append('\t')
					.append(grade).append('\n');
		}
		sb.append("GPA: ").append(String.format("%.2f", computeGPA(studentId))).append('\n');
		return sb.toString();
	}
}


