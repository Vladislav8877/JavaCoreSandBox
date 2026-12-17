package s09_oop.encapsulation.easy_example;

public class Main {
    public static void main(String[] args) {

        BankAccount accountOne = new BankAccount("Vladislav","L-01-123",1990);
        accountOne.printInfo();

        accountOne.deposit(500.0);
        accountOne.withdraw(300.0);
        // accountOne.withdraw(300.0);

        // accountOne.deposit(-100.0);
        accountOne.withdraw(-100.0);
    }
}
