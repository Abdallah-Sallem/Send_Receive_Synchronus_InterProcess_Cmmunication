import java.util.concurrent.SynchronousQueue;

public class Copy extends Thread {
    SynchronousQueue<String> c1;SynchronousQueue<String> c2;
    Copy(SynchronousQueue<String> c1, SynchronousQueue<String> c2) {
        this.c1 = c1;
        this.c2 = c2;
    }
    public void run() {
        try {
            String x = c1.take();
            c2.put(x);

        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
