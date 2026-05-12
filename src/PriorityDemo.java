public class PriorityDemo {
    public static void main(String[] args) {
        Thread h = new Thread(() -> { for (int i = 1; i <= 10; i++) { System.out.println("HIGH: " + i);
            try { Thread.sleep(50); } catch (InterruptedException e) {} } });
        Thread l = new Thread(() -> { for (int i = 1; i <= 10; i++) { System.out.println("LOW : " + i);
            try { Thread.sleep(50); } catch (InterruptedException e) {} } });
        h.setPriority(Thread.MAX_PRIORITY);
        l.setPriority(Thread.MIN_PRIORITY);
        h.start(); l.start();
    }
}