public class Librarian extends Person {

    // Constructor: Takes String and int to match your Main.java
    public Librarian(String name, int id) {
        super(name, id); // Passes name and id to the Person constructor
    }

    @Override
    public void performDuty() {
        // getName() works now because it's defined in Person.java
        System.out.println("Librarian " + getName() + " is organizing the library catalog.");
    }
}