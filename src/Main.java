public class Main {
    public static void main(String[] args) {
        // Задача 1
        System.out.println("Задача 1");
        String lastName = "Petrov";
        String firstName = "Ivan";
        String middleName = "Vasilievich";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);
        // Задача 2
        System.out.println("Задача 2");
        String fullName1 = "Petrov Ivan Vasilievich";
        String upperFullName = fullName1.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperFullName);
       //  Задача 3
        System.out.println("Задача 3");
        String fullName3 = "Иванов Семён Семёнович";
        String correctedFullName = fullName3.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedFullName);
        }
}