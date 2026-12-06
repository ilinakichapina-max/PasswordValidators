
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите пароль для проверки:");
        String password = scanner.nextLine();

        // Флаг для отслеживания наличия ошибок
        boolean hasErrors = false;

        // 1. Проверка на наличие пробелов (первый приоритет)
        if (password.contains(" ")) {
            System.out.println("Ошибка: Пароль не должен содержать пробелов");
            hasErrors = true;
        }

        // 2. Проверка длины (минимум)
        if (password.length() < 8) {
            System.out.println("Ошибка: Пароль слишком короткий (минимум 8 символов)");
            hasErrors = true;
        }

        // 3. Проверка длины (максимум)
        if (password.length() > 20) {
            System.out.println("Ошибка: Пароль слишком длинный (максимум 20 символов)");
            hasErrors = true;
        }

        // Флаги для проверки наличия различных типов символов
        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Строка со списком разрешенных спецсимволов
        String specialChars = "!@#$%^&*";

        // Проходим по каждому символу пароля
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (specialChars.indexOf(c) != -1) {
                hasSpecial = true;
            }
        }

        // 4. Проверка на заглавную букву
        if (!hasUppercase) {
            System.out.println("Ошибка: Нет заглавной буквы");
            hasErrors = true;
        }

        // 5. Проверка на строчную букву
        if (!hasLowercase) {
            System.out.println("Ошибка: Нет строчной буквы");
            hasErrors = true;
        }

        // 6. Проверка на цифру
        if (!hasDigit) {
            System.out.println("Ошибка: Нет цифры");
            hasErrors = true;
        }

        // 7. Проверка на спецсимвол
        if (!hasSpecial) {
            System.out.println("Ошибка: Нет спецсимвола (!@#$%^&*)");
            hasErrors = true;
        }

        // Если ошибок не было найдено, выводим сообщение об успехе
        if (!hasErrors) {
            System.out.println("Пароль принят");
        }

        scanner.close();
    }
}

