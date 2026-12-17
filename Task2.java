import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(java.util.Locale.US);
        System.out.print("Введите x от -0.5 до 0.5: ");
        double x = in.nextDouble();

        // Для asin(2x) значение 2x должно лежать от -1 до 1.
        if (x < -0.5 || x > 0.5 || !Double.isFinite(x)) {
            System.out.println("Ошибка: x вне области определения.");
            return;
        }
        double y = Math.acos(x) + Math.asin(2 * x) + Math.atan(3 * x);
        System.out.printf("y = %.6f%n", y);
    }

}
