public class RunnableTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Задача в потоке " + Thread.currentThread().getName() + ": Шаг " + i);
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
    public static void main(String[] args) { new Thread(new RunnableTask()).start(); }
}