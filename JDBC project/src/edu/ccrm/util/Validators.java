package edu.ccrm.util;

public final class Validators {
	private Validators() {}

	public static void requireNonBlank(String value, String fieldName) {
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(fieldName + " must not be blank");
		}
	}
}


