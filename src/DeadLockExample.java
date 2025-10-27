public class DeadLockExample {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Поток 1: Захват lock 1...");
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
                System.out.println("Поток 1: Ждем lock 2...");
                synchronized (lock2) {
                    System.out.println("Поток 1: Получен lock 2!");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Поток 2: Захват lock 2...");
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
                System.out.println("Поток 2: Ждем lock 1...");
                synchronized (lock1) {
                    System.out.println("Поток 2: Получен lock 1!");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}