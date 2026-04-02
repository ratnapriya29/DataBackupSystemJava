package com.backup;

import com.backup.manager.BackupManager;
import com.backup.data.BackupData;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BackupManager manager = new BackupManager();

        while (true) {

            System.out.println("\n=== DATA BACKUP SYSTEM ===");
            System.out.println("1. Create Backup");
            System.out.println("2. Restore Backup");
            System.out.println("3. List Versions");
            System.out.println("4. Cleanup");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        Map<String, Object> data = new HashMap<>();

                        System.out.print("Enter description: ");
                        String desc = sc.nextLine();

                        while (true) {
                            System.out.print("Key: ");
                            String key = sc.nextLine();

                            System.out.print("Value: ");
                            String value = sc.nextLine();

                            data.put(key, value);

                            System.out.print("Add more? (y/n): ");
                            if (!sc.nextLine().equalsIgnoreCase("y")) break;
                        }

                        manager.createBackup(desc, data);
                        break;

                    case 2:
                        System.out.print("Enter file path: ");
                        String path = sc.nextLine();

                        BackupData backup = manager.restoreFromBinary(path);
                        System.out.println("\nRestored:\n" + backup);
                        break;

                    case 3:
                        List<BackupData> list = manager.listAllVersions();
                        for (BackupData b : list) {
                            System.out.println("\n" + b);
                        }
                        break;

                    case 4:
                        System.out.print("Days to keep: ");
                        int days = sc.nextInt();
                        manager.cleanupOldBackups(days);
                        break;

                    case 5:
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}