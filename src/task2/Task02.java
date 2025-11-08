package task2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Task02 {
    public static void main(String[] args) {
        copyFile("file.dat", 0, 601);
        copyFile("file.dat", 601, 57053);
        copyFile("file.dat", 57654, 22494);
    }

    public static void copyFile(String filename, int bytesSkip, int len) {
        String detectedName = null;
        byte[] buffer = new byte[len];
        String defaultName = "fileCopy_" + bytesSkip + ".dat";
        try (FileInputStream inputStream = new FileInputStream(filename);
             FileOutputStream outputStream = new FileOutputStream(defaultName)) {
            inputStream.skip(bytesSkip);
            int bytesRead = inputStream.read(buffer, 0, len);
            if (bytesRead < 0) {
                System.out.println("No data read at offset " + bytesSkip);
                return;
            }
            detectedName = detectedName(buffer);
            outputStream.write(buffer);
        } catch (IOException e) {
            System.out.println("Error during work with file: " + e.getMessage());
        }
        if (detectedName != null) {
            File oldFileName = new File(defaultName);
            File newNameFile = new File(detectedName);
            if (oldFileName.renameTo(newNameFile)) {
                System.out.printf("%s renamed to %s%n", defaultName, detectedName);
            } else {
                System.out.printf("Failed to rename %s to %s%n", defaultName, detectedName);
            }
        } else {
            System.out.println("Unknown file type for segment at offset " + bytesSkip);
        }
    }

    private static String detectedName(byte[] buffer) {
        if (
                hex(buffer[0]).equalsIgnoreCase("47") &&
                        hex(buffer[1]).equals("49") &&
                        hex(buffer[2]).equals("46") &&
                        hex(buffer[3]).equals("38") &&
                        hex(buffer[4]).equals("39") &&
                        hex(buffer[5]).equals("61")
        ) {
            return "file1.gif";
        }
        if (
                hex(buffer[0]).equalsIgnoreCase("ff") &&
                        hex(buffer[1]).equals("d8")
        ) {
            return "file2.jpeg";
        }
        if (
                hex(buffer[0]).equalsIgnoreCase("ca") &&
                        hex(buffer[1]).equals("fe") &&
                        hex(buffer[2]).equals("ba") &&
                        hex(buffer[3]).equals("be")
        ) {
            return "file3.class";
        }
        return null;
    }

    private static String hex(byte input) {

        //       String fullHex = Integer.toHexString(input);
        //       return fullHex.substring(fullHex.length() - 2);
        return String.format("%02x", input);
    }
}
