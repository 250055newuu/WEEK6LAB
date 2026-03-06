public class Guest extends Person {

    public Guest(String name, int id, int age) {
        super(name, id, age);
    }

    public void viewCatalog() {
        System.out.println(getName() + " is viewing the catalog.");
    }
}
