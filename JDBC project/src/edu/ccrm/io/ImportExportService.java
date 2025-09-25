package edu.ccrm.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import edu.ccrm.config.AppConfig;
import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;

public class ImportExportService {
	private final DataStore store = DataStore.getInstance();
	private final Path exportDir;

	public ImportExportService() {
		this.exportDir = Path.of(AppConfig.getInstance().getDataFolder(), "exports");
	}

	public void exportAll() {
		try {
			Files.createDirectories(exportDir);
			exportStudents(exportDir.resolve("students.csv"));
			exportCourses(exportDir.resolve("courses.csv"));
		} catch (IOException e) {
			throw new RuntimeException("Export failed", e);
		}
	}

	public void importStudents(Path file) {
		try {
			List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
			for (String line : lines) {
				if (line.isBlank() || line.startsWith("#")) continue;
				String[] parts = line.split(",");
				if (parts.length >= 3) {
					String reg = parts[0].trim();
					String name = parts[1].trim();
					String email = parts[2].trim();
					String id = java.util.UUID.randomUUID().toString();
					store.students().put(id, new Student(id, reg, name, email));
				}
			}
		} catch (IOException e) {
			throw new RuntimeException("Import students failed", e);
		}
	}

	public void importCourses(Path file) {
		try {
			List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
			for (String line : lines) {
				if (line.isBlank() || line.startsWith("#")) continue;
				String[] p = line.split(",");
				if (p.length >= 5) {
					Course c = new Course.Builder()
							.code(p[0].trim())
							.title(p[1].trim())
							.credits(Integer.parseInt(p[2].trim()))
							.instructorId(p[3].trim())
							.semester(Semester.valueOf(p[4].trim().toUpperCase()))
							.department(p.length > 5 ? p[5].trim() : "GEN")
							.build();
					store.courses().put(c.getCode(), c);
				}
			}
		} catch (IOException e) {
			throw new RuntimeException("Import courses failed", e);
		}
	}

	private void exportStudents(Path path) throws IOException {
		StringBuilder sb = new StringBuilder();
		sb.append("regNo,fullName,email\n");
		for (Student s : store.students().values()) {
			sb.append(s.getRegNo()).append(',')
					.append(s.getFullName()).append(',')
					.append(s.getEmail()).append('\n');
		}
		Files.writeString(path, sb.toString(), StandardCharsets.UTF_8);
	}

	private void exportCourses(Path path) throws IOException {
		StringBuilder sb = new StringBuilder();
		sb.append("code,title,credits,instructorId,semester,department\n");
		for (Course c : store.courses().values()) {
			sb.append(c.getCode()).append(',')
					.append(c.getTitle()).append(',')
					.append(c.getCredits()).append(',')
					.append(c.getInstructorId()).append(',')
					.append(c.getSemester()).append(',')
					.append(c.getDepartment()).append('\n');
		}
		Files.writeString(path, sb.toString(), StandardCharsets.UTF_8);
	}
}


