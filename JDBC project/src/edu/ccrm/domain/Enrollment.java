package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrollment {
	private final String studentId;
	private final String courseCode;
	private final Semester semester;
	private final LocalDateTime enrolledAt;
	private Grade grade; // nullable until assigned

	public Enrollment(String studentId, String courseCode, Semester semester) {
		this.studentId = Objects.requireNonNull(studentId);
		this.courseCode = Objects.requireNonNull(courseCode);
		this.semester = Objects.requireNonNull(semester);
		this.enrolledAt = LocalDateTime.now();
	}

	public String getStudentId() { return studentId; }
	public String getCourseCode() { return courseCode; }
	public Semester getSemester() { return semester; }
	public LocalDateTime getEnrolledAt() { return enrolledAt; }
	public Grade getGrade() { return grade; }
	public void setGrade(Grade grade) { this.grade = grade; }

	@Override
	public String toString() {
		return "Enrollment{" +
				"studentId='" + studentId + '\'' +
				", courseCode='" + courseCode + '\'' +
				", semester=" + semester +
				", enrolledAt=" + enrolledAt +
				", grade=" + grade +
				'}';
	}
}


