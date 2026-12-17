package s09_oop.encapsulation.correct_bank_account;

import java.math.BigDecimal;                              // точный десятичный тип для денег

public class CorrectBankAccount {
    private final String owner;                           // неизменяемое: владелец не меняется
    private final String number;                          // неизменяемое: номер счёта
    private final String pin;                             // String, а не int: не теряем ведущие нули
    private BigDecimal balance = BigDecimal.ZERO;         // начальный баланс 0; единственное изменяемое поле

    public CorrectBankAccount(String owner, String number, String pin) {
        if (owner == null || owner.isBlank()) {           // защита инварианта при создании
            throw new IllegalArgumentException("Владелец не может быть пустым");
        }
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Номер счёта не может быть пустым");
        }
        if (pin == null || !pin.matches("\\d{4}")) {      // regex: ровно 4 цифры
            throw new IllegalArgumentException("PIN должен состоять из 4 цифр");
        }
        this.owner = owner;                               // присваиваем только после всех проверок
        this.number = number;
        this.pin = pin;
    }

    public String getOwner() { return owner; }            // только чтение, сеттера нет
    public String getNumber() { return number; }
    public BigDecimal getBalance() { return balance; }    // безопасно: BigDecimal неизменяем, утечки нет

    public boolean verifyPin(String input) {              // PIN хранится, но наружу не отдаётся:
        return pin.equals(input);                         // внешний код получает только ответ да/нет
    }

    public void deposit(BigDecimal amount) {
        checkPositive(amount);                            // сначала проверка
        balance = balance.add(amount);                    // BigDecimal неизменяем: add возвращает НОВЫЙ объект
    }

    public void withdraw(BigDecimal amount) {
        checkPositive(amount);
        if (amount.compareTo(balance) > 0) {              // compareTo, а не equals: 1.0 и 1.00 равны по значению
            throw new IllegalStateException(
                    "Недостаточно средств: баланс " + balance + ", запрошено " + amount);
        }
        balance = balance.subtract(amount);               // состояние меняется только после успешных проверок
    }

    private void checkPositive(BigDecimal amount) {       // private: деталь реализации, нужна только внутри
        if (amount == null || amount.signum() <= 0) {     // signum(): -1, 0 или 1
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
    }

    @Override
    public String toString() {                            // вместо printInfo: класс возвращает текст, не печатает
        return String.format("%s | %s | %.2f", owner, number, balance);
    }
}