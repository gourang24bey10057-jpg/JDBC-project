CCRM Usage Guide

Build
- PowerShell from project root:
  - `Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt`
  - `javac -d out @sources.txt`

Run
- `java -cp out edu.ccrm.cli.Main`

Import
- Students CSV format: `regNo,fullName,email`
- Courses CSV format: `code,title,credits,instructorId,semester,department`
- From main menu > Import/Export:
  - Choose 2 or 3, then provide a file path (e.g., `test-data/students.csv`).

Export
- From main menu > Import/Export > 1
- Files saved to `%USERPROFILE%/ccrm-data/exports`.

Backup
- From main menu > Backup > 1 to create a timestamped backup under `%USERPROFILE%/ccrm-data/backups`.
- Choose 2 to compute total size (bytes) of a backup folder.


