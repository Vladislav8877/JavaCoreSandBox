package s07_basicJava.arraysPractice.s01_one;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysOne {
    public static void main(String[] args) {
//        exampleOne();
//        exampleTwo();
//        exampleThree();
//        exampleFour();
//        exampleFive();
//        exampleSix();
        exampleSeven();

    }

    public static void exampleOne() {
        int[] marks = {3,3,4,3,5,5,4,5};
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum+=marks[i];
        }
        double total = (double)sum/marks.length;
        System.out.println(Math.round(total));

        int[] marksTwo = {4,3,2,4,5,5,3};
        int sumTwo = 0;

        for(int mark : marksTwo) {
            sumTwo+=mark;
        }
        double totalTwo = (double)sumTwo/marksTwo.length;
        System.out.println(Math.round(totalTwo));
    }

    public static void exampleTwo() {
        int[] numbers = {10,20,30};
        for (int number : numbers) {
            System.out.println("Значение: " + number);
        }
    }

    public static void exampleThree() {
        int[] one = new int[10]; // созд. массива на 10 элементов, в этом случае все элементы массива по умолч. (0)
        int[] two = {1,2,3}; // созд. массива с заданной длиной
        int numOne = two[0]; System.out.println(numOne);
        int[] three;
        three = new int[5];
        System.out.println(two.length);
        System.out.println(two[two.length-3]);
        System.out.println(Arrays.toString(two));
    }

    public static void exampleFour() {
        Scanner sc = new Scanner(System.in);

        int[] number = new int[5];
        int sum = 0;
        for (int i = 0; i < number.length; i++) {
            System.out.print("Enter your number " + (i+1) + " of 5: ");
            number[i] = sc.nextInt();
            sum += number[i];
        }
        System.out.println("Total sum: " + sum);

        Scanner sc2 = new Scanner(System.in);

        String[] movies = new String[3];
        for(int i = 0; i < movies.length; i++) {
            System.out.print("Enter your movie " + (i+1) + " of 3: ");
            movies[i] = sc2.nextLine();
        }
        System.out.println(Arrays.toString(movies));
    }

    public static void exampleFive() {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter your number " + (i+1) + " of 5: ");
            numbers[i] = sc.nextInt();
        }

        int maxNumber = numbers[0];
        int minNumber = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxNumber) {
                maxNumber = numbers[i];
            }
            if (numbers[i] < minNumber) {
                minNumber = numbers[i];
            }
        }
        System.out.println("maxNumber: " + maxNumber + "\n" + "minNumber: " + minNumber);

        int[] numbersTwo = {30,40,4,50};
        int max = numbersTwo[0];
        int min = numbersTwo[0];

        for (int i = 1; i < numbersTwo.length; i++) {
            if (numbersTwo[i] > max) {
                max = numbersTwo[i];
            }
            if (numbersTwo[i] < min) {
                min = numbersTwo[i];
            }
        }
    }

    public static void exampleSix() {
        int[] original = {1,2,3,4};
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i]=original[i];
        }
        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copy));

        int[] numbers = {100,200,300,400,500};
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + ", ");
        }
    }

    public static void exampleSeven() {
        int[] boll = {5, 1, 4, 2, 3};
        for (int i = 0; i < boll.length - 1; i++) {
            for (int j = 0; j < boll.length - 1 - i; j++) {
                if (boll[j] > boll[j + 1]) {
                    int temp = boll[j];
                    boll[j] = boll[j + 1];
                    boll[j + 1] = temp;
                }
            }
        } System.out.println(Arrays.toString(boll));
    }

}
