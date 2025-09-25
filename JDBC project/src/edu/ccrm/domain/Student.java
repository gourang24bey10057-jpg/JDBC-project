package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person {
	public enum Status { ACTIVE, INACTIVE }

	private String regNo;
	private Status status;
	private final List<String> enrolledCourseCodes;
	private LocalDate createdAt;
	private LocalDate updatedAt;

	public Student(String id, String regNo, String fullName, String email) {
		super(id, fullName, email);
		this.regNo = Objects.requireNonNull(regNo);
		this.status = Status.ACTIVE;
		this.enrolledCourseCodes = new ArrayList<>();
		this.createdAt = LocalDate.now();
		this.updatedAt = this.createdAt;
	}

	public String getRegNo() { return regNo; }

	public void setRegNo(String regNo) { this.regNo = Objects.requireNonNull(regNo); }

	public Status getStatus() { return status; }

	public void setStatus(Status status) { this.status = Objects.requireNonNull(status); }

	public List<String> getEnrolledCourseCodes() { return enrolledCourseCodes; }

	public LocalDate getCreatedAt() { return createdAt; }

	public LocalDate getUpdatedAt() { return updatedAt; }

	public void touch() { this.updatedAt = LocalDate.now(); }

	@Override
	public String getRole() { return "Student"; }
}


