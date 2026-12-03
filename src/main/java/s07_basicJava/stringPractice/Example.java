package s07_basicJava.stringPractice;

/*public class JavaBookNine {

    static void practik(){
    }
    public static void main(String[] args) {//Многострочный литера(Text Block)
        String json = """
                {
                "name": "Alice",
                "age": 18,
                "Skills": [Java,Sql] // спросить у ai подробнее за это!
                }
                """;
        System.out.println(json);
    }
}
 */


/* public class JavaBookNine {
    public static void main(String[] args) {

        String name = "Vlad";
        int age = 22;
        double balance = 33_321_456.98;

        String info = String.format("Name: %s, Age: %d, Balance: %.2f", name,age,balance); //форматирование строк
        System.out.println(info); //обход длинной конкатенации с +
    }
}


/*
public class JavaBookNine {
    public static void main(String[] args) {

        double price = 99.999;
        System.out.println(String.format("Цена: %.2f евро.",price)); //форматирование чисел(в памяти тоже число)
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {

        int n = 5;
        System.out.println(String.format("Число: [%5d]",n));  //ширина поля и выравнивание
        System.out.println(String.format("Число: [%-5d]",n));
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {
        String text = "Java";
        System.out.println(String.format("Text: [%10s]",text));
        System.out.println(String.format("Text: [%-10s]",text)); //строки с выравниванием
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {

        double procent = 0.125;
        System.out.println(String.format("Procent: %.1f%%", procent*100));  //проценты
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {

        String name = "Анна";
        int tasks = 4;
        double time = 12.3456;

        String report = String.format("Имя: %s%nЗадач выполнено: %d%nЗатрачено времени %.1f ч."
                , name, tasks, time);
        System.out.println(report);
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {
        int apples = 12;
        int melon = 22;
        System.out.println(String.format("у меня есть %d яблок, а у тебя есть %d арбузов",apples,melon));
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Inter your name: ");
        String name = sc.nextLine();
        System.out.print("Inter your age: ");
        int age = sc.nextInt();
        System.out.print("Inter your balance: ");
        double balance = sc.nextDouble();

        String info = String.format("Name: %s%nAge: %d%nBalance: %.2f"
                ,name,age,balance);
        System.out.println(info);
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {
        double price = 1234.56;
        System.out.println(String.format(Locale.FRANCE, "Price: %.2f EUR.",price)); //Локаль
    }
}
 */

/*
public class JavaBookNine {
    public static void main(String[] args) {
        Date now = new Date();
        System.out.println(String.format("Date: %tD",now));  //форматирование даты и времени
        System.out.println(String.format("Time: %tT",now));
    }
}
 */


/*
public class JavaBookNine {
    public static void main(String[] args) {
        String name = "Anna";
        int answer = 45;
        int question = 50;
        double procent = (double)answer/question*100;

        String exam = String.format(Locale.GERMANY,"Name: %s%nCorrect Answer: %d%nPasted Exam: %.1f%%"
                ,name,answer,procent);
        System.out.println(exam);
    }
}
 */

// Основные методы String;

/* public class JavaBookNine {
    public static void main(String[] args) {

        String name = "Vlad";
        int length = name.length();
        System.out.println(length+" - длина слова"); // метод length()

        String input = "";
        if(input.length()==0){
            System.out.println("Строка пустая");
        }
    }
}
 */

/* public class JavaBookNine {
    public static void main(String[] args) {

        String nameSister = "Elizaveta";
        String firstThree = nameSister.substring(0,3); //метод substring(startIndex, endIndex)
        System.out.println(firstThree);

        String name = "Vladislav";
        String lastFour = name.substring(name.length()-4);
        System.out.println("Последние 4-е буквы - "+lastFour);

        String surname = "Azarov";
        String lastThree = surname.substring(3,6);
        System.out.println("Последние 3 буквы - "+ lastThree);

        String fileName = "document.pdf";
        int index = fileName.indexOf(".");
        String extension = fileName.substring(index + 1);
        System.out.println(extension);

    }
}
 */

