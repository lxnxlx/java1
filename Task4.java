import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(java.util.Locale.US);
        System.out.println("Площадь круга по формуле S = πr²");
        System.out.print("Введите радиус: ");
        // Сначала проверяем, можно ли прочитать число.
        if (!in.hasNextDouble()) {
            System.out.println("Ошибка: нужно число.");
            return;
        }
        double radius = in.nextDouble();
        if (radius < 0 || !Double.isFinite(radius)) {
            System.out.println("Ошибка: нужен конечный радиус от нуля.");
            return;
        }
        double area = Math.PI * radius * radius;
        System.out.printf("Площадь круга: %.4f%n", area);
    }

}
