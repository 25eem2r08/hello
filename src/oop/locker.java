package oop;

public class locker {
    private int money = 50000;

    public void deposit(int amount) {
        if (amount > 0) {
            money = money + amount;
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= money) {
            money = money - amount;
        } else {
            System.out.println("invalid");
        }
    }

    public int checkbalance() {
        return money;
    }
}
class lockerapp{
    public static void main (String[] args) {
        locker l = new locker();
        System.out.println("balance before deposit "+l.checkbalance());

        l.deposit(0);
        System.out.println("balance after deposit "+l.checkbalance());

        l.withdraw(60000);
        System.out.println("final balance "+l.checkbalance());

    }
}