public class Librarian extends Person {
    public Librarian(String name, int id) {
        super(name, id);
    }

    @Override
    public void performDuty() {
        System.out.println("Librarian " + getName() + " is organizing the library catalog.");
    }
}
