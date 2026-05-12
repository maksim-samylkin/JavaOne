public class SimpleThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Поток " + getName() + ": Итерация " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }
    public static void main(String[] args) { new SimpleThread().start(); }
}