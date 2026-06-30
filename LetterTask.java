public class LetterTask implements Runnable {
@Override
public void run() {
try {
for (char c = 'A'; c <= 'E'; c++) {
System.out.println("Поток Букв: " + c);
Thread.sleep(700);
}
} catch (InterruptedException e) {
System.out.println("Поток букв прерван");
}
}
}