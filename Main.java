import java.util.ArrayList; // Requirement: Using Collections
import java.io.*;            // Requirement: File Access

public class Main {
    public static void main(String[] args) {
        // 1. Create an ArrayList to store multiple Book objects
        ArrayList<Book> libraryInventory = new ArrayList<>();

        // 2. LOAD data from file at the very start
        loadFromFile(libraryInventory);

        // 3. Adding objects to our Collection
        // (Only add these if the list is empty, or they will duplicate every time you run it!)
        if (libraryInventory.isEmpty()) {
            libraryInventory.add(new Book("Java Programming", "James Gosling", 300));
libraryInventory.add(new Book("Python Basics", "Guido van Rossum", 250));
        }

        Student student = new Student("Alice", 101);
        Librarian librarian = new Librarian("Mr. Smith", 501);

        System.out.println("--- Library Activity ---");
        student.performDuty();
        librarian.performDuty();
        
        // 4. Loop through the Collection to display all books
        System.out.println("\n--- Current Inventory ---");
        for (Book myBook : libraryInventory) {
            myBook.displayDetails();
        }
        
        // 5. SAVE data to file before the program ends
        saveToFile(libraryInventory);
        System.out.println("\nSystem: Data saved to library_data.txt");
    }

    // Helper Method: Saving to File
    public static void saveToFile(ArrayList<Book> books) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("library_data.txt"))) {
            for (Book b : books) {
                // Adjust these getters to match your Book class variable names
                writer.println(b.getTitle() + "," + b.getAuthor() + "," + b.getPages());
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Helper Method: Loading from File
    public static void loadFromFile(ArrayList<Book> books) {
        File file = new File("library_data.txt");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    books.add(new Book(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}