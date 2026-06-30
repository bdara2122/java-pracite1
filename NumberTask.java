public class NumberTask implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Поток чисел: " + i);
                Thread.sleep(500);          // <-- убрали именованный параметр
            }
        } catch (InterruptedException e) {
            System.out.println("Поток чисел прерван"); // <-- убрали именованный параметр
        }
    }

    public static void main(String[] args) {
        Thread thread = new Thread(new NumberTask());
        thread.start();
    }
}