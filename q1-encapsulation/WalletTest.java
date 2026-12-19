public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Kwame Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Abena Ayisi", "0543658898", "4321");

        wallet1.deposit(3000.0);
        wallet1.deposit(-10.0);
        wallet2.deposit(500.0);

        wallet1.withdraw(200.0, "9999");
        wallet1.withdraw(500.0, "1234");
        wallet1.transfer(wallet2, 2000.0, "1234");

        wallet2.withdraw(5000.0, "4321");

        wallet1.deposit(3000.0);
        wallet1.withdraw(3000.0, "1234");

        wallet1.changePin("1234", "2468");
        wallet1.withdraw(200.0, "2468)");
        try {
            new MoMoWallet("Kofi Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone error: " + e.getMessage());
        }
        System.out.println(wallet1);
        System.out.println(wallet2);


    }
}

