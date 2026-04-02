package com.backup.manager;

import com.backup.data.BackupData;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.GZIPInputStream;

public class BackupManager {

    private static final String BACKUP_DIR = "backups/";
    private static final String VERSION_DIR = "versions/";

    public BackupManager() {
        new File(BACKUP_DIR).mkdirs();
        new File(VERSION_DIR).mkdirs();
    }

    public String createBackup(String description, Map<String, Object> data) throws IOException {

        BackupData backup = new BackupData(description, data);

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String baseName = BACKUP_DIR + "backup_" + timestamp;

        backup.saveToBinaryFile(baseName + ".dat");
        backup.saveToCompressedFile(baseName + ".dat.gz");
        backup.exportToCSV(baseName + ".csv");

        createVersion(backup);

        System.out.println("Backup created successfully!");
        return backup.getBackupId();
    }

    public BackupData restoreFromBinary(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filePath))) {
            return (BackupData) ois.readObject();
        }
    }

    public BackupData restoreFromCompressed(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new GZIPInputStream(new FileInputStream(filePath)))) {
            return (BackupData) ois.readObject();
        }
    }

    private void createVersion(BackupData backup) throws IOException {
        String versionFile = VERSION_DIR + "version_" + backup.getBackupId() + ".dat";
        backup.saveToBinaryFile(versionFile);
    }

    public List<BackupData> listAllVersions() throws IOException, ClassNotFoundException {
        List<BackupData> versions = new ArrayList<>();
        File dir = new File(VERSION_DIR);

        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        if (files != null) {
            for (File file : files) {
                versions.add(restoreFromBinary(file.getPath()));
            }
        }

        versions.sort((a, b) -> b.getBackupTime().compareTo(a.getBackupTime()));
        return versions;
    }

    public void cleanupOldBackups(int days) {
        File dir = new File(BACKUP_DIR);

        long cutoff = System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000);

        for (File file : dir.listFiles()) {
            if (file.lastModified() < cutoff) {
                file.delete();
                System.out.println("Deleted: " + file.getName());
            }
        }
    }
}