package task1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class CopyFileArray implements Task{
    @Override
    public String taskName() {
        return "CopyFileArray";
    }

    @Override
    public void startTask(String filename) {
        try (FileInputStream inputStream = new FileInputStream(filename);
             FileOutputStream outputStream = new FileOutputStream(getCopyName(filename))) {
            byte[] buffer = new byte[1024];
            int count;
            while ((count = inputStream.read(buffer)) != -1) {
                if (count == buffer.length) {
                    outputStream.write(buffer);
                } else {
                    outputStream.write(Arrays.copyOf(buffer, count));
                }
            }
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }
    }
}
