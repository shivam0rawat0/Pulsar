package lib;

public class Job implements Comparable<Job>{
    private long executionTime;
    private String message;

    public Job(long executionTime, String message) {
        this.executionTime = executionTime;
        this.message = message;
    }

    public long getTimestamp() {
        return executionTime;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public int compareTo(Job other) {
        return Long.compare(this.executionTime, other.executionTime);
    }
}
