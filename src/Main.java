public class Main {

        public static void main(String[] args) {

                LibraryManager library = new LibraryManager();

                // Add Books
                System.out.println("===== Add Books =====");

                Book book1 = new Book(
                                "B001",
                                "The World",
                                "Robert C. Martin");

                Book book2 = new Book(
                                "B002",
                                "Coding is Fun",
                                "James Gosling");

                library.addBook(book1);
                library.addBook(book2);

                // Register Members
                System.out.println("\n===== Register Members =====");

                Member student = new StudentMember(
                                "M001",
                                "Nimal",
                                "nimal@gmail.com");

                Member staff = new StaffMember(
                                "M002",
                                "Kamal",
                                "kamal@gmail.com");

                library.registerMember(student);
                library.registerMember(staff);

                // Borrow Book
                System.out.println("\n===== Borrow Book =====");

                library.borrowBook("B001", "M001");

                // Calculate Fine
                System.out.println("\n===== Calculate Fine =====");

                double studentFine = library.calculateFine("Student", 3);
                double staffFine = library.calculateFine("Staff", 3);

                System.out.println("Student Fine: Rs. " + studentFine);
                System.out.println("Staff Fine: Rs. " + staffFine);

                // Return Book
                System.out.println("\n===== Return Book =====");

                if (!library.getLoans().isEmpty()) {
                        String loanId = library.getLoans().get(0).getId();
                        library.returnBook(loanId);
                }

                // Book Details
                System.out.println("\n===== Book Details =====");

                for (Book book : library.getBooks()) {
                        book.printDetails();
                        System.out.println();
                }

                library.generateReport();

                // Database Operations
                System.out.println("\n===== Database Operations =====");

                library.saveToDatabase();

                // Notifications
                System.out.println("\n===== Notification =====");

                library.sendEmail(
                                "nimal@gmail.com",
                                "Your book is due soon.");

                library.sendSMS(
                                "0771234567",
                                "Your book is due soon.");

                // LSP Demonstration
                System.out.println("\n===== LSP Demonstration =====");

                student.payFine(30.0);
                staff.payFine(15.0);

                System.out.println("\n===== Program Completed =====");
        }
}