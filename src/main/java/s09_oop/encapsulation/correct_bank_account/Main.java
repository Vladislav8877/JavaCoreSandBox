package s09_oop.encapsulation.correct_bank_account;

import java.lang.reflect.Field;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CorrectBankAccount account = new CorrectBankAccount("Vladislav", "L-01-123", "1990");
        System.out.println(account);                      // неявно вызывает toString()

        account.deposit(new BigDecimal("500.00"));        // строго через String: new BigDecimal(0.1)
        account.withdraw(new BigDecimal("300.00"));       // принял бы неточный double
        System.out.println(account);

        try {
            account.withdraw(new BigDecimal("-100"));     // нарушение: сумма <= 0
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            account.withdraw(new BigDecimal("1000"));     // нарушение: больше баланса
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // account.balance = new BigDecimal("1000000");           НЕ КОМПИЛИРУЕТСЯ: balance has private access
        System.out.println(account.verifyPin("0000"));    // false

        try {
            Field field = CorrectBankAccount.class.getDeclaredField("balance");
            field.setAccessible(true);
            field.set(account, new BigDecimal("100000000"));
            System.out.println(account.getBalance());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}