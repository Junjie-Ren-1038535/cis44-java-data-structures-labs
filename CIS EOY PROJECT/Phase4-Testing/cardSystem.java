import java.time.Instant;
import java.util.*;
public class cardSystem{
    private static final long TRANSFER_WINDOW_MS = 90L * 60 * 1000;
    private HashMap<String, CommuterCard> cardList = new HashMap<String, CommuterCard>();
    private int applyDiscount(int origionalPrice){
        return origionalPrice / 2;
    }
    private static int totalTransaction = 0;
    private String stationName = "N/A";
    public cardSystem(String stationName, ArrayList<CommuterCard> cardData){
        this.stationName = stationName;
        if(cardData == null){
            System.out.println("Invalid data");
            return;
        }
        for(int i = 0; i < cardData.size(); i++){
            cardList.put(cardData.get(i).getCardID(), cardData.get(i));
        }
    }
    public void registerCard(CommuterCard card){
        if(card == null){
            System.out.println("Invalid data");
            return;
        }
        if(cardList.containsKey(card.getCardID())){
            System.out.println("Already Had information of this card!");
            return;
        }
        cardList.put(card.getCardID(), card);
    }
    public void scanCard(String cardID, int ticketPrice, String finalStation){
        scanCard(cardID, ticketPrice, finalStation, Instant.now().toEpochMilli());
    }
    public void scanCard(String cardID, int ticketPrice, String finalStation, long timestamp){
        if(cardList.get(cardID) == null){
            System.out.println("No Card Associated with this ID found");
            return;
        }
        CommuterCard card = cardList.get(cardID);
        transactionNode lastTransaction = card.getTransaction();
        int finalFare = ticketPrice;
        long curTime = timestamp;
        if(card.getTransaction() != null && ((curTime - lastTransaction.getTime() >= 0) &&(curTime - lastTransaction.getTime()) < TRANSFER_WINDOW_MS)){
            finalFare = applyDiscount(finalFare);
        }
        if(card.getBalance() < finalFare){
            System.out.println("Insufficient Balance");
            return;
        } else {
            totalTransaction++;
            transactionNode newTransaction = new transactionNode(totalTransaction, finalFare, stationName, finalStation, timestamp);
            card.addTransaction(newTransaction);
            card.setBalance(card.getBalance() - finalFare);
        }

        /*if(lastTransaction == null){
            if(card.getBalance() < ticketPrice){
                System.out.println("Insufficient Balance");
                return;
            }
            totalTransaction ++;
            transactionNode newTransaction = new transactionNode(totalTransaction, ticketPrice, stationName, finalStation, Instant.now().toEpochMilli());
            card.addTransaction(newTransaction);
            card.setBalance(card.getBalance() - ticketPrice);
        }
        else{
            long curTime = Instant.now().toEpochMilli();
            if((curTime - lastTransaction.getTime()) < TRANSFER_WINDOW_MS){
                ticketPrice = applyDiscount(ticketPrice);
                if(card.getBalance() < ticketPrice){
                    System.out.println("Insufficient Balance");
                    return;
                }
                totalTransaction ++;
                transactionNode newTransaction = new transactionNode(totalTransaction, ticketPrice, stationName, finalStation, Instant.now().toEpochMilli());
                card.addTransaction(newTransaction);
                card.setBalance(card.getBalance() - ticketPrice);
            }else{
                if(card.getBalance() < ticketPrice){
                    System.out.println("Insufficient Balance");
                    return;
                }
                totalTransaction ++;
                transactionNode newTransaction = new transactionNode(totalTransaction, ticketPrice, stationName, finalStation, Instant.now().toEpochMilli());
                card.addTransaction(newTransaction);
                card.setBalance(card.getBalance() - ticketPrice);
            }
        }*/
    }

    public void printRecentTap(String id){
        if(cardList.get(id) == null){
            System.out.println("No Card Associated with this ID found");
            return;
        }
        CommuterCard card = cardList.get(id);
        transactionNode lastTransaction = card.getTransaction();
        for(int i = 0; i < 10; i++) {
            if(lastTransaction == null){
                System.out.println("This is the end of recent transactions.");
                break;
            }
            System.out.println("Transaction # " + String.format("%09d", lastTransaction.getID()));
            System.out.println("Fare: $ " + String.format("%.2f", (double)lastTransaction.getFare()/100));
            System.out.println("Initial Station: "+ lastTransaction.getIS());
            System.out.println("Destination: " + lastTransaction.getFS());
            Date time = new Date(lastTransaction.getTime());
            System.out.println("Time: " + time.toString());
            System.out.println();
            lastTransaction = lastTransaction.next();
        }
    }
}