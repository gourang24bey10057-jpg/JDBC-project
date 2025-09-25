package edu.ccrm.cli;

import java.time.LocalDateTime;
import java.util.Scanner;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.impl.CourseServiceImpl;
import edu.ccrm.service.impl.EnrollmentServiceImpl;
import edu.ccrm.service.impl.StudentServiceImpl;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.io.BackupService;
import edu.ccrm.service.TranscriptService;
import edu.ccrm.service.impl.TranscriptServiceImpl;

public class Main {
	public static void main(String[] args) {
		AppConfig config = AppConfig.getInstance();
		System.out.println("Campus Course & Records Manager (CCRM)");
		System.out.println("Data folder: " + config.getDataFolder());
		System.out.println("Started at: " + LocalDateTime.now());

		Scanner scanner = new Scanner(System.in);
		StudentService studentService = new StudentServiceImpl();
		CourseService courseService = new CourseServiceImpl();
		EnrollmentService enrollmentService = new EnrollmentServiceImpl();
		TranscriptService transcriptService = new TranscriptServiceImpl();
		boolean running = true;
		while (running) {
			System.out.println();
			System.out.println("Main Menu");
			System.out.println("1. Manage Students");
			System.out.println("2. Manage Courses");
			System.out.println("3. Enrollment & Grades");
			System.out.println("4. Import/Export Data");
			System.out.println("5. Backup & Utilities");
				System.out.println("6. Platform Note (SE vs ME vs EE)");
				System.out.println("7. Reports");
				System.out.println("0. Exit");
			System.out.print("Choose option: ");
			String choice = scanner.nextLine();
				switch (choice) {
				case "1":
						studentsMenu(scanner, studentService);
					break;
				case "2":
						coursesMenu(scanner, courseService);
					break;
				case "3":
						enrollmentMenu(scanner, enrollmentService, studentService, courseService);
					break;
				case "4":
					ioMenu(scanner);
					break;
				case "5":
					backupMenu(scanner);
					break;
				case "6":
					printPlatformNote();
					break;
				case "7":
					reportsMenu(scanner, transcriptService);
					break;
				case "0":
					System.out.println("Exiting. Goodbye!");
					running = false;
					break;
				default:
					System.out.println("Invalid option. Try again.");
			}
		}
		scanner.close();
	}

	private static void studentsMenu(Scanner scanner, StudentService studentService) {
		boolean back = false;
		while (!back) {
			System.out.println("\nStudents Menu");
			System.out.println("1. Add Student");
			System.out.println("2. List Students");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1":
					System.out.print("Reg No: "); String reg = scanner.nextLine();
					System.out.print("Full Name: "); String name = scanner.nextLine();
					System.out.print("Email: "); String email = scanner.nextLine();
					Student s = studentService.addStudent(reg, name, email);
					System.out.println("Added: " + s);
					break;
				case "2":
					studentService.listStudents().forEach(System.out::println);
					break;
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}

	private static void coursesMenu(Scanner scanner, CourseService courseService) {
		boolean back = false;
		while (!back) {
			System.out.println("\nCourses Menu");
			System.out.println("1. Add Course");
			System.out.println("2. List Courses");
			System.out.println("3. Search by Department");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1":
					System.out.print("Code: "); String code = scanner.nextLine();
					System.out.print("Title: "); String title = scanner.nextLine();
					System.out.print("Credits (0-6): "); int credits = Integer.parseInt(scanner.nextLine());
					System.out.print("InstructorId: "); String iid = scanner.nextLine();
					System.out.print("Department: "); String dept = scanner.nextLine();
					Course c = courseService.addCourse(code, title, credits, iid, dept);
					System.out.println("Added: " + c);
					break;
				case "2":
					courseService.listCourses().forEach(System.out::println);
					break;
				case "3":
					System.out.print("Department: "); String d = scanner.nextLine();
					courseService.search(cs -> d.equalsIgnoreCase(cs.getDepartment())).forEach(System.out::println);
					break;
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}

	private static void enrollmentMenu(Scanner scanner, EnrollmentService enrollmentService, StudentService studentService, CourseService courseService) {
		boolean back = false;
		while (!back) {
			System.out.println("\nEnrollment Menu");
			System.out.println("1. Enroll");
			System.out.println("2. Unenroll");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1":
					System.out.print("StudentId: "); String sid = scanner.nextLine();
					System.out.print("CourseCode: "); String cc = scanner.nextLine();
					Semester sem = Semester.FALL; // minimal for now
					System.out.println(enrollmentService.enroll(sid, cc, sem));
					break;
				case "2":
					System.out.print("StudentId: "); sid = scanner.nextLine();
					System.out.print("CourseCode: "); cc = scanner.nextLine();
					Semester sem2 = Semester.FALL;
					enrollmentService.unenroll(sid, cc, sem2);
					System.out.println("Unenrolled.");
					break;
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}

	private static void printPlatformNote() {
		System.out.println("Java Platforms:\n- ME: Embedded/mobile constrained\n- SE: Standard apps (CCRM)\n- EE: Enterprise on top of SE");
	}

	private static void ioMenu(Scanner scanner) {
		ImportExportService io = new ImportExportService();
		boolean back = false;
		while (!back) {
			System.out.println("\nImport/Export Menu");
			System.out.println("1. Export all to data/exports");
			System.out.println("2. Import students from CSV path");
			System.out.println("3. Import courses from CSV path");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1": io.exportAll(); System.out.println("Exported."); break;
				case "2": System.out.print("File path: "); io.importStudents(java.nio.file.Path.of(scanner.nextLine())); System.out.println("Imported students."); break;
				case "3": System.out.print("File path: "); io.importCourses(java.nio.file.Path.of(scanner.nextLine())); System.out.println("Imported courses."); break;
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}

	private static void backupMenu(Scanner scanner) {
		BackupService backup = new BackupService();
		boolean back = false;
		while (!back) {
			System.out.println("\nBackup Menu");
			System.out.println("1. Backup exports");
			System.out.println("2. Compute backup folder size");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1": {
					java.nio.file.Path dest = backup.backupExports();
					System.out.println("Backed up to: " + dest);
					break;
				}
				case "2": {
					System.out.print("Backup directory path: ");
					java.nio.file.Path dir = java.nio.file.Path.of(scanner.nextLine());
					long bytes = backup.computeTotalSize(dir);
					System.out.println("Total size: " + bytes + " bytes");
					break;
				}
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}

	private static void reportsMenu(Scanner scanner, TranscriptService transcriptService) {
		boolean back = false;
		while (!back) {
			System.out.println("\nReports Menu");
			System.out.println("1. Print student transcript");
			System.out.println("0. Back");
			System.out.print("Choose: ");
			String ch = scanner.nextLine();
			switch (ch) {
				case "1":
					System.out.print("StudentId: "); String sid = scanner.nextLine();
					System.out.println(transcriptService.printTranscript(sid));
					break;
				case "0": back = true; break;
				default: System.out.println("Invalid");
			}
		}
	}
}


