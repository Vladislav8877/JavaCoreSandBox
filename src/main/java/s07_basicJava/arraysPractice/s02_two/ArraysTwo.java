package s07_basicJava.arraysPractice.s02_two;

import java.util.Arrays;

public class ArraysTwo {
    public static void main(String[] args) {
//        exampleOne();
//        exampleTwo();
//        exampleThree();
        exampleFour();
    }

    public static void exampleOne() {
        int[][] numbers = new int[3][3];
        int sum = 1;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] += sum++;
                System.out.print(numbers[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(numbers));
    }

    public static void exampleTwo() {
        int[][] numbers = new int[3][4];
        numbers[0][0] = 10;
        numbers[0][1] = 20;
        numbers[1][0] = 30;
        numbers[2][3] = 40;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(numbers));

        int[][] numbersTwo = {
                {10,20,30},
                {40,50},
                {60}
        };

        for (int i = 0; i < numbersTwo.length; i++) {
            for (int j = 0; j < numbersTwo[i].length; j++) {
                System.out.print(numbersTwo[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(numbersTwo));
    }

    public static void exampleThree() {
        int[][] numbers = {{23,12,56},{432,453,321},{1,8,2}};

        for (int i = 0; i < numbers.length; i++) {
            int max = numbers[i][0];
            for (int j = 0; j < numbers[i].length; j++) {
                if (numbers[i][j] > max) {
                    max = numbers[i][j];
                }
            }
            System.out.println("Максимальное число " + (i+1) + " строки: " + max);
        }
    }

    public static void exampleFour() {
        int[][] numbers = {{100,200,300},{400,500,600}};

        for (int i = numbers.length - 1; i >= 0; i--) {
            for (int j = numbers[i].length - 1; j >= 0; j--) {
                System.out.print(numbers[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("---");

        for (int[] number : numbers) {
            for (int num : number) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }

    }
}
