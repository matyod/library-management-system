public class Return extends Transaction{
    // constructors
    public Return(String patronIDToReturn, String bookIDToReturn, String returnDate){
        super(patronIDToReturn, bookIDToReturn, returnDate, 'R', "");
        setTransactionType("Return");
    }
    public Return(){}

    // methods
    @Override
    public void setTransactionType(String typeReturn){
        this.transactionType = typeReturn;
    }
    public void addReturnObjIntoTransactionList(Return returnObj){
        transactionList.add(returnObj);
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