import java.time.Instant;
import java.util.ArrayList;

public class Main {
    public static class test{
        static void assertTrue(boolean b, String statement){
            if(b){
                System.out.println("Passed: " + statement);
            }else{
                System.out.println("Failed: " + statement);
            }
        }

    }
    public static void main(String[] args){
        ArrayList<CommuterCard> list = new ArrayList<>();
        CommuterCard c1 = new CommuterCard("C001");
        CommuterCard c2 = new CommuterCard("C002");
        CommuterCard c3 = new CommuterCard("C003");

        list.add(c1);
        c1.setBalance(1000);
        c2.setBalance(1000);
        c3.setBalance(1000);

        cardSystem system1 = new cardSystem("Los Angeles", list);
        system1.scanCard("C001",100, "Sacramento");
        test.assertTrue(c1.getBalance() == 900, "Scan Card with non-zero Balance");
        system1.scanCard("C001", 100, "Seattle", Instant.now().toEpochMilli() + 90L * 60 * 1000 - 60);
        test.assertTrue(c1.getBalance() == 850, "Scan Card right before 90 minute window");
        system1.scanCard("C001", 100, "Seattle", Instant.now().toEpochMilli() + 2*(90L * 60 * 1000 + 60));
        test.assertTrue(c1.getBalance() == 750, "Scan Card immediately after 90 minute window");
        system1.registerCard(c2);
        system1.scanCard("C002",100, "Sacramento");
        test.assertTrue(c2.getBalance() == 900, "Scan Card added with registerCard()");
        system1.scanCard("C003",100, "Sacramento");
        test.assertTrue(c3.getBalance() == 1000, "Scan Card that is not added");
        cardSystem system2 = new cardSystem("Seattle", null);
        system2.registerCard(c3);
        system2.scanCard("C003", 200, "Los Angeles");
        test.assertTrue(c3.getBalance() == 800, "Initializing system with empty arraylist");
        test.assertTrue(Instant.now().toEpochMilli() - c3.getLastTripTime() < 60, "Get Last trip time ");
        test.assertTrue(c3.getCardID().equals("C003"), "Get card ID");
        transactionNode t1 = c3.getTransaction();
        system2.scanCard("C003", 100, "Ohio");
        test.assertTrue(t1.prev().equals(c3.getTransaction()), "Testing Transaction node");
    }
}