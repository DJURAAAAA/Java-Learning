public class Loan {
    private String date;
    private String memberName;
    private String bookTitle;

    public Loan(String date, String memberName, String bookTitle) {
        this.date = date;
        this.memberName = memberName;
        this.bookTitle = bookTitle;
    }

    public String getDate() { return date; }
    public String getMemberName() { return memberName; }
    public String getBookTitle() { return bookTitle; }
}