package task1;

import java.io.*;

public class CopyFileBuffer implements Task {
    @Override
    public String taskName() {
        return "CopyFileBuffer";
    }

    @Override
    public void startTask(String filename) {
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(filename));
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(getCopyName(filename)))) {
            bufferedOutputStream.write(bufferedInputStream.readAllBytes());
            bufferedOutputStream.flush();
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }
    }
}
