Campus Course & Records Manager (CCRM)

Overview
- Console-based Java SE application to manage students, courses, enrollments, grades, and file utilities (import/export/backup).
- Demonstrates OOP (encapsulation, inheritance, abstraction, polymorphism), interfaces, abstract classes, nested classes, enums, lambdas, recursion, Streams, NIO.2, Date/Time API, and design patterns (Singleton, Builder).

Requirements
- JDK 17+
- Windows PowerShell (for sample commands)

Build & Run
- From project root in PowerShell:
  - Compile: `Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt; javac -d out @sources.txt`
  - Run: `java -cp out edu.ccrm.cli.Main`

Usage (CLI)
- Main menu offers: Manage Students, Courses, Enrollment & Grades, Import/Export, Backup, Platform Note, Exit.
- Option 4 (Import/Export): export current data to `%USERPROFILE%/ccrm-data/exports` or import from CSV files in `test-data/`.
- Option 5 (Backup): copies exports to timestamped folder under `%USERPROFILE%/ccrm-data/backups` and can compute folder size recursively.

Test Data
- See `test-data/students.csv` and `test-data/courses.csv` for import format.

Java Platform Notes
- Java ME vs SE vs EE:
  - ME: Embedded/mobile constrained devices; small footprint profiles.
  - SE: Standard desktop/server applications; core libraries (what CCRM uses).
  - EE: Enterprise stack on top of SE; Servlets, JPA, CDI, JMS, etc.
- JDK/JRE/JVM:
  - JVM: Runtime executing bytecode.
  - JRE: JVM + core libs to run apps.
  - JDK: JRE + developer tools (javac, jlink, jpackage...).

Evolution of Java (very short)
- 1996: Java 1.0 (applet era)
- 2004: Java 5 (generics, enums, annotations)
- 2014: Java 8 (lambdas, streams, date/time)
- 2017+: 6-month releases (var: 10–21), records, switch expressions, pattern matching

Architecture & Packages
- Key packages:
  - `edu.ccrm.cli`: CLI entry and menus (`Main`).
  - `edu.ccrm.config`: `AppConfig` (Singleton), `DataStore` (in-memory store).
  - `edu.ccrm.domain`: `Person` (abstract), `Student`, `Instructor`, `Course` (Builder), `Enrollment`, `Semester` (enum), `Grade` (enum).
  - `edu.ccrm.service`: Interfaces for student/course/enrollment operations and in-memory implementations.
  - `edu.ccrm.io`: `ImportExportService` (NIO.2), `BackupService` (walk/copy and recursive size).

Eclipse Setup (quick)
- Create Java Project > Use existing `src` folder.
- Add `out` as build output or let Eclipse default.
- Run `edu.ccrm.cli.Main` as Java Application.

Assertions
- Enable with: `java -ea -cp out edu.ccrm.cli.Main`
- Used for non-null and bounds checks during development (see domain/builders).

Screenshots & Demo
- Place screenshots in `screenshots/`:
  - JDK installation verification (java -version)
  - Eclipse project setup & run
  - Program main menu
  - Exports and backups folder
- Optional: link a short demo video.

Syllabus Mapping (examples)
- OOP pillars: `edu.ccrm.domain.*`
- Enums: `edu.ccrm.domain.Semester`, `edu.ccrm.domain.Grade`
- Singleton: `edu.ccrm.config.AppConfig`, `edu.ccrm.config.DataStore`
- Builder: `edu.ccrm.domain.Course.Builder`
- Streams: `CourseServiceImpl.search`, Import/Export processing
- NIO.2: `edu.ccrm.io.*`



