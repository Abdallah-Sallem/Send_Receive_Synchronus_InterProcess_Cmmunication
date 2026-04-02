import java.util.concurrent.SynchronousQueue;

public class Test {
    public static void main(String[] args) {
        SynchronousQueue<String> c1 = new SynchronousQueue<>();
        SynchronousQueue<String> c2 = new SynchronousQueue<>();
        West west = new West(c1);
        Copy copy = new Copy(c1, c2);
        East east = new East(c2);
        west.start();
        copy.start();
        east.start();
    }
}
