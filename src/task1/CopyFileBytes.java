package task1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileBytes implements Task {
    /*
    Возьмите какой-нибудь большой файл (например, видео запись).
    Используя FileInputStream и FileOutputStream, реализуйте 2 метода копирования этого файла.
    В первом случае используйте побайтное чтение\запись.
    Во втором случае используйте Buffered чтение и запись. Сравните время копирования.
    PS По желанию можете реализовать третий вариант  чтение и запись через массив.
    Внимательно сравните размер исходного файла и копии, убедитесь, что копия полностью
    соответствует оригиналу.

     */


    @Override
    public String taskName() {
        return "CopyFileBytes";
    }

    @Override
    public void startTask(String filename) {
        try (FileInputStream inputStream = new FileInputStream(filename);
             FileOutputStream outputStream = new FileOutputStream(getCopyName(filename))) {
            int data;
            while ((data = inputStream.read()) != -1) {
                outputStream.write(data);
            }
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }
    }
}
