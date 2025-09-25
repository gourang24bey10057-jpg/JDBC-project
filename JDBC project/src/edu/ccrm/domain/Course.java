package edu.ccrm.domain;

import java.util.Objects;

public class Course {
	private String code;
	private String title;
	private int credits;
	private String instructorId;
	private Semester semester;
	private String department;
	private boolean active = true;

	private Course() {}

	public static class Builder {
		private final Course c = new Course();
		public Builder code(String code) { c.code = Objects.requireNonNull(code); return this; }
		public Builder title(String title) { c.title = Objects.requireNonNull(title); return this; }
		public Builder credits(int credits) { c.credits = credits; return this; }
		public Builder instructorId(String instructorId) { c.instructorId = instructorId; return this; }
		public Builder semester(Semester semester) { c.semester = semester; return this; }
		public Builder department(String department) { c.department = department; return this; }
		public Course build() {
			Objects.requireNonNull(c.code);
			Objects.requireNonNull(c.title);
			if (c.credits < 0 || c.credits > 6) throw new IllegalArgumentException("credits 0-6");
			return c;
		}
	}

	public String getCode() { return code; }
	public String getTitle() { return title; }
	public int getCredits() { return credits; }
	public String getInstructorId() { return instructorId; }
	public Semester getSemester() { return semester; }
	public String getDepartment() { return department; }
	public boolean isActive() { return active; }
	public void setActive(boolean active) { this.active = active; }

	@Override
	public String toString() {
		return "Course{" +
				"code='" + code + '\'' +
				", title='" + title + '\'' +
				", credits=" + credits +
				", instructorId='" + instructorId + '\'' +
				", semester=" + semester +
				", department='" + department + '\'' +
				", active=" + active +
				'}';
	}
}


