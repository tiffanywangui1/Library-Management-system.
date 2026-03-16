public class Main {
    public static void main(String[] args) {
        // Creating objects
        Book myBook = new Book("Java Programming", "B001", "James Gosling");
        Student student = new Student("Alice", 101);
        Librarian librarian = new Librarian("Mr. Smith", 501);

        // Demonstrating inheritance and method calls
        System.out.println("--- Library Activity ---");
        student.performDuty();
        librarian.performDuty();
        
        myBook.displayDetails();
        myBook.borrowItem();
        
        // Search demonstration
        if (myBook.search("Java")) {
            System.out.println("Found match for 'Java' in titles.");
        }
    }
}
