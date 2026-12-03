package s07_basicJava.stringPractice;

import java.util.Locale;

public class PracticeString {
    public static void main(String[] args) {
//        exampleOne();
//        exampleTwo();
//        exampleThree();
        exampleFour();
//        exampleFive();
    }

    public static void exampleOne() {
        String json = """
                {
                "name": Vladislav,
                "age": 23,
                "Skills": [JavaCore,Sql]
                }
                """;
        System.out.println(json);
    }

    public static void exampleTwo() {
        String name = "Vladislav";
        int age = 23;
        double balance = 350_000.0;

        String info = String.format("Name: %s || Age: %d || Balance: %.2f",name, age, balance);
        System.out.println(info);
    }

    public static void exampleThree() {
        String name = "Vladislav";
        int length = name.length();
        System.out.println(length + ": длина строк");
    }

    public static void exampleFour() {
        String a = "Vlad";
        String b = "Vlad";
        String c = new String("Vlad"); // создается в куче

        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equals(b));  // equals - сравнивает содержимое с учётом регистра

        String name1 = "Vlad";
        String name2 = "vlad";
        System.out.println(name1.equalsIgnoreCase(name2)+" метод equalsIgnoreCase"); // сравнивает без учёта регистра
    }

    public static void exampleFive() {
        // String immutable - после создания объекта String его внутр. содержимое нельзя изменить
        String text = "Hello";
        System.out.println(text.toUpperCase()); // метод не изм. первоначальную строку - он возвращает новую в верхнем регистре
        System.out.println(text);
        text = text.toUpperCase();
        System.out.println(text);


    }




}
