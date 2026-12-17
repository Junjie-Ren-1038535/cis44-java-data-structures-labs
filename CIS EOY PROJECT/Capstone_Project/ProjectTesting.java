import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;

public class ProjectTesting {
    static class Test{
        static void assertTrue(boolean b, String statement){
            if(b){
                System.out.println("Passed: " + statement);
            }else{
                System.out.println("Failed: " + statement);
            }
        }
        static void testHappyCase(){
            System.out.println("--Testing Happy Case--");
            ArrayList<CommuterCard> cardData = new ArrayList<>();
            CommuterCard c0 = new CommuterCard("C1000");
            CommuterCard c1 = new CommuterCard("C1001");
            CommuterCard c2 = new CommuterCard("C1002");
            CommuterCard c3 = new CommuterCard("C1003");
            CommuterCard c4 = new CommuterCard("C1004");
            cardData.add(c0);
            cardData.add(c1);
            cardData.add(c2);
            cardData.add(c3);
            cardData.add(c4);
            cardSystem system1 = new cardSystem("Los Angeles", cardData);
            c0.setBalance(1000);
            system1.scanCard("C1000", 100, "Sacramento");
            system1.printRecentTap("C1000");
            System.out.println();

            System.out.println("Testing another transaction within 90 minutes: \n");
            system1.scanCard("C1000", 100, "Sacramento");
            system1.printRecentTap("C1000");

            System.out.println("\nTesting another transaction over 90 minutes: \n");
            system1.scanCard("C1000", 100, "Sacramento", Instant.now().toEpochMilli() + 90L * 60 * 1000 + 1);
            system1.printRecentTap("C1000");

            System.out.println("\nTesting Card0's balance: \n");
            System.out.println("Balance: " + String.format("%.2f",(double)c0.getBalance()/100));

            System.out.println("\nTesting register new cards after system initialize: \n");
            CommuterCard c5 = new CommuterCard("C1005");
            system1.registerCard(c5);
            c5.setBalance(10000);
            system1.scanCard("C1005", 8500, "Seattle");
            system1.printRecentTap("C1005");

            System.out.println("\nTesting Card5's balance: \n");
            System.out.println("Balance: " + String.format("%.2f",(double)c5.getBalance()/100));
            System.out.println();
        }
        static void testUnhappyCase(){
            System.out.println("Test Unhappy Cases:");
            System.out.println("Testing station with no data");
            cardSystem system1 = new cardSystem("Sacramento", null);
            System.out.println("Testing Register card to a system with no cards and print transaction: ");
            CommuterCard card = new CommuterCard("C1010");
            system1.registerCard(card);
            system1.printRecentTap("C1010");

            System.out.println();
            System.out.println("Testing adding transaction over the card's balance and print history:");
            system1.scanCard("C1010",100,"Riverside");
            system1.printRecentTap("C1010");

            System.out.println();
            System.out.println("Testing scanning a card that doesnt exist:");
            system1.scanCard("C0010", 100, "Paris");

            System.out.println();
            System.out.println("Adding a card Already existed:");
            system1.registerCard(card);

            System.out.println();
            System.out.println("Registering a null card");
            system1.registerCard(null);

            System.out.println();
            System.out.println("Testing getting a transaction with non exitance card:");
            system1.printRecentTap("C0010");
        }
    }
    public static void main(String[] args) {
        Test.testHappyCase();
        Test.testUnhappyCase();
    }
}