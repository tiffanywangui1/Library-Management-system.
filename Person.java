public class Person {
    // 1. Attributes
    private String name;
    private String email;
    private String phoneNumber;
    private int id; // Added to match your Main.java usage

    // 2. Constructor for (String, int) - FIXES Student and Librarian errors
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // 3. Constructor for (String, String, String) - Optional, for full details
    public Person(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // 4. Getters - FIXES the "getName() is undefined" error
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // 5. The Method to Override - FIXES the "@Override" error in Librarian
    public void performDuty() {
        System.out.println("Performing general person duties.");
    }

    // 6. toString Method - Properly closed with braces
    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id;
    }
    public String getEmail() {
    return email;
}

public String getPhoneNumber() {
    return phoneNumber;
}
}