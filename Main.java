package CashRegister;

public class Main {
    public static void main(String[] args) {
        CashRegister register = new CashRegister(10);

        register.money = 100;
        
        System.out.println(register);

        register.purchase(19.99);

        register.refund(6.30);

        register.refund(1000);

        register.purchase(-10);
    }
}
