class NumberTask implements Runnable {
@Override
public void run() {
try {
for (int i = 1; i <= 5; i++) {
System.out.println("Число: " + i);
Thread.sleep(500);
}
} catch (InterruptedException e) {
System.err.println("Поток чисел прерван");
}
}
}

class LetterTask implements Runnable {
@Override
public void run() {
try {
for (char c = 'A'; c <= 'E'; c++) {
System.out.println("Буква: " + c);
Thread.sleep(700);
}
} catch (InterruptedException e) {
System.err.println("Поток букв прерван");
}
}
}

public class ThreadsDemo {
public static void main(String[] args) {
Thread t1 = new Thread(new NumberTask());
Thread t2 = new Thread(new LetterTask());

System.out.println("Запуск потоков...");
t1.start();
t2.start();
}
}