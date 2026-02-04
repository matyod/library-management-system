import java.util.ArrayList;
import java.util.InputMismatchException;

public class Patron{
    // attributes
    private static int latestRunningPatronID = 0;
    private String patronID;
    private String patronName;
    private String patronEmail;
    private long patronPhoneNumber;
    private static ArrayList<Patron> patronList = new ArrayList<Patron>();
    private ArrayList<Book> booksListBorrowedByPatron = new ArrayList<Book>(); // not static since a specific patron has its own list of borrowedBooks

    // constructors
    public Patron(String name, String email, long phoneNumber){
        ++latestRunningPatronID;
        this.patronID = String.format("%06d", latestRunningPatronID);
        this.patronName = name;
        this.patronEmail = email;
        this.patronPhoneNumber = phoneNumber;
    }
    public Patron(){}

    // methods
    public String getPatronID(){
        return patronID;
    }
    public String getPatronName(){
        return patronName;
    }
    public String getPatronEmail(){
        return patronEmail;
    }
    public long getPatronPhoneNumber(){
        return patronPhoneNumber;
    }
    public ArrayList<Patron> getPatronList(){
        return patronList;
    }
    public void addPatronList(Patron patronObj){
        patronList.add(patronObj);
    }
    public void addBookBorrowed(Book bookObjToAdd){
        booksListBorrowedByPatron.add(bookObjToAdd);
    }
    public ArrayList<Book> getBooksListBorrowedByPatron(){
        return booksListBorrowedByPatron;
    }
    public void displayPatronList(){
        for(Patron patronObj: patronList){
            System.out.println("-----------------------------" +
                    "\nPatron ID: " + patronObj.getPatronID() +
                    "\nPatron name: " + patronObj.getPatronName() +
                    "\nPatron email: " + patronObj.getPatronEmail() +
                    "\nPatron phone number: " + patronObj.getPatronPhoneNumber() +
                    "\nBooks borrowed in possession:");

            if(patronObj.getBooksListBorrowedByPatron().isEmpty()){
                System.out.println("\tNo books borrowed yet.");
            } else {
                for(Book booksBorrowed: patronObj.getBooksListBorrowedByPatron()){
                    System.out.println("\t- " + booksBorrowed.getBookID() + " (" + booksBorrowed.getBookTitle() + ")");
                }
            }
            System.out.println("-----------------------------");
        }
    }
    public String queryPatronID(String searchPatronID){
        for(Patron i: patronList){
            if(i.getPatronID().equals(searchPatronID)){
                return i.getPatronID();
            }
        }
        return "Not found";
    }
}