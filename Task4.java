import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        // Формула из геометрии: площадь круга S = pi * r^2.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Расчёт площади круга по радиусу: S = π · r².");
            System.out.print("Введите радиус круга: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: радиус должен быть числом.");
                return;
            }

            double radius = scanner.nextDouble();
            if (!Double.isFinite(radius) || radius < 0) {
                System.out.println("Ошибка: радиус должен быть конечным неотрицательным числом.");
                return;
            }

            double area = Math.PI * radius * radius;
            System.out.printf("Площадь круга: %.4f%n", area);
        }
    }
}
