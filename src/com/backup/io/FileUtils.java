package com.backup.io;

import java.io.File;

public class FileUtils {

    public static long getDirectorySize(File dir) {
        long size = 0;
        if (dir.exists()) {
            for (File file : dir.listFiles()) {
                if (file.isFile()) size += file.length();
                else size += getDirectorySize(file);
            }
        }
        return size;
    }

    public static int countFiles(File dir, String ext) {
        int count = 0;
        if (dir.exists()) {
            for (File file : dir.listFiles()) {
                if (file.getName().endsWith(ext)) count++;
            }
        }
        return count;
    }
}