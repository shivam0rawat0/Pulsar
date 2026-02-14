import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.PriorityQueue;
import java.util.Scanner;

import lib.Job;
import lib.Scheduler;

public class Application{
    public static DateTimeFormatter formatter = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy:HH:mm:ss");

    public static boolean exit(String input){
        return "exit".equalsIgnoreCase(input);
    }
       
    public static void main(String[] args) {
        PriorityQueue<Job> queue = new PriorityQueue<>();
        
        Scheduler scheduler = new Scheduler(queue);
        scheduler.start();

        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.print("bot: ");
            String job = scanner.nextLine();
            if(exit(job))
                break;
            
            String data[] = job.split(" ");
            LocalDateTime dateTime = LocalDateTime.parse(data[0], formatter);
            long timestamp = dateTime
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();

            synchronized(queue){
                queue.add(new Job(timestamp,data[1]));
                queue.notify();
            }
        }
        scanner.close();
    }
}