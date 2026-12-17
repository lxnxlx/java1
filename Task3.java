import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(java.util.Locale.US);
        System.out.print("Введите три числа: ");
        double a = in.nextDouble();
        double b = in.nextDouble();
        double c = in.nextDouble();

        // Проверяем, какое число лежит между двумя другими.
        if ((b <= a && a <= c) || (c <= a && a <= b)) {
            System.out.println(a);
        } else if ((a <= b && b <= c) || (c <= b && b <= a)) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }
    }

}
