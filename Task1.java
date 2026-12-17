// Вариант 8. Каждая строка соответствует одной строке var_8.txt.
public class Task1 {
    public static void main(String[] args) {
        // Одинарные кавычки задают символ, двойные — строку.
        long b = 'q';                  // 1. В long попадёт код символа 113.
        String a = "пицца";            // 2. Указываем тип и ставим точку с запятой.
        double value = 6589.0369912509777449; // 3. case — служебное слово.
        int count = 9666;              // 4. Для числа нужен int, имя long занято.
        char q = '2';                  // 5. Это символ '2', а не число 2.
        double fraction = 381.8667305932578881; // 6. byte не хранит дробную часть.
        char letter = 'A';             // 7. int нельзя использовать как имя.
        char g = 'R';                  // 8. Типа number в Java нет.
        String z = "дельфин";         // 9. Текст храним в String.
        float temperature = 801;       // 10. У переменной должно быть имя.
        char i = '3';                  // 11. Строка уже верна.
        String x = "Море";            // 12. Исправляем тип.
        char symbol = 'k';             // 13. void — служебное слово.
        String r = "воздушный шарик"; // 14. Несколько символов образуют строку.
        char last = 'r';               // 15. Выбираем допустимое имя.

        System.out.println("Код q = " + b);
        System.out.println("String: " + a + ", " + z + ", " + x + ", " + r);
        System.out.println("Числа: " + value + ", " + count + ", " + fraction + ", " + temperature);
        System.out.println("Символы: " + q + ", " + letter + ", " + g + ", " + i + ", " + symbol + ", " + last);
    }
}
