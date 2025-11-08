package task1;

public interface Task {
    String taskName();
    void startTask(String filename);

    default String getCopyName(String filename) {
        String[] split = filename.split("\\.");
        return String.format("%s%s.%s", split[0], taskName(), split[1]);
    }
}
