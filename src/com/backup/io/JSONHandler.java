package com.backup.io;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import com.backup.data.BackupData;

public class JSONHandler {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void exportToJSON(BackupData backup, String filePath) throws IOException {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(backup, writer);
        }
    }

    public static BackupData importFromJSON(String filePath) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, BackupData.class);
        }
    }
}