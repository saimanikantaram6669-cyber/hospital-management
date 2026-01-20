package Miniproject;

public class Doctor extends User {

    private String designation;

    public Doctor(int id, int age, String name, String designation) {
        super(id, age, name);
        this.designation = designation;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Doctor [ID=" + id +
               ", Name=" + name +
               ", Age=" + age +
               ", Designation=" + designation + "]";
    }
}
