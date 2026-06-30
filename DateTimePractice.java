import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateTimePractice {
public static void main(String[] args) {
DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");

LocalDate today = LocalDate.now();
LocalDate birthDate = LocalDate.of(1995, 3, 15);

int age = Period.between(birthDate, today).getYears();

LocalDate nextBirthday = birthDate.withYear(today.getYear());
if (nextBirthday.isBefore(today) || nextBirthday.isEqual(today)) {
nextBirthday = nextBirthday.plusYears(1);
}
long daysLeft = ChronoUnit.DAYS.between(today, nextBirthday);

System.out.println("Текущая дата: " + today.format(dtf));
System.out.println("Дата рождения: " + birthDate.format(dtf));
System.out.println("Возраст: " + age + " лет");
System.out.println("Дней до следующего дня рождения: " + daysLeft);
}
}