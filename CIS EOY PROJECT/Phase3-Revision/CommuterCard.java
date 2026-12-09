public class CommuterCard {

   /* +--------------------------------------+
            | CommuterCard                         |
            ----------------------------------------
            | - balance : int                      |
            | - transactions: List<transaction>    |
            | - lastTripTime: long                 |
            | - cardID : String                    |
            ----------------------------------------
            | + getBalance(): int                  |
            | + getTripTime(): long                |
            | + getTransactions():List<transaction>|
            | + setBalance(int bal): void          |
            | + addTransaction(): void             |*/
    private int balance = 0;
    private transactionNode head = null;
    private transactionNode tail = null;
    private long lastTripTime = 0;
    private String cardID = null;
    private int transactionCount = 0;

    public CommuterCard(String cardID){
        this.cardID = cardID;
    }

    public String getCardID() {
        return cardID;
    }

    public int getBalance(){
        return balance;
    }
    public long getLastTripTime(){
        return lastTripTime;
    }
    public transactionNode getTransaction(){
        return head;
    }
    public void setBalance(int bal){
        balance = bal;
    }
    public void addTransaction(transactionNode nTransaction){
        if(head == null) {
            head = nTransaction;
            tail = nTransaction;
            transactionCount++;
        }
        else {
            head.setPrev(nTransaction);
            nTransaction.setNext(head);
            head = nTransaction;
            transactionCount++;
        }
        if(transactionCount > 10){
            tail = tail.prev();
            tail.setNext(null);
        }
        lastTripTime = nTransaction.getTime();
    }
}
