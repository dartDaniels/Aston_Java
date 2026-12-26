import java.util.concurrent.atomic.AtomicBoolean;

public class SequentialOutput {
    private static final Object lock = new Object();
    private static final AtomicBoolean turn = new AtomicBoolean(true);

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (!turn.get()) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    turn.set(false);
                    System.out.print("1");
                    lock.notify();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (turn.get()) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    turn.set(true);
                    System.out.print("2");
                    lock.notify();
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
