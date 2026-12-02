public class TransactionNode {
    /*+------------------------------------------------------------------+
            |Transaction                                                       |
            --------------------------------------------------------------------
            | - InitialStation: String                                         |
            | - FinalStation: String                                           |
            | - Fare: int                                                      |
            | - ID: int                                                        |
            | - time: long                                                     |
            --------------------------------------------------------------------
            | + Transaction(int id, int fare, String IS, String FS, long time) |
            | + getIS(): String                                                |
            | + getFS(): String                                                |
            | + getFare(): int                                                 |
            | + getID(): int                                                   |
            | + getTime(): long                                                |
            ----------------------*/
    private String InitialStation = "N/A";
    private String FinalStation = "N/A";
    private int Fare = 0;
    private int ID = 0;
    private long Time = 0;
    private TransactionNode next = null;
    private TransactionNode prev = null;
    public TransactionNode(int id, int fare, String IS, String FS, long time){
        InitialStation = IS;
        FinalStation = FS;
        Fare = fare;
        ID = id;
        Time = time;
    }
    public String getIS(){
        return InitialStation;
    }
    public String getFS(){
        return FinalStation;
    }
    public int getFare() {
        return Fare;
    }
    public int getID() {
        return ID;
    }
    public long getTime() {
        return Time;
    }
    public TransactionNode next(){
        return next;
    }
    public TransactionNode prev(){
        return prev;
    }
    public void setNext(TransactionNode next) {
        this.next = next;
    }
    public void setPrev(TransactionNode prev) {
        this.prev = prev;
    }
}
