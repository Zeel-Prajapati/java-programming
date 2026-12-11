package OOP;

class Bank {
    private int balance = 5000;

    public void setBalance(int b) {
        balance = b;
    }

    public int getBalance() {
        return balance;
    }

}

public class encapsulation {

    public static void main(String[] args) {
        Bank b1 = new Bank();
        System.out.println(b1.getBalance());
        b1.setBalance(10000);

        System.out.println(b1.getBalance());
    }

}
