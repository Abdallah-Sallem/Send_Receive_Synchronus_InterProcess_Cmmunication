import java.util.concurrent.SynchronousQueue;

public class West extends Thread {
    SynchronousQueue<String> c1;
    West(SynchronousQueue<String> c1) {this.c1 = c1;}
    public void run() {
        try {
            c1.put("Hello");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
