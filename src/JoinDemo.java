public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> { for (int i = 1; i <= 5; i++) { System.out.println("Первый: " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) {} } });
        Thread t2 = new Thread(() -> { for (int i = 1; i <= 3; i++) { System.out.println("Второй: " + i);
            try { Thread.sleep(100); } catch (InterruptedException e) {} } });
        t1.start(); t1.join(); t2.start();
    }
}