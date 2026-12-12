import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер телефона: ");
        String phone = scanner.nextLine();

        String regex = "^\\+\\d{1,3}[ -]?\\d{1,3}(?:[ -]?\\d){5,8}$";

        boolean isValid = Pattern.matches(regex, phone);

        if (isValid) {
            System.out.println("Номер валиден");
        } else {
            System.out.println("Номер невалиден");
        }

        scanner.close();
    }
}
