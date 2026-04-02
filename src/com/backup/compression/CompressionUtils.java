package com.backup.compression;

import java.io.*;
import java.util.zip.GZIPOutputStream;

public class CompressionUtils {

    public static void compressFile(String input, String output) throws IOException {

        try (FileInputStream fis = new FileInputStream(input);
             FileOutputStream fos = new FileOutputStream(output);
             GZIPOutputStream gzip = new GZIPOutputStream(fos)) {

            byte[] buffer = new byte[1024];
            int len;

            while ((len = fis.read(buffer)) > 0) {
                gzip.write(buffer, 0, len);
            }
        }
    }
}