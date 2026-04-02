package com.backup.version;

import java.io.File;

public class VersionManager {

    private static final String VERSION_DIR = "versions/";

    public static File[] getAllVersions() {
        File dir = new File(VERSION_DIR);
        return dir.listFiles((d, name) -> name.endsWith(".dat"));
    }
}