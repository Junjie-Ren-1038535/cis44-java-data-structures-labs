import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class transactionNode {
    /*+------------------------------------------------------------------+
            |Transaction                                                       |
            --------------------------------------------------------------------
            | - initialStation: String                                         |
            | - finalStation: String                                           |
            | - fare: int                                                      |
            | - id: int                                                        |
            | - time: long                                                     |
            --------------------------------------------------------------------
            | + Transaction(int id, int fare, String IS, String FS, long time) |
            | + getIS(): String                                                |
            | + getFS(): String                                                |
            | + getFare(): int                                                 |
            | + getID(): int                                                   |
            | + getTime(): long                                                |
            ----------------------*/
    private String initialStation = "N/A";
    private String finalStation = "N/A";
    private int fare = 0;
    private int id = 0;
    private long time = 0;
    private transactionNode next = null;
    private transactionNode prev = null;
    public transactionNode(int id, int fare, String IS, String FS, long time){
        initialStation = IS;
        finalStation = FS;
        this.fare = fare;
        this.id = id;
        this.time = time;
    }
    public String getIS(){
        return initialStation;
    }
    public String getFS(){
        return finalStation;
    }
    public int getFare() {
        return fare;
    }
    public int getID() {
        return id;
    }
    public long getTime() {
        return time;
    }
    public transactionNode next(){
        return next;
    }
    public transactionNode prev(){
        return prev;
    }
    public void setNext(transactionNode next) {
        this.next = next;
    }
    public void setPrev(transactionNode prev) {
        this.prev = prev;
    }
    @Override
    public String toString(){
        Instant now = Instant.ofEpochMilli(this.getTime());
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
        String curTime = f.format(now);
        String returnString = "Transaction ID: " + this.id +"\nTime: " + curTime +
                              "\nFrom: " + this.initialStation + "\nDestination: " + this.finalStation +
                              "\nFee: " + this.getFare();
        return returnString;
    }
}