/* public class JavaBookNine {

    public static void main(String[] args) {

        String email = "ivan.petrov@mail.com";
        int doIndex = email.indexOf('.'); // метод indexOf()
        System.out.println("Первая точка на позиции "+doIndex);

        String text = "Я люблю Java";
        int index = text.indexOf("java"); // не находит и возвращает -1!
        System.out.println(index);

        String text2 = "Я люблю свою Кису";
        int index2 = text2.indexOf("Кису"); // находит и возвращает первое вхождение подстроки
        System.out.println(index2);

       String magic = "abracadabra";
       int firstA = magic.indexOf('a'); // 0
       int secondA = magic.indexOf('a', firstA+1);
       System.out.println(firstA+" "+secondA);

       String fileName = "report.final.version.docx";
       int lastDot = fileName.lastIndexOf('.');
       String extension = fileName.substring(lastDot+1);
       System.out.println(extension+" - расширение файла");

    }
}
 */

/* public class JavaBookNine {
    public static void main(String[] args) {

        String city = "Minsk";
        char first = city.charAt(0);
        System.out.println("первая буква - "+first); // метод charAt(index); Вернул первую букву

        String word = "Vladislav";
        if(Character.isUpperCase(word.charAt(0))){
            System.out.println("Слово начинаеться с большой буквы"); // проверка на первую большую букву
        }

      String text = "Привет";
        for(int i = 0; i < text.length(); i++){
            System.out.println("Индекс: "+i+" = "+text.charAt(i)); // Перебрать все символы строк
        }
    }
}
 */

/* public class JavaBookNine{
    public static void main(String[] args) {

        String text = "Word";
        char[] characters = text.toCharArray();
        // метод toCharArray(); преобр. строки в массив
        for(char c : characters){
            System.out.println(c);
        }
    }
}
 */

/* public class JavaBookNine{
    public static void main(String[] args) {

        String text = "Я люблю изучать новые темы";
        String newText = text.replace("темы","темы каждый день");
        System.out.println(text);
        System.out.println(newText);
        // метод replace(); заменяет подстроки не изменяя исходную переменную выдавая новую
        String book = "Я люблю читать книги";
        String newBook = book.replace("читать","много");
        System.out.println(newBook);

    }
}
 */

/* public class JavaBookNine {
    public static void main(String[] args) {

        String name = " Vlad ";
        System.out.println(name.trim());
        // метод trim()/strip() удлаяют лишние пробелы в строке. strip() - в новых проектах
        String surname = "Azarov    ";
        String newSurname = surname.strip();
        System.out.println(newSurname);
    }
}
 */
// Example;

/* public class JavaBookNine {
    public static void main(String[] args) {

        String fullName = "Azarov Vladislav Igorevich";
        int firstSpace = fullName.indexOf(' ');
        String name = fullName.substring(firstSpace+1,fullName.indexOf(' ',firstSpace+1));
        System.out.println(name);

        // поиск домена;

        String email = "vladazarov44@gmail.com";
        int index = email.indexOf('@');
        String domen = email.substring(index+1);
        System.out.println(domen);

        // поиск всех схождений с буквой "a";

        String text = "абракадабра";
        int indexText = text.indexOf('а');

        while(indexText!=-1){
            System.out.println("Буква \"a\" найдена на позиции: "+ indexText);
            indexText = text.indexOf('а',indexText+1);
        }

        String words = "Programming";
        String newWord = words.substring(6,11);
        System.out.println(newWord);
    }
}
 */

// Сравнивание строк equals/equalsIgnoreCase/compareTo

