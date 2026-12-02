public class CommuterCard {

   /* +--------------------------------------+
            | CommuterCard                         |
            ----------------------------------------
            | - balance : int                      |
            | - transactions: List<transaction>    |
            | - lastTripTime: long                 |
            | - CardID : String                    |
            ----------------------------------------
            | + getBalance(): int                  |
            | + getTripTime(): long                |
            | + getTransactions():List<transaction>|
            | + setBalance(int bal): void          |
            | + addTransaction(): void             |*/
    private int balance = 0;
    private TransactionNode head = null;
    private long lastTripTime = 0;
    private String CardID = null;

    public CommuterCard(String CardID){
        this.CardID = CardID;
    }

    public String getCardID() {
        return CardID;
    }

    public int getBalance(){
        return balance;
    }
    public long getLastTripTime(){
        return lastTripTime;
    }
    public TransactionNode getTransaction(){
        return head;
    }
    public void setBalance(int bal){
        balance = bal;
    }
    public void addTransaction(TransactionNode nTransaction){
        if(head == null) head = nTransaction;
        else {
            head.setPrev(nTransaction);
            nTransaction.setNext(head);
            head = nTransaction;
        }
        lastTripTime = nTransaction.getTime();
    }
}
