public class MultiThreadDemo {
    public static void main(String[] args) {
        new Thread(() -> { for (int i = 1; i <= 5; i++) { System.out.println("A: " + i);
            try { Thread.sleep(200); } catch (InterruptedException e) {} } }).start();
        new Thread(() -> { for (int i = 1; i <= 5; i++) { System.out.println("B: " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {} } }).start();
        new Thread(() -> { for (int i = 1; i <= 5; i++) { System.out.println("C: " + i);
            try { Thread.sleep(600); } catch (InterruptedException e) {} } }).start();
    }
}