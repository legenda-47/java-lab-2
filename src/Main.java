import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ", 0, 6);

            switch (choice) {
                case 0:
                    running = false;
                    break;
                case 1:
                    demoNames();
                    pause();
                    break;
                case 2:
                    demoTimeBasic(true);
                    pause();
                    break;
                case 3:
                    demoEmployees();
                    pause();
                    break;
                case 4:
                    demoEmployeesColleagues();
                    pause();
                    break;
                case 5:
                    demoTimeExtended(true);
                    pause();
                    break;
                case 6:
                    demoAll();
                    pause();
                    break;
                default:
                    System.out.println("Нет такого пункта.");
            }
        }

        SCANNER.close();
        System.out.println("Работа завершена.");
    }

    private static void pause() {
        System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
        SCANNER.nextLine();
    }

    private static void printMenu() {
        System.out.println("\n=== Лабораторная №2 ===");
        System.out.println("1. Задание 1.1 — Имена");
        System.out.println("2. Задание 1.2 — Время");
        System.out.println("3. Задание 2 — Сотрудники и отделы");
        System.out.println("4. Задание 3 — Список сотрудников отдела по ссылке на сотрудника");
        System.out.println("5. Задания 4–5 — Время: конструкторы и методы");
        System.out.println("6. Показать все задания");
        System.out.println("0. Выход");
    }

    private static void demoAll() {
        demoNames();
        demoTimeBasic(false);
        demoEmployees();
        demoEmployeesColleagues();
        demoTimeExtended(false);
    }

    private static void demoNames() {
        System.out.println("\n--- Задание 1.1. Имена ---");

        Name cleopatra = new Name("Клеопатра");
        Name pushkin = new Name("Пушкин", "Александр", "Сергеевич");
        Name mayakovsky = new Name("Маяковский", "Владимир");

        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(mayakovsky);

        System.out.print("\nХотите ввести своё имя? (y/n): ");
        String answer = SCANNER.nextLine().trim();

        if (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes")
                || answer.equalsIgnoreCase("д") || answer.equalsIgnoreCase("да")) {

            System.out.println("Введите данные (пустое поле — пропустить):");

            String lastName = readNamePart("Фамилия: ");
            String firstName = readNamePart("Имя: ");
            String patronymic = readNamePart("Отчество: ");

            Name custom = new Name(lastName, firstName, patronymic);
            System.out.println("Ваше имя: " + custom);
        } else {
            System.out.println("Ручной ввод пропущен.");
        }
    }

    private static void demoTimeBasic(boolean askInput) {
        System.out.println("\n--- Задание 1.2. Время ---");

        System.out.println("10 секунд -> " + new Time(10));
        System.out.println("10000 секунд -> " + new Time(10000));
        System.out.println("100000 секунд -> " + new Time(100000));

        if (askInput) {
            int seconds = readInt(
                    "Введите секунды для проверки (или -1 для пропуска): ",
                    -1,
                    Integer.MAX_VALUE
            );
            if (seconds >= 0) {
                System.out.println(seconds + " секунд -> " + new Time(seconds));
            }
        }
    }

    private static void demoEmployees() {
        System.out.println("\n--- Задание 2. Сотрудники и отделы ---");

        Department it = new Department("IT");

        Employee petrov = new Employee("Петров", it);
        Employee kozlov = new Employee("Козлов", it);
        Employee sidorov = new Employee("Сидоров", it);

        it.setHead(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);
        System.out.println(it);
    }

    private static void demoEmployeesColleagues() {
        System.out.println("\n--- Задание 3. Список сотрудников отдела через ссылку на сотрудника ---");

        Department it = new Department("IT");
        Department hr = new Department("HR");

        Employee petrov = new Employee("Петров", it);
        Employee kozlov = new Employee("Козлов", it);
        Employee sidorov = new Employee("Сидоров", it);
        Employee ivanova = new Employee("Иванова", hr);

        it.setHead(kozlov);
        hr.setHead(ivanova);

        System.out.println("Список сотрудников отдела IT, полученный через Петрова:");
        printEmployees(petrov.getColleagues());

        System.out.println("Список сотрудников отдела IT, полученный через Козлова:");
        printEmployees(kozlov.getColleagues());

        System.out.println("Список сотрудников отдела IT, полученный через Сидорова:");
        printEmployees(sidorov.getColleagues());

        System.out.println("Список сотрудников отдела HR, полученный через Иванову:");
        printEmployees(ivanova.getColleagues());
    }

    private static void printEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("  (список пуст)");
            return;
        }
        for (Employee e : employees) {
            System.out.println("  " + e.getName());
        }
    }

    private static void demoTimeExtended(boolean askInput) {
        System.out.println("\n--- Задания 4–5. Расширенное время ---");

        System.out.println("10000 секунд -> " + new Time(10000));
        System.out.println("2 часа 3 минуты 5 секунд -> " + new Time(2, 3, 5));

        System.out.println("34056: часов = " + new Time(34056).getHour());
        System.out.println("4532: минут с начала часа = " + new Time(4532).getMinutesFromHourStart());
        System.out.println("123: секунд с начала минуты = " + new Time(123).getSecondsFromMinuteStart());

        if (askInput) {
            int h = readInt("Введите часы (0..23): ", 0, 23);
            int m = readInt("Введите минуты (0..59): ", 0, 59);
            int s = readInt("Введите секунды (0..59): ", 0, 59);
            System.out.println("Введённое время: " + new Time(h, m, s));
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();

            try {
                int value = Integer.parseInt(line);

                if (value < min || value > max) {
                    System.out.println(
                            "Ошибка: число должно быть в диапазоне " + min + ".." + max + "."
                    );
                    continue;
                }

                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private static String readNamePart(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();

            if (line.isEmpty()) {
                return null;
            }

            if (isValidNamePart(line)) {
                return line;
            }

            System.out.println(
                    "Ошибка: допускаются только буквы (и дефис для составных имён)."
            );
        }
    }

    private static boolean isValidNamePart(String value) {
        for (char c : value.toCharArray()) {
            if (!Character.isLetter(c) && c != '-') {
                return false;
            }
        }
        return true;
    }

    private static String readOptionalString(String prompt) {
        System.out.print(prompt);
        String line = SCANNER.nextLine().trim();
        return line.isEmpty() ? null : line;
    }
}