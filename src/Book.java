import java.util.ArrayList;

public class Book {
    // attributes
    private static int latestRunningBookID = 0;
    private String bookID;
    private final String PAD_CHAR_BOOK_ID = "BK";
    private String bookTitle;
    private String bookAuthor ;
    private String bookGenre;
    private String bookPublisher;
    private String bookISBN;
    private String bookStatus;
    private static ArrayList<Book> bookList = new ArrayList<Book>();

    // constructors
    public Book(String bookTitle, String bookAuthor, String bookGenre, String bookPublisher, String bookISBN){
        ++latestRunningBookID;
        this.bookID = PAD_CHAR_BOOK_ID + String.format("%09d", latestRunningBookID);
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookGenre = bookGenre;
        this.bookPublisher = bookPublisher;
        this.bookISBN = bookISBN;
        this.bookStatus = "Available";
    }
    public Book(){};

    // methods
    public String getBookID(){
        return bookID;
    }
    public String getBookTitle(){
        return bookTitle;
    }
    public String getBookAuthor(){
        return bookAuthor;
    }
    public String getBookGenre(){
        return bookGenre;
    }
    public String getBookPublisher(){
        return bookPublisher;
    }
    public String getBookISBN(){
        return bookISBN;
    }
    public String getBookStatus(){
        return bookStatus;
    }
    public ArrayList<Book> getBookList(){
        return bookList;
    }
    public void setBookStatus(String status){
        this.bookStatus = status;
    }
    public void addBookList(Book bookObj){
        bookList.add(bookObj);
    }
    public void displayBookList(){
        for(Book i: bookList){
            System.out.println("-----------------------------------" +
                    "\nBook ID: " + i.getBookID() +
                    "\nBook title: " + i.getBookTitle() +
                    "\nBook author: " + i.getBookAuthor() +
                    "\nBook genre: " + i.getBookGenre() +
                    "\nBook publisher: " + i.getBookPublisher() +
                    "\nBook ISBN: " + i.getBookISBN() +
                    "\nBook status: " + i.getBookStatus() +
                    "\n-----------------------------------");
        }
    }
    public String queryBookID(String searchBookID){
        for(Book i: bookList){
            if(i.getBookID().equals(searchBookID)){
                if(i.getBookStatus().equals("Available")){
                    return i.getBookID();
                } else {
                    return "Book is currently unavailable, it has been borrowed.";
                }
            }
        }
        return "Not found";
    }
}