public class Student extends Person {
    public Student(String name, int id) {
        super(name, id); // Use of 'super' to call parent constructor
    }

    @Override
    public void performDuty() { // Method overriding
        System.out.println(getName() + " is studying and borrowing books.");
    }
}
