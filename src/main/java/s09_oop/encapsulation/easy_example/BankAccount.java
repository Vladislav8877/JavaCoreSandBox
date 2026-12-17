package s09_oop.encapsulation.easy_example;

public class BankAccount {
    private final String accountOwner;
    private final String accountNumber;
    private double accountBalance;
    private final int accountPin;

    public BankAccount(String accountOwner, String accountNumber,int accountPin) {
        this.accountOwner = accountOwner;
        this.accountNumber = accountNumber;
        this.accountPin = accountPin;
    }

    public String getAccountOwner() {return accountOwner;}
    public String getAccountNumber() {return accountNumber;}

    public void deposit(double amount) {
        if (amount > 0) {
            accountBalance += amount;
            System.out.println("Внесенна сумма: " + amount + "\nБаланс: " + accountBalance);
        } else {
            throw new IllegalArgumentException("Ошибка: некорректный ввод данных!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Сумма снятие: " + amount + "\nБаланс: " + accountBalance);
        } else if (amount <= 0) {
            throw new IllegalArgumentException("Ошибка: некорректный ввод данных");
        } else {
            throw new IllegalArgumentException("Ошибка: недостаточно средств на карте!");
        }
    }

    public void printInfo() {
        System.out.printf("AccountOwner: %s%nAccountNumber: %s%nBalance: %.2f%n",
                accountOwner,accountNumber,accountBalance);
    }
}