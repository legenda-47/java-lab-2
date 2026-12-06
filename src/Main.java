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
                    demoCities();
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
        System.out.println("\n=== Лабораторная №1 ===");
        System.out.println("1. Задание 1.1 — Имена");
        System.out.println("2. Задание 1.2 — Время");
        System.out.println("3. Задание 2 — Сотрудники и отделы");
        System.out.println("4. Задание 3 — Города");
        System.out.println("5. Задания 4–5 — Время: конструкторы и методы");
        System.out.println("6. Показать все задания");
        System.out.println("0. Выход");
    }

    private static void demoAll() {
        demoNames();
        demoTimeBasic(false);
        demoEmployees();
        demoCities();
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
    }

    private static void demoTimeBasic(boolean askInput) {
        System.out.println("\n--- Задание 1.2. Время ---");

        Time t1 = new Time(10);
        Time t2 = new Time(10000);
        Time t3 = new Time(100000);

        System.out.println("10 секунд -> " + t1);
        System.out.println("10000 секунд -> " + t2);
        System.out.println("100000 секунд -> " + t3);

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

    private static void demoCities() {
        System.out.println("\n--- Задание 3. Города ---");

        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoute(b, 5);
        a.addRoute(f, 1);

        f.addRoute(b, 1);
        f.addRoute(e, 2);

        e.addRoute(d, 2);
        d.addRoute(a, 6);
        b.addRoute(c, 3);
        c.addRoute(d, 4);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
    }

    private static void demoTimeExtended(boolean askInput) {
        System.out.println("\n--- Задания 4–5. Расширенное время ---");

        Time bySeconds = new Time(10000);
        Time byParts = new Time(2, 3, 5);

        System.out.println("10000 секунд -> " + bySeconds);
        System.out.println("2 часа 3 минуты 5 секунд -> " + byParts);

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
}