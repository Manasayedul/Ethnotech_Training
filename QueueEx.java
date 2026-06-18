import java.util.*;

public class QueueEx {
    public static void main(String[] args) {
        Queue<Integer> registrations = new LinkedList<>();

        registrations.add(101);
        registrations.add(102);
        registrations.add(103);
        registrations.add(101);
        registrations.add(104);
        registrations.add(102);
        registrations.add(105);
        registrations.add(106);
        registrations.add(107);
        registrations.add(106);
        registrations.add(108);
        registrations.add(109);
        registrations.add(110);


        Queue<Integer> uniqueQueue = new LinkedList<>();
        Queue<Integer> seen = new LinkedList<>();

        for (int id : registrations) {
            if (!seen.contains(id)) {
                seen.add(id);
                uniqueQueue.add(id);
            }
        }

        System.out.println("Unique Student IDs:");
        
        for (int id : uniqueQueue) {
            System.out.println(id + " ");
        }
    }
}