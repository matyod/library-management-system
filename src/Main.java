import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class Main {

  // attributes
  static Scanner scan = new Scanner(System.in);
  static Book bookObjectAccessManager = new Book(); // central point to access bookList ArrayList<>
  static Patron patronObjectAccessManager = new Patron(); // central point to access patronList ArrayList<>
  static Borrow borrowObjectAccessManager = new Borrow(); // central point to access Borrow private properties
  static Return returnObjectAccessManager = new Return();
  static Transaction transactionObjectAccessManager = new Transaction(); // central point to access transactionList ArrayList<>
  static Regex regexObjManager = new Regex();

  // main method
  public static void main(String[] args) {
    boolean userChoiceBackToMainMenuOuterLoop;
    do {
      userChoiceBackToMainMenuOuterLoop = true;
      boolean userMainMenuChoiceSwitchLoop;
      do {
        boolean userMainMenuChoiceLoop;
        int userMainMenuChoice;
        do {
          userMainMenuChoiceLoop = true;
          userMainMenuChoice = 0;
          mainMenu();
          try {
            userMainMenuChoice = scan.nextInt();
            scan.nextLine();
            userMainMenuChoiceLoop = false; // receive valid input --> exit loop
          } catch (InputMismatchException ime) {
            System.out.println(
              "Input digit based on the menu only!\nError: " + ime
            );
            scan.nextLine(); // clear input value in scanner buffer
          }
        } while (userMainMenuChoiceLoop);

        userMainMenuChoiceSwitchLoop = true;
        switch (userMainMenuChoice) {
          case 1:
            registerPatron();
            break;
          case 2:
            getPatronDetails();
            break;
          case 3:
            registerBook();
            break;
          case 4:
            getBookDetails();
            break;
          case 5:
            queryBookTitle();
            break;
          case 6:
            // query patron ID -> query book ID -> borrow
            String resultQueryPatronToBorrow = queryPatron();
            // System.out.println(resultQueryPatronToBorrow);
            if (!resultQueryPatronToBorrow.isEmpty()) {
              String resultQueryBook = queryBook();
              if (!resultQueryBook.isEmpty()) {
                transactionBorrow(resultQueryPatronToBorrow, resultQueryBook);
                changeBookStatusAfterBorrow(resultQueryBook);
              }
            }
            // if found, here the resultQueryPatronToBorrow contain the patronID value
            break;
          case 7:
            // query patron ID -> query book ID from arraylist -> return
            String resultQueryPatronToReturn = queryPatron();
            // System.out.println(resultQueryPatronToBorrow);
            if (!resultQueryPatronToReturn.isEmpty()) {
              transactionReturn(resultQueryPatronToReturn);
            }
            // if found, here the resultQueryPatronToBorrow contain the patronID value
            break;
          case 8:
            getTransactionDetails();
            break;
          case 9:
            System.exit(0);
          default:
            System.out.println("Input digit based on the menu only!\n");
            userMainMenuChoiceSwitchLoop = false;
        }
      } while (!userMainMenuChoiceSwitchLoop);

      boolean userChoiceReturnMainSwitchLoop;
      do {
        boolean userChoiceBackToMainMenuInnerLoop;
        int userChoiceReturnMain;
        do {
          userChoiceBackToMainMenuInnerLoop = true;
          userChoiceReturnMain = 0;
          System.out.println(
            "=======================\n" +
              "1. Return to main menu\n" +
              "2. EXIT SYSTEM\n" +
              "======================="
          );
          try {
            userChoiceReturnMain = scan.nextInt();
            scan.nextLine();
            userChoiceBackToMainMenuInnerLoop = false; // receive valid input --> exit loop
          } catch (InputMismatchException ime) {
            System.out.println("Input 1 or 2 only!\nError: " + ime + "\n");
            scan.nextLine(); // clear input value in scanner buffer
          }
        } while (userChoiceBackToMainMenuInnerLoop);

        userChoiceReturnMainSwitchLoop = true;
        switch (userChoiceReturnMain) {
          case 1:
            break;
          case 2:
            userChoiceBackToMainMenuOuterLoop = false;
            System.exit(0);
          default:
            System.out.println("Input 1 or 2 only!");
            userChoiceReturnMainSwitchLoop = false;
        }
      } while (!userChoiceReturnMainSwitchLoop);
    } while (userChoiceBackToMainMenuOuterLoop);
  }

  // methods
  public static void mainMenu() {
    System.out.println(
      "========== LMS MAIN MENU ==========\n" +
        "\t1. Register patron\n" +
        "\t2. Get patron details\n" +
        "\t3. Register book\n" +
        "\t4. Get book details\n" +
        "\t5. Search book\n" +
        "\t6. Borrow book\n" +
        "\t7. Return book\n" +
        "\t8. Get transaction details\n" +
        "\t9. Exit\n" +
        "==================================="
    );
  }

  public static void registerPatron() {
    System.out.println("-------------------");
    System.out.println(
      "Enter name (start with uppercase, then letters and spaces only):"
    );
    String name = validateStringUserInput(
      scan,
      regexObjManager.getRegexPatronName()
    );

    System.out.println(
      "Enter email (lowercase letters, digits, periods, hyphens, underscores only):"
    );
    String email = validateStringUserInput(
      scan,
      regexObjManager.getRegexPatronEmail()
    );

    System.out.println("Enter phone number (starts with 601 without hyphen):");
    long phoneNumber = validateLongUserInput(
      scan,
      regexObjManager.getRegexPatronPhoneNumber()
    );

    Patron newPatronObj = new Patron(name, email, phoneNumber);
    patronObjectAccessManager.addPatronList(newPatronObj);

    name = email = "";
    phoneNumber = 0L;
  }

  public static void getPatronDetails() {
    //System.out.println("-----------------------------");
    if ((patronObjectAccessManager.getPatronList()).isEmpty()) {
      System.out.println("No patron has been registered.");
    } else {
      patronObjectAccessManager.displayPatronList();
    }
  }

  public static void registerBook() {
    System.out.println("---------------------");
    System.out.println(
      "Enter book title (start with uppercase, then letters and spaces only):"
    );
    String bookTitle = validateStringUserInput(
      scan,
      regexObjManager.getRegexBookTitle()
    );

    System.out.println(
      "Enter book author (start with uppercase, then letters and spaces only):"
    );
    String bookAuthor = validateStringUserInput(
      scan,
      regexObjManager.getRegexBookAuthor()
    );

    System.out.println(
      "Enter book genre (start with uppercase, then letters and spaces only):"
    );
    String bookGenre = validateStringUserInput(
      scan,
      regexObjManager.getRegexBookGenre()
    );

    System.out.println(
      "Enter book publisher (start with uppercase, then letters and spaces only):"
    );
    String bookPublisher = validateStringUserInput(
      scan,
      regexObjManager.getRegexBookPublisher()
    );

    System.out.println(
      "Enter book ISBN (without space\n" +
        "978-[983 or 967 or 629]-1 digit-5 digits-1 digit) or\n" +
        "978-[983 or 967 or 629]-2 digits-4 digits-1 digit) or\n" +
        "978-[983 or 967 or 629]-3 digits-3 digits-1 digit) or\n" +
        "978-[983 or 967 or 629]-4 digits-2 digits-1 digit) or\n" +
        "978-[983 or 967 or 629]-5 digits-1 digit-1 digit) or:"
    );
    String bookISBN = validateStringUserInputBookISBN(
      scan,
      regexObjManager.getRegexBookISBNArray()
    );

    Book newBookObj = new Book(
      bookTitle,
      bookAuthor,
      bookGenre,
      bookPublisher,
      bookISBN
    );
    bookObjectAccessManager.addBookList(newBookObj);

    bookTitle = bookAuthor = bookGenre = bookPublisher = bookISBN = "";
  }

  public static void getBookDetails() {
    //System.out.println("-----------------------------------");

    if ((bookObjectAccessManager.getBookList()).isEmpty()) {
      System.out.println("No book has been registered.");
    } else {
      bookObjectAccessManager.displayBookList();
    }
  }

  // TODO search book by title
  public static void queryBookTitle() {
    System.out.println("Enter book title (letters and spaces only):");
    String findBookTitle = validateStringUserInput(
      scan,
      regexObjManager.getRegexQueryBookTitle()
    );

    ArrayList<String> queryBookTitleResult = new ArrayList<String>();
    ArrayList<String> queryBookIDResult = new ArrayList<String>();
    for (Book bookObj : bookObjectAccessManager.getBookList()) {
      if (
        ((bookObj.getBookTitle()).toLowerCase()).contains(
          findBookTitle.toLowerCase()
        )
      ) {
        queryBookTitleResult.add(bookObj.getBookTitle());
        queryBookIDResult.add(bookObj.getBookID());
      }
    }
    if (!queryBookTitleResult.isEmpty() && !queryBookIDResult.isEmpty()) {
      for (int i = 0; i < queryBookTitleResult.size(); i++) {
        System.out.println(
          (i + 1) +
            ". " +
            queryBookTitleResult.get(i) +
            " " +
            "(" +
            queryBookIDResult.get(i) +
            ")"
        );
      }
    } else {
      System.out.println("No book found");
    }
  }

  public static String queryPatron() {
    // TODO validate
    int patronIDNotFound = 1;
    String resultQueryPatronID;
    do {
      String searchPatronID = "";
      resultQueryPatronID = "";
      System.out.println("Patron ID (6 digits):");
      searchPatronID = validateStringUserInput(
        scan,
        regexObjManager.getRegexPatronID()
      );
      // searchPatronID = scan.nextLine();

      resultQueryPatronID = patronObjectAccessManager.queryPatronID(
        searchPatronID
      );

      if (resultQueryPatronID.equals("Not found")) {
        boolean repeatEnterUserInput = false;
        do {
          System.out.println(
            "---------------------\n" +
              "Patron ID not found\n" +
              "1. Re-enter patron ID\n" +
              "2. Return to main menu\n" +
              "0. EXIT SYSTEM\n" +
              "---------------------"
          );

          try {
            patronIDNotFound = scan.nextInt();
            scan.nextLine();
            repeatEnterUserInput = true;
          } catch (InputMismatchException ime) {
            System.out.println(
              "Input digit based on the menu only!\nError: " + ime
            );
            scan.nextLine(); // clear input value in scanner buffer
          }
        } while (!repeatEnterUserInput);

        switch (patronIDNotFound) {
          case 1:
            break;
          case 2:
            searchPatronID = "";
            resultQueryPatronID = "";
            break;
          case 0:
            System.exit(0);
          default:
            System.out.println("Input digit based on the menu only!\n");
        }
      }
    } while (resultQueryPatronID.equals("Not found") && patronIDNotFound == 1);
    return resultQueryPatronID;
  }

  public static String queryBook() {
    // TODO validate
    // TODO maybe need to find based on title then show ID to choose
    int bookIDNotFound = 1;
    String resultQueryBookID;
    do {
      String searchBookID = "";
      resultQueryBookID = "";
      System.out.println("Book ID (BK, then 9 digits):");
      searchBookID = validateStringUserInput(
        scan,
        regexObjManager.getRegexBookID()
      );
      // searchBookID = scan.nextLine();

      resultQueryBookID = bookObjectAccessManager.queryBookID(searchBookID);

      if (resultQueryBookID.equals("Not found")) {
        boolean repeatEnterUserInput = false;
        do {
          System.out.println(
            "---------------------\n" +
              "Book ID not found\n" +
              "1. Re-enter book ID\n" +
              "2. Return to main menu\n" +
              "0. EXIT SYSTEM\n" +
              "---------------------"
          );

          try {
            bookIDNotFound = scan.nextInt();
            scan.nextLine();
            repeatEnterUserInput = true;
          } catch (InputMismatchException ime) {
            System.out.println(
              "Input digit based on the menu only!\nError: " + ime
            );
            scan.nextLine(); // clear input value in scanner buffer
          }
        } while (!repeatEnterUserInput);

        switch (bookIDNotFound) {
          case 1:
            break;
          case 2:
            searchBookID = "";
            resultQueryBookID = "";
            break;
          case 0:
            System.exit(0);
          default:
            System.out.println("Input digit based on the menu only!\n");
        }
      } else if (
        resultQueryBookID.equals(
          "Book is currently unavailable, it has been borrowed."
        )
      ) {
        boolean repeatEnterUserInput = false;
        do {
          System.out.println(
            "---------------------\n" +
              resultQueryBookID +
              "\n" +
              "1. Re-enter book ID\n" +
              "2. Return to main menu\n" +
              "0. EXIT SYSTEM\n" +
              "---------------------"
          );

          try {
            bookIDNotFound = scan.nextInt();
            scan.nextLine();
            repeatEnterUserInput = true;
          } catch (InputMismatchException ime) {
            System.out.println(
              "Input digit based on the menu only!\nError: " + ime
            );
            scan.nextLine(); // clear input value in scanner buffer
          }
        } while (!repeatEnterUserInput);

        switch (bookIDNotFound) {
          case 1:
            break;
          case 2:
            searchBookID = "";
            resultQueryBookID = "";
            break;
          case 0:
            System.exit(0);
          default:
            System.out.println("Input digit based on the menu only!\n");
        }
      }
    } while (
      (resultQueryBookID.equals("Not found") ||
        resultQueryBookID.equals(
          "Book is currently unavailable, it has been borrowed."
        )) &&
      bookIDNotFound == 1
    );
    return resultQueryBookID;
  }

  public static void transactionBorrow(
    String patronIDToBorrow,
    String bookIDToBorrow
  ) {
    // TODO validate
    String dateBorrow = "";
    System.out.println("Enter date (dd/mm/yyyy):");
    dateBorrow = validateStringDateUserInput(
      scan,
      regexObjManager.getRegexTransDate()
    );
    //dateBorrow = scan.nextLine();

    Patron patronObj = null;
    // now get patron obj to add borrowed books
    for (Patron patronObjIterator : patronObjectAccessManager.getPatronList()) {
      if ((patronObjIterator.getPatronID()).equals(patronIDToBorrow)) {
        patronObj = patronObjIterator; // assign the patron object
        break; // break out of for loop
      }
    }

    Book bookObj = null;
    // now get patron obj to add borrowed books
    for (Book bookObjIterator : bookObjectAccessManager.getBookList()) {
      if ((bookObjIterator.getBookID()).equals(bookIDToBorrow)) {
        bookObj = bookObjIterator; // assign the book object
        break; // break out of for loop
      }
    }

    Borrow borrowBook = new Borrow(
      patronIDToBorrow,
      bookIDToBorrow,
      dateBorrow
    );
    borrowObjectAccessManager.addBorrowObjIntoTransactionList(borrowBook);
    patronObj.addBookBorrowed(bookObj);
    System.out.println("Book borrowed successfully.");

    dateBorrow = patronIDToBorrow = bookIDToBorrow = "";
  }

  public static void changeBookStatusAfterBorrow(String queryBookID) {
    for (Book i : bookObjectAccessManager.getBookList()) {
      if (i.getBookID().equals(queryBookID)) {
        if (i.getBookStatus().equals("Available")) {
          i.setBookStatus("Borrowed");
        }
      }
    }
  }

  public static void transactionReturn(String patronIDToReturn) {
    // TODO validate
    System.out.println("Book ID to return (BK, then 9 digits):");
    String booksBorrowedToReturn = validateStringUserInput(
      scan,
      regexObjManager.getRegexBookID()
    );
    // String booksBorrowedToReturn = scan.nextLine();
    String dateReturn = "";
    System.out.println("Enter date (dd/mm/yyyy):");
    dateReturn = validateStringDateUserInput(
      scan,
      regexObjManager.getRegexTransDate()
    );

    for (Patron patronObj : patronObjectAccessManager.getPatronList()) {
      if ((patronObj.getPatronID()).equals(patronIDToReturn)) {
        // check the patron ID
        if ((patronObj.getBooksListBorrowedByPatron()).isEmpty()) {
          System.out.println("No borrowed books record.");
        } else {
          boolean bookFound = false;
          for (Book booksBorrowed : patronObj.getBooksListBorrowedByPatron()) {
            if (booksBorrowed.getBookID().equals(booksBorrowedToReturn)) {
              patronObj.getBooksListBorrowedByPatron().remove(booksBorrowed);
              booksBorrowed.setBookStatus("Available");
              Return returnBook = new Return(
                patronIDToReturn,
                booksBorrowed.getBookID(),
                dateReturn
              );
              returnObjectAccessManager.addReturnObjIntoTransactionList(
                returnBook
              );
              System.out.println("Book returned successfully.");
              booksBorrowedToReturn = dateReturn = "";
              bookFound = true;
              break;
            }
          }
          if (!bookFound) {
            System.out.println("This book is not in patron's possession.");
          }
        }
        // break; // break out of loop because patron has found
      }
    }
  }

  public static void getTransactionDetails() {
    if ((Transaction.transactionList).isEmpty()) {
      System.out.println("No transaction has been made.");
    } else {
      ArrayList<Transaction> transArray =
        transactionObjectAccessManager.getTransactionList();
      for (Transaction transObj : transArray) {
        if (transObj.getTransactionType().equals("Borrow")) {
          borrowObjectAccessManager.displayTransactionList(transObj);
        } else if (transObj.getTransactionType().equals("Return")) {
          returnObjectAccessManager.displayTransactionList(transObj);
        }
      }
    }
  }

  public static String validateStringUserInput(
    Scanner scan,
    String regexPattern
  ) {
    String userStringInput;
    boolean validInput;

    do {
      userStringInput = "";
      validInput = false;
      try {
        userStringInput = scan.nextLine();
        if (userStringInput.isEmpty()) {
          System.out.println("No value. Please input a value: ");
        } else if (!(Pattern.matches(regexPattern, userStringInput))) {
          System.out.println("Invalid format. Please input a valid format: ");
          // Prompt for input again inside the catch block
          userStringInput = "";
        } else {
          validInput = true;
        }
      } catch (PatternSyntaxException pse) {
        System.out.println(
          "Invalid format. Error: " + pse + "\nPlease input a valid format: "
        );
        // Prompt for input again inside the catch block
        userStringInput = "";
      }
    } while (!validInput);
    return userStringInput;
  }

  public static long validateLongUserInput(Scanner scan, String regexPattern) {
    long userLongInput;
    boolean validInput;

    do {
      userLongInput = 0L;
      validInput = false;
      try {
        // userLongInput = scan.nextLong();
        // scan.nextLine();
        String userInput = scan.nextLine().trim();
        // String checkPhoneNumRegex = Long.toString(userLongInput); // temporary parse long to string to check regex
        if (userInput.isEmpty()) {
          System.out.println("No value. Please input a value: ");
        } else {
          // userLongInput = Long.parseLong(userInput); // parse String to long
          // String checkPhoneNumRegex = Long.toString(userLongInput); // temporary parse long to string to check regex

          // if (!(Pattern.matches(regexPattern, checkPhoneNumRegex))) {
          if (!(Pattern.matches(regexPattern, userInput))) {
            System.out.println("Invalid format. Please input a valid format: ");
            // Prompt for input again inside the catch block
          } else {
            userLongInput = Long.parseLong(userInput);
            validInput = true;
          }
        }
      } catch (
        PatternSyntaxException
        | InputMismatchException
        | NumberFormatException pse
      ) {
        System.out.println(
          "Invalid format. Error: " + pse + "\nPlease input a valid format: "
        );
        // Prompt for input again inside the catch block
        // scan.nextLine();
      }
    } while (!validInput);
    return userLongInput;
  }

  public static String validateStringUserInputBookISBN(
    Scanner scan,
    String[] regexPatterns
  ) {
    String userStringInput;
    boolean validInput;

    do {
      userStringInput = "";
      validInput = false;
      try {
        userStringInput = scan.nextLine();
        if (userStringInput.isEmpty()) {
          System.out.println("No value. Please input a value: ");
        } else {
          boolean userInputMatchesPattern = false;
          for (String ISBNRegex : regexPatterns) {
            if (Pattern.matches(ISBNRegex, userStringInput)) {
              userInputMatchesPattern = true;
              break;
            }
          }
          if (!userInputMatchesPattern) {
            System.out.println("Invalid format. Please input a valid format: ");
          } else {
            validInput = true;
          }
        }
      } catch (PatternSyntaxException pse) {
        System.out.println(
          "Invalid format. Error: " + pse + "\nPlease input a valid format: "
        );
        // Prompt for input again inside the catch block
        userStringInput = "";
      }
    } while (!validInput);
    return userStringInput;
  }

  public static String validateStringDateUserInput(
    Scanner scan,
    String regexPattern
  ) {
    String userStringDateInput;
    boolean validInput;

    do {
      userStringDateInput = "";
      validInput = false;
      try {
        userStringDateInput = scan.nextLine();
        if (userStringDateInput.isEmpty()) {
          System.out.println("No value. Please input a value: ");
        } else if (!(Pattern.matches(regexPattern, userStringDateInput))) {
          System.out.println("Invalid format. Please input a valid format: ");
          // Prompt for input again inside the catch block
          userStringDateInput = "";
        } else {
          // format and parse date in the format specified
          SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
          // parse into Date object to check
          try {
            Date date = sdf.parse(userStringDateInput);
            Date currentDate = new Date();
            validInput = true;
            // check user input date after current date
            if (date.after(currentDate)) {
              System.out.println(
                "Invalid date. Please input date up to today: "
              );
              userStringDateInput = "";
              validInput = false;
            }
          } catch (ParseException pe) {
            System.out.println(
              "Invalid date format. Error: " +
                pe +
                "\nPlease input a valid date format: "
            );
            userStringDateInput = "";
          }
        }
      } catch (PatternSyntaxException pse) {
        System.out.println(
          "Invalid format. Error: " + pse + "\nPlease input a valid format: "
        );
        // Prompt for input again inside the catch block
        userStringDateInput = "";
      }
    } while (!validInput);
    return userStringDateInput;
  }
}
