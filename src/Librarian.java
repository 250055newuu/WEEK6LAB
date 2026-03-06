public class Librarian extends Person {

    public Librarian(String name, int id, int age) {
        super(name, id, age);
    }

    public void addBook(String book) {
        System.out.println(getName() + " added book: " + book);
    }

    public void removeBook(String book) {
        System.out.println(getName() + " removed book: " + book);
    }

    public void issueBook(String book) {
        System.out.println(getName() + " issued book: " + book);
    }


}
