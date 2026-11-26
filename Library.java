
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class Library extends LibraryOperations {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;

    public int generateMemberId() {
        return nextMemberId++;
    }

    public boolean memberExists(int memberId) {

        for (LibraryMember member : members) {
            if (member.getMemberId() == memberId) {
                return true;
            }
        }

        return false;
    }

    public void registerMember(LibraryMember member) {

        if (memberExists(member.getMemberId())) {
            System.out.println("Member ID already exists!");
            return;
        }

        members.add(member);
        System.out.println("Member Registered Successfully!");
        System.out.println("Member ID: " + member.getMemberId());
    }

    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No members registered!");
            return;
        }

        for (LibraryMember member : members) {
            member.displayMemberDetails();
        }
    }

    public void searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                member.displayMemberDetails();
                return;
            }
        }

        System.out.println("Member not found!");
    }

    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    @Override
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        System.out.printf("%-10s %-25s %-20s %-18s %-10s%n",
                "Book ID", "Book Name", "Author",
                "Category", "Copies");

        for (Book book : books) {

            System.out.printf("%-10d %-25s %-20s %-18s %-10d%n",
                    book.getBookId(),
                    book.getBookName(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getAvailableCopies());
        }

        System.out.println("Total Books: " + books.size());

        System.out.println("\nBooks with zero available copies:");

        boolean found = false;

        for (Book book : books) {

            if (book.getAvailableCopies() == 0) {
                System.out.println(book.getBookName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No unavailable books.");
        }
    }

    public void searchBook(int bookId) {

        Book book = bookMap.get(bookId);

        if (book != null) {
            book.displayBookDetails();
        } else {
            System.out.println("Book not found!");
        }
    }

    @Override
    public void issueBook(int bookId, int memberId) {

        if (!memberExists(memberId)) {
            System.out.println("Member not found!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                nextRecordId++,
                memberId,
                bookId,
                book.getBookName()
        );

        issueRecords.put(record.getRecordId(), record);
        issuedBookIds.add(bookId);

        System.out.println("\nBook Issued Successfully!");
        System.out.println("Member: " + getMemberName(memberId));
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: "
                + book.getAvailableCopies());
    }

    private String getMemberName(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                return member.getMemberName();
            }
        }

        return "Unknown";
    }

    @Override
    public void returnBook(int bookId, int memberId) {

        if (!memberExists(memberId)) {
            System.out.println("Member not found!");
            return;
        }

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId
                    && record.getMemberId() == memberId
                    && record.isActive()) {

                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No active issue record found!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        activeRecord.setIssueStatus("Returned");

        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId && record.isActive()) {
                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: "
                + book.getAvailableCopies());
    }

    public void displayIssuedBooks(boolean activeOnly) {

        if (issueRecords.isEmpty()) {
            System.out.println("No issue records available!");
            return;
        }

        boolean found = false;

        for (IssueRecord record : issueRecords.values()) {

            if (!activeOnly || record.isActive()) {
                record.displayIssueDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No active issue records!");
        }
    }

    public void removeBook(int bookId) {

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (issuedBookIds.contains(bookId)) {
            System.out.println("Cannot remove a book with active issues!");
            return;
        }

        books.remove(book);
        bookMap.remove(bookId);

        System.out.println("Book Removed Successfully!");
    }

    public void generateReport() {

        int totalCopies = 0;
        int activeIssues = 0;

        System.out.println("\n---------- LIBRARY REPORT ----------");

        System.out.println("Total Books Registered: " + books.size());
        System.out.println("Total Members Registered: " + members.size());

        for (IssueRecord record : issueRecords.values()) {

            if (record.isActive()) {
                activeIssues++;
            }
        }

        for (Book book : books) {
            totalCopies += book.getAvailableCopies();
        }

        System.out.println("Total Active Issues: " + activeIssues);
        System.out.println("Total Available Copies: " + totalCopies);

        System.out.println("\nBooks Currently Unavailable:");

        boolean found = false;

        for (Book book : books) {

            if (book.getAvailableCopies() == 0) {
                System.out.println(book.getBookName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("All books have available copies.");
        }

        System.out.println("Unique Issued Book IDs: " + issuedBookIds);
    }
}
