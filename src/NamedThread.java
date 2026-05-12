public class NamedThread extends Thread {
    public NamedThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " начинает");
        for (int i = 1; i <= 4; i++) { System.out.println(getName() + ": вып. " + i);
            try { Thread.sleep(400); } catch (InterruptedException e) {} }
        System.out.println(getName() + " завершил");
    }
    public static void main(String[] args) { new NamedThread("Worker").start(); }
}