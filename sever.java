package hariniassignment4;
import java.util.concurrent.*;

public class server {
    private static final int MAX_REQUESTS = 3; // allow only 3 at a time
    private static Semaphore qos = new Semaphore(MAX_REQUESTS);

    public static void main(String[] args) {
    	 System.out.println("HARINI S");
    	 System.out.println("2117240070107");
        for (int i = 1; i <= 6; i++) {
            int clientId = i;
            new Thread(() -> handleRequest(clientId)).start();
        }
    }

    static void handleRequest(int id) {
        try {
            if (qos.tryAcquire()) { // QoS applied
                System.out.println("✅ Client " + id + " request processed.");
                Thread.sleep(1000); // simulate work
                qos.release();
            } else {
                System.out.println("❌ Client " + id + " request throttled.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
