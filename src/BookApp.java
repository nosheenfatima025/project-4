public class BookApp {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "The Alchemist";
        b1.author = "Paulo Coelho";
        b1.publicationYear = 1988;

        Book b2 = new Book();
        b2.title = "Atomic Habits";
        b2.author = "James Clear";
        b2.publicationYear = 2018;

        Book b3 = new Book();
        b3.title = "To Kill a Mockingbird";
        b3.author = "Harper Lee";
        b3.publicationYear = 1960;

        b1.displayBookInfo();
        b2.displayBookInfo();
        b3.displayBookInfo();
    }
}
