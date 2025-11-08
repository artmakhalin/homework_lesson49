package task1;

public class Main {
    /*
    Starting task CopyFileBuffer
    Task CopyFileBuffer completed, time: 170 ms
    -------
    Starting task CopyFileBytes
    Task CopyFileBytes completed, time: 201356 ms
    -------
    Starting task CopyFileArray
    Task CopyFileArray completed, time: 305 ms
     */
    public static void main(String[] args) {
        Task copyBuffer = new CopyFileBuffer();
        Task copyBytes = new CopyFileBytes();
        Task copyArray = new CopyFileArray();
        runner(copyBuffer, "video1.MOV");
        System.out.println("-------");
        runner(copyBytes, "video1.MOV");
        System.out.println("-------");
        runner(copyArray, "video1.MOV");
    }

    public static long runner(Task task, String filename) {
        System.out.println("Starting task " + task.taskName());
        long start = System.currentTimeMillis();
        task.startTask(filename);
        long finish = System.currentTimeMillis();
        long result = finish - start;
        System.out.printf("Task %s completed, time: %d ms%n", task.taskName(), result);

        return result;
    }
}
