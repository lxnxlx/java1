import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Поиск среднего по величине числа из трёх чисел.");
            System.out.print("Введите три числа через пробел: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: первое значение должно быть числом.");
                return;
            }
            double a = scanner.nextDouble();
            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: второе значение должно быть числом.");
                return;
            }
            double b = scanner.nextDouble();
            if (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: третье значение должно быть числом.");
                return;
            }
            double c = scanner.nextDouble();

            if (!Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c)) {
                System.out.println("Ошибка: все значения должны быть конечными числами.");
                return;
            }

            double middle;
            if ((a >= b && a <= c) || (a >= c && a <= b)) {
                middle = a;
            } else if ((b >= a && b <= c) || (b >= c && b <= a)) {
                middle = b;
            } else {
                middle = c;
            }

            System.out.println("Среднее по величине число: " + middle);
        }
    }
}
