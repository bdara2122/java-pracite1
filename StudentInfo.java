public class StudentInfo {
    public static void main(String[] args) {
        String name;          
        int age;            
        double geographyGrade; 
        boolean isStudent;    
        char gradeLevel;      

        name = "Анна Иванова";
        age = 20;
        geographyGrade = 4.75;
        isStudent = true;
        gradeLevel = 'A';

       
        System.out.println("=== Информация о студенте ===");
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age + " лет");
        System.out.println("Средний балл по географии: " + geographyGrade);
        System.out.println("Является студентом: " + isStudent);
        System.out.println("Уровень оценки: " + gradeLevel);
    }
}
