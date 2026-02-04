public class Regex {
    private final String REGEX_PATRON_ID = "^\\d{6}$";
    private final String REGEX_PATRON_NAME = "^[A-Z][a-zA-Z\\s-.]{2,150}$"; // matches any letters min 2 and max 50 chars
    private final String  REGEX_PATRON_EMAIL = "^[a-z][a-z0-9._-]+@[a-z][a-z0-9.-]+\\.[a-z]{2,5}$"; // matches one or more small letters capital letters digits periods underscores hyphens, followed by a @, followed by one or more small letters capital letters digits periods underscores hyphens, followed by a period, followed by 2 to 5 small letters capital letters
    private final String  REGEX_PATRON_PHONE_NUMBER = "^601[0-9]{8,9}$";
    private final String REGEX_BOOK_ID = "^BK\\d{9}$";
    private final String REGEX_BOOK_TITLE = "^[A-Z][a-zA-Z\\s]*$"; // must mach a-zA-Z first, then 0 or more a-zA-Z\\s
    private final String REGEX_QUERY_BOOK_TITLE = "^[a-zA-Z\\s]*$"; // must mach a-zA-Z first, then 0 or more a-zA-Z\\s
    private final String REGEX_BOOK_AUTHOR = "^[A-Z][a-zA-Z\\s]*$"; // must mach a-zA-Z first, then 0 or more a-zA-Z\\s
    private final String REGEX_BOOK_GENRE = "^[A-Z][a-zA-Z\\s]*$"; // must mach a-zA-Z first, then 0 or more a-zA-Z\\s
    private final String REGEX_BOOK_PUBLISHER = "^[A-Z][a-zA-Z\\s]*$"; // must mach a-zA-Z first, then 0 or more a-zA-Z\\s
    // must mach 978- first, then must match either 983 or 967 or 629, then 2 set of total 6 digits, then 1 digit
    private final String[] REGEX_BOOK_ISBN = {"^978-(983|967|629)-\\d{1}-\\d{5}-\\d$", "^978-(983|967|629)-\\d{2}-\\d{4}-\\d$", "^978-(983|967|629)-\\d{3}-\\d{3}-\\d$", "^978-(983|967|629)-\\d{4}-\\d{2}-\\d$", "^978-(983|967|629)-\\d{5}-\\d{1}-\\d$"};
    private final String REGEX_TRANS_DATE = "^[\\d]{2}/[\\d]{2}/[\\d]{4}$";


    public String getRegexPatronID(){
        return REGEX_PATRON_ID;
    }
    public String getRegexPatronName(){
        return REGEX_PATRON_NAME;
    }
    public String getRegexPatronEmail(){
        return REGEX_PATRON_EMAIL;
    }
    public String getRegexPatronPhoneNumber(){
        return REGEX_PATRON_PHONE_NUMBER;
    }
    public String getRegexBookID(){
        return REGEX_BOOK_ID;
    }
    public String getRegexBookTitle(){
        return REGEX_BOOK_TITLE;
    }
    public String getRegexQueryBookTitle(){
        return REGEX_QUERY_BOOK_TITLE;
    }
    public String getRegexBookAuthor(){
        return REGEX_BOOK_AUTHOR;
    }
    public String getRegexBookGenre(){
        return REGEX_BOOK_GENRE;
    }
    public String getRegexBookPublisher(){
        return REGEX_BOOK_PUBLISHER;
    }
    public String[] getRegexBookISBNArray(){
        return REGEX_BOOK_ISBN;
    }
    public String getRegexTransDate(){
        return REGEX_TRANS_DATE;
    }
}