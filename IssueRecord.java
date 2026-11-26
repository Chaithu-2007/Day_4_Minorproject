
public class IssueRecord {

    private int recordId;
    private int memberId;
    private int bookId;
    private String bookName;
    private String issueStatus;

    public IssueRecord(int recordId, int memberId,
                       int bookId, String bookName) {

        this.recordId = recordId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.issueStatus = "Issued";
    }

    public int getRecordId() {
        return recordId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getIssueStatus() {
        return issueStatus;
    }

    public void setIssueStatus(String issueStatus) {
        this.issueStatus = issueStatus;
    }

    public boolean isActive() {
        return issueStatus.equals("Issued");
    }

    public void displayIssueDetails() {

        System.out.println("Record ID: " + recordId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Status: " + issueStatus);
        System.out.println("-----------------------------");
    }
}
