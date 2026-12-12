import java.util.Scanner;

public class TextCleaner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите текст: ");
        String text = scanner.nextLine();

        String result = text.replaceAll("[\\p{L}\\s]", "");

        System.out.println("Результат: " + result);

        scanner.close();
    }
}
