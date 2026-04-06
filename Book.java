public class Book {
    private String title;
    private String itemID;
    private String author;
    private int pages;


    // Constructor to match your Main.java: new Book("Title", "ID", "Author")
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.itemID = "ID-" + title.length(); // Just to give it an ID

    }

    // Getters - These FIX the errors in Main.java and saveToFile()
    public String getTitle() { return title; }
    public String getIsbn() { return itemID; }
    public String getAuthor() { return author; }
public int getPages () { return pages; }

    // Method to FIX the myBook.displayDetails() error in Main.java
    public void displayDetails() {
        System.out.println("Book: " + title + " | ID: " + itemID + " | Author: " + author);
    }
}