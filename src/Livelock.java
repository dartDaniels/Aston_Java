import java.util.concurrent.atomic.AtomicBoolean;

public class Livelock {
    public static void main(String[] args) {
        AtomicBoolean locked = new AtomicBoolean(false);

        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            while (true) {
                if (locked.get()) {
                    System.out.println(name + ": ресурс занят, уступаю");
                    locked.set(false);
                    Thread.yield();
                } else {
                    locked.set(true);
                    System.out.println(name + ": занял ресурс, уступаю");
                    Thread.yield();
                }
            }
        };

        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
    }
}
