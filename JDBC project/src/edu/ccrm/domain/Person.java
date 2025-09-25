package edu.ccrm.domain;

import java.util.Objects;

public abstract class Person {
	private String id;
	private String fullName;
	private String email;

	protected Person(String id, String fullName, String email) {
		this.id = Objects.requireNonNull(id, "id must not be null");
		this.fullName = Objects.requireNonNull(fullName, "fullName must not be null");
		this.email = Objects.requireNonNull(email, "email must not be null");
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = Objects.requireNonNull(id);
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = Objects.requireNonNull(fullName);
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = Objects.requireNonNull(email);
	}

	public abstract String getRole();

	@Override
	public String toString() {
		return getRole() + "{" +
				"id='" + id + '\'' +
				", fullName='" + fullName + '\'' +
				", email='" + email + '\'' +
				'}';
	}
}


