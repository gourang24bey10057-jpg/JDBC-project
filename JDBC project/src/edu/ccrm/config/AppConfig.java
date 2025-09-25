package edu.ccrm.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class AppConfig {
	private static final AppConfig INSTANCE = new AppConfig();
	private final Path dataFolder;

	private AppConfig() {
		String userHome = System.getProperty("user.home");
		Path defaultPath = Paths.get(userHome, "ccrm-data");
		this.dataFolder = ensureDirectory(defaultPath);
	}

	public static AppConfig getInstance() {
		return INSTANCE;
	}

	public String getDataFolder() {
		return dataFolder.toAbsolutePath().toString();
	}

	private Path ensureDirectory(Path dir) {
		try {
			if (!Files.exists(dir)) {
				Files.createDirectories(dir);
			}
			return dir;
		} catch (Exception e) {
			throw new IllegalStateException("Failed to initialize data folder: " + dir, e);
		}
	}
}


