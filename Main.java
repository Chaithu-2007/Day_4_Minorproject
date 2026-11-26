
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    if (bookId <= 0 || copies < 0) {
                        System.out.println("Invalid book ID or copies!");
                        break;
                    }

                    Book book = new Book(
                            bookId, bookName, author, category, copies
                    );

                    library.addBook(book);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.searchBook(sc.nextInt());
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Enter Contact Number: ");
                    String studentContact = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();

                    if (year <= 0) {
                        System.out.println("Invalid year!");
                        break;
                    }

                    int studentId = library.generateMemberId();

                    Student student = new Student(
                            studentId,
                            studentName,
                            studentContact,
                            department,
                            year
                    );

                    library.registerMember(student);
                    break;

                case 5:
                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();

                    System.out.print("Enter Contact Number: ");
                    String facultyContact = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String facultyDepartment = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    int facultyId = library.generateMemberId();

                    Faculty faculty = new Faculty(
                            facultyId,
                            facultyName,
                            facultyContact,
                            facultyDepartment,
                            designation
                    );

                    library.registerMember(faculty);
                    break;

                case 6:
                    library.displayMembers();
                    break;

                case 7:
                    System.out.print("Enter Member ID: ");
                    library.searchMember(sc.nextInt());
                    break;

                case 8:
                    System.out.print("Enter Member ID: ");
                    int issueMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int issueBookId = sc.nextInt();

                    library.issueBook(issueBookId, issueMemberId);
                    break;

                case 9:
                    System.out.print("Enter Member ID: ");
                    int returnMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int returnBookId = sc.nextInt();

                    library.returnBook(returnBookId, returnMemberId);
                    break;

                case 10:
                    System.out.println("1. Display All Issue Records");
                    System.out.println("2. Display Active Issues Only");
                    System.out.print("Enter Choice: ");

                    int issueChoice = sc.nextInt();

                    if (issueChoice == 1) {
                        library.displayIssuedBooks(false);
                    } else if (issueChoice == 2) {
                        library.displayIssuedBooks(true);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 11:
                    library.generateReport();
                    break;

                case 12:
                    System.out.println("Thank you for using the library!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 12);

        sc.close();
    }
}
