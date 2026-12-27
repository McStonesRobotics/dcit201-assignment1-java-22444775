// Name: Noble Ekpe Thompson
// Student ID: 22444775
// Question1: Encapsulation

public class WalletTest {
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("Tom McDonald", "0241234566", "2468");
        MoMoWallet wallet2 = new MoMoWallet("Troy Dax", "0204566213", "1234");
        System.out.println("==== MOBILE MONEY WALLET TEST ====");

        System.out.println("\n1. Valid deposit:");
        System.out.println(wallet1.deposit(7000));

        System.out.println("\n2. Invalid deposit:");
        System.out.println(wallet1.deposit(0));

        System.out.println("\n3. Withdrawal with wrong PIN:");
        System.out.println(wallet1.withdraw(500, "9549"));

        System.out.println("\n4. Successful withdrawal:");
        System.out.println(wallet1.withdraw(1500, "2468"));

        System.out.println("\n5. Transfer GHS 500 to Dax:");
        System.out.println(wallet1.transfer(wallet2, 500,"2468"));

        System.out.println("\n6. Withdarwal larger than balance:");
        System.out.println(wallet1.withdraw(6000, "2468"));

        System.out.println("\n7. Withdrawal exceeding daily limit:");
        System.out.println(wallet1.withdraw(4000,"2468"));

        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("2468", "8642"));

        System.out.println("Testing new PIN:");
        System.out.println(wallet1.withdraw(100, "8642"));

        System.out.println("\n9. Invalid phone number:");

        try{MoMoWallet wallet3 = new MoMoWallet("Ben Tennyson", "1234567890", "1221");}
        catch (IllegalArgumentException e){
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("\n======= FINAL WALLET DETAILS ========");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\n Transactions in Tom's wallet:" + wallet1.getTransactionCount());
        System.out.println(" Transactions in Troy's wallet:" + wallet2.getTransactionCount());
    }
}
