import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class UsernameFormatter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя пользователя: ");
        String username = scanner.nextLine();

        String regex = "^[a-zA-Z][a-zA-Z0-9_]{2,19}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(username);

        if (username.length() < 3 || username.length() > 20) {
            System.out.println("Ошибка: имя пользователя должно содержать от 3 до 20 символов");
        } else if (!username.substring(0, 1).matches("[a-zA-Z]")) {
            System.out.println("Ошибка: имя пользователя должно начинаться с буквы");
        } else if (!matcher.matches()) {
            System.out.println("Ошибка: допустимы только латинские буквы, цифры и знак подчёркивания");
        } else {
            String result = username.replaceAll("_+", "_").toLowerCase();

            if (result.length() < 3) {
                System.out.println("Ошибка: после форматирования имя слишком короткое");
            } else {
                System.out.println("Результат: " + result);
            }
        }

        scanner.close();
    }
}
