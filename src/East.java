import java.util.concurrent.SynchronousQueue;

public class East extends Thread {
    SynchronousQueue<String> c2;
    East(SynchronousQueue<String> c2 ) {
        this.c2 = c2;
    }
    public void run() {
        try {
            String x = c2.take();
            System.out.println("Message Reçu"+x);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }}
