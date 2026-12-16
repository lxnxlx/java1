import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        // Вариант 8: y = arccos(x) + arcsin(2x) + arctan(3x).
        // Область определения задаётся условием |2x| <= 1, то есть |x| <= 0.5.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Вычисление y = arccos(x) + arcsin(2x) + arctan(3x).");
            System.out.print("Введите x в диапазоне от -0.5 до 0.5: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: необходимо ввести число.");
                return;
            }

            double x = scanner.nextDouble();
            if (!Double.isFinite(x) || x < -0.5 || x > 0.5) {
                System.out.println("Ошибка: x должен находиться в диапазоне [-0.5; 0.5].");
                return;
            }

            double y = Math.acos(x) + Math.asin(2.0 * x) + Math.atan(3.0 * x);
            System.out.printf("Результат: y = %.6f радиан%n", y);
        }
    }
}
