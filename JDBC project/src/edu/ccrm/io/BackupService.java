package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import edu.ccrm.config.AppConfig;

public class BackupService {
	public Path backupExports() {
		try {
			Path data = Path.of(AppConfig.getInstance().getDataFolder());
			Path exports = data.resolve("exports");
			Path backups = data.resolve("backups");
			Files.createDirectories(backups);
			String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
			Path dest = backups.resolve("backup-" + ts);
			Files.createDirectories(dest);
			if (Files.exists(exports)) copyRecursive(exports, dest.resolve("exports"));
			return dest;
		} catch (IOException e) {
			throw new RuntimeException("Backup failed", e);
		}
	}

	public long computeTotalSize(Path dir) {
		final long[] total = new long[]{0L};
		try {
			Files.walkFileTree(dir, new SimpleFileVisitor<Path>() {
				@Override
				public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
					total[0] += Files.size(file);
					return FileVisitResult.CONTINUE;
				}
			});
			return total[0];
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private void copyRecursive(Path source, Path target) throws IOException {
		Files.walkFileTree(source, new SimpleFileVisitor<Path>() {
			@Override
			public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
				Path dest = target.resolve(source.relativize(dir));
				Files.createDirectories(dest);
				return FileVisitResult.CONTINUE;
			}

			@Override
			public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
				Path dest = target.resolve(source.relativize(file));
				Files.createDirectories(dest.getParent());
				Files.copy(file, dest);
				return FileVisitResult.CONTINUE;
			}
		});
	}
}


