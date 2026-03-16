   public abstract class Person {
    private String name; // Encapsulation: private attribute
    private int id;

    public Person(String name, int id) {
        this.name = name; // Use of 'this'
        this.id = id;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public abstract void performDuty(); // Abstract method
}
