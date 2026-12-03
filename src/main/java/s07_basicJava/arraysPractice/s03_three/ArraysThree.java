package s07_basicJava.arraysPractice.s03_three;

public class ArraysThree {
    public static void main(String[] args) {

//        exampleOne();
//        exampleTwo();
        exampleThree();
    }

    public static void exampleOne() {
        int[][][] numbers = new int[2][4][3];
        numbers[0][2][2] = 101;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                for (int k = 0; k < numbers[i][j].length; k++) {
                    System.out.print(numbers[i][j][k] + "\t");
                }
                System.out.println();
            }
            System.out.println("--------------");
        }
    }

    public static void exampleTwo() {
        int[][][] numbers = new int[3][3][3];
        int sum = 33;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                for (int k = 0; k < numbers[i][j].length; k++) {
                    numbers[i][j][k] += sum;
                    sum += 3;
                    System.out.print(numbers[i][j][k] + "\t");
                }
                System.out.println();
            }
            System.out.println("-------");
        }
    }

    public static void exampleThree() {
        int[][][] numbers = {
                {{1,2,3},{4,5,6},{7,8,9}},
                {{10,20,30},{40,50,60}},
                {{700,800},{900,1000}}
        };

        for (int[][] number : numbers) {
            for (int[] num : number) {
                for (int n : num) {
                    System.out.print(n + "\t");
                }
                System.out.println();
            }
            System.out.println("-----");
        }
    }
}