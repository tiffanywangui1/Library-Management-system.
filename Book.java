public class Book extends LibraryItem implements Borrowable {
    private String author;

    public Book(String title, String itemID, String author) {
        super(title, itemID); // Use of 'super'
        this.author = author;
    }

    @Override
    public void displayDetails() {
        System.out.println("Book: " + getTitle() + " | Author: " + author);
    }

    @Override
    public void borrowItem() {
        System.out.println("Checking out book: " + getTitle());
    }

    @Override
    public void returnItem() {
        System.out.println("Returning book: " + getTitle());
    }

    @Override
    public boolean search(String keyword) {
        return getTitle().toLowerCase().contains(keyword.toLowerCase());
    }
}
