
public class Main {

        public static void main(String[] args) {

                // Create Library Manager
                LibraryManager library = new LibraryManager();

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

                StudentMember member1 = new StudentMember(
                                "M001",
                                "Nimal",
                                "nimal@gmail.com");

                StaffMember member2 = new StaffMember(
                                "M002",
                                "Kamal",
                                "kamal@gmail.com");

                // Register Members
                System.out.println("\n===== Register Members =====");

                library.registerMember(member1);
                library.registerMember(member2);

                System.out.println("\n===== Borrow Book =====");

                library.borrowBook("M001", "B001");

                System.out.println("\n===== Calculate Fine =====");

                double studentFine = library.calculateFine("Student", 3);

                double staffFine = library.calculateFine("Staff", 3);

                System.out.println("Student Fine: Rs. " + studentFine);
                System.out.println("Staff Fine: Rs. " + staffFine);

                System.out.println("\n===== Return Book =====");

                library.returnBook("L1");

                System.out.println("\n===== Book Details =====");

                book1.printDetails();

                System.out.println("\n===== Monthly Report =====");

                library.generateReport();

                System.out.println("\n===== Database Operations =====");

                library.saveToDatabase();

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

                System.out.println("\n===== PayFine (LSP) =====");

                Member student = new StudentMember(
                                "M004",
                                "Saman",
                                "saman@gmail.com");

                Member staff = new StaffMember(
                                "M005",
                                "Amal",
                                "amal@gmail.com");

                student.payFine(30);
                staff.payFine(15);

                System.out.println("\n");

        }
}
