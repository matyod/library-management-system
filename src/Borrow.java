public class Borrow extends Transaction{
    // constructors
    public Borrow(String patronIDToBorrow, String bookIDToBorrow, String borrowDate){
        super(patronIDToBorrow, bookIDToBorrow, borrowDate, 'B', "");
        setTransactionType("Borrow");
    }
    public Borrow(){}

    // methods
    @Override
    public void setTransactionType(String typeBorrow){
        this.transactionType = typeBorrow;
    }
    public void addBorrowObjIntoTransactionList(Borrow borrowObj){
        transactionList.add(borrowObj);
    }
    @Override
    public void displayTransactionList(Transaction transObj){
        System.out.println("Transaction ID: " + transObj.getTransactionID() +
                "\nTransaction date: " + transObj.getTransactionDate() +
                "\nPatron ID: " + transObj.getTransactionPatron() +
                "\nBook ID: " + transObj.getTransactionBook() +
                "\nTransaction type: " + transObj.getTransactionType() +
                "\n--------------------------------------------------");
    }
}