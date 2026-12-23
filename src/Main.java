public class Main {

        public static void main(String[] args) {

                // Create Library Manager
                LibraryManager library = new LibraryManager();

                // Create Books
                Book book1 = new Book(
                                "B001",
                                "The World",
                                "Robert C. Martin");

                Book book2 = new Book(
                                "B002",
                                "Coding is Fun",
                                "James Gosling");

                // Add Books
                System.out.println("\n===== Add Books =====");

                library.addBook(book1);
                library.addBook(book2);

                // Create Members
                Member member1 = new Member(
                                "M001",
                                "Nimal",
                                "nimal@gmail.com",
                                "Student");

                Member member2 = new Member(
                                "M002",
                                "Kamal",
                                "kamal@gmail.com",
                                "Staff");

                // Register Members
                System.out.println("\n===== Register Members =====");

                library.registerMember(member1);
                library.registerMember(member2);

                // Borrow Book
                System.out.println("\n===== Borrow Book =====");

                library.borrowBook("M001", "B001");

                // Calculate Fine
                System.out.println("\n===== Calculate Fine =====");

                double fine = library.calculateFine("Student", 3);

                System.out.println("Fine Amount: Rs. " + fine);

                // Return Book
                System.out.println("\n===== Return Book =====");

                library.returnBook("L1");

                // Display Book Details
                System.out.println("\n===== Book Details =====");

                book1.printDetails();

                // Generate Monthly Report
                System.out.println("\n===== Monthly Report =====");

                library.generateReport();

                // Save Data
                System.out.println("\n===== Database Operations =====");

                library.saveToDatabase();

                // Create Notification
                System.out.println("\n===== Notification =====");

                Notification notification = new Notification(
                                "N001",
                                "Your book is due soon.",
                                "Email");

                library.sendEmail(
                                member1.getEmail(),
                                notification.getMessage());

                library.sendSMS(
                                "0771234567",
                                notification.getMessage());

                System.out.println("\n");
                // System.out.println("\n===== Program Completed =====");
        }
}