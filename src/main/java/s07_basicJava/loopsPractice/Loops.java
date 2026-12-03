package s07_basicJava.loopsPractice;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        System.out.println("=== 1. FOR ===");
        demoFor();
        System.out.println("\n=== 2. WHILE ===");
        demoWhile();
        System.out.println("\n=== 3. DO-WHILE ===");
        demoDoWhile();
        System.out.println("\n=== 4. ВЛОЖЕННЫЕ ЦИКЛЫ ===");
        demoNestedLoops();
        taskOne();
        taskTwo();
        taskThree();
        taskFour();
    }


    // 1. FOR: когда знаем диапазон и шаг
    private static void demoFor() {
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 10; i >= 0; i-=2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // 2. WHILE: заранее не знаем, сколько шагов понадобится
    private static void demoWhile() {
        // Задача: сколько раз число можно разделить на 2, пока оно больше 1?
        int number = 100;
        int steps = 0;

        while (number > 1) {
            number = number / 2;
            steps++;
            System.out.println("Шаг: " + steps + " || осталось " + number);
        }
        System.out.println("Всего делений: " +steps);
    }

    // 3. DO-WHILE: тело выполнится минимум 1 раз
    private static void demoDoWhile() {
        Scanner sc = new Scanner(System.in);
        int secretPin = 1234;
        int inputPin;

        // Сначала спрашиваем ПИН-код, и только ПОТОМ проверяем, угадал ли пользователь
        do {
            System.out.print("Введите Пин-Код: ");
            inputPin = sc.nextInt();

            if (inputPin != secretPin) {
                System.out.println("Неверно, попробуйте еще раз!");
            }
        } while (inputPin != secretPin);
    }

    // 4. ВЛОЖЕННЫЕ ЦИКЛЫ + выход по метке
    private static void demoNestedLoops() {
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print((row * col) + "\t");
            }
            System.out.println();
        }

        // Пример выхода сразу из ДВУХ циклов через метку (label)
        System.out.println("Поиск пары чисел, произведение которых равно 6:");
        outerLoop:
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i * j == 6) {
                    System.out.println("Нашли пару: " + i + " * " + j + " = 6");
                    break outerLoop; // Выходит сразу из внешнего цикла, а не только из j (continue) (либо просто break и будет тоже самое)
                }
            }
        }
    }

    //5. Задачи
    private static void taskOne() {
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    private static void taskTwo() {
        int n = 4825;
        int sum = 0;

        while (n > 1) {
            int lastDigit = n % 10;
            sum += lastDigit;
            n /= 10;
        }
        System.out.println(sum);
    }

    private static void taskThree() {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int number;

        do {
            System.out.print("введите число (или 0 для отмены): ");
            number = sc.nextInt();
            sum += number;
        } while (number != 0);

        System.out.println("Общая сумма: " + sum);
    }

    private static void taskFour() {
        int height = 5;

        for (int row = 1; row <= height; row++) {
            for (int star = 1; star <= row; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}