/* public class JavaBookNine {
    public static void main(String[] args) {

        String a = "Vlad";
        String b = "Vlad";
        String c = new String("Vlad");
        System.out.println(a==b+" метод equals"); // сравнивает ссылку
        System.out.println(a==c+" метод equals");
        System.out.println(a.equals(b)+" метод equals"); // equals - сравнивает содержимое с учётом регистра
        System.out.println(b.equals(c)+" метод equals");


        String name1 = "Vlad";
        String name2 = "vlad";
        System.out.println(name1.equalsIgnoreCase(name2)+" метод equalsIgnoreCase"); // сравнивает без учёта регистра

        String email1 = "vladazarov44@gmail.com";
        String email2 = "Vladazarov44@gmail.com";
        if(email1.equalsIgnoreCase(email2)){
            System.out.println("Почты совпадают!"+" метод equalsIgnoreCase");
        }

        System.out.println("apple".compareTo("banana")+" метод compareTo");
        System.out.println("apple".compareTo("apple")+" метод compareTo");
        System.out.println("banana".compareTo("apple")+" метод compareTo");
        String one = "cat";
        String two = "catalog";
        System.out.println(one.compareTo(two)+" метод compareTo");
        System.out.println("Java".compareToIgnoreCase("java")+" метод compareToIgnoreCase");// без учёта регистра

        String text = "Hello Word";
        System.out.println(text.startsWith("Hello")+" метод startsWith/endsWith");
        System.out.println(text.startsWith("")+" метод startsWith/endsWith");
        System.out.println(text.startsWith("Hel")+" метод startsWith/endsWith");
        System.out.println(text.startsWith("hel")+" метод startsWith/endsWith");
        System.out.println(text.endsWith("Word")+" метод startsWith/endsWith");
        System.out.println(text.endsWith("")+" метод startsWith/endsWith");
        System.out.println(text.startsWith("Word",6)+" метод startsWith/endsWith");
        String fileName1 = "document.pdf";
        String fileName2 = "photo.jpg";
        String fileName3 = "script.java";
        // проверяем расширение файлов
        System.out.println(fileName1.endsWith(".pdf")+" метод startsWith/endsWith");
        System.out.println(fileName2.endsWith(".png")+" метод startsWith/endsWith");
        System.out.println(fileName3.endsWith(".java")+" метод startsWith/endsWith");
        if(fileName1.endsWith(".pdf")){
            System.out.println("Это PDF документ"+" метод startsWith/endsWith");
        }
        if(fileName2.endsWith(".jpg")||fileName2.endsWith(".jpeg")){
            System.out.println("Это JPEG изображение"+" метод startsWith/endsWith");
        }

        String name = "Vladislav Azarov";
        System.out.println(name.contains("Vlad")+" метод contains");
        System.out.println(name.contains("Azarov"+" метод contains")); //чувст. к регистру!
        System.out.println(name.contains("av Aza"+" метод contains"));

        String person = "Petr,Anna,Sveta";
        String[] info = person.split(",");
        for(String inf : info){
            System.out.println(inf.trim());
        }System.out.println("Это был метод split()");
    }
}
 */

// StringBuilder;
 /* public class JavaBookNine {
    public static void main(String[] args) {

        //StringBuilder sb = new StringBuilder(); - пустой конструктор
        //StringBuilder sb = new StringBuilder("Hello"); - с значеним
        //StringBuilder sc = new StringBuilder(100) - создали с местом под 100 символов


        // метод append() - добавить в конце
       StringBuilder sb = new StringBuilder("Hello");
       sb.append(" Word!");
       sb.append(" It's so ");
       sb.append("beautiful!");
       System.out.println(sb);

       // метод insert() - втсавить значение в указанную позицию - в пределах длинны!!!
       sb.insert(0,"Wow ");
       sb.insert(34," Really!");
       System.out.println(sb);

       // метод delete - удалить символ с позиции start/end
        sb.delete(35,42);
        System.out.println(sb);

        // метод replace - заменить часть строки другим содержимым
        sb.replace(24,35,"wow and wow");
        System.out.println(sb);
        System.out.println(sb.length());
        sb.insert(35,"!");
        System.out.println(sb);

        // метод reverse - развернуть строку
        sb.reverse();
        System.out.println(sb);
        sb.reverse();

        // метод toString - преобразовать в обычную строку
        // метод setLength - обрезать или добавить строку до заданной длинны
        sb.setLength(45);
        System.out.println(sb);
        sb.setLength(15);
        System.out.println(sb);

        String[] names = {"Ivan,Petr,Vlad"};
        StringBuilder sc = new StringBuilder();
        for(int i = 0; i < names.length; i++){
            sc.append(names[i]);
        }System.out.println(sc);

        StringBuilder build = new StringBuilder("Hello Word!");
        String texts = build.toString(); // теперь "build" обычная строка

        System.out.println(sb.equals(sc));
        if(sb.toString().equals(sc.toString())){ // сравнивание через equals
            System.out.println("Равны");
        }
    }
}


public class JavaBookNine {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello, World");
        int index = sb.indexOf(",");
        sb.insert(index+2,"Java ");
        System.out.println(sb);

        StringBuilder rr = new StringBuilder("Я люблю Java!");
        int indexof = rr.indexOf("люблю");
        rr.delete(indexof,indexof+"люблю ".length());

        int indexof1 = rr.indexOf("Java");
        rr.replace(indexof1,indexof1+"Java".length(),"программирование");
        System.out.println(rr);
    }
}
  */