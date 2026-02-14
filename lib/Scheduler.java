package lib;

import java.util.PriorityQueue;

public class Scheduler extends Thread {

    PriorityQueue<Job> queue;

    public Scheduler(PriorityQueue<Job> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Job job = null;
                long delay = 0L;
                synchronized (queue) {
                    while (queue.isEmpty()) {
                        queue.wait();
                    }
                    job = queue.peek();
                    long now = System.currentTimeMillis();
                    delay = job.getTimestamp() - now;
            
                    if (delay > 0) {
                        queue.wait(delay);
                        continue;
                    }
                    queue.poll();
                }
                System.out.println(job.getMessage());
            } catch (Exception e) {
                System.out.println("error: " + e.getMessage());
            }
        }
    }
}