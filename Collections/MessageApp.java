package Collections;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MessageSender implements Runnable {

    private final String senderName;

    public MessageSender(String senderName) {
        this.senderName = senderName;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 2; i++) {
                System.out.println("Message sent by " + senderName +
                                   " on " + Thread.currentThread().getName());
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted");
        }

        System.out.println("Message sent successfully by " + senderName);
    }
}

public class MessageApp {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            executor.execute(new MessageSender("Sender-" + i));
        }

        executor.shutdown();

        while (!executor.isTerminated()) {
            // Wait for all tasks to finish
        }

        System.out.println("All messages sent successfully");
    }
}