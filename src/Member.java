public class Member extends Person {

    public Member(String name, int id, int age) {
        super(name, id, age);
    }

    public void borrowBook(String book) {
        System.out.println(getName() + " borrowed: " + book);
    }

    public void returnBook(String book) {
        System.out.println(getName() + " returned: " + book);
    }

    public void viewBorrowedBooks() {
        System.out.println(getName() + " is viewing borrowed books.");
    }
}
