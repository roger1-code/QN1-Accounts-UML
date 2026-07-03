public class Main {
    public static void main(String[] args) {
        Customer c = new Customer("Amina");
        SavingsAccount s = new SavingsAccount("S001", 100000, 5);
        CurrentAccount ca = new CurrentAccount("C001", 50000, 20000);

        s.withdraw(20000);
        s.addInterest();
        ca.withdraw(60000);
        c.addAccount(s);
        c.addAccount(ca);

        System.out.println(s.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total worth: " + c.totalWorth());
    }
}
