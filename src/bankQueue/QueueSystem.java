package bankQueue;

import java.util.LinkedList;

public class QueueSystem {
    public static void main(String[] args) throws InterruptedException {
        LinkedList<Customer> queue = new LinkedList<>();
        queue.add(new Customer("Revan","Depozit"));
        queue.add(new Customer("Revane","kart emeliyyati"));
        queue.add(new Customer("Omer","Kredit"));
        queue.add(new Customer("Ayan","Valuta"));
        queue.addFirst(new Customer("Ayxan","Depozit"));
        System.out.println(queue);
        while(!queue.isEmpty()) {
            Customer customer = queue.removeFirst();
            System.out.println("Xidmet gosterildi: " +customer.getName() );
            Thread.sleep(2000);
            System.out.println("Novbedekiler:");
            System.out.println(queue);
            if(queue.isEmpty()) {
                System.out.println("Novbede adam yoxdur");
            }
        }

    }
}
