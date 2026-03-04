
public class Book {
    // Fields
    String title;
    String author;
    double price;

    // Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book info
    void displayBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Shs" + price);
        System.out.println("---------------------");
    }

    // Main method
    public static void main(String[] args) {
        // Create an array of 3 Book objects (hardcoded)
        Book[] books = new Book[3];
        books[0] = new Book("The Alchemist", "Paulo Coelho", 500000);
        books[1] = new Book("Atomic Habits", "James Clear", 200000);
        books[2] = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 100000);

        // Display details of all books using a loop
        System.out.println("Book Details:\n");
        for (int i = 0; i < books.length; i++) {
            books[i].displayBookInfo();
        }
    }
}