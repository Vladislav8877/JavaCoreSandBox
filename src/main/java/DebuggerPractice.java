public class DebuggerPractice {
    public static void main(String[] args) {
        System.out.println("Начинаем подсчет...");

        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
            System.out.println("Добавили " + i + ", теперь сумма = " + sum);
        }

        System.out.println("Итоговая сумма: " + sum);
    }
}