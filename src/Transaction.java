import java.util.ArrayList;

public class Transaction{
    // attributes
    private static int latestRunningTransactionID = 0;
    protected String transactionID;
    protected String transactionDate;
    protected String transactionPatron;
    protected String transactionBook;
    protected String transactionType;
    protected static ArrayList<Transaction> transactionList = new ArrayList<Transaction>();

    // constructors
    public Transaction(String patronIDToBorrowOrReturn, String bookIDToBorrowOrReturn, String borrowOrReturnDate, char padBorrowOrReturnChar, String transactionType){
        ++latestRunningTransactionID;
        this.transactionID = padBorrowOrReturnChar + String.format("%09d", latestRunningTransactionID);
        this.transactionDate = borrowOrReturnDate;
        this.transactionPatron = patronIDToBorrowOrReturn;
        this.transactionBook = bookIDToBorrowOrReturn;
        this.transactionType = transactionType;
    }
    public Transaction(){}

    // methods
    public String getTransactionID(){
        return transactionID;
    }
    public String getTransactionDate(){
        return transactionDate;
    }
    public String getTransactionPatron(){
        return transactionPatron;
    }
    public String getTransactionBook(){
        return transactionBook;
    }
    public String getTransactionType(){
        return transactionType;
    }
    public ArrayList<Transaction> getTransactionList(){
        return transactionList;
    }
    public void setTransactionType(String type){}
    public void displayTransactionList(Transaction transObj){}
}