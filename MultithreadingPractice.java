public class MultithreadingPractice {
    public static void main(String[] args) {
        Thread numbersThread = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
        Thread lettersThread = new Thread(() -> {
            for (char c = 'A'; c <= 'J'; c++) {
                System.out.println("Letter: " + c);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
        System.out.println("--- Старт параллельных задач ---");
        numbersThread.start();
        lettersThread.start();
    }
}