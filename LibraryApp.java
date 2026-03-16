import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter book title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author name: ");
            String author = scanner.nextLine();

            System.out.print("Enter number of pages: ");
            int pages = scanner.nextInt();

            Book book = new Book(title, author, pages);
            System.out.println("Book added successfully: " + book);

        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please try again.");
        } finally {
            scanner.close();
            System.out.println("Program ended safely.");
        }
    }
}
