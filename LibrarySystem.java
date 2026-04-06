import java.util.ArrayList; // Don't forget these imports!
import java.io.*;

public class LibrarySystem {
    // 1. CHANGE THIS: Use ArrayList instead of an Array []
    private ArrayList<Book> bookCollection = new ArrayList<>();

    // 2. ADD THIS: Method to save the collection to a file
    public void saveBooks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("library_data.txt"))) {
            for (Book b : bookCollection) {
                writer.println(b.getTitle() + "," + b.getAuthor() + "," + b.getIsbn());
            }
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    // 3. ADD THIS: Method to load books when the app starts
    public void loadBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader("library_data.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                bookCollection.add(new Book(parts[0], parts[1], Integer.parseInt(parts[2])));
            }
        } catch (IOException e) {
            System.out.println("No existing records found. Starting a new library.");
        }
    }
}