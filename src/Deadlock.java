public class Deadlock {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("поток 1 захватил ресурс А");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Поток 1 ожидает ресурс B");
                synchronized (lockB) {
                    System.out.println("Попытка захватить ресурс B");
                }
            }
        });
        Thread thread2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("поток 2 захватил ресурс B");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Поток 2 ожидает ресурс A");
                synchronized (lockA) {
                    System.out.println("Попытка захватить ресурс A");
                }
            }
        });
        thread1.start();
        thread2.start();

        Thread.sleep(200);

        System.out.println("Поток 1: " + thread1.getState());
        System.out.println("Поток 2: " + thread2.getState());
    }
}
