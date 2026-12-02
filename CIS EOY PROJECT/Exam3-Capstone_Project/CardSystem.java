import java.time.Instant;
import java.util.*;
public class CardSystem{
    private HashMap<String, CommuterCard> cardList = new HashMap<String, CommuterCard>();
    private int applyDiscount(int origionalPrice){
        return origionalPrice / 2;
    }
    private static int totalTransaction = 0;
    private String StationName = "N/A";
    CardSystem(String StationName, ArrayList<CommuterCard> cardData){
        this.StationName = StationName;
        for(int i = 0; i < cardData.size(); i++){
            cardList.put(cardData.get(i).getCardID(), cardData.get(i));
        }
    }
    public void registerCard(CommuterCard card){
        cardList.put(card.getCardID(), card);
    }
    public void scanCard(String cardID, int ticketPrice, String finalStation){
        if(cardList.get(cardID) == null){
            System.out.println("No Card Associated with this ID found");
            return;
        }
        CommuterCard card = cardList.get(cardID);
        TransactionNode lastTransaction = card.getTransaction();
        if(lastTransaction == null){
            if(card.getBalance() < ticketPrice){
                System.out.println("Insufficient Balance");
                return;
            }
            totalTransaction ++;
            TransactionNode newTransaction = new TransactionNode(totalTransaction, ticketPrice, StationName, finalStation, Instant.now().toEpochMilli());
            card.addTransaction(newTransaction);
            card.setBalance(card.getBalance() - ticketPrice);
        }
        else{
            long curTime = Instant.now().toEpochMilli();
            if((curTime - lastTransaction.getTime()) < 1800000L){
                ticketPrice = applyDiscount(ticketPrice);
                if(card.getBalance() < ticketPrice){
                    System.out.println("Insufficient Balance");
                    return;
                }
                totalTransaction ++;
                TransactionNode newTransaction = new TransactionNode(totalTransaction, ticketPrice, StationName, finalStation, Instant.now().toEpochMilli());
                card.addTransaction(newTransaction);
                card.setBalance(card.getBalance() - ticketPrice);
            }else{
                if(card.getBalance() < ticketPrice){
                    System.out.println("Insufficient Balance");
                    return;
                }
                totalTransaction ++;
                TransactionNode newTransaction = new TransactionNode(totalTransaction, ticketPrice, StationName, finalStation, Instant.now().toEpochMilli());
                card.addTransaction(newTransaction);
                card.setBalance(card.getBalance() - ticketPrice);
            }
        }
    }
    public void printRecentTap(String id){
        if(cardList.get(id) == null){
            System.out.println("No Card Associated with this ID found");
            return;
        }
        CommuterCard card = cardList.get(id);
        TransactionNode lastTransaction = card.getTransaction();
        for(int i = 0; i < 10; i++) {
            if(lastTransaction == null){
                System.out.println("This is the end of recent transactions.");
                break;
            }
            System.out.println("Transaction # " + lastTransaction.getID());
            System.out.println("Fare: $ " + (double)lastTransaction.getFare()/100);
            System.out.println("Initial Station: "+ lastTransaction.getIS());
            System.out.println("Destination: " + lastTransaction.getFS());
            Date time = new Date(lastTransaction.getTime());
            System.out.println("Time: " + time.toString());
            lastTransaction = lastTransaction.next();
        }
    }
}