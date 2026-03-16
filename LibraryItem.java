public abstract class LibraryItem implements Searchable {
    private String title; // Private attribute
    private String itemID;

    public LibraryItem(String title, String itemID) {
        this.title = title; // Use of 'this'
        this.itemID = itemID;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public String getItemID() { return itemID; }

    public abstract void displayDetails();
}
